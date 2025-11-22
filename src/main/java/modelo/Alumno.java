package modelo;

public class Alumno {
    private String idAlumno;
    private String idUsuario;
    private String especialidad;
    private String semestre;
    private String turno;
    private int anioIngreso;
    private int anioEgreso;
    private String codigoMatricula;
    
    private String nombresUsuario;
    private String apellidosUsuario;

    public Alumno() {}
    
    public Alumno(String idAlumno, String idUsuario, String especialidad, String semestre,
                  String turno, int anioIngreso, int anioEgreso, String codigoMatricula) {
        this.idAlumno = idAlumno;
        this.idUsuario = idUsuario;
        this.especialidad = especialidad;
        this.semestre = semestre;
        this.turno = turno;
        this.anioIngreso = anioIngreso;
        this.anioEgreso = anioEgreso;
        this.codigoMatricula = codigoMatricula;
    }

    public String getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(String idAlumno) {
        this.idAlumno = idAlumno;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public int getAnioIngreso() {
        return anioIngreso;
    }

    public void setAnioIngreso(int anioIngreso) {
        this.anioIngreso = anioIngreso;
    }

    public int getAnioEgreso() {
        return anioEgreso;
    }

    public void setAnioEgreso(int anioEgreso) {
        this.anioEgreso = anioEgreso;
    }

    public String getCodigoMatricula() {
        return codigoMatricula;
    }

    public void setCodigoMatricula(String codigoMatricula) {
        this.codigoMatricula = codigoMatricula;
    }
    
    

    public String getNombresUsuario() {
        return nombresUsuario;
    }

    public void setNombresUsuario(String nombresUsuario) {
        this.nombresUsuario = nombresUsuario;
    }

    public String getApellidosUsuario() {
        return apellidosUsuario;
    }

    public void setApellidosUsuario(String apellidosUsuario) {
        this.apellidosUsuario = apellidosUsuario;
    }
}