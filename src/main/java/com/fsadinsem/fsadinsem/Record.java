package com.fsadinsem.fsadinsem;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Record {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String status;
    private LocalDate date;

    public Record() {}

    public Record(String name,String status,LocalDate date){
        this.name=name;
        this.status=status;
        this.date=date;
    }

    public int getId(){ return id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name=name; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status=status; }

    public LocalDate getDate(){ return date; }
    public void setDate(LocalDate date){ this.date=date; }

}