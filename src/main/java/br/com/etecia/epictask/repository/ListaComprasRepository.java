package br.com.etecia.epictask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.etecia.epictask.model.ListaCompras;

public interface ListaComprasRepository extends JpaRepository<ListaCompras, Long> {
}
