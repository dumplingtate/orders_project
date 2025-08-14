package org.example.project.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import org.antlr.v4.runtime.misc.Pair;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.Instant;
import java.util.List;

@Data
@Entity
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Pair<Product, Long> products; //пара продукт, количество
    private Instant createdAt;
}
