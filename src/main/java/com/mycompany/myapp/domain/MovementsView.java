package com.mycompany.myapp.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MovementsView.
 */
@Entity
@Table(name = "movements_view")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MovementsView implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "datetime")
    private Instant datetime;

    @Size(max = 10)
    @Column(name = "conveyor_code", length = 10)
    private String conveyorCode;

    @Size(max = 50)
    @Column(name = "conveyor_description", length = 50)
    private String conveyorDescription;

    @NotNull
    @Column(name = "operation", nullable = false)
    private Integer operation;

    @Size(max = 20)
    @Column(name = "employee_code", length = 20)
    private String employeeCode;

    @NotNull
    @Size(max = 50)
    @Column(name = "first_name", length = 50, nullable = false)
    private String firstName;

    @NotNull
    @Size(max = 50)
    @Column(name = "last_name", length = 50, nullable = false)
    private String lastName;

    @Size(max = 50)
    @Column(name = "chipcode_1", length = 50)
    private String chipcode1;

    @Size(max = 50)
    @Column(name = "chipcode_2", length = 50)
    private String chipcode2;

    @Size(max = 20)
    @Column(name = "model_code", length = 20)
    private String modelCode;

    @NotNull
    @Size(max = 100)
    @Column(name = "model_description", length = 100, nullable = false)
    private String modelDescription;

    @Size(max = 20)
    @Column(name = "size_code", length = 20)
    private String sizeCode;

    @NotNull
    @Size(max = 50)
    @Column(name = "size_description", length = 50, nullable = false)
    private String sizeDescription;

    @NotNull
    @Column(name = "indicator", nullable = false)
    private Integer indicator;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MovementsView id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDatetime() {
        return this.datetime;
    }

    public MovementsView datetime(Instant datetime) {
        this.setDatetime(datetime);
        return this;
    }

    public void setDatetime(Instant datetime) {
        this.datetime = datetime;
    }

    public String getConveyorCode() {
        return this.conveyorCode;
    }

    public MovementsView conveyorCode(String conveyorCode) {
        this.setConveyorCode(conveyorCode);
        return this;
    }

    public void setConveyorCode(String conveyorCode) {
        this.conveyorCode = conveyorCode;
    }

    public String getConveyorDescription() {
        return this.conveyorDescription;
    }

    public MovementsView conveyorDescription(String conveyorDescription) {
        this.setConveyorDescription(conveyorDescription);
        return this;
    }

    public void setConveyorDescription(String conveyorDescription) {
        this.conveyorDescription = conveyorDescription;
    }

    public Integer getOperation() {
        return this.operation;
    }

    public MovementsView operation(Integer operation) {
        this.setOperation(operation);
        return this;
    }

    public void setOperation(Integer operation) {
        this.operation = operation;
    }

    public String getEmployeeCode() {
        return this.employeeCode;
    }

    public MovementsView employeeCode(String employeeCode) {
        this.setEmployeeCode(employeeCode);
        return this;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public MovementsView firstName(String firstName) {
        this.setFirstName(firstName);
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public MovementsView lastName(String lastName) {
        this.setLastName(lastName);
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getChipcode1() {
        return this.chipcode1;
    }

    public MovementsView chipcode1(String chipcode1) {
        this.setChipcode1(chipcode1);
        return this;
    }

    public void setChipcode1(String chipcode1) {
        this.chipcode1 = chipcode1;
    }

    public String getChipcode2() {
        return this.chipcode2;
    }

    public MovementsView chipcode2(String chipcode2) {
        this.setChipcode2(chipcode2);
        return this;
    }

    public void setChipcode2(String chipcode2) {
        this.chipcode2 = chipcode2;
    }

    public String getModelCode() {
        return this.modelCode;
    }

    public MovementsView modelCode(String modelCode) {
        this.setModelCode(modelCode);
        return this;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getModelDescription() {
        return this.modelDescription;
    }

    public MovementsView modelDescription(String modelDescription) {
        this.setModelDescription(modelDescription);
        return this;
    }

    public void setModelDescription(String modelDescription) {
        this.modelDescription = modelDescription;
    }

    public String getSizeCode() {
        return this.sizeCode;
    }

    public MovementsView sizeCode(String sizeCode) {
        this.setSizeCode(sizeCode);
        return this;
    }

    public void setSizeCode(String sizeCode) {
        this.sizeCode = sizeCode;
    }

    public String getSizeDescription() {
        return this.sizeDescription;
    }

    public MovementsView sizeDescription(String sizeDescription) {
        this.setSizeDescription(sizeDescription);
        return this;
    }

    public void setSizeDescription(String sizeDescription) {
        this.sizeDescription = sizeDescription;
    }

    public Integer getIndicator() {
        return this.indicator;
    }

    public MovementsView indicator(Integer indicator) {
        this.setIndicator(indicator);
        return this;
    }

    public void setIndicator(Integer indicator) {
        this.indicator = indicator;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MovementsView)) {
            return false;
        }
        return getId() != null && getId().equals(((MovementsView) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MovementsView{" +
            "id=" + getId() +
            ", datetime='" + getDatetime() + "'" +
            ", conveyorCode='" + getConveyorCode() + "'" +
            ", conveyorDescription='" + getConveyorDescription() + "'" +
            ", operation=" + getOperation() +
            ", employeeCode='" + getEmployeeCode() + "'" +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", chipcode1='" + getChipcode1() + "'" +
            ", chipcode2='" + getChipcode2() + "'" +
            ", modelCode='" + getModelCode() + "'" +
            ", modelDescription='" + getModelDescription() + "'" +
            ", sizeCode='" + getSizeCode() + "'" +
            ", sizeDescription='" + getSizeDescription() + "'" +
            ", indicator=" + getIndicator() +
            "}";
    }
}
