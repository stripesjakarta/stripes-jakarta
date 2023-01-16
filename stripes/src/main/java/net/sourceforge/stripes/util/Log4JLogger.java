/*
 * Copyright 2001-2004 The Apache Software Foundation.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.sourceforge.stripes.util;

import java.io.Serializable;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.spi.AbstractLogger;
import org.apache.logging.log4j.spi.ExtendedLoggerWrapper;

/**
 * Implementation of {@link Log} that maps directly to a
 * <strong>Logger</strong> for log4J version 2.19.
 * <p>
 * Initial configuration of the corresponding Logger instances should be done in
 * the usual manner, as outlined in the Log4J documentation.
 * <p>
 *
 * @author <a href="mailto:sanders@apache.org">Scott Sanders</a>
 * @author Rodrigo Malara
 */
public class Log4JLogger extends ExtendedLoggerWrapper implements Log, Serializable {

    // ------------------------------------------------------------- Attributes
    /**
     * The fully qualified name of the Log4JLogger class.
     *
     * ADP - This is the only change from the original in
     * commons-logging-1.1-src
     */
    private static final String FQCN = net.sourceforge.stripes.util.Log.class.getName();

    /**
     * Log to this logger
     */
    private transient ExtendedLoggerWrapper logger = null;

    private LogFactory logFactory;

    public void setLogFactory(LogFactory logFactory) {
        this.logFactory = logFactory;
    }

    public LogFactory getLogFactory() {
        return logFactory;
    }

    // ------------------------------------------------------------ Constructor

    /**
     * For use with a log4j factory.
     * @param logger
     */
    public Log4JLogger(Logger logger) {
        super((AbstractLogger) logger, logger.getName(), logger.getMessageFactory());
        this.logger = this;
    }

    /**
     * For use with a log4j factory.
     * @param clazz
     */
    public Log4JLogger(Class<?> clazz) {
        this(LogManager.getLogger(clazz));
    }

    public Log4JLogger(String className) {
        this(LogManager.getLogger(className));
    }


    /**
     * Return the native Logger instance we are using.
     * @return
     */
    public Logger getLogger() {
        return this.logger;
    }



}
