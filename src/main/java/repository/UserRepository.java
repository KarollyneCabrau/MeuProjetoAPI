package com.Karollyne.projeto.meu_projeto_api.repository;

import com.Karollyne.projeto.meu_projeto_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}