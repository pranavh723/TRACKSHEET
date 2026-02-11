package io.flutter.plugins.firebase.firestore.streamhandler;

import B2.V0;
import N3.C0238k;
import N3.C0240m;
import N3.C0244q;
import N3.J;
import N3.O;
import N3.P;
import N3.X;
import N3.b0;
import N3.e0;
import N3.r;
import Q3.C0370h;
import X3.l;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.utils.ExceptionConverter;
import io.flutter.plugins.firebase.firestore.utils.PigeonParser;
import java.util.ArrayList;
import java.util.Iterator;

public class QuerySnapshotsStreamHandler implements EventChannel.StreamHandler {
    P listenerRegistration;
    X metadataChanges;
    b0 query;
    C0244q serverTimestampBehavior;
    O source;

    public QuerySnapshotsStreamHandler(b0 b0Var, Boolean bool, C0244q qVar, O o6) {
        X x6;
        this.query = b0Var;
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
    public void lambda$onListen$0(EventChannel.EventSink eventSink, e0 e0Var, J j) {
        if (j != null) {
            eventSink.error(FlutterFirebaseFirestorePlugin.DEFAULT_ERROR_CODE, j.getMessage(), ExceptionConverter.createDetails(j));
            eventSink.endOfStream();
            onCancel((Object) null);
            return;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(e0Var.c().size());
        ArrayList arrayList3 = new ArrayList(e0Var.b().size());
        Iterator it = e0Var.c().iterator();
        while (it.hasNext()) {
            arrayList2.add(PigeonParser.toPigeonDocumentSnapshot((r) it.next(), this.serverTimestampBehavior).toList());
        }
        for (C0238k pigeonDocumentChange : e0Var.b()) {
            arrayList3.add(PigeonParser.toPigeonDocumentChange(pigeonDocumentChange, this.serverTimestampBehavior).toList());
        }
        arrayList.add(arrayList2);
        arrayList.add(arrayList3);
        arrayList.add(PigeonParser.toPigeonSnapshotMetadata(e0Var.f3485w).toList());
        eventSink.success(arrayList);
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
        b0 b0Var = this.query;
        C0240m mVar = new C0240m(3, this, eventSink);
        b0Var.getClass();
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
        this.listenerRegistration = b0Var.a(v02, hVar, mVar);
    }
}
