package com.example.demo.company;

import com.example.demo.company.request.CompanyRequest;
import com.example.demo.company.request.CompanyUpdateRequest;
import com.example.demo.company.response.CompanyResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CompanyService {
    CompanyResponse create(CompanyRequest request);
    CompanyResponse find(Integer companyId);
    List<CompanyResponse> findAll(Pageable pageable);
    List<CompanyResponse> findCompanyByName(String companyName, Pageable pageable);
    CompanyResponse update(Integer companyId, CompanyUpdateRequest request);
    void delete(Integer companyId);

}
