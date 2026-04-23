package com.projetoRelacionamentodeEntidades.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetoRelacionamentodeEntidades.entities.Pessoa2;
import com.projetoRelacionamentodeEntidades.repository.Pessoa2Repository;

@Service
public class Pessoa2Service {

	final private Pessoa2Repository pessoa2Repository;

	public Pessoa2Service(Pessoa2Repository pessoa2Repository) {
		this.pessoa2Repository = pessoa2Repository;
	}

	public List<Pessoa2> buscarTodosPessoas2() {
		return pessoa2Repository.findAll();
	}

	public Pessoa2 buscarPessoas2PorId(Long id) {
		Optional<Pessoa2> pessoa2 = pessoa2Repository.findById(id);
		return pessoa2.orElse(null);
	}

	public Pessoa2 salvarPessoas2(Pessoa2 atPessoa2) {
		return pessoa2Repository.save(atPessoa2);
	}

	public Pessoa2 atualizarPessoa2(Long id, Pessoa2 alterarU) {
		Optional<Pessoa2> existePessoa2 = pessoa2Repository.findById(id);
		if (existePessoa2.isPresent()) {
			Pessoa2 pessoa2 = existePessoa2.get();
			BeanUtils.copyProperties(alterarU, pessoa2, "id");
			return pessoa2Repository.save(pessoa2);
		}
		return null;
	}

	public Boolean apagarPessoa2(Long id) {
		Optional<Pessoa2> exePessoa2 = pessoa2Repository.findById(id);
		if (exePessoa2.isPresent()) {
			pessoa2Repository.deleteById(id);
			return true;
		}
		return false;
	}
	
}
