package io.flutter.plugins.firebase.firestore.streamhandler;

import A1.o;
import N3.F;
import N3.H;
import N3.P;
import Q3.C0365c;
import Q3.u;
import X3.l;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugin.common.EventChannel;
import s2.e;

public class SnapshotsInSyncStreamHandler implements EventChannel.StreamHandler {
    FirebaseFirestore firestore;
    P listenerRegistration;

    public SnapshotsInSyncStreamHandler(FirebaseFirestore firebaseFirestore) {
        this.firestore = firebaseFirestore;
    }

    public void onCancel(Object obj) {
        P p6 = this.listenerRegistration;
        if (p6 != null) {
            p6.remove();
            this.listenerRegistration = null;
        }
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        H h6;
        o oVar = new o(22, eventSink);
        FirebaseFirestore firebaseFirestore = this.firestore;
        firebaseFirestore.getClass();
        C0365c cVar = new C0365c(l.f6732a, new F(oVar));
        e eVar = firebaseFirestore.f18791k;
        synchronized (eVar) {
            eVar.S();
            u uVar = (u) eVar.f21361t;
            uVar.e();
            uVar.f5265d.a(new A1.e(7, uVar, cVar));
            h6 = new H(cVar, uVar);
        }
        this.listenerRegistration = h6;
    }
}
