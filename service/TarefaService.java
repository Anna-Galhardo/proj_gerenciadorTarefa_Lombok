package com.gerenciamentoTarefas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gerenciamentoTarefas.entity.Tarefa;
import com.gerenciamentoTarefas.repository.TarefaRepository;



@Service
public class TarefaService {
	final private TarefaRepository tarefaRepository;

	public TarefaService(TarefaRepository tarefaRepository) {
		this.tarefaRepository = tarefaRepository;
	}
	
	public List<Tarefa> buscarTodosTarefa(){
		return tarefaRepository.findAll();
	}
	
	public Tarefa buscarTarefaPorId(Long id){
		  Optional <Tarefa> tarefa = tarefaRepository.findById(id);
	        return tarefa.orElse(null);
	}
	
	public Tarefa salvarTarefa(Tarefa atTarefa) {
		return tarefaRepository.save(atTarefa);
	}
	
	public Tarefa atualizarTarefa(Long id, Tarefa atTarefa) {
		Optional <Tarefa> exeTarefa = tarefaRepository.findById(id);
		if(exeTarefa.isPresent()) {
			atTarefa.setId(id);
			return tarefaRepository.save(atTarefa);
		}
		else {
			return null;
		}
	}
	
	public Boolean apagarTarefa(Long id) {
		Optional<Tarefa> exeTarefa = tarefaRepository.findById(id);
		if(exeTarefa.isPresent()) {
			tarefaRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
