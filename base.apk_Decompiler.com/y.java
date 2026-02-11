package x0;

import Y4.l;
import c5.C0686c;
import c5.C0687d;
import c5.C0688e;
import c5.C0689f;
import c5.C0691h;
import c5.C0692i;
import d5.a;
import e5.C2254g;
import m5.p;
import n5.h;
import w4.C2801C;
import x5.C2923m;
import x5.C2929t;
import x5.C2930u;
import x5.C2931v;
import x5.C2934y;
import x5.E;

public final class y extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f22595r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2254g f22596s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y(p pVar, C0686c cVar) {
        super(2, cVar);
        this.f22596s = (C2254g) pVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [e5.g, m5.p] */
    public final C0686c create(Object obj, C0686c cVar) {
        y yVar = new y(this.f22596s, cVar);
        yVar.f22595r = obj;
        return yVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [e5.g, m5.p] */
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        C2801C.A(obj);
        C0691h e4 = ((C2929t) this.f22595r).e();
        C0687d dVar = C0687d.f8568r;
        C0689f B6 = e4.B(dVar);
        h.b(B6);
        C0688e eVar = (C0688e) B6;
        C2923m a6 = C2931v.a();
        C2930u uVar = C2930u.f23057u;
        w wVar = new w(a6, this.f22596s, (C0686c) null);
        C0691h i6 = C2931v.i(C0692i.f8569r, eVar, true);
        C0691h hVar = E.f22977a;
        if (i6 != hVar && i6.B(dVar) == null) {
            i6 = i6.r(hVar);
        }
        C2930u uVar2 = C2930u.f23054r;
        C2934y yVar = new C2934y(i6, true, 1);
        yVar.e0(uVar, yVar, wVar);
        while (!a6.K()) {
            try {
                return C2931v.t(eVar, new x((C0686c) null, a6));
            } catch (InterruptedException unused) {
            }
        }
        return a6.y();
    }
}
