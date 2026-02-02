package com.sharito.demo.demo_repaso_02022026.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sharito.demo.demo_repaso_02022026.entity.CelularEntity;

@Repository
public interface CelularRepository extends JpaRepository<CelularEntity, Integer>{

}
