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
        sb.append("ID миссии: ").append(mission.getMissionId()).append("\n");
        sb.append("Дата: ").append(mission.getDate()).append("\n");
        sb.append("Локация: ").append(mission.getLocation()).append("\n");
        sb.append("Результат: ").append(mission.getOutcome()).append("\n");
        if (mission.getDamageCost() != null) {
            sb.append("Ущерб: ").append(mission.getDamageCost()).append("\n");
        }
        sb.append("Комментарий: ").append(mission.getComment() != null ?
                mission.getComment() : "нет").append("\n");
        sb.append("└────────────────────────────────────────────┘\n\n");

        // Проклятие
        sb.append("┌─ ИНФОРМАЦИЯ О ПРОКЛЯТИИ ─────────────────┐\n");
        sb.append("Название: ").append(mission.getCurse().getName()).append("\n");
        sb.append("Уровень угрозы: ").append(mission.getCurse().getThreatLevel()).append("\n");
        sb.append("└────────────────────────────────────────────┘\n\n");

        // Участники
        if (mission.getSorcerers() != null && !mission.getSorcerers().isEmpty()) {
            sb.append("┌─ УЧАСТНИКИ МИССИИ ─────────────────────┐\n");
            for (Sorcerer sorcerer : mission.getSorcerers()) {
                sb.append("• ").append(sorcerer.getName())
                        .append(" (").append(sorcerer.getRank()).append(")\n");
            }
            sb.append("└────────────────────────────────────────────┘\n\n");
        }

        // Техники
        if (mission.getTechniques() != null && !mission.getTechniques().isEmpty()) {
            sb.append("┌─ ИСПОЛЬЗОВАННЫЕ ТЕХНИКИ ───────────────────┐\n");
            for (TechniqueUsage technique : mission.getTechniques()) {
                sb.append("• ").append(technique.getTechnique().getName())
                        .append(" (").append(technique.getTechnique().getType()).append(")\n");
                if (technique.getOwner() != null) {
                    sb.append("  Владелец: ").append(technique.getOwner().getName()).append("\n");
                }
                if (technique.getDamage() != null) {
                    sb.append("  Урон: ").append(technique.getDamage()).append("\n");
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