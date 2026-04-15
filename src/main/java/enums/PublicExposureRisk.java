package enums;

public enum PublicExposureRisk {
    NONE("Нет риска"),
    LOW("Низкий"),
    MEDIUM("Средний"),
    HIGH("Высокий"),
    CRITICAL("Критический"),
    UNKNOWN("Неизвестно");

    private final String description;

    PublicExposureRisk(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static PublicExposureRisk fromString(String value) {
        if (value == null) return UNKNOWN;
        try {
            return PublicExposureRisk.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}