//! Schedule optimization engine — gRPC server entry point.
//!
//! The binary is stateless: it holds no DB connection and persists nothing.
//! All inputs arrive via gRPC from an orchestrator (Spring Boot) and all
//! outputs are returned via gRPC. Each RPC call manages its own session-scoped
//! `SharedState` for full isolation between concurrent clients.
//!
//! Configuration:
//! - SCHEDULE_LISTEN_ADDR env var: Address to bind gRPC server (default: [::1]:50051)
//! - RUST_LOG env var: Tracing filter (default: info)
//! - Command-line args: --health-check for health checks, --help for usage

mod engine;
mod grpc;

use std::env;
use tonic::transport::Server;
use tracing::info;
use tracing_subscriber::EnvFilter;

use crate::grpc::proto::schedule_optimizer_server::ScheduleOptimizerServer;
use crate::grpc::service::ScheduleOptimizerService;

#[tokio::main]
async fn main() -> Result<(), Box<dyn std::error::Error>> {
    // Initialize structured logging
    tracing_subscriber::fmt()
        .with_env_filter(EnvFilter::try_from_default_env().unwrap_or_else(|_| EnvFilter::new("info")))
        .init();

    // Parse command-line arguments
    let args: Vec<String> = env::args().collect();
    for arg in &args[1..] {
        match arg.as_str() {
            "--health-check" => {
                // Simple health check mode (exit 0)
                info!("Health check: OK");
                return Ok(());
            }
            "--help" | "-h" => {
                println!("Usage: schedule_engine [OPTIONS]");
                println!();
                println!("OPTIONS:");
                println!("  --health-check   Exit with status 0 (used by container healthchecks)");
                println!("  --help, -h       Show this help message");
                println!();
                println!("ENVIRONMENT VARIABLES:");
                println!("  SCHEDULE_LISTEN_ADDR   Listen address (default: [::1]:50051)");
                println!("  RUST_LOG               Tracing filter (default: info)");
                println!();
                println!("EXAMPLES:");
                println!("  schedule_engine                      # Run with defaults");
                println!("  SCHEDULE_LISTEN_ADDR=0.0.0.0:50051 schedule_engine  # Docker/K8s");
                return Ok(());
            }
            arg => {
                eprintln!("Unknown argument: {}", arg);
                eprintln!("Use --help for usage information");
                std::process::exit(1);
            }
        }
    }

    // Read listen address from environment, fallback to localhost
    let listen_addr = env::var("SCHEDULE_LISTEN_ADDR")
        .unwrap_or_else(|_| "[::1]:50051".to_string());

    let addr = listen_addr.parse()?;
    let service = ScheduleOptimizerService::new();

    info!("ScheduleOptimizer gRPC motor starting");
    info!("Listening on: {}", addr);
    info!("RUST_LOG={}", env::var("RUST_LOG").unwrap_or_else(|_| "info".to_string()));

    Server::builder()
        .add_service(ScheduleOptimizerServer::new(service))
        .serve(addr)
        .await?;

    Ok(())
}
