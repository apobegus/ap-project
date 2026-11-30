package ru.pobegus;

import jakarta.ejb.EJB;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.pobegus.model.Body;
import ru.pobegus.model.Car;
import ru.pobegus.model.Engine;
import ru.pobegus.model.Transmission;
import ru.pobegus.service.BodyService;
import ru.pobegus.service.CarService;
import ru.pobegus.service.EngineService;
import ru.pobegus.service.TransmissionService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "carServlet", value = "/car-servlet")
public class CarServlet extends HttpServlet {

    @EJB
    CarService carService;

    @EJB
    BodyService bodyService;

    @EJB
    EngineService engineService;

    @EJB
    TransmissionService transmissionService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        String action = req.getParameter("action");
        String id = req.getParameter("id");

        List<Body> bodyList = bodyService.getAll("id");
        List<Engine> engineList = engineService.getAll("id");
        List<Transmission> transmissionList = transmissionService.getAll("id");

        if (action != null && id == null) {
            if (action.equals("add")) {
                req.setAttribute("bodyList", bodyList);
                req.setAttribute("engineList", engineList);
                req.setAttribute("transmissionList", transmissionList);

                RequestDispatcher requestDispatcher = req.getRequestDispatcher("car-form.jsp");
                requestDispatcher.forward(req, resp);

                System.out.println("????????????????????????????????????");
            }
        }

        if (action != null && id != null) {
            Car car = carService.findById(Long.parseLong(id));

            if (action.equals("update")) {
                req.setAttribute("car", car);
                req.setAttribute("bodyList", bodyList);
                req.setAttribute("engineList", engineList);
                req.setAttribute("transmissionList", transmissionList);


                RequestDispatcher requestDispatcher = req.getRequestDispatcher("car-form.jsp");
                requestDispatcher.forward(req, resp);
            }

            if (action.equals("delete")) {
                carService.delete(car);
            }
        }

        String sort = req.getParameter("sort");
        if (sort == null) sort = "id";

        List<Car> list = carService.getAll(sort);
        req.setAttribute("carList", list);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("car.jsp");
        requestDispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action != null && action.equals("save")) {
            String key = req.getParameter("key");
            Car car = null;

            if (!key.isBlank()) car = carService.findById(Long.parseLong(key));
            else car = new Car();

            car.setBrand(req.getParameter("fbrand"));
            car.setBody(bodyService.findById(Long.parseLong(req.getParameter("fbody"))));
            car.setEngine(engineService.findById(Long.parseLong(req.getParameter("fengine"))));
            car.setTransmission(transmissionService.findById(Long.parseLong(req.getParameter("ftransmission"))));

            carService.save(car);
        }

        doGet(req, resp);
    }

}
