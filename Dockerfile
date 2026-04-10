# Multi-stage Dockerfile for schedule_engine (Rust gRPC motor)
# Optimized for production: minimal image size, security best practices

# ─────────────────────────────────────────────
# Stage 1: Builder
# ─────────────────────────────────────────────
FROM rust:1.75-slim as builder

WORKDIR /build

# Install build dependencies (protoc, build-essential, pkg-config)
RUN apt-get update && apt-get install -y \
    protobuf-compiler \
    libprotobuf-dev \
    pkg-config \
    && rm -rf /var/lib/apt/lists/*

# Copy source code
COPY Cargo.toml Cargo.lock* ./
COPY build.rs ./
COPY proto ./proto
COPY src ./src

# Build release binary
# This builds with optimizations enabled (--release).
# Takes time but produces a highly optimized single binary.
RUN cargo build --release

# Extract the compiled binary path
RUN ls -la /build/target/release/schedule_engine

# ─────────────────────────────────────────────
# Stage 2: Runtime (minimal production image)
# ─────────────────────────────────────────────
FROM debian:bookworm-slim

# Install only runtime dependencies (minimal)
# libssl3 for TLS support if needed; ca-certificates for certificate validation
RUN apt-get update && apt-get install -y \
    ca-certificates \
    && rm -rf /var/lib/apt/lists/*

# Create non-root user for security
RUN useradd -m -u 1000 scheduler

WORKDIR /app

# Copy the compiled binary from builder
COPY --from=builder /build/target/release/schedule_engine /app/schedule_engine
RUN chmod +x /app/schedule_engine

# Switch to non-root user
USER scheduler

# Expose the gRPC port (default 50051)
EXPOSE 50051

# Health check (can be enabled in orchestration)
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
  CMD /app/schedule_engine --health-check || exit 1

# Environment variables for configuration
ENV RUST_LOG=info
ENV SCHEDULE_LISTEN_ADDR=0.0.0.0:50051

# Run the motor
ENTRYPOINT ["/app/schedule_engine"]
CMD []

# Labels for metadata
LABEL org.opencontainers.image.title="Schedule Engine"
LABEL org.opencontainers.image.description="High-performance concurrent Rust gRPC schedule optimization motor"
LABEL org.opencontainers.image.version="0.1.0"
LABEL org.opencontainers.image.source="https://github.com/tu-repo/schedule_engine"
