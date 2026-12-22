package com.nebulosa.entity;

import java.util.UUID;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "tb_colecao",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_tag_registro",
        columnNames = {
            "cod_tag",
            "cod_registro"
        }
    )
)
public class Colecao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cod_tag", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Tag tag;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cod_registro", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Registro registro;
    
}
