package dz.usthb.stock.service.report;

/** Strategy: every report is interchangeable; a new one needs no change elsewhere (OCP). */
public interface Report {
    String title();
    String generate();
}
