package ru.pobegus;

import jakarta.ejb.EJB;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.pobegus.model.Transmission;
import ru.pobegus.service.TransmissionService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "transmissionServlet", value = "/transmission-servlet")
public class TransmissionServlet extends HttpServlet {

    @EJB
    TransmissionService transmissionService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        String action = req.getParameter("action");
        String id = req.getParameter("id");

        if (action != null && id != null) {
            Transmission transmission = transmissionService.findById(Long.parseLong(id));

            if (action.equals("update")) {
                req.setAttribute("transmission", transmission);

                RequestDispatcher requestDispatcher = req.getRequestDispatcher("transmission-form.jsp");
                requestDispatcher.forward(req, resp);
            }

            if (action.equals("delete")) {
                transmissionService.delete(transmission);
            }
        }

        String sort = req.getParameter("sort");
        if (sort == null) sort = "id";

        List<Transmission> list = transmissionService.getAll(sort);
        req.setAttribute("transmissionList", list);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("transmission.jsp");
        requestDispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action != null && action.equals("save")) {
            String key = req.getParameter("key");
            Transmission transmission = null;

            if (!key.isBlank()) transmission = transmissionService.findById(Long.parseLong(key));
            else transmission = new Transmission();

            transmission.setType(req.getParameter("ftype"));
            transmission.setSn(req.getParameter("fsn"));

            transmissionService.save(transmission);
        }

        doGet(req, resp);
    }
}
