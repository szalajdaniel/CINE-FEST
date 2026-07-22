package com.example.cine_fest.PD10;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class AgentProfile {
    public static void main(String[] args) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);


            SecretAgent agent = new SecretAgent("007", 142, true, "James Bond");

            String json = mapper.writeValueAsString(agent);

            System.out.println("--- PRZECHWYCONA TRANSMISJA ---");
            System.out.println(json);

        } catch (Exception e) {
            System.err.println("Błąd kodowania: " + e.getMessage());
        }
    }
    }

