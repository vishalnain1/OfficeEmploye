package Employes.OfficeId.Controller;

import Employes.OfficeId.Model.Employe;
import Employes.OfficeId.Service.EmployeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class EmployeController {


    @Autowired
    EmployeService service;

    @GetMapping("/")
    public  String greet(HttpServletRequest request){
        return  "welocme to the project " +request.getSession().getId();
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(HttpServletRequest  request){
        return (CsrfToken) request.getAttribute("_csrf");
    }


    @GetMapping("/employe")
    public List<Employe> getEmploye(){
        return  service.getAllEmploye();
    }

    @PostMapping("/employe")
    public Employe addEmploye(@RequestBody Employe employe){
        return  service.addEmploye(employe);
    }
    @PutMapping("/employe")
    public  Employe updateEmploye(@RequestBody Employe employe){
        return  service.updateEmploye(employe);
    }

    @DeleteMapping("/employe/{id}")
    public  void deleteEmploye(@PathVariable int  id){
        service.deleteEmploye(id);
    }


}
