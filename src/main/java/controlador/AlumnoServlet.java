package controlador;

import dao.AlumnoDAO;
import dao.UsuarioDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Alumno;
import modelo.Usuario;

@WebServlet(name = "AlumnoServlet", urlPatterns = {"/AlumnoServlet"})
public class AlumnoServlet extends HttpServlet {
    
    private AlumnoDAO alumnoDAO = new AlumnoDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

            case "agregar":
                List<Usuario> listaUsuarios = usuarioDAO.listar();
                request.setAttribute("usuarios", listaUsuarios);
                request.getRequestDispatcher("/alumnos/agregar.jsp").forward(request, response);
                break;

            case "listar":
            default:
                List<Alumno> listaAlumnos = alumnoDAO.listar();
                request.setAttribute("listaAlumnos", listaAlumnos);
                request.getRequestDispatcher("/alumnos/listar.jsp").forward(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Alumno a = new Alumno();
        a.setIdUsuario(request.getParameter("id_usuario"));
        a.setEspecialidad(request.getParameter("especialidad"));
        a.setSemestre(request.getParameter("semestre"));
        a.setTurno(request.getParameter("turno"));
        a.setAnioIngreso(Integer.parseInt(request.getParameter("anio_ingreso")));
        a.setAnioEgreso(Integer.parseInt(request.getParameter("anio_egreso")));
        a.setCodigoMatricula(request.getParameter("codigo_matricula"));
        
        alumnoDAO.insertar(a);
        
        response.sendRedirect(request.getContextPath() + "/AlumnoServlet?accion=listar");
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
