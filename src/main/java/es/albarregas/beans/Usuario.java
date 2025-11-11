package es.albarregas.beans;

import java.io.Serializable;
import java.util.Date;

public class Usuario implements Serializable {

    public enum TipoIdentificacion {
        NIF,
        NIE,
        Pasaporte
    }

    private Integer id;
    private String nombre;
    private Date fecha;
    private TipoIdentificacion tipoIdentificacion;
    private String identificacion;

public long getId() {
    return id;
}

public void setId(Integer id){
    this.id = id;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre){
    this.nombre = nombre;
}

public Date getFecha() {
    return fecha;
}

public void setFecha (Date fecha) {
    this.fecha = fecha;
}

public TipoIdentificacion getTipoIdentificacion() {
        return tipoIdentificacion;
    }

public void setTipoIdentificacion(TipoIdentificacion tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

public String getIdentificacion() {
    return identificacion;
}
        
public void setIdentificacion (String identificacion){
    this.identificacion = identificacion;
}
        
}