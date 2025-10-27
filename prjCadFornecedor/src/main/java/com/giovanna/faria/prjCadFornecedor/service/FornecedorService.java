package com.giovanna.faria.prjCadFornecedor.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.giovanna.faria.prjCadFornecedor.entities.Fornecedor;
import com.giovanna.faria.prjCadFornecedor.repository.FornecedorRepository;

@Service
public class FornecedorService {
	
	@Autowired
	private final FornecedorRepository fornecedorRepository;
	
	
public FornecedorService( FornecedorRepository fornecedorRepository) {
		
		this.fornecedorRepository = fornecedorRepository;
	}

public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
	return fornecedorRepository.save(fornecedor);
}

public Fornecedor getForncedorById(Long id) {
	return fornecedorRepository.findById(id).orElse(null);
}

public List<Fornecedor> getAllFornecedor() {
	return fornecedorRepository.findAll();
}

public void deletarFornecedor(Long id) {
	fornecedorRepository.deleteById(id);
}

public Fornecedor updateFornecedor(Long id, Fornecedor FornecedorAtualizado) {



Optional<Fornecedor> FornecedorOptional = fornecedorRepository.findById(id);

if (FornecedorOptional.isPresent()) {

Fornecedor fornecedor = FornecedorOptional.get();

fornecedor.setNomeFantasia(FornecedorAtualizado.getNomeFantasia());

fornecedor.setRazaoSocial(FornecedorAtualizado.getRazaoSocial());

fornecedor.setCnpj(FornecedorAtualizado.getCnpj());

fornecedor.setEmail(FornecedorAtualizado.getEmail());

fornecedor.setEndereco(FornecedorAtualizado.getEndereco());

fornecedor.setFone(FornecedorAtualizado.getFone());

fornecedor.setInscricaoEstadual(FornecedorAtualizado.getInscricaoEstadual());
return fornecedorRepository.save(fornecedor);
 
} else {
return null;

	}
}

}
