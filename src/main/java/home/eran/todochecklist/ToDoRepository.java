package home.eran.todochecklist;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ToDoRepository extends JpaRepository<ToDoChecklist, Long> {

    List<ToDoChecklist> findAllByOrderByTargetDateAscPriorityDesc();
    List<ToDoChecklist> findAllByTargetDateOrderByPriorityDesc(@Param("date") LocalDate date);
    List<ToDoChecklist> findAllByDoneDateIsNull();
    List<ToDoChecklist> findAllByDoneDateIsNotNull();
}
