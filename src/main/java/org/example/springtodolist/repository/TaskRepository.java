package org.example.springtodolist.repository;

import org.example.springtodolist.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Integer> {

    @Query("SELECT t FROM Task t WHERE t.deadline <= :deadline")
    List<Task> getTasksBeforeDeadline(@Param("deadline") Date deadline);

    @Query("""
    SELECT t FROM Task t
    WHERE t.title ILIKE %:keyword%
       OR t.description ILIKE %:keyword%
""")
    List<Task> getTasksByKeyword(@Param("keyword") String keyword);
}
