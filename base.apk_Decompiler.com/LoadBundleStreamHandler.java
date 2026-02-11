package io.flutter.plugins.firebase.firestore.streamhandler;

import A1.h;
import A1.l;
import G2.k;
import G2.r;
import N3.S;
import P3.f;
import Q3.C0364b;
import Q3.u;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.utils.ExceptionConverter;
import java.io.ByteArrayInputStream;
import java.util.Objects;
import s2.e;

public class LoadBundleStreamHandler implements EventChannel.StreamHandler {
    private final byte[] bundle;
    private EventChannel.EventSink eventSink;
    private final FirebaseFirestore firestore;

    public LoadBundleStreamHandler(FirebaseFirestore firebaseFirestore, byte[] bArr) {
        this.firestore = firebaseFirestore;
        this.bundle = bArr;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onListen$0(EventChannel.EventSink eventSink2, Exception exc) {
        eventSink2.error(FlutterFirebaseFirestorePlugin.DEFAULT_ERROR_CODE, exc.getMessage(), ExceptionConverter.createDetails(exc));
        onCancel((Object) null);
    }

    public void onCancel(Object obj) {
        this.eventSink.endOfStream();
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, N3.Q] */
    public void onListen(Object obj, EventChannel.EventSink eventSink2) {
        this.eventSink = eventSink2;
        FirebaseFirestore firebaseFirestore = this.firestore;
        byte[] bArr = this.bundle;
        firebaseFirestore.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        S s6 = new S();
        e eVar = firebaseFirestore.f18791k;
        synchronized (eVar) {
            eVar.S();
            u uVar = (u) eVar.f21361t;
            uVar.e();
            uVar.f5265d.a(new C0364b(uVar, new f(uVar.f5266e, byteArrayInputStream), s6, 3));
        }
        Objects.requireNonNull(eventSink2);
        h hVar = new h(26, eventSink2);
        ? obj2 = new Object();
        obj2.f3424a = k.f2111a;
        obj2.f3425b = hVar;
        synchronized (s6.f3426a) {
            s6.f3430e.add(obj2);
        }
        l lVar = new l(20, this, eventSink2);
        r rVar = s6.f3429d;
        rVar.getClass();
        rVar.d(k.f2111a, lVar);
    }
}
