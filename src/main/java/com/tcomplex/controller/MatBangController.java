
package com.tcomplex.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.tcomplex.model.MatBang;
import com.tcomplex.service.MatBangService;
import com.tcomplex.service.impl.MatBangServiceImpl;
import com.tcomplex.util.DateUtils;

@WebServlet("/matbang")
public class MatBangController extends HttpServlet {
    private MatBangService matBangService = new MatBangServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                showAddForm(req, resp);
                break;
            case "delete":
                deleteMatBang(req, resp);
                break;
            case "search":
                searchMatBang(req, resp);
                break;
            default:
                listMatBang(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "add";

        switch (action) {
            case "add":
                addMatBang(req, resp);
                break;
            default:
                listMatBang(req, resp);
                break;
        }
    }

    private void showAddForm(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        req.getRequestDispatcher("/add.jsp").forward(req, resp);
    }

    private void addMatBang(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String maMB = req.getParameter("maMB");
        String trangThai = req.getParameter("trangThai");
        double dienTich = Double.parseDouble(req.getParameter("dienTich"));
        int tang = Integer.parseInt(req.getParameter("tang"));
        String loaiMB = req.getParameter("loaiMB");
        double giaTien = Double.parseDouble(req.getParameter("giaTien"));
        String ngayBatDauStr = req.getParameter("ngayBatDau");
        String ngayKetThucStr = req.getParameter("ngayKetThuc");

        try {
            LocalDate ngayBatDau = DateUtils.parseDate(ngayBatDauStr);
            LocalDate ngayKetThuc = DateUtils.parseDate(ngayKetThucStr);

            MatBang mb = new MatBang(maMB, trangThai, dienTich, tang, loaiMB, giaTien, ngayBatDau, ngayKetThuc);
            boolean success = matBangService.addMatBang(mb);
            if (success) {
                resp.sendRedirect(req.getContextPath() + "/matbang?action=list");
            } else {
                req.setAttribute("error", "Thêm mặt bằng thất bại (không rõ lý do)");
                req.getRequestDispatcher("/add.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/add.jsp").forward(req, resp);
        }
    }

    private void listMatBang(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            List<MatBang> list = matBangService.getAllOrderByArea();
            req.setAttribute("matBangList", list);
            req.getRequestDispatcher("/list.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "Lỗi hiển thị danh sách: " + e.getMessage());
            req.getRequestDispatcher("/list.jsp").forward(req, resp);
        }
    }

    private void deleteMatBang(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String maMB = req.getParameter("maMB");
        String confirm = req.getParameter("confirm");

        if (confirm == null) {
            resp.sendRedirect(req.getContextPath() + "/matbang?action=list");
            return;
        }

        if ("yes".equalsIgnoreCase(confirm)) {
            try {
                matBangService.deleteMatBang(maMB);
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
            }
        }
        resp.sendRedirect(req.getContextPath() + "/matbang?action=list");
    }

    private void searchMatBang(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String loaiMB = req.getParameter("loaiMB");
        String giaTuStr = req.getParameter("giaTu");
        String giaDenStr = req.getParameter("giaDen");
        String tangStr = req.getParameter("tang");

        Double giaTu = (giaTuStr != null && !giaTuStr.isEmpty()) ? Double.parseDouble(giaTuStr) : null;
        Double giaDen = (giaDenStr != null && !giaDenStr.isEmpty()) ? Double.parseDouble(giaDenStr) : null;
        Integer tang = (tangStr != null && !tangStr.isEmpty()) ? Integer.parseInt(tangStr) : null;

        try {
            List<MatBang> list = matBangService.search(loaiMB, giaTu, giaDen, tang);
            req.setAttribute("matBangList", list);
            req.getRequestDispatcher("/list.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "Lỗi tìm kiếm: " + e.getMessage());
            req.getRequestDispatcher("/list.jsp").forward(req, resp);
        }
    }
}