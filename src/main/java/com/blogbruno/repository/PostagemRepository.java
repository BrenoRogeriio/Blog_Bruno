package com.blogbruno.repository;

import com.blogbruno.model.Postagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostagemRepository extends JpaRepository<Postagem, Long> {
    // Aqui não precisa escrever nada, o JpaRepository já faz tudo.
}