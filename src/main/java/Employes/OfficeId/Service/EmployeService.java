package Employes.OfficeId.Service;

import Employes.OfficeId.Model.Employe;
import Employes.OfficeId.Repository.EmployeRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@Slf4j
public class EmployeService {

    @Autowired
    EmployeRepo repo;

    public List<Employe> getAllEmploye() {
        log.info("started getting ");
        return repo.findAll();
    }

    public Employe addEmploye(Employe employe) {
        log.info("started adding ");
        return  repo.save(employe);
    }

    public void deleteEmploye(int id) {
        repo.deleteById(id);
    }

    public Employe updateEmploye(Employe employe) {
        return  repo.save(employe);
    }
}
