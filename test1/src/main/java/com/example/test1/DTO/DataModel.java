package com.example.test1.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataModel {
    //private String id;
    @JsonProperty("Author")
    private String AuthorNickname;
    @JsonProperty("Message")
    private String Message;
}