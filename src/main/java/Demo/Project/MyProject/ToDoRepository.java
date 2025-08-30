package Demo.Project.MyProject;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import Demo.Project.MyProject.models.ToDo;

@Component
public interface ToDoRepository extends JpaRepository<ToDo,Long> {
    
}
