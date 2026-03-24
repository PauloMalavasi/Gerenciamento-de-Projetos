package com.ph.projeto.Controller;

import com.ph.projeto.Entity.ProjetoEntity;
import com.ph.projeto.Service.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

@RestController
@RequestMapping("/projetos")

public class ProjetoController {

    @Autowired
    public ProjetoService projetoService;

    @PostMapping
    public ProjetoEntity create(@RequestBody ProjetoEntity projetoEntity){
        return projetoService.create(projetoEntity);
    }

    @GetMapping
    public List<ProjetoEntity> findAll(){
        return projetoService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ProjetoEntity> findById(@PathVariable Long id){
        return projetoService.findId(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id){
        projetoService.delete(id);
    }

}
