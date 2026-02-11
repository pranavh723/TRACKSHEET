package B2;

import android.os.Bundle;
import java.util.List;
import java.util.Objects;

public final class C0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f580r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f581s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f582t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ long f583u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f584v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Object f585w;

    public C0(I0 i02, String str, String str2, String str3, long j) {
        this.f581s = str;
        this.f582t = str2;
        this.f584v = str3;
        this.f583u = j;
        Objects.requireNonNull(i02);
        this.f585w = i02;
    }

    public final void run() {
        switch (this.f580r) {
            case 0:
                String str = (String) this.f582t;
                I0 i02 = (I0) this.f585w;
                String str2 = (String) this.f581s;
                if (str2 == null) {
                    Z1 z12 = i02.f761r;
                    z12.c().r();
                    String str3 = z12.f942X;
                    if (str3 == null || str3.equals(str)) {
                        z12.f942X = str;
                        z12.f941W = null;
                        return;
                    }
                    return;
                }
                C0057o1 o1Var = new C0057o1(this.f583u, (String) this.f584v, str2);
                Z1 z13 = i02.f761r;
                z13.c().r();
                String str4 = z13.f942X;
                if (str4 != null) {
                    str4.equals(str);
                }
                z13.f942X = str;
                z13.f941W = o1Var;
                return;
            case 1:
                Object obj = this.f584v;
                ((C0033g1) this.f585w).C(this.f583u, obj, (String) this.f581s, (String) this.f582t);
                return;
            default:
                C0068s1 s1Var = (C0068s1) this.f585w;
                s1Var.getClass();
                Bundle bundle = (Bundle) this.f581s;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                f2 f2Var = ((C0088z0) s1Var.f768s).f1417z;
                C0088z0.j(f2Var);
                s1Var.B((C0057o1) this.f582t, (C0057o1) this.f584v, this.f583u, true, f2Var.z("screen_view", bundle, (List) null, false));
                return;
        }
    }

    public C0(C0033g1 g1Var, String str, String str2, Object obj, long j) {
        this.f581s = str;
        this.f582t = str2;
        this.f584v = obj;
        this.f583u = j;
        Objects.requireNonNull(g1Var);
        this.f585w = g1Var;
    }

    public C0(C0068s1 s1Var, Bundle bundle, C0057o1 o1Var, C0057o1 o1Var2, long j) {
        this.f581s = bundle;
        this.f582t = o1Var;
        this.f584v = o1Var2;
        this.f583u = j;
        Objects.requireNonNull(s1Var);
        this.f585w = s1Var;
    }
}
