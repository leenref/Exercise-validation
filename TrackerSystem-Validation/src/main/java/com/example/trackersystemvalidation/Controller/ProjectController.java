package com.example.trackersystemvalidation.Controller;

import com.example.trackersystemvalidation.ApiResponse.ApiResponse;
import com.example.trackersystemvalidation.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projects=new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Project> getStudents(){
        return projects;

    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Project project, Errors errors){
       if(errors.hasErrors()){
           String message = errors.getFieldError().getDefaultMessage();
           return ResponseEntity.status(400).body(new ApiResponse(message));
       }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("project has been added"));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Project project, Errors errors){
       if(errors.hasErrors()){
           String message = errors.getFieldError().getDefaultMessage();
           return  ResponseEntity.status(400).body(new ApiResponse(message));
       }
        for(int i=0; i< projects.size(); i++){
            if(projects.get(i).getId().equals(id)){
                projects.set(i, project);
                return ResponseEntity.status(200).body(new ApiResponse( "project has been updated"));

            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found."));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        for(int i=0; i< projects.size(); i++){
            if(projects.get(i).getId().equals(id)){
                projects.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Project has been deleted"));
            }
        }

        return ResponseEntity.status(404).body(new ApiResponse("Project not found"));

    }


    @PutMapping("/changeS/{id}/{statues}")
    public ResponseEntity<?> changeStatues(@PathVariable String id, @PathVariable String statues) {
        for (Project project : projects) {
            if (project.getId().equals(id)) {
                if (project.getStatus().equalsIgnoreCase(statues)) {
                    return ResponseEntity.status(400).body(new ApiResponse("Status is already set to this value."));
                } else {
                    project.setStatus(statues);
                    return ResponseEntity.status(200).body(new ApiResponse("Project status updated successfully."));
                }
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found."));
    }


    @GetMapping("/search/{title}")
    public ResponseEntity<?> search(@PathVariable String title){
        for(Project p : projects){
            if(p.getTitle().equals(title)){
                return ResponseEntity.status(200).body(new ApiResponse("Project found: " + p));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found."));
    }


    @GetMapping("/AllProjects/{companyName}")
    public ResponseEntity<?> allProject(@PathVariable String companyName){
        ArrayList<Project> projectsByName = new ArrayList<>();

        for (Project p : projects) {
            if (p.getCompanyName().equals(companyName)) {
                projectsByName.add(p);
            }
        }

        if (!projectsByName.isEmpty()) {
            return ResponseEntity.status(200).body( projectsByName);
        } else {
            return ResponseEntity.status(404).body(new ApiResponse("No projects found for this company."));
        }
    }

}
