package v0;

import c5.C0686c;
import e5.C2250c;

/* renamed from: v0.E  reason: case insensitive filesystem */
public final class C2723E extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public C2724F f21918r;

    /* renamed from: s  reason: collision with root package name */
    public int[] f21919s;

    /* renamed from: t  reason: collision with root package name */
    public /* synthetic */ Object f21920t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2724F f21921u;

    /* renamed from: v  reason: collision with root package name */
    public int f21922v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2723E(C2724F f6, C0686c cVar) {
        super(cVar);
        this.f21921u = f6;
    }

    public final Object invokeSuspend(Object obj) {
        this.f21920t = obj;
        this.f21922v |= Integer.MIN_VALUE;
        return this.f21921u.emit((int[]) null, this);
    }
}
