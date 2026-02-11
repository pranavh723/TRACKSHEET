package S3;

import A.j;
import B2.D;
import O3.c;
import Q3.A;
import T3.g;
import X3.o;
import com.google.android.gms.internal.measurement.G1;
import com.google.protobuf.C2199k;
import com.google.protobuf.C2201l;
import java.util.HashMap;
import x3.u0;

/* renamed from: S3.w  reason: case insensitive filesystem */
public final class C0400w extends G1 {

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f5636d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f5637e;

    /* renamed from: f  reason: collision with root package name */
    public final A f5638f = new A(3);

    /* renamed from: g  reason: collision with root package name */
    public final C0401x f5639g = new C0401x(this);

    /* renamed from: h  reason: collision with root package name */
    public final C0396s f5640h = new C0396s(0);

    /* renamed from: i  reason: collision with root package name */
    public final j f5641i;
    public D j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f5642k;

    public C0400w() {
        C2199k kVar = C2201l.f19059s;
        j jVar = new j(22, false);
        jVar.f99s = g.f5902a;
        this.f5641i = jVar;
        this.f5637e = new HashMap();
    }

    public final C0379a g() {
        return this.f5640h;
    }

    public final C0380b h(c cVar) {
        HashMap hashMap = this.f5637e;
        C0397t tVar = (C0397t) hashMap.get(cVar);
        if (tVar != null) {
            return tVar;
        }
        C0397t tVar2 = new C0397t();
        hashMap.put(cVar, tVar2);
        return tVar2;
    }

    public final C0384f j(c cVar) {
        return this.f5638f;
    }

    public final y k(c cVar, C0384f fVar) {
        HashMap hashMap = this.f5636d;
        C0399v vVar = (C0399v) hashMap.get(cVar);
        if (vVar != null) {
            return vVar;
        }
        C0399v vVar2 = new C0399v(this);
        hashMap.put(cVar, vVar2);
        return vVar2;
    }

    public final z l() {
        return new D(17);
    }

    public final D m() {
        return this.j;
    }

    public final E n() {
        return this.f5641i;
    }

    public final W o() {
        return this.f5639g;
    }

    public final boolean p() {
        return this.f5642k;
    }

    public final Object v(String str, o oVar) {
        this.j.u();
        try {
            return oVar.get();
        } finally {
            this.j.o();
        }
    }

    public final void w(String str, Runnable runnable) {
        this.j.u();
        try {
            runnable.run();
        } finally {
            this.j.o();
        }
    }

    public final void x() {
        u0.l("MemoryPersistence shutdown without start", this.f5642k, new Object[0]);
        this.f5642k = false;
    }

    public final void y() {
        u0.l("MemoryPersistence double-started!", !this.f5642k, new Object[0]);
        this.f5642k = true;
    }
}
