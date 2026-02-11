package B2;

import F1.c;
import M1.C0165t0;
import com.google.android.gms.internal.ads.AE;
import com.google.android.gms.internal.ads.C0841Vb;
import com.google.android.gms.internal.ads.C1647rh;
import com.google.android.gms.internal.ads.C1701sr;
import com.google.android.gms.internal.ads.C1813vE;
import com.google.android.gms.internal.ads.C3;
import com.google.android.gms.internal.ads.KD;
import com.google.android.gms.internal.ads.MD;
import com.google.android.gms.internal.ads.Nk;
import com.google.android.gms.internal.ads.PD;
import com.google.android.gms.internal.ads.So;
import com.google.android.gms.internal.ads.Tr;
import com.google.android.gms.internal.ads.Xr;
import java.util.Objects;

/* renamed from: B2.r1  reason: case insensitive filesystem */
public final class C0065r1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1305r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ long f1306s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f1307t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f1308u;

    public C0065r1(C3 c32, String str, long j) {
        this.f1307t = str;
        this.f1306s = j;
        this.f1308u = c32;
    }

    public final void run() {
        String str = null;
        long j = this.f1306s;
        Object obj = this.f1308u;
        Object obj2 = this.f1307t;
        switch (this.f1305r) {
            case 0:
                C0068s1 s1Var = (C0068s1) obj;
                s1Var.v((C0057o1) obj2, false, j);
                s1Var.f1319w = null;
                C1 o6 = ((C0088z0) s1Var.f768s).o();
                o6.r();
                o6.s();
                o6.F(new C0058p(o6, (C0057o1) null));
                return;
            case 1:
                int i6 = So.f11890a;
                PD pd = ((MD) ((C0841Vb) obj2).f12406t).f10801r;
                AE ae = pd.I;
                C1813vE l5 = ae.l();
                ae.i(l5, 26, new C1701sr(l5, obj, j));
                if (pd.f11336a0 == obj) {
                    KD kd = new KD(2);
                    Nk nk = pd.f11316D;
                    nk.c(26, kd);
                    nk.b();
                    return;
                }
                return;
            case 2:
                C3 c32 = (C3) obj;
                c32.f9081r.a((String) obj2, j);
                c32.f9081r.b(c32.toString());
                return;
            default:
                Tr tr = (Tr) obj2;
                Xr xr = tr.f12046n;
                if (xr != null) {
                    c a6 = c.a(tr.f12038e.f2916s);
                    C0165t0 t0Var = (C0165t0) obj;
                    if (t0Var instanceof C1647rh) {
                        str = ((C1647rh) t0Var).f16267u;
                    }
                    xr.l(a6, (String) null, "pano_ts", this.f1306s, str);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ C0065r1(C0841Vb vb, Object obj, long j) {
        this.f1307t = vb;
        this.f1308u = obj;
        this.f1306s = j;
    }

    public /* synthetic */ C0065r1(Tr tr, long j, C0165t0 t0Var) {
        this.f1307t = tr;
        this.f1306s = j;
        this.f1308u = t0Var;
    }

    public C0065r1(C0068s1 s1Var, C0057o1 o1Var, long j) {
        this.f1307t = o1Var;
        this.f1306s = j;
        Objects.requireNonNull(s1Var);
        this.f1308u = s1Var;
    }
}
