package com.app.todoapp.models;
import lombok.*;
import jakarta.persistence.*;


@Entity
@Data
 public class Task{
    @Id
    @GeneratedValue(stratergy = GenerationType.AUTO)
    private Long id;
    private String title;
    private boolean completed;
}