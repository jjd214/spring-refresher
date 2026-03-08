package com.example.demo.company.impl;

import com.example.demo.company.Company;
import com.example.demo.company.CompanyMapper;
import com.example.demo.company.CompanyRepository;
import com.example.demo.company.CompanyService;
import com.example.demo.company.request.CompanyRequest;
import com.example.demo.company.request.CompanyUpdateRequest;
import com.example.demo.company.response.CompanyResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    @Transactional
    @Override
    public CompanyResponse create(final CompanyRequest request) {
        final var company = companyMapper.toEntity(request);
        final var savedCompany = companyRepository.save(company);
        return companyMapper.toCompanyResponse(savedCompany);
    }

    @Transactional(readOnly = true)
    @Override
    public CompanyResponse find(final Integer companyId) {
        return companyMapper.toCompanyResponse(findCompanyByIdOrThrow(companyId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<CompanyResponse> findAll(Pageable pageable) {
        return companyRepository
                .findAll(pageable)
                .stream()
                .map(companyMapper::toCompanyResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<CompanyResponse> findCompanyByName(final String companyName, Pageable pageable) {
        return companyRepository
                .findAllByNameContainsIgnoreCase(companyName, pageable)
                .stream()
                .map(companyMapper::toCompanyResponse)
                .toList();
    }

    @Transactional
    @Override
    public CompanyResponse update(final Integer companyId, final CompanyUpdateRequest request) {
        final var company = findCompanyByIdOrThrow(companyId);
        companyMapper.updateEntity(company, request);

        final var savedCompany = companyRepository.save(company);
        return companyMapper.toCompanyResponse(savedCompany);
    }

    @Transactional
    @Override
    public void delete(final Integer companyId) {
        companyRepository.delete(findCompanyByIdOrThrow(companyId));
    }

    private Company findCompanyByIdOrThrow(final Integer companyId) {
        return companyRepository.findById(companyId)
                .orElseThrow(()-> new EntityNotFoundException("Company not found in id : " + companyId));
    }
}
