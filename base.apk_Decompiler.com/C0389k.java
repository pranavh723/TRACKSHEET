package S3;

import A.j;
import A3.a;
import B2.C0075v;
import F3.d;
import Q2.o;
import T3.h;
import T3.n;
import W3.w;
import X3.q;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import x3.u0;

/* renamed from: S3.k  reason: case insensitive filesystem */
public final /* synthetic */ class C0389k implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f5591r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0391m f5592s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ ArrayList f5593t;

    public /* synthetic */ C0389k(C0391m mVar, ArrayList arrayList, int i6) {
        this.f5591r = i6;
        this.f5592s = mVar;
        this.f5593t = arrayList;
    }

    public final void run() {
        boolean z3;
        ArrayList arrayList = this.f5593t;
        C0391m mVar = this.f5592s;
        switch (this.f5591r) {
            case 0:
                Collection x6 = mVar.f5601b.x();
                a aVar = T3.a.f5885f;
                C0384f fVar = mVar.f5601b;
                Objects.requireNonNull(fVar);
                C0386h hVar = new C0386h(fVar, 0);
                C0384f fVar2 = mVar.f5601b;
                Objects.requireNonNull(fVar2);
                C0386h hVar2 = new C0386h(fVar2, 1);
                o oVar = q.f6745a;
                ArrayList arrayList2 = new ArrayList(x6);
                Collections.sort(arrayList2, aVar);
                ArrayList arrayList3 = new ArrayList(arrayList);
                Collections.sort(arrayList3, aVar);
                q.g(arrayList2.iterator(), arrayList3.iterator(), aVar, hVar, hVar2);
                return;
            default:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0392n nVar = (C0392n) it.next();
                    int i6 = nVar.f5612a;
                    d dVar = nVar.f5614c;
                    j jVar = mVar.f5607h;
                    jVar.getClass();
                    Iterator it2 = dVar.iterator();
                    while (true) {
                        C0075v vVar = (C0075v) it2;
                        if (((Iterator) vVar.f1356s).hasNext()) {
                            C0381c cVar = new C0381c((h) vVar.next(), i6);
                            jVar.f99s = ((d) jVar.f99s).b(cVar);
                            jVar.f100t = ((d) jVar.f100t).b(cVar);
                        } else {
                            d dVar2 = nVar.f5615d;
                            Iterator it3 = dVar2.iterator();
                            while (true) {
                                C0075v vVar2 = (C0075v) it3;
                                if (((Iterator) vVar2.f1356s).hasNext()) {
                                    mVar.f5600a.m().r((h) vVar2.next());
                                } else {
                                    Iterator it4 = dVar2.iterator();
                                    while (true) {
                                        C0075v vVar3 = (C0075v) it4;
                                        if (((Iterator) vVar3.f1356s).hasNext()) {
                                            C0381c cVar2 = new C0381c((h) vVar3.next(), i6);
                                            jVar.f99s = ((d) jVar.f99s).f(cVar2);
                                            jVar.f100t = ((d) jVar.f100t).f(cVar2);
                                        } else if (!nVar.f5613b) {
                                            SparseArray sparseArray = mVar.f5609k;
                                            X x7 = (X) sparseArray.get(i6);
                                            if (x7 != null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            u0.l("Can't set limbo-free snapshot version for unknown target: %s", z3, Integer.valueOf(i6));
                                            n nVar2 = x7.f5566e;
                                            X x8 = new X(x7.f5562a, x7.f5563b, x7.f5564c, x7.f5565d, nVar2, nVar2, x7.f5568g, x7.f5569h);
                                            sparseArray.put(i6, x8);
                                            if (C0391m.e(x7, x8, (w) null)) {
                                                mVar.f5608i.g(x8);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return;
        }
    }
}
