package A5;

import B5.u;
import c5.C0686c;
import e5.C2250c;

/* renamed from: A5.a  reason: case insensitive filesystem */
public final class C0000a extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public u f361r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f362s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ D f363t;

    /* renamed from: u  reason: collision with root package name */
    public int f364u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0000a(D d6, C0686c cVar) {
        super(cVar);
        this.f363t = d6;
    }

    public final Object invokeSuspend(Object obj) {
        this.f362s = obj;
        this.f364u |= Integer.MIN_VALUE;
        return this.f363t.collect((C0007h) null, this);
    }
}
