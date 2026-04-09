package com.vb.prova.services;

import com.vb.prova.models.ProdutosModel;
import com.vb.prova.repositories.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public class ProdutoService {

    @Autowired
    private ProdutosRepository produtosRepository;

    public ProdutoService criarProduto(@PathVariable ProdutosModel produtosModel){
        return criarProduto(produtosModel);
    }

    public List<ProdutosModel> listarProdutos(){
        return listarProdutos();
    }

    public ProdutosModel buscarId(Long id){
        return buscarId(id);
    }

    public ProdutosModel deletarprduto(){
        return deletarprduto();
    }

    public ProdutosModel atualizarProduto(){
        return atualizarProduto();
    }

}
