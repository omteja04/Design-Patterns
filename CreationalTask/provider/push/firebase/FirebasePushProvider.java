package CreationalTask.provider.push.firebase;

import CreationalTask.payload.PushPayLoad;
import CreationalTask.provider.push.PushProvider;

public class FirebasePushProvider implements PushProvider {
    @Override
    public void sendPush(PushPayLoad payLoad) {
        System.out.println("Sending Push Notification via Firebase with message: " + payLoad.getBody());
    }

}
