package com.theeverafter.listener;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

// Listens on the "rsvp-notifications" queue (the Consumer side of JMS). Nothing sends to this queue
// yet - the Producer side, wired into GuestService's RSVP flow, isn't built yet.
@Component
public class RsvpNotificationListener {

    // Runs automatically whenever a message arrives on the queue.
    @JmsListener(destination = "rsvp-notifications")
    public void onRsvpConfirmed(String guestName) {
        System.out.println("RSVP notification received - " + guestName + " confirmed attendance.");
    }
}
