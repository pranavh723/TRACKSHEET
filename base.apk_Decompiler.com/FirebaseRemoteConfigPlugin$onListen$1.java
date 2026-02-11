package io.flutter.plugins.firebase.firebaseremoteconfig;

import io.flutter.plugin.common.EventChannel;
import j4.C2375a;
import j4.b;
import j4.c;
import j4.g;
import java.util.ArrayList;
import n5.h;

public final class FirebaseRemoteConfigPlugin$onListen$1 implements c {
    final /* synthetic */ EventChannel.EventSink $events;
    final /* synthetic */ FirebaseRemoteConfigPlugin this$0;

    public FirebaseRemoteConfigPlugin$onListen$1(FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, EventChannel.EventSink eventSink) {
        this.this$0 = firebaseRemoteConfigPlugin;
        this.$events = eventSink;
    }

    /* access modifiers changed from: private */
    public static final void onUpdate$lambda$0(EventChannel.EventSink eventSink, ArrayList arrayList) {
        eventSink.success(arrayList);
    }

    public void onError(g gVar) {
        h.e("error", gVar);
        this.$events.error("firebase_remote_config", gVar.getMessage(), (Object) null);
    }

    public void onUpdate(b bVar) {
        h.e("configUpdate", bVar);
        this.this$0.mainThreadHandler.post(new b(1, this.$events, new ArrayList(((C2375a) bVar).f20232a)));
    }
}
