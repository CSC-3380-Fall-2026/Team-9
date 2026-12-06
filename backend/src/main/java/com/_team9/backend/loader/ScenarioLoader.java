package com._team9.backend.loader;

import com._team9.backend.entity.Choice;
import com._team9.backend.entity.Scenario;
import com._team9.backend.repository.ScenarioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.io.InputStream;
import java.util.Objects;
//loads the scenarios and keeps yhem up to date with our database.
@Component
public class ScenarioLoader implements CommandLineRunner {

    private final ScenarioRepository scenarioRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ScenarioLoader(ScenarioRepository scenarioRepository) {
        this.scenarioRepository = scenarioRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        // Automatically find every JSON scenario file
        PathMatchingResourcePatternResolver resolver
                = new PathMatchingResourcePatternResolver();

        Resource[] files = resolver.getResources(
                "classpath*:scenarios/*.json"
        );

        for (Resource file : files) {

            try (InputStream in = file.getInputStream()) {

                Scenario scenario
                        = objectMapper.readValue(in, Scenario.class);
                for (Choice choice : scenario.getChoices()) {
                    choice.setScenario(scenario);
                }

                Optional<Scenario> existingOpt = scenarioRepository.findAll()
                        .stream()
                        .filter(existing
                                -> Objects.equals(
                                        existing.getTitle(),
                                        scenario.getTitle()
                                )
                        )
                        .findFirst();

                if (existingOpt.isPresent()) {
                    Scenario existing = existingOpt.get();
                    existing.setType(scenario.getType());
                    existing.setMessage(scenario.getMessage());

                    existing.getChoices().clear();
                    for (Choice choice : scenario.getChoices()) {
                        choice.setScenario(existing);
                        existing.getChoices().add(choice);
                    }

                    existing.getWarningSigns().clear();
                    existing.getWarningSigns().addAll(scenario.getWarningSigns());

                    existing.getHumanFactors().clear();
                    existing.getHumanFactors().addAll(scenario.getHumanFactors());

                    scenarioRepository.save(existing);

                    System.out.println("Updated scenario: " + existing.getTitle());
                } else {
                    scenarioRepository.save(scenario);

                    System.out.println("Loaded scenario: " + scenario.getTitle());
                }
            }
        }
    }
}