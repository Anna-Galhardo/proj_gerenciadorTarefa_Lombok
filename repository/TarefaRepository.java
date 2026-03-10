package com.gerenciamentoTarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerenciamentoTarefas.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
