package B2;

import android.os.Bundle;
import com.google.android.gms.internal.ads.C0841Vb;
import com.google.android.gms.internal.ads.C7;
import com.google.android.gms.internal.ads.E;
import com.google.android.gms.internal.ads.M;
import com.google.android.gms.internal.ads.N;
import com.google.android.gms.internal.ads.QG;
import com.google.android.gms.internal.ads.So;
import com.google.android.gms.internal.ads.W;

public final class J1 implements com.google.android.gms.internal.ads.J1 {

    /* renamed from: r  reason: collision with root package name */
    public long f769r;

    /* renamed from: s  reason: collision with root package name */
    public long f770s;

    /* renamed from: t  reason: collision with root package name */
    public Object f771t;

    /* renamed from: u  reason: collision with root package name */
    public Object f772u;

    public J1(String str, byte[] bArr, long j, long j5) {
        this.f771t = str;
        this.f772u = bArr;
        this.f769r = j;
        this.f770s = j5;
    }

    public boolean a(boolean z3, boolean z6, long j) {
        K1 k12 = (K1) this.f772u;
        k12.r();
        k12.s();
        C0088z0 z0Var = (C0088z0) k12.f768s;
        if (z0Var.b()) {
            C0047l0 l0Var = z0Var.f1413v;
            C0088z0.j(l0Var);
            z0Var.f1392B.getClass();
            l0Var.f1212H.b(System.currentTimeMillis());
        }
        long j5 = j - this.f769r;
        Z z7 = z0Var.f1414w;
        if (z3 || j5 >= 1000) {
            if (!z6) {
                j5 = j - this.f770s;
                this.f770s = j;
            }
            C0088z0.l(z7);
            z7.f906F.g("Recording user engagement, ms", Long.valueOf(j5));
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j5);
            C0068s1 s1Var = z0Var.f1393C;
            C0088z0.k(s1Var);
            f2.h0(s1Var.x(!z0Var.f1412u.F()), bundle, true);
            if (!z6) {
                C0033g1 g1Var = z0Var.f1394D;
                C0088z0.k(g1Var);
                g1Var.y("auto", "_e", bundle);
            }
            this.f769r = j;
            I1 i12 = (I1) this.f771t;
            i12.c();
            i12.b(((Long) H.f734q0.a((Object) null)).longValue());
            return true;
        }
        C0088z0.l(z7);
        z7.f906F.g("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j5));
        return false;
    }

    public W b() {
        boolean z3;
        if (this.f769r != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        return new M((N) this.f771t, this.f769r, 0);
    }

    public void d(long j) {
        long[] jArr = (long[]) ((C0841Vb) this.f772u).f12405s;
        this.f770s = jArr[So.k(jArr, j, true)];
    }

    public long h(E e4) {
        long j = this.f770s;
        if (j < 0) {
            return -1;
        }
        this.f770s = -1;
        return -(j + 2);
    }

    public J1(long j) {
        C7.k0(((QG) this.f771t) == null);
        this.f769r = j;
        this.f770s = j + 65536;
    }
}
