class Report {
    private String header;
    private String chart;
    private String table;
    private String footer;

    public void setHeader(String header) { this.header = header; }
    public void setChart(String chart) { this.chart = chart; }
    public void setTable(String table) { this.table = table; }
    public void setFooter(String footer) { this.footer = footer; }

    public void display() {
        System.out.println("Report includes: ");
        if (header != null) System.out.println("- " + header);
        if (chart != null) System.out.println("- " + chart);
        if (table != null) System.out.println("- " + table);
        if (footer != null) System.out.println("- " + footer);
    }
}

interface ReportBuilder {
    void buildHeader();
    void buildChart();
    void buildTable();
    void buildFooter();
    Report getReport();
}

class FinancialReportBuilder implements ReportBuilder {
    private Report report = new Report();

    public void buildHeader() { report.setHeader("Financial Report Header"); }
    public void buildChart() { report.setChart("Revenue Chart"); }
    public void buildTable() { report.setTable("Detailed Transactions Table"); }
    public void buildFooter() { report.setFooter("Report Footer Notes"); }

    public Report getReport() { return report; }
}

class Director {
    private ReportBuilder builder;

    public Director(ReportBuilder builder) {
        this.builder = builder;
    }

    public Report construct() {
        builder.buildHeader();
        builder.buildChart();
        builder.buildTable();
        builder.buildFooter();
        return builder.getReport();
    }
}

public class BuilderDemo {
    public static void main(String[] args) {
        ReportBuilder builder = new FinancialReportBuilder();
        Director director = new Director(builder);
        Report report = director.construct();
        report.display();
    }
}
