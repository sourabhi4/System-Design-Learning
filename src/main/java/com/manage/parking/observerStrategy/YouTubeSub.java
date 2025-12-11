package com.manage.parking.observerStrategy;

import java.util.List;

public class YouTubeSub implements SubscriberType{
    private List<String> sub;
    public YouTubeSub(List<String> sub) {
        this.sub = sub;
    }
    @Override
    public void update(String video) {
        for(String sub : sub){
            System.out.println("YouTube notification sent to " + sub + " about new video: " + video);
        }
    }

    @Override
    public String getType() {
        return "Youtube";
    }

    @Override
    public void addSub(String sub) {
        this.sub.add(sub);
    }
}
