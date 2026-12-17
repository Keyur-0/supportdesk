package com.supportdesk.modules.tickets.repository;

import com.supportdesk.modules.tickets.entity.Ticket;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {


}
