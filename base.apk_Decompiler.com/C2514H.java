package o4;

import A5.s;
import c5.C0686c;
import e5.C2250c;

/* renamed from: o4.H  reason: case insensitive filesystem */
public final class C2514H extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f20932r;

    /* renamed from: s  reason: collision with root package name */
    public int f20933s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ s f20934t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2514H(s sVar, C0686c cVar) {
        super(cVar);
        this.f20934t = sVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.f20932r = obj;
        this.f20933s |= Integer.MIN_VALUE;
        return this.f20934t.emit((Object) null, this);
    }
}
