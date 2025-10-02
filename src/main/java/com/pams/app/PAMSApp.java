package com.pams.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.pams.model.Patient;

import java.io.File;
import java.time.LocalDate;
import java.util.*;

public class PAMSApp {
    public static void main(String[] args) {
        List<Patient> patients = new ArrayList<>();

        patients.add(new Patient(1, "Daniel", "Agar", "(641) 123-0009", "dagar@m.as", "1 N Street", LocalDate.of(1987,1,19)));
        patients.add(new Patient(2, "Ana", "Smith", "", "amsith@te.edu", "", LocalDate.of(1948,12,5)));
        patients.add(new Patient(3, "Marcus", "Garvey", "(123) 292-0018", "", "4 East Ave", LocalDate.of(2001,9,18)));
        patients.add(new Patient(4, "Jeff", "Goldbloom", "(999) 165-1192", "jgold@es.co.za", "", LocalDate.of(1995,2,28)));
        patients.add(new Patient(5, "Mary", "Washington", "", "", "30 W Burlington", LocalDate.of(1932,5,31)));

        patients.sort(Comparator.comparingInt(Patient::getAge).reversed());

        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule()); // ✅ Fix for LocalDate
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();
            File file = new File("patients.json");
            writer.writeValue(file, patients);
            System.out.println("✅ Patients data written to patients.json");
        } catch (Exception e) {
            e.printStackTrace();
        }

        patients.forEach(p -> System.out.println(p.getFirstName() + " " + p.getLastName() + " - Age: " + p.getAge()));
    }
}
