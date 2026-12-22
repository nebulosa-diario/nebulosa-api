package com.nebulosa.entity;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.nebulosa.enums.AnexoTipo;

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
@Table(name = "tb_anexo")
public class Anexo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cod_registro", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Registro registro;

    @Column(name = "anexo_tipo", nullable = false)
    private AnexoTipo tipo;

    private String legenda;

    @Column(nullable = false, length = 500)
    private String url;

    @Column(nullable = false)
    private String formato;

    @Column(nullable = false)
    private BigInteger tamanho;

    @Column(name = "capturado_em")
    private Instant capturadoEm;

    @Column(precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(length = 150)
    private String regiao;
}
