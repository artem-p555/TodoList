package com.todo.TodoList.TodoModel;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TodoRepository extends CrudRepository<Todo, Integer> {
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Todo t SET t.status = :status WHERE t.id = :id")
    void updateStatus(@Param("id") int id, @Param("status") boolean status);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Todo t SET t.name = :name WHERE t.id = :id")
    void updateName(@Param("id") int id, @Param("name") String name);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Todo t SET t.description = :description WHERE t.id = :id")
    void updateDescription(@Param("id") int id, @Param("description") String description);

    @Query(value = "SELECT * FROM todo WHERE user_id = :user_id", nativeQuery = true)
    List<Todo> getLinked(@Param("user_id") int user_id);
}
