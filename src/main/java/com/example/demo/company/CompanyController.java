package com.example.demo.company;

import com.example.demo.company.request.CompanyRequest;
import com.example.demo.company.request.CompanyUpdateRequest;
import com.example.demo.company.response.CompanyResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/companies")
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping
    public ResponseEntity<CompanyResponse> create(@Valid @RequestBody final CompanyRequest request) {
        final var response = companyService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{company-id}")
    public ResponseEntity<CompanyResponse> find(@PathVariable("company-id") final Integer companyId) {
        final var response = companyService.find(companyId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<CompanyResponse>> findAll(@PageableDefault(sort = "id") Pageable pageable) {
        final var response = companyService.findAll(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<CompanyResponse>> findCompanyByName(
            @RequestParam(name = "companyName") final String companyName,
            @PageableDefault(sort = "id") Pageable pageable) {
        final var response = companyService.findCompanyByName(companyName, pageable);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{company-id}")
    public ResponseEntity<CompanyResponse> update(
            @PathVariable("company-id") final Integer companyId,
            @Valid @RequestBody final CompanyUpdateRequest request) {
        final var response = companyService.update(companyId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{company-id}")
    public ResponseEntity<Void> delete(@PathVariable("company-id") final Integer companyId) {
        companyService.delete(companyId);
        return ResponseEntity.noContent().build();
    }
}
