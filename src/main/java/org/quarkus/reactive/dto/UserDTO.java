package org.quarkus.reactive.dto;

/**
 * Data Transfer Object (DTO) for User information.
 * <p>
 * This DTO is used to transfer user data between the service layer
 * and the REST API layer.
 */
public class UserDTO {

    private Long id;
    private String name;
    private Integer age;

    public UserDTO() {
    }

    /**
     * Constructor to create a UserDTO with all fields.
     *
     * @param id   the unique identifier of the user.
     * @param name the name of the user.
     * @param age  the age of the user in years.
     */
    public UserDTO(Long id, String name, Integer age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
