package domain;

import java.util.Objects;

/**
 * Экономическая оценка ущерба от миссии.
 * Опциональный блок данных (0..1).
 */
public class EconomicAssessment {

    private Long totalDamageCost;
    private Long infrastructureDamage;
    private Long commercialDamage;
    private Long transportDamage;
    private Integer recoveryEstimateDays;
    private Boolean insuranceCovered;

    public EconomicAssessment() {}

    // Getters and Setters
    public Long getTotalDamageCost() { return totalDamageCost; }
    public void setTotalDamageCost(Long totalDamageCost) { this.totalDamageCost = totalDamageCost; }

    public Long getInfrastructureDamage() { return infrastructureDamage; }
    public void setInfrastructureDamage(Long infrastructureDamage) { this.infrastructureDamage = infrastructureDamage; }

    public Long getCommercialDamage() { return commercialDamage; }
    public void setCommercialDamage(Long commercialDamage) { this.commercialDamage = commercialDamage; }

    public Long getTransportDamage() { return transportDamage; }
    public void setTransportDamage(Long transportDamage) { this.transportDamage = transportDamage; }

    public Integer getRecoveryEstimateDays() { return recoveryEstimateDays; }
    public void setRecoveryEstimateDays(Integer recoveryEstimateDays) { this.recoveryEstimateDays = recoveryEstimateDays; }

    public Boolean getInsuranceCovered() { return insuranceCovered; }
    public void setInsuranceCovered(Boolean insuranceCovered) { this.insuranceCovered = insuranceCovered; }

    // Utility methods
    public long calculateUncoveredDamage() {
        long total = totalDamageCost != null ? totalDamageCost : 0;
        long covered = (insuranceCovered != null && insuranceCovered) ? total : 0;
        return total - covered;
    }

    public boolean hasDetailedBreakdown() {
        return infrastructureDamage != null || commercialDamage != null || transportDamage != null;
    }

    // Builder
    public static class Builder {
        private final EconomicAssessment assessment = new EconomicAssessment();

        public Builder totalDamage(Long cost) {
            assessment.setTotalDamageCost(cost);
            return this;
        }

        public Builder infrastructureDamage(Long cost) {
            assessment.setInfrastructureDamage(cost);
            return this;
        }

        public Builder commercialDamage(Long cost) {
            assessment.setCommercialDamage(cost);
            return this;
        }

        public Builder transportDamage(Long cost) {
            assessment.setTransportDamage(cost);
            return this;
        }

        public Builder recoveryDays(Integer days) {
            assessment.setRecoveryEstimateDays(days);
            return this;
        }

        public Builder insuranceCovered(Boolean covered) {
            assessment.setInsuranceCovered(covered);
            return this;
        }

        public EconomicAssessment build() {
            return assessment;
        }
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EconomicAssessment)) return false;
        EconomicAssessment that = (EconomicAssessment) o;
        return Objects.equals(totalDamageCost, that.totalDamageCost) &&
                Objects.equals(infrastructureDamage, that.infrastructureDamage) &&
                Objects.equals(commercialDamage, that.commercialDamage) &&
                Objects.equals(transportDamage, that.transportDamage) &&
                Objects.equals(recoveryEstimateDays, that.recoveryEstimateDays) &&
                Objects.equals(insuranceCovered, that.insuranceCovered);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalDamageCost, infrastructureDamage, commercialDamage,
                transportDamage, recoveryEstimateDays, insuranceCovered);
    }

    @Override
    public String toString() {
        return "EconomicAssessment{" +
                "totalDamageCost=" + totalDamageCost +
                ", infrastructureDamage=" + infrastructureDamage +
                ", commercialDamage=" + commercialDamage +
                ", transportDamage=" + transportDamage +
                ", recoveryDays=" + recoveryEstimateDays +
                ", insuranceCovered=" + insuranceCovered +
                '}';
    }
}