package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.InvoiceItemDTO;
import com.jobPortal.job_portal.Entity.Invoice;
import com.jobPortal.job_portal.Entity.InvoiceItem;
import com.jobPortal.job_portal.Repository.InvoiceItemRepository;
import com.jobPortal.job_portal.Repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceItemService {

    @Autowired
    private InvoiceItemRepository invoiceItemRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    // Create InvoiceItem
    public InvoiceItemDTO createInvoiceItem(Long invoiceId, InvoiceItemDTO dto) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found with id: " + invoiceId));

        InvoiceItem item = new InvoiceItem();
        item.setItemName(dto.getItemName());
        item.setQuantity(dto.getQuantity());
        item.setPricePerUnit(dto.getPricePerUnit());
        item.setTotal(dto.getPricePerUnit() * dto.getQuantity()); // calculate total
        item.setInvoice(invoice);

        InvoiceItem savedItem = invoiceItemRepository.save(item);

        // return as DTO
        InvoiceItemDTO savedDto = new InvoiceItemDTO();
        savedDto.setItemName(savedItem.getItemName());
        savedDto.setQuantity(savedItem.getQuantity());
        savedDto.setPricePerUnit(savedItem.getPricePerUnit());
        savedDto.setTotal(savedItem.getTotal());

        return savedDto;
    }

    // Get all invoice items
    public List<InvoiceItemDTO> getAllInvoiceItems() {
        return invoiceItemRepository.findAll().stream().map(item -> {
            InvoiceItemDTO dto = new InvoiceItemDTO();
            dto.setItemName(item.getItemName());
            dto.setQuantity(item.getQuantity());
            dto.setPricePerUnit(item.getPricePerUnit());
            dto.setTotal(item.getTotal());
            return dto;
        }).collect(Collectors.toList());
    }

    // Get items by Invoice ID
    public List<InvoiceItemDTO> getItemsByInvoiceId(Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found with id: " + invoiceId));

        return invoice.getItems().stream().map(item -> {
            InvoiceItemDTO dto = new InvoiceItemDTO();
            dto.setItemName(item.getItemName());
            dto.setQuantity(item.getQuantity());
            dto.setPricePerUnit(item.getPricePerUnit());
            dto.setTotal(item.getTotal());
            return dto;
        }).collect(Collectors.toList());
    }
}
