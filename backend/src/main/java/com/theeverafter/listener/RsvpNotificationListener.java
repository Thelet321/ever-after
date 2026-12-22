package com.theeverafter.listener;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class RsvpNotificationListener {

    @JmsListener(destination = "rsvp-notifications")
    public void onRsvpConfirmed(String guestName) {
        System.out.println("RSVP notification received - " + guestName + " confirmed attendance.");
    }
}
