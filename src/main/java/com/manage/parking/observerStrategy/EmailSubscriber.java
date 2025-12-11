package com.manage.parking.observerStrategy;

import java.util.List;

public class EmailSubscriber implements SubscriberType {
    private List<String> subs;
    public EmailSubscriber(List<String> subs) {
        this.subs = subs;
    }
    @Override
    public void update(String video) {
        for(String sub : subs){
            System.out.println("Email sent to " + sub + " about new video: " + video);
        }
    }

    @Override
    public String getType() {
        return "Email";
    }

    @Override
    public void addSub(String sub) {
        this.subs.add(sub);
    }
}
