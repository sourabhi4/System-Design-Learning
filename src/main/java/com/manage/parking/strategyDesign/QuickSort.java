package com.manage.parking.strategyDesign;

import org.springframework.stereotype.Service;

@Service
public class QuickSort implements Sorting{
    @Override
    public String sort() {
        return "This is Quick Sort Strategy";
    }

    @Override
    public SortType getSorting() {
        return SortType.QUICK;
    }
}
