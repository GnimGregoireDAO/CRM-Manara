package com.manara.tkeg.gestion.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.manara.tkeg.authentification.model.Utilisateur;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "parent")
public class Parent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "utilisateur_id", nullable = false, unique = true)
    private Utilisateur utilisateur;

    @Enumerated(EnumType.STRING)
    private TypeParent lienParente;

    @ManyToMany(mappedBy = "parents")
    @JsonIgnoreProperties("parents")
    private List<Enfant> enfants;
}
