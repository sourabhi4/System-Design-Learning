package com.manage.parking.strategyDesign;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SortingProcessor {
    private final Map<SortType, Sorting> sortingStrategies;

    public SortingProcessor(List<Sorting> sortingStrategies) {
        this.sortingStrategies = sortingStrategies.stream()
                .collect(Collectors.toMap(
                        Sorting::getSorting,
                        strategy -> strategy
                ));
    }


    public String executeSort(SortType name){
        Sorting sortingStrategy = sortingStrategies.get(name);
        if (sortingStrategy != null) {
            System.out.println(sortingStrategy.sort());
        }
        return sortingStrategy.sort();
    }
}
