# Schedule Engine — Production Deployment

Guide for building and running the Rust gRPC schedule optimization motor in production environments.

## Quick Start with Docker

### Build the Docker Image

```bash
# Navigate to the schedule_engine directory
cd /path/to/schedule_engine

# Build the image (takes ~5-10 minutes on first build)
docker build -t schedule_engine:latest .

# Optional: tag for a specific version or registry
docker build -t schedule_engine:0.1.0 .
docker build -t myregistry.azurecr.io/schedule_engine:0.1.0 .
```

### Run a Container

**Local development (with environment file):**

```bash
docker run -it --rm \
  -e RUST_LOG=debug \
  -e SCHEDULE_LISTEN_ADDR=0.0.0.0:50051 \
  -p 50051:50051 \
  schedule_engine:latest
```

**Production (with resource limits):**

```bash
docker run -d \
  --name schedule_engine \
  --restart unless-stopped \
  -e RUST_LOG=info \
  -e SCHEDULE_LISTEN_ADDR=0.0.0.0:50051 \
  -p 50051:50051 \
  --memory 2g \
  --cpus 2.0 \
  schedule_engine:latest
```

### Docker Compose (Full Stack)

Run Rust motor + PostgreSQL:

```bash
docker-compose up -d
```

**Services:**
- `schedule_engine`: Rust gRPC motor on port 50051
- `postgres`: PostgreSQL on port 5432 (if Java backend needed)

Check logs:
```bash
docker-compose logs schedule_engine
docker-compose logs postgres
```

Stop:
```bash
docker-compose down
```

## Configuration

### Environment Variables

| Variable | Default | Purpose |
|---|---|---|
| `SCHEDULE_LISTEN_ADDR` | `[::1]:50051` | gRPC server bind address |
| `RUST_LOG` | `info` | Tracing filter (`trace`, `debug`, `info`, `warn`, `error`) |

### Examples

**Docker with custom address/logging:**
```bash
docker run -e SCHEDULE_LISTEN_ADDR=0.0.0.0:50051 -e RUST_LOG=debug schedule_engine:latest
```

**Kubernetes:**
```yaml
env:
  - name: SCHEDULE_LISTEN_ADDR
    value: "0.0.0.0:50051"
  - name: RUST_LOG
    value: "info"
```

## Health Checks

The container supports health checks:

```bash
# Inside container
/app/schedule_engine --health-check

# Docker health check (built-in to Dockerfile)
docker inspect schedule_engine  # Check "State.Health"
```

## Performance Tuning

### CPU and Memory

The motor is **CPU-bound** (concurrent rayon workers):
- **CPU**: Allocate at least 2 cores for concurrent faculties
- **Memory**: ~256MB per faculty batch (rough estimate; depends on course complexity)

**Kubernetes request/limits:**
```yaml
resources:
  requests:
    memory: "512Mi"
    cpu: "500m"
  limits:
    memory: "2Gi"
    cpu: "2000m"
```

### Concurrency Tuning

Tunable constants in `src/engine/solver.rs`:
- `SLOT_GRANULARITY_MIN`: Time grid granularity (30 min default)
- `MAX_RETRIES`: Collision retry limit (5 default)
- `JITTER_MIN_MS`, `JITTER_MAX_MS`: Anti-livelock backoff

For extremely large faculties, consider:
1. Increasing `SLOT_GRANULARITY_MIN` (coarser fit, less DashMap contention)
2. Increasing `MAX_RETRIES` (more retries before giving up)
3. Rebuilding with `cargo build --release -C target-cpu=native`

## Integration with Java Orchestrator

Once the Rust motor is running:

### Java Configuration

Set these environment variables in the Java application:
```bash
SCHEDULE_OPTIMIZER_HOST=schedule_engine    # or IP/DNS in Kubernetes
SCHEDULE_OPTIMIZER_PORT=50051
```

### gRPC Connectivity Check

From Java orchestrator container:
```bash
apt-get install -y grpcurl
grpcurl -plaintext schedule_engine:50051 list
grpcurl -plaintext schedule_engine:50051 describe schedule.ScheduleOptimizer
```

## Kubernetes Deployment

### Basic Pod

```yaml
apiVersion: v1
kind: Pod
metadata:
  name: schedule-engine
spec:
  containers:
  - name: motor
    image: myregistry.azurecr.io/schedule_engine:0.1.0
    ports:
    - containerPort: 50051
    env:
    - name: SCHEDULE_LISTEN_ADDR
      value: "0.0.0.0:50051"
    - name: RUST_LOG
      value: "info"
    resources:
      requests:
        memory: "512Mi"
        cpu: "1000m"
      limits:
        memory: "2Gi"
        cpu: "2000m"
    livenessProbe:
      exec:
        command:
        - /app/schedule_engine
        - --health-check
      initialDelaySeconds: 5
      periodSeconds: 30
    readinessProbe:
      exec:
        command:
        - /app/schedule_engine
        - --health-check
      initialDelaySeconds: 2
      periodSeconds: 10
```

### Deployment with Replicas

