package S3;

import A.j;
import B2.C0075v;
import F3.d;
import Q3.J;
import T3.h;
import T3.n;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: S3.x  reason: case insensitive filesystem */
public final class C0401x implements W {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5643a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final j f5644b = new j(24);

    /* renamed from: c  reason: collision with root package name */
    public int f5645c;

    /* renamed from: d  reason: collision with root package name */
    public n f5646d = n.f5919s;

    /* renamed from: e  reason: collision with root package name */
    public long f5647e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final C0400w f5648f;

    public C0401x(C0400w wVar) {
        this.f5648f = wVar;
    }

    public final void a(d dVar, int i6) {
        j jVar = this.f5644b;
        jVar.getClass();
        Iterator it = dVar.iterator();
        while (true) {
            C0075v vVar = (C0075v) it;
            if (!((Iterator) vVar.f1356s).hasNext()) {
                break;
            }
            C0381c cVar = new C0381c((h) vVar.next(), i6);
            jVar.f99s = ((d) jVar.f99s).f(cVar);
            jVar.f100t = ((d) jVar.f100t).f(cVar);
        }
        D d6 = this.f5648f.j;
        Iterator it2 = dVar.iterator();
        while (true) {
            C0075v vVar2 = (C0075v) it2;
            if (((Iterator) vVar2.f1356s).hasNext()) {
                d6.r((h) vVar2.next());
            } else {
                return;
            }
        }
    }

    public final d b(int i6) {
        return this.f5644b.O(i6);
    }

    public final n c() {
        return this.f5646d;
    }

    public final void d(X x6) {
        this.f5643a.put(x6.f5562a, x6);
        int i6 = this.f5645c;
        int i7 = x6.f5563b;
        if (i7 > i6) {
            this.f5645c = i7;
        }
        long j = this.f5647e;
        long j5 = x6.f5564c;
        if (j5 > j) {
            this.f5647e = j5;
        }
    }

    public final void e(int i6) {
        this.f5644b.P(i6);
    }

    public final void f(d dVar, int i6) {
        j jVar = this.f5644b;
        jVar.getClass();
        Iterator it = dVar.iterator();
        while (true) {
            C0075v vVar = (C0075v) it;
            if (!((Iterator) vVar.f1356s).hasNext()) {
                break;
            }
            C0381c cVar = new C0381c((h) vVar.next(), i6);
            jVar.f99s = ((d) jVar.f99s).b(cVar);
            jVar.f100t = ((d) jVar.f100t).b(cVar);
        }
        D d6 = this.f5648f.j;
        Iterator it2 = dVar.iterator();
        while (true) {
            C0075v vVar2 = (C0075v) it2;
            if (((Iterator) vVar2.f1356s).hasNext()) {
                d6.h((h) vVar2.next());
            } else {
                return;
            }
        }
    }

    public final void g(X x6) {
        d(x6);
    }

    public final void h(n nVar) {
        this.f5646d = nVar;
    }

    public final X i(J j) {
        return (X) this.f5643a.get(j);
    }

    public final int j() {
        return this.f5645c;
    }
}
