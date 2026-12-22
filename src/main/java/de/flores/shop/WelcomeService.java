package de.flores.shop;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WelcomeService {

    public String getWelcomeMessage() {
        return "Willkommen im Blumensamen-Shop der Flores GmbH!";
    }
}

