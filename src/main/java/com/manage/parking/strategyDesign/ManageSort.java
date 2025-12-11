package com.manage.parking.strategyDesign;

import org.springframework.stereotype.Service;

@Service
public class ManageSort {
    private final SortingProcessor sortingProcessor;

    public ManageSort(SortingProcessor sortingProcessor) {
        this.sortingProcessor = sortingProcessor;

    }

    public void executeSort() {
        sortingProcessor.executeSort(SortType.MERGE);
        sortingProcessor.executeSort(SortType.QUICK);
    }
}
