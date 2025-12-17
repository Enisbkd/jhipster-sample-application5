package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MovementsView;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MovementsView entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MovementsViewRepository extends JpaRepository<MovementsView, Long> {}
