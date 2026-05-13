package com.blogbruno.controller;

import com.blogbruno.model.Postagem;
import com.blogbruno.repository.PostagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.util.List;

@Controller
public class BlogController {

    @Autowired
    private PostagemRepository postagemRepository;

    // Página Principal (Lista todos os posts)
    @GetMapping("/")
    public ModelAndView exibirHome() {
        ModelAndView mv = new ModelAndView("index");
        List<Postagem> posts = postagemRepository.findAll();
        mv.addObject("posts", posts);
        return mv;
    }

    // Página com o formulário de nova postagem
    @GetMapping("/novo-post")
    public String formulario() {
        return "form";
    }

    // Ação de salvar o post no banco
    @PostMapping("/salvar")
    public String salvarPost(Postagem postagem) {
        postagem.setData(LocalDate.now()); // Define a data de hoje
        postagemRepository.save(postagem);
        return "redirect:/"; // Volta para a página inicial
    }

    // Abre o formulário de edição com os dados já preenchidos
    @GetMapping("/editar/{id}")
    public ModelAndView prepararEditar(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("form"); // Usa o mesmo form de criar
        Postagem postagem = postagemRepository.findById(id).get();
        mv.addObject("postagem", postagem); // Passa o post selecionado para o HTML
        return mv;
    }

    // Deleta o post
    @GetMapping("/excluir/{id}")
    public String excluirPost(@PathVariable("id") Long id) {
        postagemRepository.deleteById(id);
        return "redirect:/";
    }

    // Este método abre a página elegante de leitura E CONTA A VISITA
    @GetMapping("/post/{id}")
    public ModelAndView lerPost(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("ler-post");
        // O .orElse(null) evita erros se o ID não existir
        Postagem postagem = postagemRepository.findById(id).orElse(null);

        // Verifica se a postagem existe antes de contar a visita
        if (postagem != null) {
            postagem.setVisualizacoes(postagem.getVisualizacoes() + 1); // Soma +1
            postagemRepository.save(postagem); // Salva o novo número no banco
        }

        mv.addObject("post", postagem);
        return mv;
    }
}