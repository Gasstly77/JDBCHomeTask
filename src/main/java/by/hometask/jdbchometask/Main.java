package by.hometask.jdbchometask;

import by.hometask.jdbchometask.entity.PatientEntity;
import by.hometask.jdbchometask.service.PatientService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PatientService patientService = new PatientService();

        String name = "Иван";
        String surname = "Иванов";
        String diagnosis = "Астма";
        String ward = "203";
        String age = "29";

        boolean addPatient = patientService.addPatient(name, surname, diagnosis, ward, age);
        System.out.println(addPatient);

        List<PatientEntity> patients = patientService.getPatients();
        System.out.println(patients);

        List<PatientEntity> wardPatients = patientService.getPatientByWard(203L);
        System.out.println(wardPatients);

        List<PatientEntity> diagnosisAndAgePatients = patientService.getPatientByDiagnosisAndAge("Перелом бедра", 20L);
        System.out.println(diagnosisAndAgePatients);

        List<PatientEntity> olderThanAgePatient = patientService.getOlderThanAgePatient(30L);
        System.out.println(olderThanAgePatient);

        double averagePatientsAge = patientService.getAveragePatientsAge(203L);
        System.out.println(averagePatientsAge);

        Long patientsCount = patientService.getPatientsCount();
        System.out.println(patientsCount);

        boolean deletePatient = patientService.deletePatient(6L);
        System.out.println(deletePatient);

        patients = patientService.getPatients();
        System.out.println(patients);

    }
}