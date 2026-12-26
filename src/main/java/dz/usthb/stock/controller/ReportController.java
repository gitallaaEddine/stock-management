package dz.usthb.stock.controller;

import java.util.List;
import dz.usthb.stock.service.report.Report;
import dz.usthb.stock.view.ReportView;
import dz.usthb.stock.view.menu.Menu;

public class ReportController {
    private final ReportView view;
    private final List<Report> reports;

    public ReportController(ReportView view, List<Report> reports) {
        this.view = view;
        this.reports = List.copyOf(reports);
    }

    public Menu menu() {
        Menu menu = new Menu("Reports", view.io());
        reports.forEach(report -> menu.add(report.title(), () -> view.io().print(report.generate())));
        return menu;
    }
}
