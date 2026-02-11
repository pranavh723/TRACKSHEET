package B2;

import J1.a;
import J1.b;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

public final class E1 extends U1 {

    /* renamed from: A  reason: collision with root package name */
    public final C0038i0 f619A;

    /* renamed from: B  reason: collision with root package name */
    public final C0038i0 f620B;

    /* renamed from: v  reason: collision with root package name */
    public final HashMap f621v = new HashMap();

    /* renamed from: w  reason: collision with root package name */
    public final C0038i0 f622w;

    /* renamed from: x  reason: collision with root package name */
    public final C0038i0 f623x;

    /* renamed from: y  reason: collision with root package name */
    public final C0038i0 f624y;

    /* renamed from: z  reason: collision with root package name */
    public final C0038i0 f625z;

    public E1(Z1 z12) {
        super(z12);
        C0047l0 l0Var = ((C0088z0) this.f768s).f1413v;
        C0088z0.j(l0Var);
        this.f622w = new C0038i0(l0Var, "last_delete_stale", 0);
        C0047l0 l0Var2 = ((C0088z0) this.f768s).f1413v;
        C0088z0.j(l0Var2);
        this.f623x = new C0038i0(l0Var2, "last_delete_stale_batch", 0);
        C0047l0 l0Var3 = ((C0088z0) this.f768s).f1413v;
        C0088z0.j(l0Var3);
        this.f624y = new C0038i0(l0Var3, "backoff", 0);
        C0047l0 l0Var4 = ((C0088z0) this.f768s).f1413v;
        C0088z0.j(l0Var4);
        this.f625z = new C0038i0(l0Var4, "last_upload", 0);
        C0047l0 l0Var5 = ((C0088z0) this.f768s).f1413v;
        C0088z0.j(l0Var5);
        this.f619A = new C0038i0(l0Var5, "last_upload_attempt", 0);
        C0047l0 l0Var6 = ((C0088z0) this.f768s).f1413v;
        C0088z0.j(l0Var6);
        this.f620B = new C0038i0(l0Var6, "midnight_offset", 0);
    }

    public final Pair v(String str) {
        D1 d12;
        a aVar;
        r();
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.f1392B.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.f621v;
        D1 d13 = (D1) hashMap.get(str);
        if (d13 == null || elapsedRealtime >= d13.f613c) {
            G g6 = H.f697b;
            C0034h hVar = z0Var.f1412u;
            long y2 = hVar.y(str, g6) + elapsedRealtime;
            try {
                aVar = b.a(z0Var.f1409r);
            } catch (PackageManager.NameNotFoundException unused) {
                if (d13 != null) {
                    try {
                        if (elapsedRealtime < d13.f613c + hVar.y(str, H.f700c)) {
                            return new Pair(d13.f611a, Boolean.valueOf(d13.f612b));
                        }
                    } catch (Exception e4) {
                        Z z3 = z0Var.f1414w;
                        C0088z0.l(z3);
                        z3.E.g("Unable to get advertising id", e4);
                        d12 = new D1(y2, "", false);
                    }
                }
                aVar = null;
            }
            if (aVar == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = aVar.f2485a;
            boolean z6 = aVar.f2486b;
            if (str2 != null) {
                d12 = new D1(y2, str2, z6);
            } else {
                d12 = new D1(y2, "", z6);
            }
            hashMap.put(str, d12);
            return new Pair(d12.f611a, Boolean.valueOf(d12.f612b));
        }
        return new Pair(d13.f611a, Boolean.valueOf(d13.f612b));
    }

    public final String w(String str, boolean z3) {
        String str2;
        r();
        if (z3) {
            str2 = (String) v(str).first;
        } else {
            str2 = "00000000-0000-0000-0000-000000000000";
        }
        MessageDigest I = f2.I();
        if (I == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new Object[]{new BigInteger(1, I.digest(str2.getBytes()))});
    }

    public final void u() {
    }
}
