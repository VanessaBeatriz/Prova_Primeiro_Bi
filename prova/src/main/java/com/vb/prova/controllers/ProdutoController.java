package com.vb.prova.controllers;

import com.vb.prova.models.ProdutosModel;
import com.vb.prova.repositories.ProdutosRepository;
import com.vb.prova.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;
    private ProdutosRepository produtosRepository;

    @PostMapping
    public ProdutoService criarProduto(@PathVariable ProdutosModel produtosModel){
        return produtoService.criarProduto(produtosModel);
    }

    @GetMapping
    public List<ProdutosModel> listarProduto(){
        return produtoService.listarProdutos();
    }

    @GetMapping
    public ProdutosModel buscarProduto(Long id){
        return produtoService.buscarId(id);
                //.map(HTTP :: ok)
                //,map(HTTP :: notFound. );

    }

    @DeleteMapping
    public ProdutosModel deletarProduto(){
       return produtoService.deletarprduto();
    }

    @PutMapping
    public ProdutosModel atualizarProduto(){
        return produtoService.atualizarProduto();
    }

}
