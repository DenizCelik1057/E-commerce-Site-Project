package com.sau.EcommerceSitePro;

import java.util.*;
import jakarta.persistence.*;

@Entity
/**
 * User entity representing a user in the e-commerce system.
 * Includes basic fields like id, username, and password.
 */
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    @ManyToMany
    @JoinTable(
        name = "user_cart",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "item_id")
    )
    private List<Item> cart = new ArrayList<>();

    @ManyToMany
    @JoinTable(
        name = "user_orders",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "item_id")
    )
    private List<Item> orders = new ArrayList<>();
    
    @OneToMany(mappedBy = "seller")
    private Item[] listings; 
    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
