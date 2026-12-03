package com.Module2_Practice.Practice_Set.Controller;


import com.Module2_Practice.Practice_Set.Entity.EmployeeEntity;
import com.Module2_Practice.Practice_Set.Service.EmployeeService;
import com.Module2_Practice.Practice_Set.dto.EmployeeDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "/massage")
public class EmployeeController {


    private final EmployeeService employeeService;


    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeId(@PathVariable(name = "employeeId") Long id) {
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeId(id);
        return employeeDTO
                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
                .orElse(ResponseEntity.notFound()
                        .build());

    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployee(@RequestParam(required = false , name = "inputAge") Integer id,
                                               @RequestParam(required = false ) String sortById) {
        return ResponseEntity.ok(employeeService.getALlEmployee());
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> cretaeNewEmployee(@RequestBody EmployeeEntity inputEmployee){
        EmployeeDTO employeeDTO = employeeService.cretaeNewEmployee(inputEmployee);
        return new ResponseEntity<>(employeeDTO, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeDetails(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId) {
        return ResponseEntity.ok(employeeService.updateEmployeeDetails(employeeDTO,employeeId));
    }

    @DeleteMapping(path = "/{employeeId}")
    public ResponseEntity<Boolean>  DeleteEmployeeDetails(@PathVariable Long employeeId) {
        boolean b = employeeService.DeleteEmployeeDetails(employeeId);
        if(b) return ResponseEntity.ok(true);
        else  return ResponseEntity.notFound().build();
    }

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartualyEmployeeDetails(@RequestBody Map<String, Object> updates, @PathVariable Long employeeId) {
        EmployeeDTO employeeDTO = employeeService.updatePartualyEmployeeDetails(updates, employeeId);
        if (employeeDTO == null) ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);

    }


}
/*getEmployeeById Done
* getAllEmployee Done
* CreateNEwEmployee*/
