package Q3;

import G2.j;
import O3.c;
import S3.A;
import S3.C0380b;
import S3.C0385g;
import S3.C0391m;
import T3.h;
import T3.k;
import T3.l;
import U3.g;
import U3.i;
import U3.m;
import X3.f;
import X3.o;
import com.google.android.gms.internal.ads.C0986cd;
import f3.n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import v.C2717e;
import w4.H0;
import x3.u0;

/* renamed from: Q3.p  reason: case insensitive filesystem */
public final /* synthetic */ class C0378p implements o {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Object f5247r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Serializable f5248s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f5249t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f5250u;

    public /* synthetic */ C0378p(Object obj, Serializable serializable, Object obj2, Object obj3) {
        this.f5247r = obj;
        this.f5248s = serializable;
        this.f5249t = obj2;
        this.f5250u = obj3;
    }

    public void a() {
        c cVar = c.f3654b;
        u uVar = (u) this.f5247r;
        uVar.getClass();
        if (((AtomicBoolean) this.f5248s).compareAndSet(false, true)) {
            j jVar = (j) this.f5249t;
            u0.l("Already fulfilled first user task", !jVar.f2110a.l(), new Object[0]);
            jVar.b(cVar);
            return;
        }
        ((f) this.f5250u).a(new C0376n(uVar, 3));
    }

    public Object get() {
        C0391m mVar = (C0391m) this.f5247r;
        HashMap F6 = mVar.f5604e.F((HashSet) this.f5248s);
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : F6.entrySet()) {
            if (C2717e.b(((k) entry.getValue()).f5911b, 1)) {
                hashSet.add((h) entry.getKey());
            }
        }
        C0986cd cdVar = mVar.f5605f;
        cdVar.getClass();
        HashMap hashMap = new HashMap();
        cdVar.j(hashMap, F6.keySet());
        HashMap c2 = cdVar.c(F6, hashMap, new HashSet());
        ArrayList arrayList = new ArrayList();
        List list = (List) this.f5249t;
        Iterator it = list.iterator();
        while (true) {
            l lVar = null;
            if (!it.hasNext()) {
                break;
            }
            U3.h hVar = (U3.h) it.next();
            k kVar = ((A) c2.get(hVar.f5988a)).f5489a;
            for (g gVar : hVar.f5990c) {
                H0 a6 = gVar.f5987b.a(kVar.f5914e.f(gVar.f5986a));
                if (a6 != null) {
                    if (lVar == null) {
                        lVar = new l();
                    }
                    lVar.g(gVar.f5986a, a6);
                }
            }
            if (lVar != null) {
                arrayList.add(new U3.l(hVar.f5988a, lVar, l.c(lVar.b().L()), m.a(true)));
            }
        }
        i e4 = mVar.f5602c.e((n) this.f5250u, arrayList, list);
        HashMap hashMap2 = new HashMap();
        Iterator it2 = e4.b().iterator();
        while (it2.hasNext()) {
            h hVar2 = (h) it2.next();
            k kVar2 = ((A) c2.get(hVar2)).f5489a;
            U3.f a7 = e4.a(kVar2, ((A) c2.get(hVar2)).f5490b);
            if (hashSet.contains(hVar2)) {
                a7 = null;
            }
            U3.h c6 = U3.h.c(kVar2, a7);
            if (c6 != null) {
                hashMap2.put(hVar2, c6);
            }
            if (C2717e.b(kVar2.f5911b, 1)) {
                kVar2.b(T3.n.f5919s);
            }
        }
        C0380b bVar = mVar.f5603d;
        int i6 = e4.f5991a;
        bVar.d(i6, hashMap2);
        return C0385g.a(i6, c2);
    }
}
