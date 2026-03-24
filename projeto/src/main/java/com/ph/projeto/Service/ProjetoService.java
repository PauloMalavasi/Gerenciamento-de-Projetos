package com.ph.projeto.Service;

import com.ph.projeto.Entity.ProjetoEntity;
import com.ph.projeto.Repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    @Autowired
    public ProjetoRepository projetoRepository;

    public ProjetoEntity create(ProjetoEntity projeto){
        return projetoRepository.save(projeto);
    }

    public List<ProjetoEntity> findAll(){
        return projetoRepository.findAll();
    }

    public void delete(Long id){
        projetoRepository.deleteById(id);
    }

    public Optional<ProjetoEntity> findId(Long id){
        return projetoRepository.findById(id);
    }
}
