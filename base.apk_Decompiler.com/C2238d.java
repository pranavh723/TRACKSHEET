package e0;

import C5.d;
import Y4.l;
import android.content.BroadcastReceiver;
import android.util.Log;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;
import x5.C2931v;

/* renamed from: e0.d  reason: case insensitive filesystem */
public final class C2238d extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f19288r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ d f19289s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f19290t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2254g f19291u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2238d(d dVar, BroadcastReceiver.PendingResult pendingResult, p pVar, C0686c cVar) {
        super(2, cVar);
        this.f19289s = dVar;
        this.f19290t = pendingResult;
        this.f19291u = (C2254g) pVar;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [e5.g, m5.p] */
    public final C0686c create(Object obj, C0686c cVar) {
        return new C2238d(this.f19289s, this.f19290t, this.f19291u, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2238d) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [e5.g, m5.p] */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = a.f19221r;
        int i6 = this.f19288r;
        d dVar = this.f19289s;
        BroadcastReceiver.PendingResult pendingResult = this.f19290t;
        if (i6 == 0) {
            C2801C.A(obj);
            C2237c cVar = new C2237c(this.f19291u, (C0686c) null);
            this.f19288r = 1;
            if (C2931v.f(cVar, this) == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            try {
                C2801C.A(obj);
            } catch (Throwable th) {
                C2931v.e(dVar);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            C2931v.e(dVar);
            return l.f6971a;
        } finally {
            try {
                pendingResult.finish();
            } catch (IllegalStateException e4) {
                Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", e4);
            }
        }
    }
}
