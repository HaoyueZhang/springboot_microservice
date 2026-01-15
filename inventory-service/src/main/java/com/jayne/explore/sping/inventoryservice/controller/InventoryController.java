package com.jayne.explore.sping.inventoryservice.controller;

import com.jayne.explore.sping.inventoryservice.dto.CreateInventoryRequest;
import com.jayne.explore.sping.inventoryservice.dto.InventoryResponse;
import com.jayne.explore.sping.inventoryservice.dto.ListInventoryResponse;
import com.jayne.explore.sping.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("all")
    public ResponseEntity<Page<InventoryResponse>> getAllInventories(
            @RequestParam(defaultValue = "0") int page
            ,@RequestParam(defaultValue = "20") int size
            , @RequestParam(defaultValue = "id, asc") String[] sort) {

        // parse sort parameters
        Sort.Direction direction = sort[1].equalsIgnoreCase("desc")
                ? Sort.Direction.DESC : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction,sort[0]));
        Page<InventoryResponse> inventoryResponsePage = inventoryService.getAllInventories(pageable);

        return ResponseEntity.ok(inventoryResponsePage);
    }

    @PostMapping
    public ResponseEntity<InventoryResponse> createInventory(
                                        @RequestBody CreateInventoryRequest createInventoryRequest){

        InventoryResponse inventoryResponse = inventoryService.createInventory(createInventoryRequest);
        return ResponseEntity.ok(inventoryResponse);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public boolean isInstock(@RequestParam String sku, @RequestParam Long quantity) {

        // for test time out for circuit breaker
        /*try {
            Thread.sleep(50000);
        }
        catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }*/

        return inventoryService.isInstock(sku, quantity);
    }
}
