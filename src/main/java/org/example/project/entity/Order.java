package org.example.project.entity;

import lombok.Data;

import java.util.List;

@Data
public class Order {
    private Long id;
    private Long userId;
    private List<Order> orders;
}
