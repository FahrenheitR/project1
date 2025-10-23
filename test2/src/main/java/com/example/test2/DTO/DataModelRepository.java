package com.example.test2.DTO;

import org.springframework.data.jpa.repository.JpaRepository;
//пишем что JPA репо наследует свойства datamodel
public interface DataModelRepository extends JpaRepository<DataModel, Long> {
}


