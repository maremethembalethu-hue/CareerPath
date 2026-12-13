package com.careerpath.demp.domain.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "career")
public class CareerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String careerName;

    private String description;

    private String onetCode;

    private String ofoCode;

    private Boolean inDhetHighDemandList;

    private String licenceNote;

    @ManyToOne
    @JoinColumn(name = "careerField")
    private CareerFieldEntity careerField;

}

// @Override
// public CareerEntity updateCareer(Long id, CareerEntity careerEntity) {
// CareerEntity existingCareer = careerRepository.findById(id)
// .orElseThrow(() -> new EntityNotFoundException(
// "Career not found with id " + id));

// // Update the fields
// existingCareer.setCareerName(careerEntity.getCareerName());
// existingCareer.setDescription(careerEntity.getDescription());
// existingCareer.setOnetCode(careerEntity.getOnetCode());
// existingCareer.setOfoCode(careerEntity.getOfoCode());
// existingCareer.setInDhetHighDemandList(careerEntity.getInDhetHighDemandList());
// existingCareer.setLicenceNote(careerEntity.getLicenceNote());

// return careerRepository.save(existingCareer);
// }