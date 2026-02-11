package x0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2923m;
import x5.C2929t;

public final class x extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f22593r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2923m f22594s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x(C0686c cVar, C2923m mVar) {
        super(2, cVar);
        this.f22594s = mVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new x(cVar, this.f22594s);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f22593r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f22593r = 1;
            Object c02 = this.f22594s.c0(this);
            if (c02 == aVar) {
                return aVar;
            }
            return c02;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
