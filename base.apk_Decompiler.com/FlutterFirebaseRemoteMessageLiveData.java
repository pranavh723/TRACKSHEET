package io.flutter.plugins.firebase.messaging;

import androidx.lifecycle.D;
import com.google.firebase.messaging.t;

public class FlutterFirebaseRemoteMessageLiveData extends D {
    private static FlutterFirebaseRemoteMessageLiveData instance;

    public static FlutterFirebaseRemoteMessageLiveData getInstance() {
        if (instance == null) {
            instance = new FlutterFirebaseRemoteMessageLiveData();
        }
        return instance;
    }

    public void postRemoteMessage(t tVar) {
        postValue(tVar);
    }
}
