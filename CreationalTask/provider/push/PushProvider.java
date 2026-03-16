package CreationalTask.provider.push;

import CreationalTask.payload.PushPayLoad;

public interface PushProvider {
    void sendPush(PushPayLoad payload);
}
