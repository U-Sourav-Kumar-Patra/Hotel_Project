package com.nt.config;

import com.nt.entity.Hotel;
import com.nt.repository.HotelRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final HotelRepository repo;

    public DataLoader(HotelRepository repo) { this.repo = repo; }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            //                 name       rating regWD regWE rwdWD rwdWE
            repo.save(new Hotel("Radisson", 3, 110, 100, 100, 90));
            repo.save(new Hotel("Taj",      2, 120, 110, 105, 95));
            repo.save(new Hotel("Oyo",      4, 130,  90,  90, 80));
        }
    }
}