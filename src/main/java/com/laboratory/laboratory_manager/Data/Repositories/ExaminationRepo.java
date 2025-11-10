package com.laboratory.laboratory_manager.Data.Repositories;

import com.laboratory.laboratory_manager.Data.Entities.Examination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExaminationRepo extends JpaRepository<Examination, Long> {
    public Optional<Examination> findById(Long id);

    @Query("select e from Examination e where e.createdAt >= :start and e.createdAt <= :end order by e.createdAt ASC")
    public List<Examination> findByDate(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("select e from Examination e where e.clientCode = :client_code order by e.createdAt asc ")
    public List<Examination> findByClientCode(@Param("client_code") String client_code);
}
