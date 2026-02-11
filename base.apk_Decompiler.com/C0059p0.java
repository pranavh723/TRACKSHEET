package B2;

import A.j;
import com.google.android.gms.internal.measurement.C2130w2;
import com.google.android.gms.internal.measurement.O1;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: B2.p0  reason: case insensitive filesystem */
public final /* synthetic */ class C0059p0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0064r0 f1274b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f1275c;

    public /* synthetic */ C0059p0(C0064r0 r0Var, String str, int i6) {
        this.f1273a = i6;
        this.f1274b = r0Var;
        this.f1275c = str;
    }

    public final Object call() {
        switch (this.f1273a) {
            case 0:
                return new O1(new C0059p0(this.f1274b, this.f1275c, 1));
            case 1:
                C0064r0 r0Var = this.f1274b;
                C0055o oVar = r0Var.f835t.f948t;
                Z1.S(oVar);
                String str = this.f1275c;
                C0029f0 v02 = oVar.v0(str);
                HashMap hashMap = new HashMap();
                hashMap.put("platform", "android");
                hashMap.put("package_name", str);
                ((C0088z0) r0Var.f768s).f1412u.w();
                hashMap.put("gmp_version", 130000L);
                if (v02 != null) {
                    String N6 = v02.N();
                    if (N6 != null) {
                        hashMap.put("app_version", N6);
                    }
                    hashMap.put("app_version_int", Long.valueOf(v02.P()));
                    hashMap.put("dynamite_version", Long.valueOf(v02.b()));
                }
                return hashMap;
            default:
                j jVar = new j(this.f1274b, this.f1275c);
                C2130w2 w2Var = new C2130w2("internal.remoteConfig", 0);
                w2Var.f18448s.put("getValue", new O1(w2Var, jVar));
                return w2Var;
        }
    }
}
