package com.example.bulkhead_demo.connector;

import org.apache.catalina.connector.Connector;
import org.apache.coyote.ProtocolHandler;
import org.apache.coyote.http11.AbstractHttp11Protocol;
import org.apache.coyote.http11.Http11NioProtocol;
import org.apache.tomcat.util.threads.TaskQueue;
import org.apache.tomcat.util.threads.TaskThreadFactory;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Component
public class TomcatThreadPoolConfig implements WebServerFactoryCustomizer<TomcatServletWebServerFactory> {

    @Override
    public void customize(TomcatServletWebServerFactory factory) {
        // 기본 포트 8080
        factory.addConnectorCustomizers(connector -> {
            connector.setPort(8080);
            ProtocolHandler handler = connector.getProtocolHandler();
            if (handler instanceof AbstractHttp11Protocol<?> protocol) {
                protocol.setExecutor(createExecutor("http-main-"));
                protocol.setMaxThreads(5);
                protocol.setMinSpareThreads(5);
            }
        });

        // 추가 포트 8081 (결제 전용)
        Connector paymentConnector = new Connector(Http11NioProtocol.class.getName());
        paymentConnector.setPort(8081);

        ProtocolHandler paymentHandler = paymentConnector.getProtocolHandler();
        if (paymentHandler instanceof AbstractHttp11Protocol<?> protocol) {
            protocol.setExecutor(createExecutor("http-payment-"));
            protocol.setMaxThreads(3);
            protocol.setMinSpareThreads(3);
        }

        factory.addAdditionalTomcatConnectors(paymentConnector);
    }

    private ThreadPoolExecutor createExecutor(String namePrefix) {
        int maxThreads = 5;
        TaskQueue taskQueue = new TaskQueue();
        TaskThreadFactory threadFactory = new TaskThreadFactory(namePrefix, true, Thread.NORM_PRIORITY);
        return new ThreadPoolExecutor(
                5, // core
                maxThreads,
                60, TimeUnit.SECONDS,
                taskQueue,
                threadFactory
        );
    }
}
