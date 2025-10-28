package edu.rutmiit.demo.medicamentsapicontract.endpoints;

import edu.rutmiit.demo.medicamentsapicontract.dto.MedicamentRequest;
import edu.rutmiit.demo.medicamentsapicontract.dto.MedicamentResponse;
import edu.rutmiit.demo.medicamentsapicontract.dto.PagedResponse;
import edu.rutmiit.demo.medicamentsapicontract.dto.StatusResponse;
import edu.rutmiit.demo.medicamentsapicontract.dto.UpdateMedicamentRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/medicaments")
public interface MedicamentApi {

    @GetMapping
    ResponseEntity<PagedResponse<MedicamentResponse>> getAllMedicaments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size);

    @GetMapping("/{id}")
    ResponseEntity<MedicamentResponse> getMedicamentById(@PathVariable Long id);

    @PostMapping
    ResponseEntity<MedicamentResponse> createMedicament(@RequestBody MedicamentRequest medicamentRequest);

    @PutMapping("/{id}")
    ResponseEntity<MedicamentResponse> updateMedicament(
            @PathVariable Long id,
            @RequestBody UpdateMedicamentRequest updateRequest);

    @DeleteMapping("/{id}")
    ResponseEntity<StatusResponse> deleteMedicament(@PathVariable Long id);

    @GetMapping("/search")
    ResponseEntity<PagedResponse<MedicamentResponse>> searchMedicaments(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size);
}