package com.model.chat_help_desk.tools;

import com.model.chat_help_desk.entity.Ticket;
import com.model.chat_help_desk.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketDataTool {

    private TicketService ticketService;

    // create ticket tool
    @Tool(description = "This tool help to create new ticket in database.")
    public Ticket createTicketTool(@ToolParam(description = "Ticket fields required to create new ticket.") Ticket ticket) {
        return ticketService.createTicket(ticket);
    }

    // get ticket by username tool
    @Tool(description = "This tool help to get ticket by email id")
    public Ticket getTicketByUsernameTool(@ToolParam(description = "email id whose ticket is required") String emailId) {
        return ticketService.getTicketByUsername(emailId);
    }

    // create ticket tool
    @Tool(description = "This tool help to update ticket.")
    public Ticket updateTicketTool(@ToolParam(description = "new ticket details with ticket id.") Ticket ticket) {
        return ticketService.updateTicket(ticket);
    }

    @Tool(description = "This tool help to get current system time.")
    public String getCurrentTime() {
        return String.valueOf(System.currentTimeMillis());
    }

}
