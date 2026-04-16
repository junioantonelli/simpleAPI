package org.example.b.application.configs;

import ch.qos.logback.classic.AsyncAppender;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.classic.spi.Configurator;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.ConsoleAppender;
import ch.qos.logback.core.spi.ContextAwareBase;
import ch.qos.logback.core.status.NopStatusListener;

public class LogbackConfig extends ContextAwareBase implements Configurator {

    @Override
    public ExecutionStatus configure(LoggerContext lc) {

        // =================================================

        // === Configuracao Status Listener ===
        var statusListener = new NopStatusListener();
        lc.getStatusManager().add(statusListener);

        // Configuração do Encoder (Layout do Log)
        var encoder = new PatternLayoutEncoder();
        encoder.setContext(lc);
        encoder.setPattern("%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n");
        encoder.start();

        // Console Appender (STDOUT)
        var consoleAppender = new ConsoleAppender<ILoggingEvent>();
        consoleAppender.setContext(lc);
        consoleAppender.setName("STDOUT");
        consoleAppender.setEncoder(encoder);
        consoleAppender.start();

        // Appender Assíncrono (ASYNC)
        var asyncAppender = new AsyncAppender();
        asyncAppender.setContext(lc);
        asyncAppender.setName("ASYNC");
        asyncAppender.setQueueSize(512);
        asyncAppender.setDiscardingThreshold(0); // Mantém logs de INFO
        asyncAppender.setNeverBlock(true);       // Non-blocking
        asyncAppender.addAppender(consoleAppender);
        asyncAppender.start();

        // Root Logger
        Logger root = lc.getLogger(Logger.ROOT_LOGGER_NAME);
        root.setLevel(Level.INFO);
        root.addAppender(asyncAppender);

        return ExecutionStatus.DO_NOT_INVOKE_NEXT_IF_ANY;
    }
}