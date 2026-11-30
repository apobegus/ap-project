package ru.pobegus;

import jakarta.ejb.EJB;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.pobegus.model.Engine;
import ru.pobegus.service.EngineService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "engineServlet", value = "/engine-servlet")
public class EngineServlet extends HttpServlet {

    @EJB
    EngineService engineService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        String action = req.getParameter("action");
        String id = req.getParameter("id");

        if (action != null && id != null) {
            Engine engine = engineService.findById(Long.parseLong(id));

            if (action.equals("update")) {
                req.setAttribute("engine", engine);

                RequestDispatcher requestDispatcher = req.getRequestDispatcher("engine-form.jsp");
                requestDispatcher.forward(req, resp);
            }

            if (action.equals("delete")) {
                engineService.delete(engine);
            }
        }

        String sort = req.getParameter("sort");
        if (sort == null) sort = "id";

        List<Engine> list = engineService.getAll(sort);
        req.setAttribute("engineList", list);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("engine.jsp");
        requestDispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action != null && action.equals("save")) {
            String key = req.getParameter("key");
            Engine engine = null;

            if (!key.isBlank()) engine = engineService.findById(Long.parseLong(key));
            else engine = new Engine();

            engine.setType(req.getParameter("ftype"));
            engine.setCapacity(req.getParameter("fcapacity"));
            engine.setPower(req.getParameter("fpower"));
            engine.setSn(req.getParameter("fsn"));

            engineService.save(engine);
        }

        doGet(req, resp);
    }

}
