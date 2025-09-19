package com.innerroom.repository;

import com.innerroom.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EventRepository extends JpaRepository<Event, Long> {

    @Query(value = "SELECT * FROM event WHERE reference_id = :referenceId and status = :eventStatus", nativeQuery = true)
    Event findEventByReferenceId (String referenceId, String eventStatus);

    @Query(value = "DELETE FROM event  WHERE reference_id = :referenceId", nativeQuery = true)
    void deleteByReferenceId( String referenceId);



}
