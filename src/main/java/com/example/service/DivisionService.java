package com.example.service;

import com.example.demo.dto.DivisionResponse;
import com.example.demo.dto.DepartmentResponse;
import java.util.List;


public interface DivisionService
    
{
   DivisionResponse findDivisionGetById(Integer divisionId);
   List<DepartmentResponse> findDepartmentsByDivisionId(Integer divisionId);
   
}
