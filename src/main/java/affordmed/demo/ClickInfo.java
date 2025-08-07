package affordmed.demo;

import java.time.LocalDateTime;

public class ClickInfo {
    private LocalDateTime timestamp;
    private String referrer;
    private String geo;

    public ClickInfo(LocalDateTime timestamp, String referrer, String geo) {
        this.timestamp = timestamp;
        this.referrer = referrer;
        this.geo = geo;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getReferrer() {
        return referrer;
    }

    public String getGeo() {
        return geo;
    }
}
