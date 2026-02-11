package v0;

import A5.s;
import c5.C0686c;
import e5.C2250c;

/* renamed from: v0.l  reason: case insensitive filesystem */
public final class C2742l extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f22033r;

    /* renamed from: s  reason: collision with root package name */
    public int f22034s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ s f22035t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2742l(s sVar, C0686c cVar) {
        super(cVar);
        this.f22035t = sVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.f22033r = obj;
        this.f22034s |= Integer.MIN_VALUE;
        return this.f22035t.emit((Object) null, this);
    }
}
