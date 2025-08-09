package com.business;

import com.dao.ProductDao;
import com.dao.imp.ProductDaoImp;
import com.entity.Product;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductServlet", value = "/ProductServlet")
public class ProductServlet extends HttpServlet {
    //    Tiêm sự phụ thuộc vào
    private final ProductDao productDao;

    public ProductServlet() {
        productDao = new ProductDaoImp();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action.equals("findAll")) {
            findAllProducts(request, response);
        } else if (action.equals("initUpdate")) {
            int productId = Integer.parseInt(request.getParameter("id"));
            Product product = productDao.findById(productId);
            request.setAttribute("product", product);
            request.getRequestDispatcher("Update.jsp").forward(request, response);
        } else if (action.equals("delete")) {
            int productId = Integer.parseInt(request.getParameter("id"));
            boolean result = productDao.delete(productId);
            if (result) {
                findAllProducts(request, response);
            } else {
                request.getRequestDispatcher("Error.jsp").forward(request, response);
            }
        }

    }

    public void findAllProducts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Product> listProduct = productDao.findAll();
        request.setAttribute("listProduct", listProduct);
        request.getRequestDispatcher("Product.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        String action = request.getParameter("action");
        if (action.equals("Create")) {
            Product product = new Product();
            product.setName(request.getParameter("name"));
            product.setDescriptions(request.getParameter("descriptions"));
            product.setImage(request.getParameter("image"));
            boolean result = productDao.save(product);
            if (result) {
                findAllProducts(request, response);
            } else {
                request.getRequestDispatcher("Error.jsp").forward(request, response);
            }
        }else if (action.equals("Update")) {
            Product product = new Product();
            product.setId(Integer.parseInt(request.getParameter("id")));
            product.setName(request.getParameter("name"));
            product.setDescriptions(request.getParameter("descriptions"));
            product.setImage(request.getParameter("image"));
            boolean result = productDao.update(product);
            if (result) {
                findAllProducts(request, response);
            }else{
                request.getRequestDispatcher("Error.jsp").forward(request, response);
            }
        }

    }
}