package com.manage.parking.observerStrategy;

public interface SubscriberType {
    void update(String video);
    String getType();
    void addSub(String sub);
}
