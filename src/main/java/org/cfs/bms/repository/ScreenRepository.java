package org.cfs.bms.repository;

import org.cfs.bms.model.Booking;
import org.cfs.bms.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ScreenRepository extends JpaRepository<Screen,Long> {

    List<Screen> findByTheaterId(Long theaterId);


}
