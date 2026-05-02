package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private HospitalRepository hospitalRepository;

    @Override
    public void run(String... args) throws Exception {
        // Insert
        Hospital h = new Hospital();
        h.setName("City Hospital");
        h.setDescription("Multi-speciality hospital");
        h.setDate(new Date());
        h.setStatus("Active");

        hospitalRepository.save(h);

        // Fetch
        Hospital fetched = hospitalRepository.findById(h.getId()).orElse(null);
        if (fetched != null) {
            System.out.println("Fetched: " + fetched.getName());
        }
    }
}
