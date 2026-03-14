package com.fsadinsem.fsadinsem;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/records")
public class RecordController {

    private final RecordRepository repo;

    public RecordController(RecordRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Record> getAllRecords() {
        return repo.findAll();
    }

    @PostMapping
    public Record addRecord(@RequestBody Record record) {
        return repo.save(record);
    }
}