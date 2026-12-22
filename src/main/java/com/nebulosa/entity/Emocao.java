package com.nebulosa.entity;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.nebulosa.enums.EmocaoEstado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_emocao")
public class Emocao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cod_registro", nullable = false, unique = true)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Registro registro;

    @Column(name = "emocao_estado", nullable = false)
    private EmocaoEstado estado;

    @CreationTimestamp
    @Column(name = "data_hora", nullable = false)
    private Instant dataHora;
}