For high availability and load balancing across multiple faculties:

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: schedule-engine
spec:
  replicas: 2  # or more for redundancy
  selector:
    matchLabels:
      app: schedule-engine
  template:
    metadata:
      labels:
        app: schedule-engine
    spec:
      containers:
      - name: motor
        image: myregistry.azurecr.io/schedule_engine:0.1.0
        ports:
        - containerPort: 50051
        env:
        - name: SCHEDULE_LISTEN_ADDR
          value: "0.0.0.0:50051"
        - name: RUST_LOG
          value: "info"
        resources:
          requests:
            memory: "512Mi"
            cpu: "1000m"
          limits:
            memory: "2Gi"
            cpu: "2000m"
        livenessProbe:
          exec:
            command: ["/app/schedule_engine", "--health-check"]
          initialDelaySeconds: 5
          periodSeconds: 30
---
apiVersion: v1
kind: Service
metadata:
  name: schedule-engine
spec:
  selector:
    app: schedule-engine
  ports:
  - protocol: TCP
    port: 50051
    targetPort: 50051
  type: ClusterIP
```

Apply:
```bash
kubectl apply -f deployment.yaml
```

## Monitoring and Logging

### Container Logs

```bash
docker logs schedule_engine
docker logs -f schedule_engine  # tail
```

### Kubernetes Logs

```bash
kubectl logs pod/schedule-engine
kubectl logs -f deployment/schedule-engine
```

### Tracing Levels

| Level | Purpose |
|---|---|
| `error` | Only errors (production) |
| `warn` | Warnings + errors |
| `info` | General info (default, recommended) |
| `debug` | Detailed diagnostics |
| `trace` | Very verbose (development only) |

### Example: Debug Logging

```bash
docker run -e RUST_LOG=trace schedule_engine:latest 2>&1 | head -50
```

## Troubleshooting

### Port Already in Use

```bash
# Check what's using port 50051
lsof -i :50051
netstat -an | grep 50051

# Kill the process (if needed)
kill -9 <PID>
```

### Connection Refused

**From Java side, can't connect to motor:**

1. Check motor is running:
   ```bash
   docker ps | grep schedule_engine
   ```

2. Check port is exposed:
   ```bash
   docker port schedule_engine
   netstat -an | grep 50051
   ```

3. Check firewall:
   ```bash
   # Linux
   sudo iptables -L -n | grep 50051
   # Or: check cloud provider security groups
   ```

4. Test connectivity:
   ```bash
   # From Java container
   nc -zv schedule_engine 50051
   ```

### High Memory Usage

If memory grows unboundedly, check:
1. Faculty batch size (verify `groupCapacities` is bounded)
2. `SharedState` DashMap size (check for key accumulation)
3. ThreadLocal buffers (verify cleanup after each RPC)

### Slow Scheduling

If a single faculty takes > 30s:
1. Check RUST_LOG=debug for collision counts
2. Increase `SLOT_GRANULARITY_MIN` to reduce search space
3. Profile with `perf record / perf report` (if available)

## Security Best Practices

1. **Non-root user**: Container runs as `scheduler` (UID 1000)
2. **No secrets in image**: Use environment variables or secret mounts
3. **Health checks**: Enabled by default
4. **Resource limits**: Set memory/CPU limits to prevent DoS
5. **Network policy**: Restrict gRPC port to orchestrator only (Kubernetes NetworkPolicy)

### Kubernetes NetworkPolicy Example

```yaml
apiVersion: networking.k8s.io/v1
kind: NetworkPolicy
metadata:
  name: schedule-engine-access
spec:
  podSelector:
    matchLabels:
      app: schedule-engine
  policyTypes:
  - Ingress
  ingress:
  - from:
    - podSelector:
        matchLabels:
          app: gestion-ambientes  # Java orchestrator
    ports:
    - protocol: TCP
      port: 50051
```

## Building for Different Architectures

```bash
# ARM64 (Apple Silicon, AWS Graviton)
docker buildx build -t schedule_engine:latest --platform linux/arm64 .

# AMD64 (standard x86_64)
docker buildx build -t schedule_engine:latest --platform linux/amd64 .

# Multi-platform (requires BuildKit)
docker buildx build -t schedule_engine:latest \
  --platform linux/amd64,linux/arm64 \
  .
```

## Performance Benchmarking

### Load Test Script

```bash
#!/bin/bash
# bench.sh - Simple load test

MOTOR_ADDR=localhost:50051
NUM_REQS=100

for i in $(seq 1 $NUM_REQS); do
  echo "Request $i..."
  curl -X POST http://localhost:8088/api/v1/schedule/generate \
    -H "Content-Type: application/json" \
    -d '{"idProfessionalSchool": 1}' \
    &
done
wait
echo "All requests completed"
```

## References

- [Rust Book](https://doc.rust-lang.org/book/)
- [Tokio Async Runtime](https://tokio.rs/)
- [tonic gRPC Framework](https://github.com/hyperium/tonic)
- [Docker Best Practices](https://docs.docker.com/develop/dev-best-practices/)
- [Kubernetes Documentation](https://kubernetes.io/docs/)
