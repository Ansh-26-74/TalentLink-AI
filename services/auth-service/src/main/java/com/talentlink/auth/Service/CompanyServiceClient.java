package com.talentlink.auth.Service;

import com.talentlink.auth.DTO.CompanyDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class CompanyServiceClient {

    private final RestTemplate restTemplate;

    private final String companyServiceUrl = "http://localhost:8082/api/companies";

    public CompanyDTO getCompanyByCode(String companyCode) {
        try {
            ResponseEntity<CompanyDTO> response = restTemplate.getForEntity(
                    companyServiceUrl + "/code/" + companyCode,
                    CompanyDTO.class
            );
            return response.getBody();
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }
}
