package Q3;

import A3.e;
import F3.d;
import G2.j;
import G2.r;
import M1.C0153n;
import M4.P;
import N3.I;
import N3.J;
import O3.c;
import P5.m;
import S3.C0388j;
import S3.C0391m;
import S3.V;
import T3.h;
import W3.D;
import W3.E;
import W3.i;
import W3.o;
import W3.q;
import W3.t;
import W5.b;
import com.google.android.gms.internal.measurement.G1;
import com.google.firebase.messaging.u;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import x3.u0;

/* renamed from: Q3.n  reason: case insensitive filesystem */
public final /* synthetic */ class C0376n implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f5239r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ u f5240s;

    public /* synthetic */ C0376n(u uVar, int i6) {
        this.f5239r = i6;
        this.f5240s = uVar;
    }

    public final void run() {
        boolean z3;
        u uVar = this.f5240s;
        switch (this.f5239r) {
            case 0:
                uVar.f5269h.b();
                return;
            case 1:
                t tVar = uVar.f5269h;
                tVar.getClass();
                m.t(1, "RemoteStore", "Shutting down", new Object[0]);
                u uVar2 = (u) tVar.f6511w;
                Runnable runnable = (Runnable) uVar2.f18910u;
                if (runnable != null) {
                    runnable.run();
                    uVar2.f18910u = null;
                }
                tVar.f6506r = false;
                tVar.a();
                e eVar = ((i) tVar.f6510v).f6463c.f6489d;
                eVar.getClass();
                Class<o> cls = o.class;
                try {
                    P p6 = (P) b.e((r) eVar.f289r);
                    p6.y();
                    try {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        if (!p6.u(1)) {
                            m.t(1, cls.getSimpleName(), "Unable to gracefully shutdown the gRPC ManagedChannel. Will attempt an immediate shutdown.", new Object[0]);
                            p6.z();
                            if (!p6.u(60)) {
                                m.t(2, cls.getSimpleName(), "Unable to forcefully shutdown the gRPC ManagedChannel.", new Object[0]);
                            }
                        }
                    } catch (InterruptedException unused) {
                        p6.z();
                        m.t(2, cls.getSimpleName(), "Interrupted while shutting down the gRPC Managed Channel", new Object[0]);
                        Thread.currentThread().interrupt();
                    }
                } catch (ExecutionException e4) {
                    m.t(2, cls.getSimpleName(), "Channel is not initialized, shutdown will just do nothing. Channel initializing run into exception: %s", e4);
                } catch (InterruptedException unused2) {
                    m.t(2, cls.getSimpleName(), "Interrupted while retrieving the gRPC Managed Channel", new Object[0]);
                    Thread.currentThread().interrupt();
                }
                ((q) tVar.f6513y).c(1);
                uVar.f5267f.x();
                V v6 = uVar.f5272l;
                if (v6 != null) {
                    v6.g();
                }
                s2.e eVar2 = uVar.f5271k;
                if (eVar2 != null) {
                    eVar2.g();
                    return;
                }
                return;
            case 2:
                t tVar2 = uVar.f5269h;
                tVar2.f6506r = false;
                tVar2.a();
                ((q) tVar2.f6513y).c(3);
                return;
            case 3:
                if (uVar.f5270i != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u0.l("SyncEngine not yet initialized", z3, new Object[0]);
                c cVar = c.f3654b;
                m.t(1, "FirestoreClient", "Credential changed. Current user: %s", null);
                I i6 = uVar.f5270i;
                boolean equals = i6.f5151l.equals(cVar);
                i6.f5151l = cVar;
                if (!equals) {
                    HashMap hashMap = i6.j;
                    for (Map.Entry value : hashMap.entrySet()) {
                        for (j a6 : (List) value.getValue()) {
                            a6.a(new J("'waitForPendingWrites' task is cancelled due to User change.", I.CANCELLED));
                        }
                    }
                    hashMap.clear();
                    C0391m mVar = i6.f5141a;
                    List k5 = mVar.f5602c.k();
                    mVar.c(cVar);
                    C0388j jVar = new C0388j(mVar, 1);
                    G1 g12 = mVar.f5600a;
                    g12.w("Start IndexManager", jVar);
                    g12.w("Start MutationQueue", new C0388j(mVar, 2));
                    List k6 = mVar.f5602c.k();
                    d dVar = h.f5904t;
                    for (List<U3.i> it : Arrays.asList(new List[]{k5, k6})) {
                        for (U3.i iVar : it) {
                            for (U3.h hVar : iVar.f5994d) {
                                dVar = dVar.b(hVar.f5988a);
                            }
                        }
                    }
                    i6.b(mVar.f5605f.e(dVar), (C0153n) null);
                }
                t tVar3 = i6.f5142b;
                if (tVar3.f6506r) {
                    m.t(1, "RemoteStore", "Restarting streams for new credential.", new Object[0]);
                    tVar3.f6506r = false;
                    tVar3.a();
                    ((q) tVar3.f6513y).c(1);
                    ((E) tVar3.f6503A).b();
                    ((D) tVar3.f6514z).b();
                    tVar3.b();
                    return;
                }
                return;
            default:
                C0391m mVar2 = uVar.f5268g;
                mVar2.getClass();
                mVar2.f5600a.w("Delete All Indexes", new C0388j(mVar2, 0));
                return;
        }
    }
}
