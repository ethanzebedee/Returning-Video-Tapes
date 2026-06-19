package com.example.api;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.protobuf.services.ProtoReflectionService;
import io.grpc.services.HealthStatusManager;
import org.glassfish.jersey.grpc.internal.InternalProperties;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletRegistration;

public class ApiServer {

    private static final Logger logger = LoggerFactory.getLogger(ApiServer.class);

    private final int port;
    private final Server server;
    private final HealthStatusManager healthStatusManager;

    public ApiServer(int port) {
        this.port = port;
        ResourceConfig resourceConfig = new ResourceConfig()
                .packages("com.example.api")
                .property(InternalProperties.PROPERTY_GRPC_SERVER_SHUTDOWN_TIMEOUT, 0L);

        ServletContainer servletContainer = new ServletContainer(resourceConfig);
        ServletRegistration.Dynamic registration = ApiServletContextListener.getServletContext().addServlet("jersey",
                servletContainer);
        registration.addMapping("/*");

        healthStatusManager = new HealthStatusManager();

        server = ServerBuilder.forPort(port)
                .addService(new ApiService(healthStatusManager))
                .addService(ProtoReflectionService.newInstance())
                .addService(healthStatusManager.getHealthService())
                .build();
    }

    public void start() throws Exception {
        server.start();
        logger.info("Server started, listening on port " + port);
        Runtime.getRuntime().addShutdownHook(new Thread(this::stop));
    }

    public void stop() {
        logger.info("Shutting down server...");
        healthStatusManager.clearStatus(ApiService.SERVICE_NAME);
        server.shutdown();
        logger.info("Server shut down successfully.");
    }

    public void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }

    public static void main(String[] args) throws Exception {
        ApiServer server = new ApiServer(8080);
        server.start();
        server.blockUntilShutdown();
    }
}
