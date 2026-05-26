package com.example.MAUJAVA3.controller;

import com.example.MAUJAVA3.entity.PhieuGiamGiaRequest;
import com.example.MAUJAVA3.entity.PhieuGiamGiaRespone;
import com.example.MAUJAVA3.service.PhieuGiamGiaService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "pgg-servlet", value = {
        "/pgg/hien-thi",
        "/pgg/view-update",
        "/pgg/update",
        "/pgg/tim-kiem"

})
public class PGGServlet extends HttpServlet {
    PhieuGiamGiaService repo = new PhieuGiamGiaService();
    List<PhieuGiamGiaRespone> listPGG = new ArrayList<>();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if(uri.contains("/pgg/hien-thi")){
            hienThi(req,resp);
        } else if(uri.contains("/pgg/view-update")){
            viewUpdate(req,resp);
        }  else if(uri.contains("/pgg/tim-kiem")){
            timKiem(req,resp);
        }
    }

    private void timKiem(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String loaiGiam = req.getParameter("loaiGiam");
        req.setAttribute("listPGG", repo.timKiem(loaiGiam));
        req.setAttribute("loaiGiam",loaiGiam);
        req.getRequestDispatcher("/mau/hien-thi.jsp").forward(req,resp);
    }

    private void viewUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        req.setAttribute("pgg", repo.findByID(id));
        req.getRequestDispatcher("/mau/update.jsp").forward(req,resp);
    }

    private void hienThi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("listPGG", repo.getAll());
        req.getRequestDispatcher("/mau/hien-thi.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if(uri.contains("/pgg/update")){
            update(req,resp);
        }
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        String ma = req.getParameter("ma");
        String ten = req.getParameter("ten");
        Integer soLuong = Integer.valueOf(req.getParameter("soLuong"));
        String loaiGiam = req.getParameter("loaiGiam");

        PhieuGiamGiaRequest pgg = new PhieuGiamGiaRequest(id,ma,ten,soLuong,loaiGiam);
        repo.update(pgg);
        resp.sendRedirect("/pgg/hien-thi");
    }
}
