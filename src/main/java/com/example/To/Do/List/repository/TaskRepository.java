package com.example.To.Do.List.repository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.To.Do.List.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {
	
	Optional<Task> findByTitle(String title);
	
	List<Task> findByCompleted(boolean completed);

	
}
