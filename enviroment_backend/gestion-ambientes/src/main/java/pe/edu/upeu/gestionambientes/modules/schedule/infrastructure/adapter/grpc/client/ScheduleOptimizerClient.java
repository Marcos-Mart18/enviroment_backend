package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.grpc.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import schedule.*;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * gRPC client for the Rust ScheduleOptimizer service.
 *
 * Responsibilities:
 * - Maintain a channel to the Rust engine (localhost:50051)
 * - Send FacultyBatchRequest and retrieve FacultyBatchResponse
 * - Handle gRPC errors gracefully
 *
 * MVP: Uses OptimizeSingle (unary) for simplicity. Streaming (OptimizeSchedules) can be added later.
 */
@Slf4j
@Component
public class ScheduleOptimizerClient {

    private final String host;
    private final int port;
    private ManagedChannel channel;
    private ScheduleOptimizerGrpc.ScheduleOptimizerBlockingStub blockingStub;
    private ScheduleOptimizerGrpc.ScheduleOptimizerStub asyncStub;

    public ScheduleOptimizerClient(
            @Value("${schedule.optimizer.host:localhost}") String host,
            @Value("${schedule.optimizer.port:50051}") int port) {
        this.host = host;
        this.port = port;
        initializeChannel();
    }

    /**
     * Initialize the gRPC channel and stubs (blocking and async).
     */
    private void initializeChannel() {
        try {
            this.channel = ManagedChannelBuilder.forAddress(host, port)
                    .usePlaintext()
                    .keepAliveTime(30, TimeUnit.SECONDS)
                    .keepAliveTimeout(5, TimeUnit.SECONDS)
                    .keepAliveWithoutCalls(true)
                    .build();
            this.blockingStub = ScheduleOptimizerGrpc.newBlockingStub(channel);
            this.asyncStub = ScheduleOptimizerGrpc.newStub(channel);
            log.info("ScheduleOptimizer gRPC client initialized: {}:{} (blocking + async)", host, port);
        } catch (Exception e) {
            log.error("Failed to initialize ScheduleOptimizer gRPC channel", e);
            throw new RuntimeException("Cannot connect to ScheduleOptimizer at " + host + ":" + port, e);
        }
    }

    /**
     * Call OptimizeSingle (unary RPC) to solve a single faculty batch.
     *
     * @param batchRequest FacultyBatchRequest (wrapped in ScheduleRequest)
     * @return FacultyBatchResponse containing the optimization result
     * @throws io.grpc.StatusRuntimeException if the RPC fails
     */
    public FacultyBatchResponse optimizeSingle(FacultyBatchRequest batchRequest) {
        try {
            log.debug("Calling OptimizeSingle for faculty: {}", batchRequest.getIdFaculty());

            ScheduleRequest request = ScheduleRequest.newBuilder()
                    .setBatch(batchRequest)
                    .build();

            ScheduleResponse response = blockingStub.optimizeSingle(request);

            log.info("OptimizeSingle completed for faculty {}: {} scheduled, {} conflicts",
                    batchRequest.getIdFaculty(),
                    response.getResult().getScheduledBlocksCount(),
                    response.getResult().getUnresolvedConflictsCount());

            return response.getResult();
        } catch (io.grpc.StatusRuntimeException e) {
            log.error("gRPC error calling OptimizeSingle for faculty {}: {} - {}",
                    batchRequest.getIdFaculty(),
                    e.getStatus().getCode(),
                    e.getStatus().getDescription(),
                    e);
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error calling OptimizeSingle for faculty {}", batchRequest.getIdFaculty(), e);
            throw new RuntimeException("OptimizeSingle failed: " + e.getMessage(), e);
        }
    }

    /**
     * Call OptimizeSchedules (bidirectional streaming RPC) to solve multiple faculty batches.
     * Sends requests and processes responses as they arrive.
     *
     * @param batches List of FacultyBatchRequest objects to schedule
     * @param onResponse Callback invoked for each FacultyBatchResponse received
     * @param onCompleted Callback invoked when streaming completes
     * @param onError Callback invoked if an error occurs
     */
    public void optimizeStream(
            java.util.List<FacultyBatchRequest> batches,
            Consumer<FacultyBatchResponse> onResponse,
            Runnable onCompleted,
            Consumer<Throwable> onError) {

        try {
            log.info("Starting OptimizeSchedules stream with {} faculty batches", batches.size());

            CountDownLatch finishLatch = new CountDownLatch(1);

            // Create response observer
            StreamObserver<FacultyBatchResponse> responseObserver = new StreamObserver<FacultyBatchResponse>() {
                @Override
                public void onNext(FacultyBatchResponse response) {
                    log.debug("Received response for faculty: {}", response.getIdFaculty());
                    try {
                        onResponse.accept(response);
                    } catch (Exception e) {
                        log.error("Error processing response for faculty {}", response.getIdFaculty(), e);
                    }
                }

                @Override
                public void onError(Throwable t) {
                    log.error("Stream error", t);
                    try {
                        onError.accept(t);
                    } catch (Exception e) {
                        log.error("Error in onError callback", e);
                    }
                    finishLatch.countDown();
                }

                @Override
                public void onCompleted() {
                    log.info("OptimizeSchedules stream completed");
                    try {
                        onCompleted.run();
                    } catch (Exception e) {
                        log.error("Error in onCompleted callback", e);
                    }
                    finishLatch.countDown();
                }
            };

            // Create request observer and send batches
            StreamObserver<FacultyBatchRequest> requestObserver = asyncStub.optimizeSchedules(responseObserver);

            for (FacultyBatchRequest batch : batches) {
                try {
                    log.debug("Sending batch for faculty: {}", batch.getIdFaculty());
                    requestObserver.onNext(batch);
                } catch (Exception e) {
                    log.error("Error sending batch for faculty {}", batch.getIdFaculty(), e);
                    requestObserver.onError(e);
                    finishLatch.countDown();
                    return;
                }
            }

            // Signal that all requests have been sent
            requestObserver.onCompleted();

            // Wait for all responses (with timeout)
            if (!finishLatch.await(300, TimeUnit.SECONDS)) {
                log.warn("OptimizeSchedules stream timed out waiting for responses");
                onError.accept(new TimeoutException("Stream processing timeout"));
            }

        } catch (InterruptedException e) {
            log.error("Interrupted while waiting for stream completion", e);
            onError.accept(e);
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            log.error("Unexpected error during OptimizeSchedules stream", e);
            onError.accept(e);
        }
    }

    /**
     * Check if the channel is healthy.
     */
    public boolean isHealthy() {
        try {
            if (channel == null || channel.isShutdown()) {
                log.warn("Channel is shutdown, reinitializing...");
                initializeChannel();
                return false;
            }
            return true;
        } catch (Exception e) {
            log.error("Health check failed", e);
            return false;
        }
    }

    /**
     * Shutdown the channel gracefully.
     */
    public void shutdown() {
        try {
            if (channel != null && !channel.isShutdown()) {
                channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
                log.info("ScheduleOptimizer gRPC channel shut down");
            }
        } catch (InterruptedException e) {
            log.warn("Interrupted waiting for channel shutdown", e);
            if (channel != null) {
                channel.shutdownNow();
            }
        }
    }
}
