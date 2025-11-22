package modelo;

import java.util.Date;

public class Solicitud {
    private String idSolicitud;
    private String idUsuario;
    private Date fechaSolicitud;
    private String asunto;
    private String fundamentacion;
    private String estado;
    private String observaciones;

    public Solicitud() {}

    public Solicitud(String idSolicitud, String idUsuario, Date fechaSolicitud, String asunto, String fundamentacion, String estado, String observaciones) {
        this.idSolicitud = idSolicitud;
        this.idUsuario = idUsuario;
        this.fechaSolicitud = fechaSolicitud;
        this.asunto = asunto;
        this.fundamentacion = fundamentacion;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public String getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(String idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getFundamentacion() {
        return fundamentacion;
    }

    public void setFundamentacion(String fundamentacion) {
        this.fundamentacion = fundamentacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    
}
