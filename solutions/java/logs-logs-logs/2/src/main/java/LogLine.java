public class LogLine {

    private final LogLevel logLevel;
    private final String message;

    public LogLine(String logLine) {
        int levelEnd = logLine.indexOf("]:");
        if (levelEnd > 1 && logLine.startsWith("[")) {
            String levelCode = logLine.substring(1, levelEnd);
            this.logLevel = LogLevel.fromShortCode(levelCode);
            int messageStart = levelEnd + 2;
            if (messageStart < logLine.length() && logLine.charAt(messageStart) == ' ') {
                messageStart++;
            }
            this.message = logLine.substring(messageStart);
        } else {
            this.logLevel = LogLevel.UNKNOWN;
            this.message = logLine;
        }
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    public String getOutputForShortLog() {
        return logLevel.getEncodedValue() + ":" + message;
    }
}
