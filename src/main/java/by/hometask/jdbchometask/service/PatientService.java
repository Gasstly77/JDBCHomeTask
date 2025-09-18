package by.hometask.jdbchometask.service;

import by.hometask.jdbchometask.config.PostgresConnection;
import by.hometask.jdbchometask.entity.PatientEntity;
import by.hometask.jdbchometask.repository.PatientRepository;
import by.hometask.jdbchometask.repository.PatientRepositoryImpl;

import java.util.List;

public class PatientService {
    public List<PatientEntity> getPatients () {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.getAll();
    }

    public boolean addPatient (String firstName, String surname, String diagnosis, String ward, String age) {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.add(firstName, surname, diagnosis, ward, age);
    }

    public boolean deletePatient (Long id) {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.deleteById(id);
    }

    public List<PatientEntity> getPatientByWard (Long ward) {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.getByWard(ward);
    }

    public List<PatientEntity> getPatientByDiagnosisAndAge(String diagnosis, Long age) {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.getByDiagnosisAndAge(diagnosis,age);
    }

    public List<PatientEntity> getOlderThanAgePatient (Long age) {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.getOlderThanSorted(age);
    }

    public double getAveragePatientsAge (Long ward) {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.getAverageAgeInWard(ward);
    }

    public Long getPatientsCount () {
        PatientRepository patientRepository = new PatientRepositoryImpl(new PostgresConnection());
        return patientRepository.getTotalCount();
    }
}
