package br.cefet.sisvenda.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import br.cefet.sisvenda.dao.CategoriaDao;
import br.cefet.sisvenda.model.Categoria;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CategoriaListar")
public class CategoriaListar extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public CategoriaListar() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String next = request.getParameter("next");
		CategoriaDao catDao = new CategoriaDao();
		List<Categoria> categorias = null;
		try {
			categorias  = catDao.listarTodos();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.out.println(categorias.get(2).getNome());
		request.setAttribute("categorias",categorias);	
		request.setAttribute("nome","teste");
		RequestDispatcher rd = request.getRequestDispatcher(next);
		rd.forward(request, response);
	}

	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		


		
	}

}
