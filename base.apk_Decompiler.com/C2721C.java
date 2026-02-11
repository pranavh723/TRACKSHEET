package v0;

import e5.C2250c;

/* renamed from: v0.C  reason: case insensitive filesystem */
public final class C2721C extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public Object f21912r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f21913s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Q f21914t;

    /* renamed from: u  reason: collision with root package name */
    public int f21915u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2721C(Q q6, C2250c cVar) {
        super(cVar);
        this.f21914t = q6;
    }

    public final Object invokeSuspend(Object obj) {
        this.f21913s = obj;
        this.f21915u |= Integer.MIN_VALUE;
        return Q.a(this.f21914t, (u) null, this);
    }
}
