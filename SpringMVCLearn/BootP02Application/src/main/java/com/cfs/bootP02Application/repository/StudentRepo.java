package com.cfs.bootP02Application.repository;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepo {
    public String StudentData(){
        return "{\n" +
                "  \"student\": {\n" +
                "    \"id\": \"S1001\",\n" +
                "    \"firstName\": \"Alex\",\n" +
                "    \"lastName\": \"Johnson\",\n" +
                "    \"age\": 20,\n" +
                "    \"major\": \"Computer Science\",\n" +
                "    \"gpa\": 3.85,\n" +
                "    \"isEnrolled\": true,\n" +
                "    \"courses\": [\n" +
                "      \"Data Structures\",\n" +
                "      \"Calculus I\",\n" +
                "      \"Database Management\"\n" +
                "    ],\n" +
                "    \"contact\": {\n" +
                "      \"email\": \"alex.j@university.edu\",\n" +
                "      \"phone\": \"555-123-4567\"\n" +
                "    }\n" +
                "  }\n" +
                "}";
    }
}
