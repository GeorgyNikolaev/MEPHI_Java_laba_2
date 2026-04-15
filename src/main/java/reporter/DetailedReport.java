package reporter;

import domain.Mission;
import domain.Sorcerer;
import domain.TechniqueUsage;
import enums.ReportType;
import reporter.MissionReporter;
import reporter.Report;

public class DetailedReport implements MissionReporter {

    @Override
    public Report generate(Mission mission) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ДЕТАЛЬНЫЙ ОТЧЕТ О МИССИИ ===\n\n");

        // Основная информация
        sb.append("┌─ ОСНОВНАЯ ИНФОРМАЦИЯ ────────────────────┐\n");
        sb.append("ID миссии: ").append(mission.missionId()).append("\n");
        sb.append("Дата: ").append(mission.date()).append("\n");
        sb.append("Локация: ").append(mission.location()).append("\n");
        sb.append("Результат: ").append(mission.outcome()).append("\n");
        if (mission.damageCost() != null) {
            sb.append("Ущерб: ").append(mission.damageCost()).append("\n");
        }
        sb.append("Комментарий: ").append(mission.comment() != null ?
                mission.comment() : "нет").append("\n");
        sb.append("└────────────────────────────────────────────┘\n\n");

        // Проклятие
        sb.append("┌─ ИНФОРМАЦИЯ О ПРОКЛЯТИИ ─────────────────┐\n");
        sb.append("Название: ").append(mission.curse().name()).append("\n");
        sb.append("Уровень угрозы: ").append(mission.curse().threatLevel()).append("\n");
        sb.append("└────────────────────────────────────────────┘\n\n");

        // Участники
        if (mission.sorcerers() != null && !mission.sorcerers().isEmpty()) {
            sb.append("┌─ УЧАСТНИКИ МИССИИ ─────────────────────┐\n");
            for (Sorcerer sorcerer : mission.sorcerers()) {
                sb.append("• ").append(sorcerer.name())
                        .append(" (").append(sorcerer.rank()).append(")\n");
            }
            sb.append("└────────────────────────────────────────────┘\n\n");
        }

        // Техники
        if (mission.techniques() != null && !mission.techniques().isEmpty()) {
            sb.append("┌─ ИСПОЛЬЗОВАННЫЕ ТЕХНИКИ ───────────────────┐\n");
            for (TechniqueUsage technique : mission.techniques()) {
                sb.append("• ").append(technique.technique().name())
                        .append(" (").append(technique.technique().type()).append(")\n");
                if (technique.owner() != null) {
                    sb.append("  Владелец: ").append(technique.owner().name()).append("\n");
                }
                if (technique.damage() != null) {
                    sb.append("  Урон: ").append(technique.damage()).append("\n");
                }
            }
            sb.append("└────────────────────────────────────────────┘\n");
        }

        return new Report(sb.toString(), ReportType.DETAILED);
    }

    @Override
    public ReportType getType() {
        return ReportType.DETAILED;
    }
}