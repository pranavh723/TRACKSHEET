package p0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import r0.b;
import r0.h;
import w4.C2801C;
import x5.C2929t;

/* renamed from: p0.a  reason: case insensitive filesystem */
public final class C2568a extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f21120r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2569b f21121s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ b f21122t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2568a(C2569b bVar, b bVar2, C0686c cVar) {
        super(2, cVar);
        this.f21121s = bVar;
        this.f21122t = bVar2;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2568a(this.f21121s, this.f21122t, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2568a) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f21120r;
        if (i6 == 0) {
            C2801C.A(obj);
            h hVar = this.f21121s.f21123a;
            this.f21120r = 1;
            Object c2 = hVar.c(this.f21122t, this);
            if (c2 == aVar) {
                return aVar;
            }
            return c2;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
