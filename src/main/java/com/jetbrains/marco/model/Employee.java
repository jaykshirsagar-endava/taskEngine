package com.jetbrains.marco.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Employee {
    private String name;
    private List<String> skills;
}
