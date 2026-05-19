package com.example.task.empmg.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data // Automatically generates Getters, Setters, toString, and Constructors via Lombok
@Document(collection = "employees") // Defines the MongoDB collection name
@JsonPropertyOrder({ "employeeId", "employeeName", "employeeEmail", "location" })
public class Employee {

    @Id
    private String employeeId; // Using String handles custom IDs or auto-generated MongoDB IDs gracefully
    private String employeeName;
    private String employeeEmail;
    private String location;
}
