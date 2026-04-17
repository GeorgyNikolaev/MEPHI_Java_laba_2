package domain;

import java.util.Objects;

/**
 * Информация о влиянии миссии на гражданское население.
 * Опциональный блок данных (0..1).
 */
public class CivilianImpact {

    private Integer evacuated;
    private Integer injured;
    private Integer missing;

    public CivilianImpact() {}

    // Getters and Setters
    public Integer getEvacuated() { return evacuated; }
    public void setEvacuated(Integer evacuated) { this.evacuated = evacuated; }

    public Integer getInjured() { return injured; }
    public void setInjured(Integer injured) { this.injured = injured; }

    public Integer getMissing() { return missing; }
    public void setMissing(Integer missing) { this.missing = missing; }

    // Utility methods
    public boolean hasCasualties() {
        return (injured != null && injured > 0) || (missing != null && missing > 0);
    }

    public int getTotalAffected() {
        int total = 0;
        if (evacuated != null) total += evacuated;
        if (injured != null) total += injured;
        if (missing != null) total += missing;
        return total;
    }

    // Builder
    public static class Builder {
        private final CivilianImpact impact = new CivilianImpact();

        public Builder evacuated(Integer count) {
            impact.setEvacuated(count);
            return this;
        }

        public Builder injured(Integer count) {
            impact.setInjured(count);
            return this;
        }

        public Builder missing(Integer count) {
            impact.setMissing(count);
            return this;
        }

        public CivilianImpact build() {
            return impact;
        }
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CivilianImpact)) return false;
        CivilianImpact that = (CivilianImpact) o;
        return Objects.equals(evacuated, that.evacuated) &&
                Objects.equals(injured, that.injured) &&
                Objects.equals(missing, that.missing);
    }

    @Override
    public int hashCode() {
        return Objects.hash(evacuated, injured, missing);
    }

    @Override
    public String toString() {
        return "CivilianImpact{" +
                "evacuated=" + evacuated +
                ", injured=" + injured +
                ", missing=" + missing +
                '}';
    }
}