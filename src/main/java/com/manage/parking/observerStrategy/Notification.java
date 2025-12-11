package com.manage.parking.observerStrategy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Notification {
    private final Map<String, SubscriberType> subscriberMap;
    public Notification(List<SubscriberType> subscriberType) {
        this.subscriberMap = subscriberType.stream().collect(
                Collectors.toMap(
                        SubscriberType::getType,
                        Function.identity()
                ));
    }

    public void NotifySub(String type, String video){
        SubscriberType subscriberType = subscriberMap.get(type);
        subscriberType.update(video);
    }
}
