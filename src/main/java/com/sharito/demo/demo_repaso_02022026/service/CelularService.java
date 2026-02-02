package com.sharito.demo.demo_repaso_02022026.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharito.demo.demo_repaso_02022026.repository.CelularRepository;

@Service
public class CelularService {

	@Autowired
	private CelularRepository celularRepository;

}
