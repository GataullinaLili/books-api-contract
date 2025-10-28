package edu.rutmiit.demo.medicamentsapicontract.endpoints;

import edu.rutmiit.demo.medicamentsapicontract.dto.ManufacturerRequest;
import edu.rutmiit.demo.medicamentsapicontract.dto.ManufacturerResponse;
import edu.rutmiit.demo.medicamentsapicontract.dto.PagedResponse;
import edu.rutmiit.demo.medicamentsapicontract.dto.StatusResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/manufacturers")
public interface ManufacturerApi {

    @GetMapping
    ResponseEntity<PagedResponse<ManufacturerResponse>> getAllManufacturers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size);

    @GetMapping("/{id}")
    ResponseEntity<ManufacturerResponse> getManufacturerById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<ManufacturerResponse> createManufacturer(@RequestBody ManufacturerRequest manufacturerRequest);

    @PutMapping("/{id}")
    ResponseEntity<ManufacturerResponse> updateManufacturer(
            @PathVariable Long id,
            @RequestBody ManufacturerRequest manufacturerRequest);

    @DeleteMapping("/{id}")
    ResponseEntity<StatusResponse> deleteManufacturer(@PathVariable Long id);
}