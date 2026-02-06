package service.report;

import java.util.List;
import model.Candidate;
import util.AppLogger;
import java.util.logging.*;


public class ReportExportTask implements Runnable {

    private final List<Candidate> candidates;
    private final String filename;
    Logger logger = AppLogger.getLogger(ReportExportTask.class);


    public ReportExportTask(List<Candidate> candidates, String filename) {
        this.candidates = candidates;
        this.filename = filename;
    }

    @Override
    public void run() {
        CandidateReport.exportToJson(candidates, filename);
        logger.info("Report esportato in background: " + filename);
    }
}
