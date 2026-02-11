package B2;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.util.Objects;

public final /* synthetic */ class T0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f858r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f859s;

    public /* synthetic */ T0(C0033g1 g1Var, int i6) {
        this.f858r = i6;
        this.f859s = g1Var;
    }

    public final void run() {
        String str;
        switch (this.f858r) {
            case 0:
                this.f859s.N();
                return;
            case 1:
                C0082x0 x0Var = this.f859s.f1100J;
                C0088z0 z0Var = x0Var.f1381r;
                C0076v0 v0Var = z0Var.f1415x;
                C0088z0.l(v0Var);
                v0Var.r();
                if (x0Var.c()) {
                    boolean b6 = x0Var.b();
                    C0033g1 g1Var = z0Var.f1394D;
                    C0047l0 l0Var = z0Var.f1413v;
                    if (b6) {
                        C0088z0.j(l0Var);
                        l0Var.f1218O.l((String) null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1);
                        C0088z0.k(g1Var);
                        g1Var.y("auto", "_cmpx", bundle);
                    } else {
                        C0088z0.j(l0Var);
                        C0044k0 k0Var = l0Var.f1218O;
                        String k5 = k0Var.k();
                        if (TextUtils.isEmpty(k5)) {
                            Z z3 = z0Var.f1414w;
                            C0088z0.l(z3);
                            z3.f911y.f("Cache still valid but referrer not found");
                        } else {
                            long a6 = l0Var.f1219P.a() / 3600000;
                            Uri parse = Uri.parse(k5);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(parse.getPath(), bundle2);
                            for (String next : parse.getQueryParameterNames()) {
                                bundle2.putString(next, parse.getQueryParameter(next));
                            }
                            ((Bundle) pair.second).putLong("_cc", (a6 - 1) * 3600000);
                            Object obj = pair.first;
                            if (obj == null) {
                                str = "app";
                            } else {
                                str = (String) obj;
                            }
                            C0088z0.k(g1Var);
                            g1Var.y(str, "_cmp", (Bundle) pair.second);
                        }
                        k0Var.l((String) null);
                    }
                    C0088z0.j(l0Var);
                    l0Var.f1219P.b(0);
                    return;
                }
                return;
            case 2:
                C0033g1 g1Var2 = this.f859s;
                g1Var2.r();
                C0088z0 z0Var2 = (C0088z0) g1Var2.f768s;
                C0047l0 l0Var2 = z0Var2.f1413v;
                C0088z0.j(l0Var2);
                boolean c2 = l0Var2.f1215L.c();
                Z z6 = z0Var2.f1414w;
                if (!c2) {
                    C0047l0 l0Var3 = z0Var2.f1413v;
                    C0088z0.j(l0Var3);
                    C0038i0 i0Var = l0Var3.f1216M;
                    long a7 = i0Var.a();
                    i0Var.b(1 + a7);
                    if (a7 >= 5) {
                        C0088z0.l(z6);
                        z6.f902A.f("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        l0Var3.f1215L.d(true);
                        return;
                    }
                    if (g1Var2.f1102L == null) {
                        g1Var2.f1102L = new U0(g1Var2, z0Var2, 3);
                    }
                    g1Var2.f1102L.b(0);
                    return;
                }
                C0088z0.l(z6);
                z6.E.f("Deferred Deep Link already retrieved. Not fetching again.");
                return;
            default:
                this.f859s.N();
                return;
        }
    }

    public T0(C0033g1 g1Var) {
        this.f858r = 1;
        Objects.requireNonNull(g1Var);
        this.f859s = g1Var;
    }
}
