package domain;

public record TechniqueUsage(Technique technique, Sorcerer owner, Long damage) {

    @Override
    public String toString() {
        return "TechniqueUsage{" +
                "technique=" + technique +
                ", owner=" + (owner != null ? owner.name() : "null") +
                ", damage=" + damage +
                '}';
    }
}