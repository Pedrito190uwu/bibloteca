package model;

import java.time.LocalDate;

public class Prestamo {
    private Long id;
    private String libroIsbn;
    private Long socioId;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEstimada;
    private LocalDate fechaDevolucionReal;
    private String estado;

    public Prestamo(Long id, String libroIsbn, Long socioId, LocalDate fechaPrestamo, LocalDate fechaDevolucionEstimada, LocalDate fechaDevolucionReal, String estado) {
        this.id = id;
        this.libroIsbn = libroIsbn;
        this.socioId = socioId;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEstimada = fechaDevolucionEstimada;
        this.fechaDevolucionReal = fechaDevolucionReal;
        this.estado = estado;
    }

    public Prestamo(String libroIsbn, Long socioId, LocalDate fechaPrestamo, LocalDate fechaDevolucionEstimada) {
        this(null, libroIsbn, socioId, fechaPrestamo, fechaDevolucionEstimada, null, "PRESTADO");
    }

    public Long getId() { return id; }
    public String getLibroIsbn() { return libroIsbn; }
    public Long getSocioId() { return socioId; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucionEstimada() { return fechaDevolucionEstimada; }
    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public String getEstado() { return estado; }
}