package com.revworkforce.service;

import com.revworkforce.dao.ReportDAO;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ReportService {

    private static final Logger logger =
            LogManager.getLogger(ReportService.class);

    private final ReportDAO reportDAO = new ReportDAO();

    public void generateAllReports() {

        logger.info("ADMIN GENERATED REPORTS");

        System.out.println("\n===== ADMIN REPORTS =====");

        System.out.println("\n📌 Total Employees: "
                + reportDAO.getTotalEmployees());

        System.out.println("\n📌 Employee Status:");
        reportDAO.getEmployeeStatusCount()
                 .forEach((status, count) ->
                     System.out.println(status + " : " + count)
                 );

        System.out.println("\n📌 Employees by Department:");
        reportDAO.getEmployeesByDepartment()
                 .forEach((dept, count) ->
                     System.out.println(dept + " : " + count)
                 );

        System.out.println("\n📌 Leave Requests Summary:");
        reportDAO.getLeaveStatusSummary()
                 .forEach((status, count) ->
                     System.out.println(status + " : " + count)
                 );
    }
}
