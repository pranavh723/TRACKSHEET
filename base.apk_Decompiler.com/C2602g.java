package q2;

import G2.h;
import G2.i;
import M4.p0;
import W5.b;
import android.content.Context;
import com.google.android.gms.internal.ads.C0920b;
import java.io.Serializable;
import s0.C2633b;
import w2.I;
import w2.K;
import w2.u;
import w2.v;

/* renamed from: q2.g  reason: case insensitive filesystem */
public final class C2602g implements C2597b, C2598c, C2633b, h, I {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21212r;

    public /* synthetic */ C2602g(int i6) {
        this.f21212r = i6;
    }

    public Object a() {
        switch (this.f21212r) {
            case 9:
                return new Object();
            default:
                p0 p0Var = u.f22252b;
                v.c(p0Var);
                return new K(p0Var);
        }
    }

    public C0920b b(Context context, String str, C2597b bVar) {
        C0920b bVar2 = new C0920b();
        bVar2.f13333a = bVar.d(context, str);
        int i6 = 1;
        int e4 = bVar.e(context, str, true);
        bVar2.f13334b = e4;
        int i7 = bVar2.f13333a;
        if (i7 == 0) {
            i7 = 0;
            if (e4 == 0) {
                i6 = 0;
                bVar2.f13335c = i6;
                return bVar2;
            }
        }
        if (i7 >= e4) {
            i6 = -1;
        }
        bVar2.f13335c = i6;
        return bVar2;
    }

    public int d(Context context, String str) {
        return C2599d.a(context, str);
    }

    public int e(Context context, String str, boolean z3) {
        return C2599d.d(context, str, z3);
    }

    public i m(Object obj) {
        Void voidR = (Void) obj;
        return b.p(Boolean.TRUE);
    }

    public /* synthetic */ C2602g(int i6, Object obj) {
        this.f21212r = i6;
    }

    public void l() {
    }

    public void c(int i6, Serializable serializable) {
    }
}
