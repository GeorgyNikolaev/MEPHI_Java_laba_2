package domain;

import enums.EnemyBehaviorType;
import enums.EscalationRisk;
import enums.MobilityLevel;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Информация о поведении и активности противника во время миссии.
 * Опциональный блок данных (0..1).
 */
public class EnemyActivity {

    private EnemyBehaviorType behaviorType;
    private List<String> targetPriority;
    private MobilityLevel mobility;
    private EscalationRisk escalationRisk;
    private List<String> attackPatterns;
    private List<String> countermeasuresUsed;

    public EnemyActivity() {
        this.targetPriority = new ArrayList<>();
        this.attackPatterns = new ArrayList<>();
        this.countermeasuresUsed = new ArrayList<>();
    }

    public EnemyBehaviorType getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(EnemyBehaviorType behaviorType) {
        this.behaviorType = behaviorType;
    }

    public List<String> getTargetPriority() {
        return targetPriority;
    }

    public void setTargetPriority(List<String> targetPriority) {
        this.targetPriority = targetPriority != null ? targetPriority : new ArrayList<>();
    }

    public void addTargetPriority(String priority) {
        if (priority != null && !priority.trim().isEmpty()) {
            this.targetPriority.add(priority.trim());
        }
    }

    public MobilityLevel getMobility() {
        return mobility;
    }

    public void setMobility(MobilityLevel mobility) {
        this.mobility = mobility;
    }

    public EscalationRisk getEscalationRisk() {
        return escalationRisk;
    }

    public void setEscalationRisk(EscalationRisk escalationRisk) {
        this.escalationRisk = escalationRisk;
    }

    public List<String> getAttackPatterns() {
        return attackPatterns;
    }

    public void setAttackPatterns(List<String> attackPatterns) {
        this.attackPatterns = attackPatterns != null ? attackPatterns : new ArrayList<>();
    }

    public void addAttackPattern(String pattern) {
        if (pattern != null && !pattern.trim().isEmpty()) {
            this.attackPatterns.add(pattern.trim());
        }
    }

    public List<String> getCountermeasuresUsed() {
        return countermeasuresUsed;
    }

    public void setCountermeasuresUsed(List<String> countermeasuresUsed) {
        this.countermeasuresUsed = countermeasuresUsed != null ? countermeasuresUsed : new ArrayList<>();
    }

    public void addCountermeasure(String measure) {
        if (measure != null && !measure.trim().isEmpty()) {
            this.countermeasuresUsed.add(measure.trim());
        }
    }

    // Utility methods
    public boolean hasAttackPatterns() {
        return attackPatterns != null && !attackPatterns.isEmpty();
    }

    public boolean hasCountermeasures() {
        return countermeasuresUsed != null && !countermeasuresUsed.isEmpty();
    }

    public boolean isHighRisk() {
        return escalationRisk == EscalationRisk.HIGH ||
                escalationRisk == EscalationRisk.CRITICAL;
    }

    // Builder pattern для удобного создания
    public static class Builder {
        private final EnemyActivity activity = new EnemyActivity();

        public Builder behaviorType(EnemyBehaviorType type) {
            activity.setBehaviorType(type);
            return this;
        }

        public Builder mobility(MobilityLevel level) {
            activity.setMobility(level);
            return this;
        }

        public Builder escalationRisk(EscalationRisk risk) {
            activity.setEscalationRisk(risk);
            return this;
        }

        public Builder addTargetPriority(String priority) {
            activity.addTargetPriority(priority);
            return this;
        }

        public Builder addAttackPattern(String pattern) {
            activity.addAttackPattern(pattern);
            return this;
        }

        public Builder addCountermeasure(String measure) {
            activity.addCountermeasure(measure);
            return this;
        }

        public EnemyActivity build() {
            return activity;
        }
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EnemyActivity)) return false;
        EnemyActivity that = (EnemyActivity) o;
        return behaviorType == that.behaviorType &&
                mobility == that.mobility &&
                escalationRisk == that.escalationRisk &&
                Objects.equals(targetPriority, that.targetPriority) &&
                Objects.equals(attackPatterns, that.attackPatterns) &&
                Objects.equals(countermeasuresUsed, that.countermeasuresUsed);
    }

    @Override
    public int hashCode() {
        return Objects.hash(behaviorType, targetPriority, mobility,
                escalationRisk, attackPatterns, countermeasuresUsed);
    }

    @Override
    public String toString() {
        return "EnemyActivity{" +
                "behaviorType=" + behaviorType +
                ", mobility=" + mobility +
                ", escalationRisk=" + escalationRisk +
                ", attackPatternsCount=" + attackPatterns.size() +
                ", countermeasuresCount=" + countermeasuresUsed.size() +
                '}';
    }
}
