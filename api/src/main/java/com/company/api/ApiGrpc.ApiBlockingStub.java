package com.company.api;

import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.ClientInterceptor;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.stub.AbstractBlockingStub;
import io.grpc.stub.ClientCalls;
import io.grpc.stub.MetadataUtils;
import io.grpc.stub.StreamObserver;
import java.util.concurrent.TimeUnit;

/**
 * <pre>
 * The API service definition.
 * </pre>
 */
public class ApiGrpc {

    private ApiGrpc() {
    }

    public static final String SERVICE_NAME = "com.company.api.Api";

    // Static method descriptors that strictly reflect the proto.
    private static volatile MethodDescriptor<Request, Response> getApiMethod;

    private static final ApiGrpcStub stubFactory = new ApiGrpcStubFactory(new ManagedChannelBuilder<>()/*
                                                                                                        * your channel
                                                                                                        * builder here
                                                                                                        */.build());

    public static ApiGrpcStub newStub(Channel channel) {
        return stubFactory.newStub(channel);
    }

    /**
     * Creates a new blocking-style stub that supports unary and streaming output
     * calls on the service
     */
    public static final class ApiGrpcStub extends AbstractBlockingStub<ApiGrpcStub> {

        private final ManagedChannel channel;
        private final Metadata headers;

        public ApiGrpcStub(ManagedChannel channel, Metadata headers) {
            super(channel);
            this.channel = channel;
            this.headers = headers;
        }

        private ApiGrpcStub(Metadata headers) {
            this(new ManagedChannelBuilder<>()/* your channel builder here */.build(), headers);
        }

        protected ApiGrpcStub build(Channel channel, Metadata headers) {
            return new ApiGrpcStub(channel, headers);
        }

        /**
         * <pre>
         * Sends a request to the server and receives a response.
         * </pre>
         */
        public Response getApi(Request request) {
            return blockingUnaryCall(
                    getChannel(), getApiMethod(), getHeaders(), request);
        }

        /**
         * <pre>
         * Sends a request to the server and receives a stream of responses.
         * </pre>
         */
        public void getApiStream(Request request, StreamObserver<Response> responseObserver) {
            ClientCalls.asyncServerStreamingCall(
                    getChannel().newCall(getApiMethod(), getHeaders()), request, responseObserver);
        }

        public Channel getChannel() {
            return channel;
        }

        public Metadata getHeaders() {
            return headers;
        }
    }

    /**
     * A builder for constructing the API stub.
     */
    private static final class ApiGrpcStubFactory {
        private final ClientInterceptor interceptor;

        ApiGrpcStubFactory(Channel channel) {
            interceptor = MetadataUtils.newAttachHeadersInterceptor(MetadataUtils.newTrailingMetadata());
        }

        public ApiGrpcStub newStub(Channel channel) {
            return new ApiGrpcStub(channel, new Metadata());
        }
    }

    static {
        MethodDescriptor<Request, Response> getApiMethodDescriptor = MethodDescriptor.<Request, Response>newBuilder()
                .setType(MethodDescriptor.MethodType.UNARY)
                .setFullMethodName(MethodDescriptor.generateFullMethodName(SERVICE_NAME, "GetApi"))
                .setRequestMarshaller(ProtoUtils.marshaller(Request.getDefaultInstance()))
                .setResponseMarshaller(ProtoUtils.marshaller(Response.getDefaultInstance()))
                .build();
        getApiMethod = getApiMethodDescriptor;
    }

    /**
     * Creates a new async stub that supports unary and streaming output calls on
     * the service
     */
    public static ApiGrpc.ApiStub newStub(Channel channel) {
        return ApiGrpc.newStub(channel);
    }

    /**
     * <pre>
     * The API service definition.
     * </pre>
     */
    public static abstract class ApiBlockingStub extends AbstractBlockingStub<ApiBlockingStub> {
        private ApiBlockingStub(Channel channel) {
            super(channel);
        }

        private ApiBlockingStub(Channel channel, CallOptions callOptions) {
            super(channel, callOptions);
        }

        protected ApiBlockingStub build(Channel channel, CallOptions callOptions) {
            return new ApiBlockingStub(channel, callOptions);
        }

        /**
         * <pre>
         * Sends a request to the server and receives a response.
         * </pre>
         */
        public Response getApi(Request request) {
            return blockingUnaryCall(
                    getChannel(), getApiMethod(), getCallOptions(), request);
        }
    }

    /**
     * <pre>
     * The API service definition.
     * </pre>
     */
    public static final class ApiFutureStub extends io.grpc.stub.AbstractFutureStub<ApiFutureStub> {
        private ApiFutureStub(io.grpc.Channel channel) {
            super(channel);
        }

        private ApiFutureStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @Override
        protected ApiFutureStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new ApiFutureStub(channel, callOptions);
        }

        /**
         * <pre>
         * Sends a request to the server and receives a response.
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<Response> getApi(
                Request request) {
            return futureUnaryCall(
                    getChannel().newCall(getApiMethod(), getCallOptions()), request);
        }
    }

    private static final int METHODID_GET_API = 0;

    private static final class MethodHandlers<Req, Resp> implements
            io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
            io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
            io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
            io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
        private final ApiImplBase serviceImpl;
        private final int methodId;

        MethodHandlers(ApiImplBase serviceImpl, int methodId) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
        }

        @Override
        public void invoke(Req request, StreamObserver<Resp> responseObserver) {
            switch (methodId) {
                case METHODID_GET_API:
                    serviceImpl.getApi((Request) request, (io.grpc.stub.StreamObserver<Response>) responseObserver);
                    break;
                default:
                    throw new AssertionError();
            }
        }

        @Override
        public StreamObserver<Req> invoke(StreamObserver<Resp> responseObserver) {
            switch (methodId) {
                default:
                    throw new AssertionError();
            }
        }
    }

    private static abstract class ApiBaseDescriptorSupplier
            implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
        ApiBaseDescriptorSupplier() {
        }

        @Override
        public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
            return ApiOuterClass.getDescriptor();
        }

        @Override
        public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
            return getFileDescriptor().findServiceByName("Api");
        }
    }

    private static final class ApiFileDescriptorSupplier extends ApiBaseDescriptorSupplier {
        ApiFileDescriptorSupplier() {
        }
    }

    private static final class ApiMethodDescriptorSupplier extends ApiBaseDescriptorSupplier
            implements io.grpc.stub.ServerMethodDefinition<Request, Response> {
        private final String methodName;
    }

    ApiMethodDescriptorSupplier(String methodName) {
    this.methodName = methodName;
    }

    @Override
    public io.grpc.MethodDescriptor<Request, Response> getMethodDescriptor() {
        io.grpc.MethodDescriptor<Request, Response> methodDescriptor = io.grpc.MethodDescriptor
                .<Request, Response>newBuilder()
                .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
                .setFullMethodName(generateFullMethodName(SERVICE_NAME, methodName))
                .setSampledToLocalTracing(true)
                .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                        Request.getDefaultInstance()))
                .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                        Response.getDefaultInstance()))
                .setSchemaDescriptor(new ApiMethodDescriptorSupplier(methodName))
                .build();
        return methodDescriptor;
    }

    private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

    public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        io.grpc.ServiceDescriptor result = serviceDescriptor;
        if (result == null) {
            synchronized (ApiGrpc.class) {
                result = serviceDescriptor;
                if (result == null) {
                    serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
                            .setSchemaDescriptor(new ApiFileDescriptorSupplier()).addMethod(getGetApiMethod()).build();
                }
            }
        }
        return result;
    }
}