package com.manara.tkeg.gestion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "paiement")
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "inscription_id", nullable = false)
    private Inscription inscription;

    private BigDecimal montant;

    @Enumerated(EnumType.STRING)
    private TypePaiement modePaiement;

    @Enumerated(EnumType.STRING)
    private EtatPaiement status;

    private String referenceTransaction;

    private Instant datePaiement;

    private Instant creeLe;

    private Instant modifieLe;
}
