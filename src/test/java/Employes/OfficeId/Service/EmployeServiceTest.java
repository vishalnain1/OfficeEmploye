package Employes.OfficeId.Service;

import Employes.OfficeId.Model.Employe;
import Employes.OfficeId.Repository.EmployeRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class EmployeServiceTest {

    @Mock
    EmployeRepo repo;
    @InjectMocks
    EmployeService service;


    @Test
    void getAllAboutEmploys(){
        Employe emp = new Employe();
        emp.setId(1);
        emp.setName("vishal");
        emp.setPost("SDE");
        emp.setCard(101);
        emp.setDescription("ok hai report");


        List<Employe> ok = List.of(emp);
        when(repo.findAll()).thenReturn(ok);

        List<Employe> result = service.getAllEmploye();

        assertEquals(1 , result.get(0).getId());
        assertEquals("vishal" , result.get(0).getName());
        verify(repo, times(1)).findAll();

     }


}