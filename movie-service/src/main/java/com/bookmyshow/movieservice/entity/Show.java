package com.bookmyshow.movieservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "shows")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
     private Movie movie;

    @ManyToOne(fetch = FetchType.EAGER)
     private Theatre theatre;

     private LocalDateTime showTime;

     private BigDecimal price;
}
