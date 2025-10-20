package com.lab.framework.task19;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class CollectionInjectorService {
    private final List<DataProcessor> processors;
    private final Map<String, DataProcessor> processorMap;

    public CollectionInjectorService(List<DataProcessor> processors, Map<String, DataProcessor> processorMap) {
        this.processors = processors;
        this.processorMap = processorMap;
    }

    public void demonstrateCollections() {
        System.out.println("Внедрен список (List) процессоров:");
        processors.forEach(p -> System.out.println("- " + p.process()));

        System.out.println("\nВнедрена карта (Map) процессоров:");
        processorMap.forEach((name, p) -> System.out.println("- " + name + ": " + p.process()));
    }
}