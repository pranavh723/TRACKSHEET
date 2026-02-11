package j1;

import N2.c;
import Y4.l;
import c1.m;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import g1.r;
import java.util.concurrent.atomic.AtomicInteger;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: j1.d  reason: case insensitive filesystem */
public final class C2370d extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f20185r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ m f20186s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ r f20187t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f20188u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ c f20189v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2370d(m mVar, r rVar, AtomicInteger atomicInteger, c cVar, C0686c cVar2) {
        super(2, cVar2);
        this.f20186s = mVar;
        this.f20187t = rVar;
        this.f20188u = atomicInteger;
        this.f20189v = cVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2370d(this.f20186s, this.f20187t, this.f20188u, this.f20189v, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2370d) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f20185r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f20185r = 1;
            obj = k.a(this.f20186s, this.f20187t, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f20188u.set(((Number) obj).intValue());
        this.f20189v.cancel(true);
        return l.f6971a;
    }
}
