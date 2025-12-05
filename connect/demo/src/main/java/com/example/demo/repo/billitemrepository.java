package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.BillItemm;

public interface billitemrepository extends JpaRepository<BillItemm, Integer>{

}
