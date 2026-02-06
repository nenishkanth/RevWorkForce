package com.revworkforce.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4jTest {

    private static final Logger logger =
            LogManager.getLogger(Log4jTest.class);

    public static void main(String[] args) {
        logger.info("Log4j configuration loaded successfully");
        logger.debug("Debug logging is enabled");
        logger.error("Error logging works");
    }
}
