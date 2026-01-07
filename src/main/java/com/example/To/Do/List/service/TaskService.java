package com.example.To.Do.List.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.To.Do.List.DTo.ResponseStructure;
import com.example.To.Do.List.entity.Task;
import com.example.To.Do.List.exception.TaskAlreadyPresentException;
import com.example.To.Do.List.exception.TaskNotFoundException;
import com.example.To.Do.List.repository.TaskRepository;

@Service
public class TaskService {
	
	@Autowired
	private TaskRepository taskrepository;
	
	 public ResponseEntity<ResponseStructure<Task>> addTask(Task task){
		 
		Optional<Task>  addtask = taskrepository.findByTitle(task.getTitle());
		
		if(addtask.isPresent()) {
			throw new TaskAlreadyPresentException();
		}
			Task saveTask = taskrepository.save(task);
			
			ResponseStructure<Task> rs = new ResponseStructure<Task>();
			
			rs.setMessage("Task Added Successfully");
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setData(saveTask);
			
			System.out.println("Task is added Successfully");
			
			
			return new ResponseEntity<ResponseStructure<Task>>(rs,HttpStatus.OK);
		
	 }

	 public ResponseEntity<ResponseStructure<Task>> findTask(int id) {
		 Optional<Task> foundTask= taskrepository.findById(id);
		 
		ResponseStructure<Task> rs = new ResponseStructure<Task>();
		if(!foundTask.isPresent()) {
			throw new TaskNotFoundException();
		}
		
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Task Found SuccessFully");
			rs.setData(foundTask.get());
			System.out.println("Task Fetched Successfully");
			return new ResponseEntity<>(rs,HttpStatus.OK);
	 }

	 public void deleteTask(int id) {
		 Optional<Task> foundTask= taskrepository.findById(id);
		 
			if(!foundTask.isPresent()) {
				throw new TaskNotFoundException();
			}
				
				ResponseStructure<Task> rs = new ResponseStructure<Task>();
				
				rs.setMessage("Task Deleted Successfully");
				rs.setStatusCode(HttpStatus.OK.value());
				rs.setData(foundTask.get());
				System.out.println("task deleted Successfully");
				taskrepository.deleteById(id);
		 }

	 public ResponseEntity<ResponseStructure<Task>> updateTask(int id, Task updateTask) {
		Optional<Task>  foundTask= taskrepository.findById(id);
		
		if(!foundTask.isPresent()) {
			throw new TaskNotFoundException();
		}
		Task task =foundTask.get();
		task.setTitle(updateTask.getTitle());
		task.setCompleted(updateTask.isCompleted());
		taskrepository.save(task);
		System.out.println("task Updated Successfully");
		
		ResponseStructure<Task> rs = new ResponseStructure<Task>();
		rs.setMessage("Task Updated Successfully");
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setData(foundTask.get());
		
		return new ResponseEntity<>(rs,HttpStatus.OK);
	 }

	 public ResponseEntity<ResponseStructure<List<Task>>> getAllTasks() {
		 List<Task> tasks = taskrepository.findAll();
		 ResponseStructure<List<Task>> rs = new ResponseStructure<>();
		 rs.setMessage("All Tasks are fetched Successfully");
		 rs.setData(tasks);
		 rs.setStatusCode(HttpStatus.OK.value());
		 
		 return new ResponseEntity<>(rs,HttpStatus.OK);
		
	 }

	 public ResponseEntity<ResponseStructure<List<Task>>> getCompletedTasks(boolean completed) {
		 
		 List<Task> tasks = taskrepository.findByCompleted(completed);
		 
		 ResponseStructure<List<Task>> rs = new ResponseStructure<>();
		 rs.setStatusCode(HttpStatus.OK.value());
		 rs.setMessage(completed ? "Completed task founded":"Uncompleted tasks Founded");
		 rs.setData(tasks);
		 
		 return new ResponseEntity<>(rs,HttpStatus.OK);
		 
		 
	
	 }
	 
	

	

	 
	 }



	 
