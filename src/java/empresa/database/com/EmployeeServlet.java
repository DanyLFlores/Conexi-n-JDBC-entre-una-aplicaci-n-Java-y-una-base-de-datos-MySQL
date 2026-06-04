package empresa.database.com;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import empresa.database.com.Database;
import java.sql.*;

public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Database db = new Database();
            PreparedStatement pstmt = db.getConnection().prepareStatement("SELECT * FROM empleados;");
            ResultSet rs = pstmt.executeQuery();

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Lista de Empleados</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Lista de Empleados</h1>");

                while (rs.next()) {
                    out.println("<h2>" + rs.getString("nombre") + "</h2>");
                    out.println("<p>Departamento: " + rs.getString("departamento") + "</p>");
                    out.println("<hr>");
                }

                out.println("</body>");
                out.println("</html>");
            }
        } catch (SQLException ex) {
            System.getLogger(EmployeeServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String nombre = request.getParameter("nombre");
            String departamento = request.getParameter("departamento");

            Database db = new Database();
            PreparedStatement pstmt = db.getConnection()
                    .prepareStatement("INSERT INTO empleados (nombre, departamento) VALUES (?, ?);");

            pstmt.setString(1, nombre);
            pstmt.setString(2, departamento);
            pstmt.execute();

            response.sendRedirect("EmployeeServlet");

        } catch (SQLException ex) {
            System.getLogger(EmployeeServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public String getServletInfo() {
        return "Employee Servlet";
    }
}
