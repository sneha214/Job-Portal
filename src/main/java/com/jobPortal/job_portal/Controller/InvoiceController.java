package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.InvoiceDTO;
import com.jobPortal.job_portal.Service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping
    public List<InvoiceDTO> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    @GetMapping("/{id}")
    public InvoiceDTO getInvoiceById(@PathVariable Long id) {
        return invoiceService.getInvoiceById(id);
    }

    @PostMapping
    public InvoiceDTO createInvoice(@RequestBody InvoiceDTO dto) {
        return new InvoiceDTO() {{
            invoiceService.createInvoice(dto);
        }};
    }
}
