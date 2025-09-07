package com.talentlink.company.Service;

import com.talentlink.company.Entity.Company;
import com.talentlink.company.Repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    public Company addCompany(Company company) {
        return companyRepository.save(company);
    }

    public Optional<Company> getByCompanyCode(String code) {
        return companyRepository.findByCompanyCode(code);
    }
}
