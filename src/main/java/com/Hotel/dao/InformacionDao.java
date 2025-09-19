package com.Hotel.dao;

import com.Hotel.domain.Informacion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories
public interface InformacionDao
        extends JpaRepository<Informacion, Long> {
    
}
