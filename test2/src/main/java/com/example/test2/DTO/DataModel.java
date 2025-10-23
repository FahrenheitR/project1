package com.example.test2.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//модель данных, ставим аннотацию entity - сущность, так как это уже не просто DTO
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class DataModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonProperty("Author")
    private String AuthorNickname;
    @JsonProperty("Message")
    private String Message;
}