package com.example.eventsystemvalidation.Controller;

import com.example.eventsystemvalidation.ApiResponse.ApiResponse;
import com.example.eventsystemvalidation.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@RestController
@RequestMapping("/api/v1/event")
public class EventController {

        ArrayList<Event> events=new ArrayList<>();

        @GetMapping("/get")
        public ArrayList<Event> getStudents(){
            return events;

        }

        @PostMapping("/add")
        public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors) {
            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.badRequest().body(new ApiResponse(message));
            }
            events.add(event);
            return ResponseEntity.status(200).body(new ApiResponse("Event has been added "));


        }

        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateEvent(@PathVariable String id, @RequestBody @Valid Event event, Errors errors) {
            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.badRequest().body(new ApiResponse(message));
            }

            for (int i = 0; i < events.size(); i++) {
                if (events.get(i).getId().equals(id)) {
                    events.set(i, event);
                    return ResponseEntity.status(200).body(new ApiResponse("Event has been updated "));
                }
            }
            return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
        }


        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> deleteEvent(@PathVariable String id) {
            for (int i = 0; i < events.size(); i++) {
                if (events.get(i).getId().equals(id)) {
                    events.remove(i);
                    return ResponseEntity.status(200).body(new ApiResponse("Event has been deleted"));
                }
            }
            return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
        }

        @GetMapping("/search/{id}")
        public ResponseEntity search(@PathVariable String id ){
            for(Event e : events){
                if(e.getId().equals(id)){
                    return ResponseEntity.status(200).body(new ApiResponse("Event details: "+ e));
                }
            }
            return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
        }



        @PutMapping("/changeC/{id}/{capacity}")
        public ResponseEntity<?> changeCapacity(@PathVariable String id, @PathVariable int capacity) {
            for (Event e : events) {
                if (e.getId().equals(id)) {
                    e.setCapacity(capacity);
                    return ResponseEntity.status(200).body(new ApiResponse("Capacity has changed" ));
                }
            }
            return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
        }

}
