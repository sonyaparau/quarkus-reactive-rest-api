package org.quarkus.reactive.entity;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * JPA Entity representing a user in the system.
 * <p>
 * This entity is mapped to the "users" table in the PostgreSQL database.
 * It contains basic user information including a unique identifier, name, and age.
 * </p>
 * <p>
 * The primary key (id) is auto-generated using the database's identity column.
 * </p>
 */
@Entity
@Table(name = "users")
public class User extends PanacheEntity {

    @Column(nullable = false)
    public String name;

    @Column(nullable = false)
    public Integer age;

    public User() {
    }

    public User(String name, Integer age) {
        this.name = name;
        this.age = age;
    }
}
