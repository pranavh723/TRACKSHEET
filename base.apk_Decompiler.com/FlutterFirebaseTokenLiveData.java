package io.flutter.plugins.firebase.messaging;

import androidx.lifecycle.D;

public class FlutterFirebaseTokenLiveData extends D {
    private static FlutterFirebaseTokenLiveData instance;

    public static FlutterFirebaseTokenLiveData getInstance() {
        if (instance == null) {
            instance = new FlutterFirebaseTokenLiveData();
        }
        return instance;
    }

    public void postToken(String str) {
        postValue(str);
    }
}
