package com.talentlink.company.Controller;

import com.talentlink.company.Entity.Company;
import com.talentlink.company.Service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping("/register")
    public ResponseEntity<Company> createCompany(@RequestBody Company company) {
        return ResponseEntity.ok(companyService.addCompany(company));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<?> getCompanyByCode(@PathVariable("code") String code) {
        Optional<Company> company = companyService.getByCompanyCode(code);
        return company.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
