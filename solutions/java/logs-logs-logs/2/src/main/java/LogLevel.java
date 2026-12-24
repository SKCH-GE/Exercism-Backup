public enum LogLevel {
    TRACE(1, "TRC"),
    DEBUG(2, "DBG"),
    INFO(4, "INF"),
    WARNING(5, "WRN"),
    ERROR(6, "ERR"),
    FATAL(42, "FTL"),
    UNKNOWN(0, null);

    private final int encodedValue;
    private final String shortCode;

    LogLevel(int encodedValue, String shortCode) {
        this.encodedValue = encodedValue;
        this.shortCode = shortCode;
    }

    public int getEncodedValue() {
        return encodedValue;
    }

    public static LogLevel fromShortCode(String code) {
        for (LogLevel level : values()) {
            if (level.shortCode != null && level.shortCode.equals(code)) {
                return level;
            }
        }
        return UNKNOWN;
    }
}
