package trashOfVariables;

import java.time.Duration;

import static java.time.Duration.ofSeconds;

public class TimeoutProperties {
    public final static Duration TIMEOUT_LONG = ofSeconds(30);
    public final static Duration TIMEOUT_MIDDLE = ofSeconds(15);
    public final static Duration TIMEOUT_LOW = ofSeconds(4);
}
