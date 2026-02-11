package N3;

import F3.c;
import Q3.P;
import T3.h;
import T3.k;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.streamhandler.DocumentSnapshotsStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.QuerySnapshotsStreamHandler;
import x3.u0;

/* renamed from: N3.m  reason: case insensitive filesystem */
public final /* synthetic */ class C0240m implements C0245s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3513b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3514c;

    public /* synthetic */ C0240m(int i6, Object obj, Object obj2) {
        this.f3512a = i6;
        this.f3514c = obj;
        this.f3513b = obj2;
    }

    public final void a(Object obj, J j) {
        boolean z3;
        r rVar;
        boolean z6;
        switch (this.f3512a) {
            case 0:
                P p6 = (P) obj;
                C0243p pVar = (C0243p) this.f3514c;
                pVar.getClass();
                C0245s sVar = (C0245s) this.f3513b;
                if (j != null) {
                    sVar.a((Object) null, j);
                    return;
                }
                boolean z7 = true;
                if (p6 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u0.l("Got event without value or error set", z3, new Object[0]);
                if (p6.f5187b.f5906r.size() > 1) {
                    z7 = false;
                }
                u0.l("Too many documents returned on a document query", z7, new Object[0]);
                c cVar = p6.f5187b.f5906r;
                h hVar = pVar.f3524a;
                k kVar = (k) cVar.c(hVar);
                FirebaseFirestore firebaseFirestore = pVar.f3525b;
                boolean z8 = p6.f5190e;
                if (kVar != null) {
                    boolean z9 = z8;
                    rVar = new r(firebaseFirestore, kVar.f5910a, kVar, z9, p6.f5191f.f1992r.b(kVar.f5910a));
                } else {
                    rVar = new r(firebaseFirestore, hVar, (k) null, z8, false);
                }
                sVar.a(rVar, (J) null);
                return;
            case 1:
                P p7 = (P) obj;
                b0 b0Var = (b0) this.f3514c;
                b0Var.getClass();
                C0245s sVar2 = (C0245s) this.f3513b;
                if (j != null) {
                    sVar2.a((Object) null, j);
                    return;
                }
                if (p7 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u0.l("Got event without value or error set", z6, new Object[0]);
                sVar2.a(new e0(b0Var, p7, b0Var.f3471b), (J) null);
                return;
            case 2:
                ((DocumentSnapshotsStreamHandler) this.f3514c).lambda$onListen$0((EventChannel.EventSink) this.f3513b, (r) obj, j);
                return;
            default:
                ((QuerySnapshotsStreamHandler) this.f3514c).lambda$onListen$0((EventChannel.EventSink) this.f3513b, (e0) obj, j);
                return;
        }
    }
}
