package org.cfs.bms.repository;

import org.cfs.bms.model.Show;
import org.cfs.bms.model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater,Long> {

    List<Theater> findByCity(String city);




}
