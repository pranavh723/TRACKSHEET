package o4;

import T.C0410i;
import Y4.l;
import android.support.v4.media.session.b;
import android.util.Log;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import java.io.IOException;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: o4.J  reason: case insensitive filesystem */
public final class C2516J extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f20937r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2517K f20938s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f20939t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2516J(C2517K k5, String str, C0686c cVar) {
        super(2, cVar);
        this.f20938s = k5;
        this.f20939t = str;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2516J(this.f20938s, this.f20939t, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2516J) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f20937r;
        if (i6 == 0) {
            C2801C.A(obj);
            C0410i iVar = this.f20938s.f20941b;
            C2515I i7 = new C2515I(this.f20939t, (C0686c) null);
            this.f20937r = 1;
            if (b.p(iVar, i7, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                C2801C.A(obj);
            } catch (IOException e4) {
                Log.w("FirebaseSessionsRepo", "Failed to update session Id: " + e4);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return l.f6971a;
    }
}
