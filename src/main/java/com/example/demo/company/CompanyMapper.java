package com.example.demo.company;

import com.example.demo.company.request.CompanyRequest;
import com.example.demo.company.request.CompanyUpdateRequest;
import com.example.demo.company.response.CompanyResponse;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public Company toEntity(final CompanyRequest request) {
        return Company
                .builder()
                .name(request.name())
                .description(request.description())
                .build();
    }

    public CompanyResponse toCompanyResponse(final Company company) {
        return new CompanyResponse(
                company.getName(),
                company.getDescription(),
                company.getCreated_at(),
                company.getUpdated_at()
        );
    }

    public void updateEntity(final Company company, final CompanyUpdateRequest request) {
        if (request.name() != null) company.setName(request.name());
        if (request.description() != null) company.setDescription(request.description());
    }

}
