package T;

import c5.C0686c;
import e5.C2250c;

/* renamed from: T.s  reason: case insensitive filesystem */
public final class C0419s extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f5853r;

    /* renamed from: s  reason: collision with root package name */
    public int f5854s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0420t f5855t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0419s(C0420t tVar, C0686c cVar) {
        super(cVar);
        this.f5855t = tVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.f5853r = obj;
        this.f5854s |= Integer.MIN_VALUE;
        return this.f5855t.emit((Object) null, this);
    }
}
