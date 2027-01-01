package com.bookmyshow.movieservice.repository;

import com.bookmyshow.movieservice.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {
}
