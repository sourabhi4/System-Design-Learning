package com.manage.parking.strategyDesign;

import org.springframework.stereotype.Service;

@Service
public class MergeSort implements Sorting{
    @Override
    public String sort() {
        return "This is Merge Sort Strategy";
    }

    @Override
    public SortType getSorting() {
        return SortType.MERGE;
    }
}
