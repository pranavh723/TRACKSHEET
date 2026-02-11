package f0;

import Y4.l;
import android.content.Context;
import androidx.fragment.app.C0564w;
import c5.C0686c;
import d0.C2229b;
import d5.a;
import e0.C2235a;
import e5.C2254g;
import m5.p;
import n5.h;
import w4.C2801C;
import x5.C2929t;

/* renamed from: f0.c  reason: case insensitive filesystem */
public final class C2259c extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f19382r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Context f19383s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f19384t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2235a f19385u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C2229b f19386v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2259c(Context context, String str, C2235a aVar, C2229b bVar, C0686c cVar) {
        super(2, cVar);
        this.f19383s = context;
        this.f19384t = str;
        this.f19385u = aVar;
        this.f19386v = bVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2259c(this.f19383s, this.f19384t, this.f19385u, this.f19386v, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        l lVar = l.f6971a;
        ((C2259c) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(lVar);
        return lVar;
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f19382r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f19382r = 1;
            Class<?> cls = Class.forName(this.f19384t);
            if (!C2257a.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("Provided class must implement ActionCallback.");
            }
            Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            h.c("null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback", newInstance);
            C0564w.s(newInstance);
            throw null;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return l.f6971a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
