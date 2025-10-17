/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import Modelo.GestionarUsuarios;
import Modelo.Usuario;
import javax.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.util.LinkedList;

/**
 *
 * @author APO3
 */
//@WebServlet("/usuarios")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 2, // 2MB
        maxFileSize = 1024 * 1024 * 10, // 10MB
        maxRequestSize = 1024 * 1024 * 50 // 50MB
)
public class UsuariosServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private GestionarUsuarios gestionarUsuarios = new GestionarUsuarios();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("**** Ingreso a post *****");
       
        String action = request.getParameter("action");
        if (action == null) {
            action = request.getParameter("accion"); 
        }
        System.out.println("**** acción ----: " + action);

        if (action == null || action.isEmpty()) {
            // no hay acción -> redirigir o listar
            request.setAttribute("usuarios", gestionarUsuarios.ListarUsuarios());
            RequestDispatcher dispatcher = request.getRequestDispatcher("adminUsuarios.jsp");
            dispatcher.forward(request, response);
            return;
        }

        switch (action) {
            case "registrar":
                registrarUsuario(request, response);
                break;
            case "delete":
                eliminarUsuario(request, response);
                break;
            case "editar":
                editarUsuario(request, response);
                break;
            default:
                response.sendRedirect("index.jsp");
        }
    }

    private void registrarUsuario(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String cedula = request.getParameter("id");
        String nombre = request.getParameter("name");
        String correo = request.getParameter("email");
        String direccion = request.getParameter("address");
        String tipoUsuario = request.getParameter("user_type");
        String password = request.getParameter("password");

        
        Usuario nuevoUsuario= new Usuario(nombre,cedula,correo,password,tipoUsuario,direccion);
        gestionarUsuarios.agregarUsuario(nuevoUsuario);

        request.setAttribute("usuarios", gestionarUsuarios.ListarUsuarios());
        RequestDispatcher dispatcher = request.getRequestDispatcher("adminUsuarios.jsp");
        dispatcher.forward(request, response);
    }

    private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String cedula = request.getParameter("id");
        gestionarUsuarios.eliminarUsuario(cedula);
        request.setAttribute("usuarios", gestionarUsuarios.ListarUsuarios());
        RequestDispatcher dispatcher = request.getRequestDispatcher("adminUsuarios.jsp");
        dispatcher.forward(request, response);

    }

    private void editarUsuario(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String cedula = request.getParameter("id");
        String nombre = request.getParameter("name");
        String tipoUsuario = request.getParameter("user_type");

        Usuario existente = gestionarUsuarios.buscarUsuario(cedula);
        if (existente != null) {

            Part imagenPart = request.getPart("imagen");
            String rutaBase = getServletContext().getRealPath("/images");


            if (imagenPart != null && imagenPart.getSize() > 0) {
                String nombreArchivo = imagenPart.getSubmittedFileName();
                imagenPart.write(rutaBase + File.separator + nombreArchivo);

            }

            existente.setNombre(nombre);
            existente.setTipoUsuario(tipoUsuario);


            gestionarUsuarios.editarUsuario(existente);
        }

        request.setAttribute("usuarios", gestionarUsuarios.ListarUsuarios());
        request.setAttribute("usuarioEditado", cedula); 
        RequestDispatcher dispatcher = request.getRequestDispatcher("adminUsuarios.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
