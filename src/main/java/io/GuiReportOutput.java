package io;

import reporter.Report;

import javax.swing.*;

public class GuiReportOutput implements ReportOutput {
    private JTextArea outputArea;

    public GuiReportOutput(JTextArea outputArea) {
        this.outputArea = outputArea;
    }

    @Override
    public void output(Report report) {
        outputArea.setText(report.getContent());
    }

    @Override
    public void clear() {
        outputArea.setText("");
    }
}
