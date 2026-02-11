package A5;

import c5.C0686c;
import e5.C2250c;

/* renamed from: A5.d  reason: case insensitive filesystem */
public final class C0003d extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f371r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0004e f372s;

    /* renamed from: t  reason: collision with root package name */
    public int f373t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0003d(C0004e eVar, C0686c cVar) {
        super(cVar);
        this.f372s = eVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.f371r = obj;
        this.f373t |= Integer.MIN_VALUE;
        return this.f372s.emit((Object) null, this);
    }
}
