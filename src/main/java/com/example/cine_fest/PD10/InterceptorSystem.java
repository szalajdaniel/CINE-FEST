package com.example.cine_fest.PD10;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class InterceptorSystem {
    public static void main(String[] args) {
        try {
            Path jsonFile = Path.of("enemy_bases.json");
            if (!Files.exists(jsonFile)) {
                String sampleJson = """
                    [
                      {
                        "baseId": "ALPHA-01",
                        "location": "Syberia",
                        "threatLevel": 8,
                        "encrypted_hash": "x8f92ma!11"
                      },
                      {
                        "baseId": "OMEGA-99",
                        "location": "Pacyfik",
                        "threatLevel": 10,
                        "encrypted_hash": "z00021!bb"
                      }
                    ]
                    """;
                Files.writeString(jsonFile, sampleJson);
                System.out.println("[SYSTEM] Utworzono przykładowy plik enemy_bases.json\n");
            }

            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);



            List<EnemyBase> enemyBases = mapper.readValue(
                    new File(jsonFile.toString()),
                    new TypeReference<List<EnemyBase>>() {}
            );

            System.out.println("--- BAZY O KRYTYCZNYM ZAGROŻENIU (>8) ---");

            enemyBases.stream()
                    .filter(base -> base.threatLevel() > 8)
                    .map(EnemyBase::location)
                    .forEach(System.out::println);

        } catch (Exception e) {
            System.err.println("Błąd dekodowania: " + e.getMessage());
        }
    }
}
