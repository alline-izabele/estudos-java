package com.example.demoAlline1.controller;

import com.example.demoAlline1.model.EstudanteJava;
import com.example.demoAlline1.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/apiEstudante")
public class EstudanteController {

    @Autowired
    EstudanteRepository estudanteRep;

    @GetMapping("/todos") //se colocar /todos/{ra}, o ra implica que é um parametro de variavel, que vem do caminho da req
    public List<EstudanteJava> listarTodosEstudantes(){
        return estudanteRep.findAll();
    }

    //classe optional é obrigatoria do framework, que impede o erro de nullpointerexception
    //o optional é para a funcao "findById"
    //@PathVariable(value="ra") int ra) é a passagem de argumento da req para o méto do

    @GetMapping("/ra/{ra}")
    public Optional<EstudanteJava> buscarEstudantePorId(@PathVariable("ra") int ra){ //@pathvariable (vem do caminho da req )associa o req ao parametro
        return estudanteRep.findById(ra);
    }

    @PostMapping("/inserir/")
    //hibernate mapeia tabela objeto
    public /*List<EstudanteJava>*/ Optional<EstudanteJava> inserirEstudante(@RequestBody EstudanteJava es){
        estudanteRep.save(es);
        //return listarTodosEstudantes();
        //return estudanteRep.findAll();
        return buscarEstudantePorId(es.getRa());
        //@RequestBody vem do corpo da requisição
    }
}
