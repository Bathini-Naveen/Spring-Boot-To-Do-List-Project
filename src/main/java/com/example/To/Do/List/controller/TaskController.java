package com.example.To.Do.List.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.To.Do.List.DTo.ResponseStructure;
import com.example.To.Do.List.entity.Task;
import com.example.To.Do.List.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class TaskController {
	
	 @Autowired
	 TaskService taskservice;
	 
	 @PostMapping("/addtask")
	 public ResponseEntity<ResponseStructure<Task>> addTask(@Valid @RequestBody Task task){

		 return taskservice.addTask(task);
	 }
	 
	 @GetMapping("/findtask/{id}")
	 public ResponseEntity<ResponseStructure<Task>> findTask(@PathVariable int id){

		 return taskservice.findTask(id);
	 }
	 
	 @PostMapping("deletetask/{id}")
	 public void deleteTask(@PathVariable int id){
		 taskservice.deleteTask(id);
	 }
	 
	 @PostMapping("updatetask/{id}")
	 public ResponseEntity<ResponseStructure<Task>> updateTask(@PathVariable int id, @RequestBody Task task){
		 return taskservice.updateTask(id,task);
	 
	 }
	 
	 @GetMapping("/tasks")
	 public ResponseEntity<ResponseStructure<List<Task>>> getAllTasks(){
		return taskservice.getAllTasks();
	 }
	 @GetMapping("/tasks/completed")
	 public ResponseEntity<ResponseStructure<List<Task>>> getCompletedTasks(){
		return taskservice.getCompletedTasks(true);
	 }
	 @GetMapping("/tasks/uncompleted")
	 public ResponseEntity<ResponseStructure<List<Task>>> getUncompletedTasks(){
		return taskservice.getCompletedTasks(false);
	 }
	 
}
