package CreationalTask.provider.push.onesignal;

import CreationalTask.payload.PushPayLoad;
import CreationalTask.provider.push.PushProvider;

public class OneSignalPushProvider implements PushProvider {
    @Override
    public void sendPush(PushPayLoad payLoad) {
        System.out.println("Sending Push Notification via OneSignal with message: " + payLoad.getBody());
    }

}
