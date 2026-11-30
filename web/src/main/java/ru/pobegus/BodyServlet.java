package ru.pobegus;

import jakarta.ejb.EJB;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.pobegus.model.Body;
import ru.pobegus.service.BodyService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "bodyServlet", value = "/body-servlet")
public class BodyServlet extends HttpServlet {

    @EJB
    BodyService bodyService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        String action = req.getParameter("action");
        String id = req.getParameter("id");

        if (action != null && id != null) {
            Body body = bodyService.findById(Long.parseLong(id));

            if (action.equals("update")) {
                req.setAttribute("body", body);

                RequestDispatcher requestDispatcher = req.getRequestDispatcher("body-form.jsp");
                requestDispatcher.forward(req, resp);
            }

            if (action.equals("delete")) {
                bodyService.delete(body);
            }
        }

        String sort = req.getParameter("sort");
        if (sort == null) sort = "id";

        List<Body> list = bodyService.getAll(sort);
        req.setAttribute("bodyList", list);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("body.jsp");
        requestDispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action != null && action.equals("save")) {
            String key = req.getParameter("key");
            Body body = null;

            if (!key.isBlank()) body = bodyService.findById(Long.parseLong(key));
            else body = new Body();

            body.setType(req.getParameter("ftype"));
            body.setColor(req.getParameter("fcolor"));
            body.setDoors(req.getParameter("fdoors"));
            body.setVin(req.getParameter("fvin"));

            bodyService.save(body);
        }

        doGet(req, resp);
    }

}
