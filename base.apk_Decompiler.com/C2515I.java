package o4;

import W.b;
import W.f;
import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;

/* renamed from: o4.I  reason: case insensitive filesystem */
public final class C2515I extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f20935r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f20936s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2515I(String str, C0686c cVar) {
        super(2, cVar);
        this.f20936s = str;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C2515I i6 = new C2515I(this.f20936s, cVar);
        i6.f20935r = obj;
        return i6;
    }

    public final Object invoke(Object obj, Object obj2) {
        l lVar = l.f6971a;
        ((C2515I) create((b) obj, (C0686c) obj2)).invokeSuspend(lVar);
        return lVar;
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        C2801C.A(obj);
        f fVar = C2513G.f20931a;
        ((b) this.f20935r).e(C2513G.f20931a, this.f20936s);
        return l.f6971a;
    }
}
