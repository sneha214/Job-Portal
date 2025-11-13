package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.InvoiceItemDTO;
import com.jobPortal.job_portal.Service.InvoiceItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoice-items")
public class InvoiceItemController {

    @Autowired
    private InvoiceItemService invoiceItemService;
    @PostMapping("/{invoiceId}")
    public InvoiceItemDTO createItem(@PathVariable Long invoiceId, @RequestBody InvoiceItemDTO dto) {
        return invoiceItemService.createInvoiceItem(invoiceId, dto);
    }

    @GetMapping
    public List<InvoiceItemDTO> getAllInvoiceItems() {
        return invoiceItemService.getAllInvoiceItems();
    }


    @GetMapping("/{invoiceId}")
    public List<InvoiceItemDTO> getItemsByInvoiceId(@PathVariable Long invoiceId) {
        return invoiceItemService.getItemsByInvoiceId(invoiceId);
    }



}
