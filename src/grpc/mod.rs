//! gRPC transport layer (tonic).

pub mod service;

/// Generated prost code for the `schedule` package.
///
/// Exposed at the `grpc` module level so `engine::convert` can import wire
/// types without reaching into `service`.
pub mod proto {
    tonic::include_proto!("schedule");
}
