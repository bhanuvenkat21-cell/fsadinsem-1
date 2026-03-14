package com.fsadinsem.fsadinsem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final RecordRepository repo;

    public DataLoader(RecordRepository repo){
        this.repo = repo;
    }

    @Override
    public void run(String... args) {

        Record r = new Record("Vijay","Active", LocalDate.now());
        repo.save(r);

        System.out.println("Record inserted");
    }
}