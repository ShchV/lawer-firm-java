package com.solvd.lawfirm;

import com.solvd.lawfirm.model.*;
import com.solvd.lawfirm.service.impl.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) throws Exception {

        LawFirmService lawFirmService = new LawFirmService();
        ClientService clientService = new ClientService();
        LawyerService lawyerService = new LawyerService();
        CaseFileService caseFileService = new CaseFileService();
        AppointmentService appointmentService = new AppointmentService();
        InvoiceService invoiceService = new InvoiceService();
        PaymentService paymentService = new PaymentService();
        CourtService courtService = new CourtService();


        logger.info("=== All Law Firms ===");
        List<LawFirm> firms = lawFirmService.getAll();
        firms.forEach(f -> logger.info(f));

        logger.info("=== All Clients ===");
        clientService.getAll().forEach(c -> logger.info(c));

        logger.info("=== All Lawyers ===");
        lawyerService.getAll().forEach(l -> logger.info(l));

        logger.info("=== All Cases ===");
        caseFileService.getAll().forEach(cs -> logger.info(cs));

        logger.info("=== Get LawFirm by ID (1) ===");
        LawFirm firm1 = lawFirmService.getById(1);
        logger.info(firm1);

        logger.info("=== Get Client by ID (2) ===");
        Client client2 = clientService.getById(2);
        logger.info(client2);

        logger.info("=== Get Lawyer by ID (3) ===");
        Lawyer lawyer3 = lawyerService.getById(3);
        logger.info(lawyer3);

        logger.info("=== Get Case by ID (1) ===");
        CaseFile case1 = caseFileService.getById(1);
        logger.info(case1);


        LawFirm newFirm = new LawFirm(1, "Lawfirst", "New Yourk", "000-000", "first@firm.com");
        lawFirmService.save(newFirm);
        logger.info("Inserted new LawFirm: {}", newFirm);


        LawFirm updatedFirm = new LawFirm(1, "Lawfirst LLC", "New Yourk Center", "111-111", "first@firm.com");
        lawFirmService.update(updatedFirm);
        logger.info("Updated LawFirm: {}", updatedFirm);


        lawFirmService.deleteById(1);
        logger.info("Deleted LawFirm with ID 1");
    }
}
