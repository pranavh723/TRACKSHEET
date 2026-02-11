package io.flutter.plugins.firebase.firestore.streamhandler;

import B2.V0;
import N3.C0240m;
import N3.C0243p;
import N3.C0244q;
import N3.J;
import N3.O;
import N3.P;
import N3.X;
import N3.r;
import Q3.C0370h;
import X3.l;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.utils.ExceptionConverter;
import io.flutter.plugins.firebase.firestore.utils.PigeonParser;

public class DocumentSnapshotsStreamHandler implements EventChannel.StreamHandler {
    C0243p documentReference;
    FirebaseFirestore firestore;
    P listenerRegistration;
    X metadataChanges;
    C0244q serverTimestampBehavior;
    O source;

    public DocumentSnapshotsStreamHandler(FirebaseFirestore firebaseFirestore, C0243p pVar, Boolean bool, C0244q qVar, O o6) {
        X x6;
        this.firestore = firebaseFirestore;
        this.documentReference = pVar;
        if (bool.booleanValue()) {
            x6 = X.f3467s;
        } else {
            x6 = X.f3466r;
        }
        this.metadataChanges = x6;
        this.serverTimestampBehavior = qVar;
        this.source = o6;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onListen$0(EventChannel.EventSink eventSink, r rVar, J j) {
        if (j != null) {
            eventSink.error(FlutterFirebaseFirestorePlugin.DEFAULT_ERROR_CODE, j.getMessage(), ExceptionConverter.createDetails(j));
            eventSink.endOfStream();
            onCancel((Object) null);
            return;
        }
        eventSink.success(PigeonParser.toPigeonDocumentSnapshot(rVar, this.serverTimestampBehavior).toList());
    }

    public void onCancel(Object obj) {
        P p6 = this.listenerRegistration;
        if (p6 != null) {
            p6.remove();
            this.listenerRegistration = null;
        }
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        boolean z3;
        V0 v02 = l.f6732a;
        X x6 = this.metadataChanges;
        Y0.P.d("metadataChanges must not be null.", x6);
        O o6 = this.source;
        Y0.P.d("listen source must not be null.", o6);
        C0243p pVar = this.documentReference;
        C0240m mVar = new C0240m(2, this, eventSink);
        pVar.getClass();
        C0370h hVar = new C0370h();
        X x7 = X.f3467s;
        boolean z6 = true;
        if (x6 == x7) {
            z3 = true;
        } else {
            z3 = false;
        }
        hVar.f5215a = z3;
        if (x6 != x7) {
            z6 = false;
        }
        hVar.f5216b = z6;
        hVar.f5217c = false;
        hVar.f5218d = o6;
        this.listenerRegistration = pVar.a(v02, hVar, mVar);
    }
}
