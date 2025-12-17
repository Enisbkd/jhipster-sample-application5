package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MovementsViewAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.MovementsView;
import com.mycompany.myapp.repository.MovementsViewRepository;
import com.mycompany.myapp.service.dto.MovementsViewDTO;
import com.mycompany.myapp.service.mapper.MovementsViewMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link MovementsViewResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MovementsViewResourceIT {

    private static final Instant DEFAULT_DATETIME = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATETIME = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CONVEYOR_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CONVEYOR_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_CONVEYOR_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_CONVEYOR_DESCRIPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_OPERATION = 1;
    private static final Integer UPDATED_OPERATION = 2;

    private static final String DEFAULT_EMPLOYEE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_EMPLOYEE_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_FIRST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIRST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_LAST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_CHIPCODE_1 = "AAAAAAAAAA";
    private static final String UPDATED_CHIPCODE_1 = "BBBBBBBBBB";

    private static final String DEFAULT_CHIPCODE_2 = "AAAAAAAAAA";
    private static final String UPDATED_CHIPCODE_2 = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_MODEL_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_MODEL_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_SIZE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_SIZE_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_SIZE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_SIZE_DESCRIPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_INDICATOR = 1;
    private static final Integer UPDATED_INDICATOR = 2;

    private static final String ENTITY_API_URL = "/api/movements-views";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MovementsViewRepository movementsViewRepository;

    @Autowired
    private MovementsViewMapper movementsViewMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMovementsViewMockMvc;

    private MovementsView movementsView;

    private MovementsView insertedMovementsView;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MovementsView createEntity() {
        return new MovementsView()
            .datetime(DEFAULT_DATETIME)
            .conveyorCode(DEFAULT_CONVEYOR_CODE)
            .conveyorDescription(DEFAULT_CONVEYOR_DESCRIPTION)
            .operation(DEFAULT_OPERATION)
            .employeeCode(DEFAULT_EMPLOYEE_CODE)
            .firstName(DEFAULT_FIRST_NAME)
            .lastName(DEFAULT_LAST_NAME)
            .chipcode1(DEFAULT_CHIPCODE_1)
            .chipcode2(DEFAULT_CHIPCODE_2)
            .modelCode(DEFAULT_MODEL_CODE)
            .modelDescription(DEFAULT_MODEL_DESCRIPTION)
            .sizeCode(DEFAULT_SIZE_CODE)
            .sizeDescription(DEFAULT_SIZE_DESCRIPTION)
            .indicator(DEFAULT_INDICATOR);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MovementsView createUpdatedEntity() {
        return new MovementsView()
            .datetime(UPDATED_DATETIME)
            .conveyorCode(UPDATED_CONVEYOR_CODE)
            .conveyorDescription(UPDATED_CONVEYOR_DESCRIPTION)
            .operation(UPDATED_OPERATION)
            .employeeCode(UPDATED_EMPLOYEE_CODE)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .chipcode1(UPDATED_CHIPCODE_1)
            .chipcode2(UPDATED_CHIPCODE_2)
            .modelCode(UPDATED_MODEL_CODE)
            .modelDescription(UPDATED_MODEL_DESCRIPTION)
            .sizeCode(UPDATED_SIZE_CODE)
            .sizeDescription(UPDATED_SIZE_DESCRIPTION)
            .indicator(UPDATED_INDICATOR);
    }

    @BeforeEach
    void initTest() {
        movementsView = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMovementsView != null) {
            movementsViewRepository.delete(insertedMovementsView);
            insertedMovementsView = null;
        }
    }

    @Test
    @Transactional
    void createMovementsView() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MovementsView
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);
        var returnedMovementsViewDTO = om.readValue(
            restMovementsViewMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MovementsViewDTO.class
        );

        // Validate the MovementsView in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMovementsView = movementsViewMapper.toEntity(returnedMovementsViewDTO);
        assertMovementsViewUpdatableFieldsEquals(returnedMovementsView, getPersistedMovementsView(returnedMovementsView));

        insertedMovementsView = returnedMovementsView;
    }

    @Test
    @Transactional
    void createMovementsViewWithExistingId() throws Exception {
        // Create the MovementsView with an existing ID
        movementsView.setId(1L);
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMovementsViewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkOperationIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        movementsView.setOperation(null);

        // Create the MovementsView, which fails.
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        restMovementsViewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFirstNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        movementsView.setFirstName(null);

        // Create the MovementsView, which fails.
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        restMovementsViewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLastNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        movementsView.setLastName(null);

        // Create the MovementsView, which fails.
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        restMovementsViewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModelDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        movementsView.setModelDescription(null);

        // Create the MovementsView, which fails.
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        restMovementsViewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSizeDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        movementsView.setSizeDescription(null);

        // Create the MovementsView, which fails.
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        restMovementsViewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIndicatorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        movementsView.setIndicator(null);

        // Create the MovementsView, which fails.
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        restMovementsViewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMovementsViews() throws Exception {
        // Initialize the database
        insertedMovementsView = movementsViewRepository.saveAndFlush(movementsView);

        // Get all the movementsViewList
        restMovementsViewMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(movementsView.getId().intValue())))
            .andExpect(jsonPath("$.[*].datetime").value(hasItem(DEFAULT_DATETIME.toString())))
            .andExpect(jsonPath("$.[*].conveyorCode").value(hasItem(DEFAULT_CONVEYOR_CODE)))
            .andExpect(jsonPath("$.[*].conveyorDescription").value(hasItem(DEFAULT_CONVEYOR_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].operation").value(hasItem(DEFAULT_OPERATION)))
            .andExpect(jsonPath("$.[*].employeeCode").value(hasItem(DEFAULT_EMPLOYEE_CODE)))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)))
            .andExpect(jsonPath("$.[*].chipcode1").value(hasItem(DEFAULT_CHIPCODE_1)))
            .andExpect(jsonPath("$.[*].chipcode2").value(hasItem(DEFAULT_CHIPCODE_2)))
            .andExpect(jsonPath("$.[*].modelCode").value(hasItem(DEFAULT_MODEL_CODE)))
            .andExpect(jsonPath("$.[*].modelDescription").value(hasItem(DEFAULT_MODEL_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].sizeCode").value(hasItem(DEFAULT_SIZE_CODE)))
            .andExpect(jsonPath("$.[*].sizeDescription").value(hasItem(DEFAULT_SIZE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].indicator").value(hasItem(DEFAULT_INDICATOR)));
    }

    @Test
    @Transactional
    void getMovementsView() throws Exception {
        // Initialize the database
        insertedMovementsView = movementsViewRepository.saveAndFlush(movementsView);

        // Get the movementsView
        restMovementsViewMockMvc
            .perform(get(ENTITY_API_URL_ID, movementsView.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(movementsView.getId().intValue()))
            .andExpect(jsonPath("$.datetime").value(DEFAULT_DATETIME.toString()))
            .andExpect(jsonPath("$.conveyorCode").value(DEFAULT_CONVEYOR_CODE))
            .andExpect(jsonPath("$.conveyorDescription").value(DEFAULT_CONVEYOR_DESCRIPTION))
            .andExpect(jsonPath("$.operation").value(DEFAULT_OPERATION))
            .andExpect(jsonPath("$.employeeCode").value(DEFAULT_EMPLOYEE_CODE))
            .andExpect(jsonPath("$.firstName").value(DEFAULT_FIRST_NAME))
            .andExpect(jsonPath("$.lastName").value(DEFAULT_LAST_NAME))
            .andExpect(jsonPath("$.chipcode1").value(DEFAULT_CHIPCODE_1))
            .andExpect(jsonPath("$.chipcode2").value(DEFAULT_CHIPCODE_2))
            .andExpect(jsonPath("$.modelCode").value(DEFAULT_MODEL_CODE))
            .andExpect(jsonPath("$.modelDescription").value(DEFAULT_MODEL_DESCRIPTION))
            .andExpect(jsonPath("$.sizeCode").value(DEFAULT_SIZE_CODE))
            .andExpect(jsonPath("$.sizeDescription").value(DEFAULT_SIZE_DESCRIPTION))
            .andExpect(jsonPath("$.indicator").value(DEFAULT_INDICATOR));
    }

    @Test
    @Transactional
    void getNonExistingMovementsView() throws Exception {
        // Get the movementsView
        restMovementsViewMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMovementsView() throws Exception {
        // Initialize the database
        insertedMovementsView = movementsViewRepository.saveAndFlush(movementsView);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the movementsView
        MovementsView updatedMovementsView = movementsViewRepository.findById(movementsView.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMovementsView are not directly saved in db
        em.detach(updatedMovementsView);
        updatedMovementsView
            .datetime(UPDATED_DATETIME)
            .conveyorCode(UPDATED_CONVEYOR_CODE)
            .conveyorDescription(UPDATED_CONVEYOR_DESCRIPTION)
            .operation(UPDATED_OPERATION)
            .employeeCode(UPDATED_EMPLOYEE_CODE)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .chipcode1(UPDATED_CHIPCODE_1)
            .chipcode2(UPDATED_CHIPCODE_2)
            .modelCode(UPDATED_MODEL_CODE)
            .modelDescription(UPDATED_MODEL_DESCRIPTION)
            .sizeCode(UPDATED_SIZE_CODE)
            .sizeDescription(UPDATED_SIZE_DESCRIPTION)
            .indicator(UPDATED_INDICATOR);
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(updatedMovementsView);

        restMovementsViewMockMvc
            .perform(
                put(ENTITY_API_URL_ID, movementsViewDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(movementsViewDTO))
            )
            .andExpect(status().isOk());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMovementsViewToMatchAllProperties(updatedMovementsView);
    }

    @Test
    @Transactional
    void putNonExistingMovementsView() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        movementsView.setId(longCount.incrementAndGet());

        // Create the MovementsView
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMovementsViewMockMvc
            .perform(
                put(ENTITY_API_URL_ID, movementsViewDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(movementsViewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMovementsView() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        movementsView.setId(longCount.incrementAndGet());

        // Create the MovementsView
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMovementsViewMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(movementsViewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMovementsView() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        movementsView.setId(longCount.incrementAndGet());

        // Create the MovementsView
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMovementsViewMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMovementsViewWithPatch() throws Exception {
        // Initialize the database
        insertedMovementsView = movementsViewRepository.saveAndFlush(movementsView);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the movementsView using partial update
        MovementsView partialUpdatedMovementsView = new MovementsView();
        partialUpdatedMovementsView.setId(movementsView.getId());

        partialUpdatedMovementsView
            .operation(UPDATED_OPERATION)
            .employeeCode(UPDATED_EMPLOYEE_CODE)
            .lastName(UPDATED_LAST_NAME)
            .chipcode2(UPDATED_CHIPCODE_2)
            .modelCode(UPDATED_MODEL_CODE)
            .modelDescription(UPDATED_MODEL_DESCRIPTION)
            .indicator(UPDATED_INDICATOR);

        restMovementsViewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMovementsView.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMovementsView))
            )
            .andExpect(status().isOk());

        // Validate the MovementsView in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMovementsViewUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMovementsView, movementsView),
            getPersistedMovementsView(movementsView)
        );
    }

    @Test
    @Transactional
    void fullUpdateMovementsViewWithPatch() throws Exception {
        // Initialize the database
        insertedMovementsView = movementsViewRepository.saveAndFlush(movementsView);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the movementsView using partial update
        MovementsView partialUpdatedMovementsView = new MovementsView();
        partialUpdatedMovementsView.setId(movementsView.getId());

        partialUpdatedMovementsView
            .datetime(UPDATED_DATETIME)
            .conveyorCode(UPDATED_CONVEYOR_CODE)
            .conveyorDescription(UPDATED_CONVEYOR_DESCRIPTION)
            .operation(UPDATED_OPERATION)
            .employeeCode(UPDATED_EMPLOYEE_CODE)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .chipcode1(UPDATED_CHIPCODE_1)
            .chipcode2(UPDATED_CHIPCODE_2)
            .modelCode(UPDATED_MODEL_CODE)
            .modelDescription(UPDATED_MODEL_DESCRIPTION)
            .sizeCode(UPDATED_SIZE_CODE)
            .sizeDescription(UPDATED_SIZE_DESCRIPTION)
            .indicator(UPDATED_INDICATOR);

        restMovementsViewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMovementsView.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMovementsView))
            )
            .andExpect(status().isOk());

        // Validate the MovementsView in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMovementsViewUpdatableFieldsEquals(partialUpdatedMovementsView, getPersistedMovementsView(partialUpdatedMovementsView));
    }

    @Test
    @Transactional
    void patchNonExistingMovementsView() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        movementsView.setId(longCount.incrementAndGet());

        // Create the MovementsView
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMovementsViewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, movementsViewDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(movementsViewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMovementsView() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        movementsView.setId(longCount.incrementAndGet());

        // Create the MovementsView
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMovementsViewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(movementsViewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMovementsView() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        movementsView.setId(longCount.incrementAndGet());

        // Create the MovementsView
        MovementsViewDTO movementsViewDTO = movementsViewMapper.toDto(movementsView);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMovementsViewMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(movementsViewDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MovementsView in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMovementsView() throws Exception {
        // Initialize the database
        insertedMovementsView = movementsViewRepository.saveAndFlush(movementsView);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the movementsView
        restMovementsViewMockMvc
            .perform(delete(ENTITY_API_URL_ID, movementsView.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return movementsViewRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected MovementsView getPersistedMovementsView(MovementsView movementsView) {
        return movementsViewRepository.findById(movementsView.getId()).orElseThrow();
    }

    protected void assertPersistedMovementsViewToMatchAllProperties(MovementsView expectedMovementsView) {
        assertMovementsViewAllPropertiesEquals(expectedMovementsView, getPersistedMovementsView(expectedMovementsView));
    }

    protected void assertPersistedMovementsViewToMatchUpdatableProperties(MovementsView expectedMovementsView) {
        assertMovementsViewAllUpdatablePropertiesEquals(expectedMovementsView, getPersistedMovementsView(expectedMovementsView));
    }
}
