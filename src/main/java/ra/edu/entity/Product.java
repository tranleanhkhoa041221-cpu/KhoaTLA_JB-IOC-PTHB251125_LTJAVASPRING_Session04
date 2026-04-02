//package ra.edu.entity;
//
//import jakarta.persistence.*;
//
//import java.math.BigDecimal;
//
//@Entity
//public class Product {
//
//        @Id
//        @GeneratedValue(strategy = GenerationType.UUID)
//        private String id;
//
//        @Column(length = 30, nullable = false, unique = true)
//        private String name;
//
//        @Column(columnDefinition = "TEXT")
//        private String description;
//
//        @Column(precision = 10, scale = 2) // decimal(10,2)
//        private BigDecimal price;
//
//        private Integer quantity;
//    }
//
//
