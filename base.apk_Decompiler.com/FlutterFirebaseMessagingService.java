package io.flutter.plugins.firebase.messaging;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.t;

public class FlutterFirebaseMessagingService extends FirebaseMessagingService {
    public void onMessageReceived(t tVar) {
    }

    public void onNewToken(String str) {
        FlutterFirebaseTokenLiveData.getInstance().postToken(str);
    }
}
