package controlador;

import dao.UsuarioDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Usuario;

@WebServlet(name = "UsuarioServlet", urlPatterns = {"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("Entró al doGet de UsuarioServlet");
        
        List<Usuario> lista = usuarioDAO.listar();
        
        System.out.println("Lista obtenida: " + lista.size());
        
        request.setAttribute("listaUsuarios", lista);
        request.getRequestDispatcher("/usuarios/listar.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario u = new Usuario();
        u.setDni(request.getParameter("dni"));
        u.setNombres(request.getParameter("nombres"));
        u.setApellidos(request.getParameter("apellidos"));
        u.setTelefonoCasa(request.getParameter("telefonoCasa"));
        u.setTelefonoCelular(request.getParameter("telefonoCelular"));
        u.setCorreoElectronico(request.getParameter("correo"));
        u.setDireccion(request.getParameter("direccion"));
        u.setUrbanizacion(request.getParameter("urbanizacion"));
        u.setDistrito(request.getParameter("distrito"));
        u.setTipoUsuario(request.getParameter("tipoUsuario"));
        
        usuarioDAO.insertar(u);
        
        response.sendRedirect(request.getContextPath() + "/UsuarioServlet");
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}