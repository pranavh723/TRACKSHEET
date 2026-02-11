package A5;

import c5.C0686c;
import e5.C2250c;

/* renamed from: A5.l  reason: case insensitive filesystem */
public final class C0011l extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f390r;

    /* renamed from: s  reason: collision with root package name */
    public int f391s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0012m f392t;

    /* renamed from: u  reason: collision with root package name */
    public Object f393u;

    /* renamed from: v  reason: collision with root package name */
    public C0007h f394v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0011l(C0012m mVar, C0686c cVar) {
        super(cVar);
        this.f392t = mVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.f390r = obj;
        this.f391s |= Integer.MIN_VALUE;
        return this.f392t.collect((C0007h) null, this);
    }
}
