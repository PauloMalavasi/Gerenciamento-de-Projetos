package com.ph.projeto.Repository;

import com.ph.projeto.Entity.ProjetoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository <ProjetoEntity, Long> {
}
