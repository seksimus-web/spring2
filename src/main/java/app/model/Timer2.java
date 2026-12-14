package app.model;

import org.springframework.stereotype.Component;

@Component
public class Timer2 {

    private Long nanoTime = System.nanoTime();

    public Long getTime2() {
        return nanoTime;
    }
}
