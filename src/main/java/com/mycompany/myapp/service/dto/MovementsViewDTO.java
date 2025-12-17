package com.mycompany.myapp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.MovementsView} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MovementsViewDTO implements Serializable {

    private Long id;

    private Instant datetime;

    @Size(max = 10)
    private String conveyorCode;

    @Size(max = 50)
    private String conveyorDescription;

    @NotNull
    private Integer operation;

    @Size(max = 20)
    private String employeeCode;

    @NotNull
    @Size(max = 50)
    private String firstName;

    @NotNull
    @Size(max = 50)
    private String lastName;

    @Size(max = 50)
    private String chipcode1;

    @Size(max = 50)
    private String chipcode2;

    @Size(max = 20)
    private String modelCode;

    @NotNull
    @Size(max = 100)
    private String modelDescription;

    @Size(max = 20)
    private String sizeCode;

    @NotNull
    @Size(max = 50)
    private String sizeDescription;

    @NotNull
    private Integer indicator;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDatetime() {
        return datetime;
    }

    public void setDatetime(Instant datetime) {
        this.datetime = datetime;
    }

    public String getConveyorCode() {
        return conveyorCode;
    }

    public void setConveyorCode(String conveyorCode) {
        this.conveyorCode = conveyorCode;
    }

    public String getConveyorDescription() {
        return conveyorDescription;
    }

    public void setConveyorDescription(String conveyorDescription) {
        this.conveyorDescription = conveyorDescription;
    }

    public Integer getOperation() {
        return operation;
    }

    public void setOperation(Integer operation) {
        this.operation = operation;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getChipcode1() {
        return chipcode1;
    }

    public void setChipcode1(String chipcode1) {
        this.chipcode1 = chipcode1;
    }

    public String getChipcode2() {
        return chipcode2;
    }

    public void setChipcode2(String chipcode2) {
        this.chipcode2 = chipcode2;
    }

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getModelDescription() {
        return modelDescription;
    }

    public void setModelDescription(String modelDescription) {
        this.modelDescription = modelDescription;
    }

    public String getSizeCode() {
        return sizeCode;
    }

    public void setSizeCode(String sizeCode) {
        this.sizeCode = sizeCode;
    }

    public String getSizeDescription() {
        return sizeDescription;
    }

    public void setSizeDescription(String sizeDescription) {
        this.sizeDescription = sizeDescription;
    }

    public Integer getIndicator() {
        return indicator;
    }

    public void setIndicator(Integer indicator) {
        this.indicator = indicator;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MovementsViewDTO)) {
            return false;
        }

        MovementsViewDTO movementsViewDTO = (MovementsViewDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, movementsViewDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MovementsViewDTO{" +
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
