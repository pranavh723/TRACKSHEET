package io.flutter.plugins.googlemobileads;

import androidx.lifecycle.C0606n;
import androidx.lifecycle.C0610s;
import androidx.lifecycle.C0612u;
import androidx.lifecycle.K;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

final class AppStateNotifier implements C0610s, MethodChannel.MethodCallHandler, EventChannel.StreamHandler {
    private static final String EVENT_CHANNEL_NAME = "plugins.flutter.io/google_mobile_ads/app_state_event";
    private static final String METHOD_CHANNEL_NAME = "plugins.flutter.io/google_mobile_ads/app_state_method";
    private final EventChannel eventChannel;
    private EventChannel.EventSink events;
    private final MethodChannel methodChannel;

    public AppStateNotifier(BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, METHOD_CHANNEL_NAME);
        this.methodChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(this);
        EventChannel eventChannel2 = new EventChannel(binaryMessenger, EVENT_CHANNEL_NAME);
        this.eventChannel = eventChannel2;
        eventChannel2.setStreamHandler(this);
    }

    public void onCancel(Object obj) {
        this.events = null;
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.events = eventSink;
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        if (str.equals("stop")) {
            stop();
        } else if (!str.equals("start")) {
            result.notImplemented();
        } else {
            start();
        }
    }

    public void onStateChanged(C0612u uVar, C0606n nVar) {
        EventChannel.EventSink eventSink;
        EventChannel.EventSink eventSink2;
        if (nVar == C0606n.ON_START && (eventSink2 = this.events) != null) {
            eventSink2.success("foreground");
        } else if (nVar == C0606n.ON_STOP && (eventSink = this.events) != null) {
            eventSink.success("background");
        }
    }

    public void start() {
        K.f8190z.f8196w.a(this);
    }

    public void stop() {
        K.f8190z.f8196w.b(this);
    }
}
