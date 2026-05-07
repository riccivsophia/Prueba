
package prueba;


public abstract class Servicio {
    private String ciudadSalida, ciudadLlegada, fechaSalida, fechaLlegada; 

    public Servicio(String ciudadSalida, String ciudadLlegada, String fechaSalida, String fechaLlegada) {
        this.ciudadSalida = ciudadSalida;
        this.ciudadLlegada = ciudadLlegada;
        this.fechaSalida = fechaSalida;
        this.fechaLlegada = fechaLlegada;
    }

    public String getCiudadSalida() {
        return ciudadSalida;
    }

    public void setCiudadSalida(String ciudadSalida) {
        this.ciudadSalida = ciudadSalida;
    }

    public String getCiudadLlegada() {
        return ciudadLlegada;
    }

    public void setCiudadLlegada(String ciudadLlegada) {
        this.ciudadLlegada = ciudadLlegada;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getFechaLlegada() {
        return fechaLlegada;
    }

    public void setFechaLlegada(String fechaLlegada) {
        this.fechaLlegada = fechaLlegada;
    }

    @Override
    public String toString() {
        return "Servicio{" + "ciudadSalida=" + ciudadSalida + ", ciudadLlegada=" + ciudadLlegada + ", fechaSalida=" + fechaSalida + ", fechaLlegada=" + fechaLlegada + '}';
    }
    
    
    public abstract void venderPasaje();
}
