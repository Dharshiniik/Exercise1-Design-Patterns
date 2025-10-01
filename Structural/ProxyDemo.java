interface ReportService {
    String getReport();
}

class RealReportService implements ReportService {
    public String getReport() {
        System.out.println("Fetching report from Real Service...");
        return "Financial Report Data";
    }
}

class ReportProxy implements ReportService {
    private RealReportService realService;
    private String cachedReport;
    private boolean authenticated;

    public ReportProxy(boolean authenticated) {
        this.authenticated = authenticated;
    }

    public String getReport() {
        if (!authenticated) {
            return "Access Denied: User not authenticated.";
        }
        if (cachedReport == null) {
            realService = new RealReportService();
            cachedReport = realService.getReport();
        } else {
            System.out.println("Returning cached report...");
        }
        return cachedReport;
    }
}

public class ProxyDemo {
    public static void main(String[] args) {
        ReportService proxy = new ReportProxy(true);
        System.out.println(proxy.getReport());
        System.out.println(proxy.getReport()); // second time uses cache

        ReportService proxy2 = new ReportProxy(false);
        System.out.println(proxy2.getReport());
    }
}
