package br.com.etecia.epictask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.etecia.epictask.model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // consultas custom podem ser adicionadas aqui
}
