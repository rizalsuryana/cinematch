package com.enigmacamp.lc.entity;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "users_profile")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

@Tag(name = "UserProfile")
public class UserProfile extends BaseEntity {
    //
//    @Column(unique = true, nullable = false)
//    private String username;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, name = "birth_date")
    private LocalDate birthDate;

    @ElementCollection
    @CollectionTable(
            name = "user_hobbies",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Column(name = "hobbies")
    private List<String> hobbies;

    @Column(columnDefinition = "TEXT")
    private String personality;

    @Column(name = "recommended_films", columnDefinition = "TEXT")
    private String recommendedFilms;

    @Column(nullable = false, name = "is_deleted")
    private Boolean isDeleted = false;

}
