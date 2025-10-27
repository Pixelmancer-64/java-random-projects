package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import model.Funcionario;

@WebServlet("/funcionario")
public class Funcionario extends HttpServlet {


    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String nome = request.getParameter("nome");
        String salario = request.getParameter("salario");

        Funcionario funcionario = new Funcionario();
        funcionario.setNome(nome);
        funcionario.setSalario(Float.parseFloat(salario));

        request.setAttribute("funcionario",funcionario);

        RequestDispatcher rd = request.getRequestDispatcher("/return.jsp");
        rd.forward(request,response);
    }
    
}
