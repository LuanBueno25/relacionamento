package com.projetoRelacionamentodeEntidades.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoRelacionamentodeEntidades.entities.Pessoa2;
import com.projetoRelacionamentodeEntidades.services.Pessoa2Service;

@RestController
@RequestMapping("/pessoa2")
public class Pessoa2Controller {

	@Autowired
	private Pessoa2Service pessoa2Service;

	public Pessoa2Controller(Pessoa2Service produtoService) {
	    this.pessoa2Service = produtoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Pessoa2> buscarPessoa2Id(@PathVariable Long id) {
	    Pessoa2 pessoa2 = pessoa2Service.buscarPessoas2PorId(id);
	    if (pessoa2 != null) {
	        return ResponseEntity.ok(pessoa2);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}

	@GetMapping("/")
	public ResponseEntity<List<Pessoa2>> buscarTodosPessoa2() {
	    List<Pessoa2> produtos = pessoa2Service.buscarTodosPessoas2();
	    return ResponseEntity.ok(produtos);
	}

	@PostMapping("/")
	public ResponseEntity<Pessoa2> salvaProduto(@RequestBody Pessoa2 pessoa2s) {
	    Pessoa2 savePessoa2s = pessoa2Service.salvarPessoas2(pessoa2s);
	    return ResponseEntity.status(HttpStatus.CREATED).body(savePessoa2s);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Pessoa2> alteraProdutos(@PathVariable Long id, @RequestBody Pessoa2 pessoa2) {
	    Pessoa2 atualizaPessoa2 = pessoa2Service.atualizarPessoa2(id, pessoa2);
	    if (atualizaPessoa2 != null) {
	        return ResponseEntity.ok(atualizaPessoa2);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Pessoa2> apagaPessoa2(@PathVariable Long id) {
	    boolean apagaPessoa2 = pessoa2Service.apagarPessoa2(id);
	    if (apagaPessoa2) {
	        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
}
