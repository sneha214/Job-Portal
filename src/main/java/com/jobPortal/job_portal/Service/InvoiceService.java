package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.InvoiceDTO;
import com.jobPortal.job_portal.Entity.Invoice;
import com.jobPortal.job_portal.Repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;


    public List<InvoiceDTO> getAllInvoices() {
        return invoiceRepository.findAll().stream().map(invoice -> {
            InvoiceDTO dto = new InvoiceDTO();
            dto.setBuyerName(invoice.getBuyerName());
            dto.setBuyerAddress(invoice.getBuyerAddress());
            dto.setSellerName(invoice.getSellerName());
            dto.setSellerAddress(invoice.getSellerAddress());
            dto.setInvoiceNumber(invoice.getInvoiceNumber());
            dto.setInvoiceDate(invoice.getInvoiceDate());
            dto.setTotalAmount(invoice.getTotalAmount());
            return dto;
        }).collect(Collectors.toList());
    }

    // Create invoice
    public Invoice createInvoice(InvoiceDTO dto) {
        Invoice invoice = new Invoice();
        invoice.setBuyerName(dto.getBuyerName());
        invoice.setBuyerAddress(dto.getBuyerAddress());
        invoice.setSellerName(dto.getSellerName());
        invoice.setSellerAddress(dto.getSellerAddress());
        invoice.setInvoiceNumber(dto.getInvoiceNumber());
        invoice.setInvoiceDate(dto.getInvoiceDate());
        invoice.setTotalAmount(dto.getTotalAmount());
        return invoiceRepository.save(invoice);
    }

    // Get invoice by ID
    public InvoiceDTO getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found with id: " + id));
        InvoiceDTO dto = new InvoiceDTO();
        dto.setBuyerName(invoice.getBuyerName());
        dto.setBuyerAddress(invoice.getBuyerAddress());
        dto.setSellerName(invoice.getSellerName());
        dto.setSellerAddress(invoice.getSellerAddress());
        dto.setInvoiceNumber(invoice.getInvoiceNumber());
        dto.setInvoiceDate(invoice.getInvoiceDate());
        dto.setTotalAmount(invoice.getTotalAmount());
        return dto;
    }
}
