package by.hometask.jdbchometask.repository;

import by.hometask.jdbchometask.entity.PatientEntity;

import java.util.List;

public interface PatientRepository {
    List<PatientEntity> getAll();

    boolean add(String name, String surname, String diagnosis, String ward, String age);

    boolean deleteById(Long id);

    List<PatientEntity> getByWard(Long ward);

    List<PatientEntity> getByDiagnosisAndAge(String diagnosis, Long minAge);

    List<PatientEntity> getOlderThanSorted(Long minAge);

    double getAverageAgeInWard(Long ward);

    Long getTotalCount();
}
