package w2;

import H2.k;
import M4.p0;
import N2.b;
import Q3.A;
import W1.l;
import Y0.V;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
import u3.C2694i;

/* renamed from: w2.k  reason: case insensitive filesystem */
public final class C2779k {

    /* renamed from: a  reason: collision with root package name */
    public final l f22220a;

    /* renamed from: b  reason: collision with root package name */
    public final p0 f22221b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference f22222c = new AtomicReference();

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference f22223d = new AtomicReference();

    public C2779k(l lVar, p0 p0Var) {
        this.f22220a = lVar;
        this.f22221b = p0Var;
    }

    public final void a(H2.l lVar, k kVar) {
        u.a();
        C2780l lVar2 = (C2780l) this.f22222c.get();
        if (lVar2 == null) {
            kVar.onConsentFormLoadFailure(new L(3, "No available form can be built.").a());
            return;
        }
        C2771c cVar = (C2771c) this.f22220a.a();
        cVar.getClass();
        C2770b bVar = cVar.f22189a;
        H b6 = H.b(new C2774f((l) bVar.f22182s, 1));
        l lVar3 = new l(22, (Object) lVar2);
        A a6 = new A(28, false);
        l lVar4 = (l) bVar.f22182s;
        H h6 = (H) bVar.f22183t;
        A a7 = a6;
        H h7 = h6;
        C2694i iVar = new C2694i(b6, new L1.k(lVar4, b6, (H) bVar.f22186w, (V) bVar.f22188y, a6, h6, 8), 13, false);
        H h8 = b6;
        H b7 = H.b(new L1.k(lVar4, (H) bVar.f22184u, h8, h7, lVar3, iVar, 7));
        if (((H) a7.f5106s) == null) {
            a7.f5106s = b7;
            ((C2777i) a7.a()).b(lVar, kVar);
            return;
        }
        throw new IllegalStateException();
    }

    public final void b() {
        C2780l lVar = (C2780l) this.f22222c.get();
        if (lVar == null) {
            Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
            return;
        }
        C2771c cVar = (C2771c) this.f22220a.a();
        cVar.getClass();
        C2770b bVar = cVar.f22189a;
        H b6 = H.b(new C2774f((l) bVar.f22182s, 1));
        l lVar2 = new l(22, (Object) lVar);
        A a6 = new A(28, false);
        l lVar3 = (l) bVar.f22182s;
        H h6 = (H) bVar.f22183t;
        A a7 = a6;
        H h7 = h6;
        C2694i iVar = new C2694i(b6, new L1.k(lVar3, b6, (H) bVar.f22186w, (V) bVar.f22188y, a6, h6, 8), 13, false);
        H h8 = b6;
        H b7 = H.b(new L1.k(lVar3, (H) bVar.f22184u, h8, h7, lVar2, iVar, 7));
        if (((H) a7.f5106s) == null) {
            a7.f5106s = b7;
            C2777i iVar2 = (C2777i) a7.a();
            iVar2.f22217l = true;
            u.f22251a.post(new b(19, this, iVar2));
            return;
        }
        throw new IllegalStateException();
    }
}
