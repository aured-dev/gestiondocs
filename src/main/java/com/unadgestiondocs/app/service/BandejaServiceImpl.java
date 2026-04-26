package com.unadgestiondocs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unadgestiondocs.app.entity.Bandeja;
import com.unadgestiondocs.app.repository.BandejaRepository;
import com.unadgestiondocs.app.repository.ModuloRepository;

@Service
@Transactional
public class BandejaServiceImpl implements BandejaService{

	@Autowired 
	private BandejaRepository bandejaRepository;
	
	
	public List<Bandeja> bandejas(){
		return bandejaRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly=true)
	public Iterable<Bandeja> findAll() {
		
		return this.bandejaRepository.findAll();
	}

	@Override
	@Transactional(readOnly=true)
	public Page<Bandeja> findAll(Pageable pageable) {

		return this.bandejaRepository.findAll(pageable);
	}

	@Override
	@Transactional(readOnly=true)
	public Optional<Bandeja> findById(Long id) {
		
		return this.bandejaRepository.findById(id);
	}

	@Override
	@Transactional
	public Bandeja save(Bandeja bandeja) {

		return this.bandejaRepository.save(bandeja);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		this.bandejaRepository.deleteById(id);
		
	}
	
	public List<Bandeja> bandejasPorModulo(int idModulo) {
		return bandejaRepository.bandejasPorModulo(idModulo);
	}

}
