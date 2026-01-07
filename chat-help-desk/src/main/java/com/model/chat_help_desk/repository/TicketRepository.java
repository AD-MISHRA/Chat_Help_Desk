package com.model.chat_help_desk.repository;

import com.model.chat_help_desk.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByEmail(String emailId);

}
