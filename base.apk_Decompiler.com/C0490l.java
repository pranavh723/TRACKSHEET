package Z0;

import Y0.A;
import d5.a;
import e5.C2254g;
import m5.r;
import w4.C2801C;
import x5.C2931v;

/* renamed from: Z0.l  reason: case insensitive filesystem */
public final class C0490l extends C2254g implements r {

    /* renamed from: r  reason: collision with root package name */
    public int f7064r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Throwable f7065s;

    /* renamed from: t  reason: collision with root package name */
    public /* synthetic */ long f7066t;

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f7064r;
        if (i6 == 0) {
            C2801C.A(obj);
            Throwable th = this.f7065s;
            long j = this.f7066t;
            A.e().d(n.f7069a, "Cannot check for unfinished work", th);
            long min = Math.min(j * ((long) 30000), n.f7070b);
            this.f7064r = 1;
            if (C2931v.g(min, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boolean.TRUE;
    }
}
