package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.Bandeja;
import com.unadgestiondocs.app.entity.Caja;
import com.unadgestiondocs.app.repository.BandejaRepository;
import com.unadgestiondocs.app.repository.CajaRepository;
import com.unadgestiondocs.app.repository.ModuloRepository;

@Service
@Transactional
public class CajaServiceImpl implements CajaService{

	@Autowired 
	private CajaRepository cajaRepository;
	
	
	public List<Caja> cajas(){
		return cajaRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<Caja> findAll() {
		
		return this.cajaRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<Caja> findAll(Pageable pageable) {

		return this.cajaRepository.findAll(pageable);
	}

	@Override
	@Transactional(readOnly=true)
	public Optional<Caja> findById(Long id) {
		
		return this.cajaRepository.findById(id);
	}

	@Override
	@Transactional
	public Caja save(Caja caja) {

		return this.cajaRepository.save(caja);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.cajaRepository.deleteById(id);
		
	}
	@Override
	@Transactional
	public String consecutivoCaja() {
		return cajaRepository.consecutivoCaja();
	}
	@Override
	@Transactional
	public String numeroCarpetas(int consecutivoCaja) {
		return cajaRepository.numeroCarpetas(consecutivoCaja);
	}
	@Override
	@Transactional
	public List<Caja> cajasAbiertas() {
		return cajaRepository.cajasAbiertas();
	}
}
