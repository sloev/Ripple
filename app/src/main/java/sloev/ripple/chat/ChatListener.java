package sloev.ripple.chat;

/**
 * Created by sloev on 14/03/15.
 */
public interface ChatListener {
    public void gpsReceived(int userId, float lat, float lon);
}
