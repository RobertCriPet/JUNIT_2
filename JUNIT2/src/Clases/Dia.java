package Clases;

import java.time.LocalDate;

public class Dia {
    private LocalDate fecha;
    private boolean lluvia;

    public Dia(LocalDate fecha, boolean lluvia) {
        this.fecha = fecha;
        this.lluvia = lluvia;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public boolean isLluvia() {
        return lluvia;
    }

    public int getDayOfYear() {
        return fecha.getDayOfYear();
    }
}
