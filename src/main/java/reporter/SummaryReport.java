package reporter;


import domain.Mission;
import enums.ReportType;

public class SummaryReport implements MissionReporter {

    @Override
    public Report generate(Mission mission) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== КРАТКИЙ ОТЧЕТ О МИССИИ ===\n\n");
        sb.append("ID миссии: ").append(mission.missionId()).append("\n");
        sb.append("Дата: ").append(mission.date()).append("\n");
        sb.append("Локация: ").append(mission.location()).append("\n");
        sb.append("Результат: ").append(mission.outcome()).append("\n");
        sb.append("Проклятие: ").append(mission.curse().name())
                .append(" (").append(mission.curse().threatLevel()).append(")\n");

        if (mission.sorcerers() != null && !mission.sorcerers().isEmpty()) {
            sb.append("Участников: ").append(mission.sorcerers().size()).append("\n");
        }

        return new Report(sb.toString(), ReportType.SUMMARY);
    }

    @Override
    public ReportType getType() {
        return ReportType.SUMMARY;
    }
}
