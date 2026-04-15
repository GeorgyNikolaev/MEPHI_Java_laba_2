package io;

import reporter.Report;

public interface ReportOutput {
    void output(Report report);
    void clear();
}
