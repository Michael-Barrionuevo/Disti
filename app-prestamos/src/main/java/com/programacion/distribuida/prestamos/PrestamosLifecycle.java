package com.programacion.distribuida.prestamos;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.CheckOptions;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.net.InetAddress;
import java.util.List;

@ApplicationScoped
public class PrestamosLifecycle {

    @ConfigProperty(name = "consul.host", defaultValue = "127.0.0.1")
    String consultHost;

    @ConfigProperty(name = "consul.port", defaultValue = "8500")
    Integer consulPort;

    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8082")
    Integer appPort;

    String serviceId;

    public void init(@Observes StartupEvent event, Vertx vertx) {
        try {
            System.out.println("Lifecycle init unificado");
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consultHost)
                    .setPort(consulPort);
            ConsulClient client = ConsulClient.create(vertx, options);

            String ipAddress = "host.docker.internal";
            serviceId = "app-prestamos-%s:%d".formatted(InetAddress.getLocalHost().getHostAddress(), appPort); // (o app-customers)
            var urlCheck = "http://%s:%d/ping".formatted(ipAddress, appPort);

            CheckOptions checkOptions = new CheckOptions()
                    .setHttp(urlCheck)
                    .setInterval("10s")
                    .setDeregisterAfter("10s");

            // Tus tags de Traefik (mantén los que corresponden a cada clase)
            var tags = List.of(
                    "traefik.enable=true",
                    "traefik.http.routers.router-app.rule=PathPrefix(`/app`)",
                    "traefik.http.routers.router-app.middlewares=middleware-app",
                    "traefik.http.middlewares.middleware-app.stripprefix.prefixes=/app"
            );

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName(appPort == 8081 ? "app-customers" : "app-prestamos")
                    .setId(serviceId)
                    .setAddress(ipAddress)
                    .setPort(appPort)
                    .setCheckOptions(checkOptions)
                    .setTags(tags);

            client.registerService(serviceOptions)
                    .onSuccess(it -> System.out.println("Registered successfully with ID: " + serviceId))
                    .onFailure(it -> System.out.println("Failed to register: " + it.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destroy(@Observes ShutdownEvent event, Vertx vertx) {
        System.out.println("PrestamosLifeCycle destroy");
        ConsulClientOptions options = new ConsulClientOptions()
                .setHost(consultHost)
                .setPort(consulPort);
        ConsulClient client = ConsulClient.create(vertx, options);
        client.deregisterService(serviceId)
                .onSuccess(it -> System.out.println("Prestamos service deregister from Consul with ID: " + serviceId))
                .onFailure(it -> System.out.println("Failed to deregister Prestamos service from Consul: " + it.getMessage()));
    }
}