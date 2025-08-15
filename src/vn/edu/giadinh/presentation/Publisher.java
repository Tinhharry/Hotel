package vn.edu.giadinh.presentation;

import vn.edu.giadinh.presentation.Subscriber;

import java.util.ArrayList;
import java.util.List;

public abstract class Publisher {
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void addSubscriber(Subscriber s) {
        subscribers.add(s);
    }
    public void removeSubscriber(Subscriber s) {
		subscribers.remove(s);
	}

    public void notifySubscribers() {
        for (Subscriber s : subscribers) {
            s.update();
        }
    }
}
