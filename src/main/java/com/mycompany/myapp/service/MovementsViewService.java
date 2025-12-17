package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.MovementsView;
import com.mycompany.myapp.repository.MovementsViewRepository;
import com.mycompany.myapp.service.dto.MovementsViewDTO;
import com.mycompany.myapp.service.mapper.MovementsViewMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.MovementsView}.
 */
@Service
@Transactional
public class MovementsViewService {

    private static final Logger LOG = LoggerFactory.getLogger(MovementsViewService.class);

    private final MovementsViewRepository movementsViewRepository;

    private final MovementsViewMapper movementsViewMapper;

    public MovementsViewService(MovementsViewRepository movementsViewRepository, MovementsViewMapper movementsViewMapper) {
        this.movementsViewRepository = movementsViewRepository;
        this.movementsViewMapper = movementsViewMapper;
    }

    /**
     * Save a movementsView.
     *
     * @param movementsViewDTO the entity to save.
     * @return the persisted entity.
     */
    public MovementsViewDTO save(MovementsViewDTO movementsViewDTO) {
        LOG.debug("Request to save MovementsView : {}", movementsViewDTO);
        MovementsView movementsView = movementsViewMapper.toEntity(movementsViewDTO);
        movementsView = movementsViewRepository.save(movementsView);
        return movementsViewMapper.toDto(movementsView);
    }

    /**
     * Update a movementsView.
     *
     * @param movementsViewDTO the entity to save.
     * @return the persisted entity.
     */
    public MovementsViewDTO update(MovementsViewDTO movementsViewDTO) {
        LOG.debug("Request to update MovementsView : {}", movementsViewDTO);
        MovementsView movementsView = movementsViewMapper.toEntity(movementsViewDTO);
        movementsView = movementsViewRepository.save(movementsView);
        return movementsViewMapper.toDto(movementsView);
    }

    /**
     * Partially update a movementsView.
     *
     * @param movementsViewDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MovementsViewDTO> partialUpdate(MovementsViewDTO movementsViewDTO) {
        LOG.debug("Request to partially update MovementsView : {}", movementsViewDTO);

        return movementsViewRepository
            .findById(movementsViewDTO.getId())
            .map(existingMovementsView -> {
                movementsViewMapper.partialUpdate(existingMovementsView, movementsViewDTO);

                return existingMovementsView;
            })
            .map(movementsViewRepository::save)
            .map(movementsViewMapper::toDto);
    }

    /**
     * Get all the movementsViews.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<MovementsViewDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all MovementsViews");
        return movementsViewRepository.findAll(pageable).map(movementsViewMapper::toDto);
    }

    /**
     * Get one movementsView by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MovementsViewDTO> findOne(Long id) {
        LOG.debug("Request to get MovementsView : {}", id);
        return movementsViewRepository.findById(id).map(movementsViewMapper::toDto);
    }

    /**
     * Delete the movementsView by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete MovementsView : {}", id);
        movementsViewRepository.deleteById(id);
    }
}
