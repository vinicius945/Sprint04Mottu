package com.fiap.gestaofrota.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "telemetria")
@SequenceGenerator(name = "telemetria_seq", sequenceName = "SEQ_TELEMETRIA", allocationSize = 1)
public class TelemetriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "telemetria_seq")
    private Long id;

    @Column(name = "timestamp_raw")
    private String timestamp;

    @Column
    private Double distancia;

    @Column
    private String estado;

    @Column
    private Boolean busca;

    @Column
    private String dispositivo;

    public TelemetriaEntity() {}

    public TelemetriaEntity(String timestamp, Double distancia, String estado, Boolean busca, String dispositivo) {
        this.timestamp = timestamp;
        this.distancia = distancia;
        this.estado = estado;
        this.busca = busca;
        this.dispositivo = dispositivo;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public Double getDistancia() { return distancia; }
    public void setDistancia(Double distancia) { this.distancia = distancia; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Boolean getBusca() { return busca; }
    public void setBusca(Boolean busca) { this.busca = busca; }

    public String getDispositivo() { return dispositivo; }
    public void setDispositivo(String dispositivo) { this.dispositivo = dispositivo; }
}
