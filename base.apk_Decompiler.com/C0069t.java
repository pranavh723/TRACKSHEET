package B2;

import android.os.Bundle;
import android.text.TextUtils;
import i2.y;
import java.util.Iterator;

/* renamed from: B2.t  reason: case insensitive filesystem */
public final class C0069t {

    /* renamed from: a  reason: collision with root package name */
    public final String f1323a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1324b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1325c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1326d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1327e;

    /* renamed from: f  reason: collision with root package name */
    public final C0078w f1328f;

    public C0069t(C0088z0 z0Var, String str, String str2, String str3, long j, long j5, Bundle bundle) {
        C0078w wVar;
        y.e(str2);
        y.e(str3);
        this.f1323a = str2;
        this.f1324b = str3;
        this.f1325c = true == TextUtils.isEmpty(str) ? null : str;
        this.f1326d = j;
        this.f1327e = j5;
        if (j5 != 0 && j5 > j) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Event created with reverse previous/current timestamps. appId", Z.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            wVar = new C0078w(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    Z z6 = z0Var.f1414w;
                    C0088z0.l(z6);
                    z6.f910x.f("Param name can't be null");
                    it.remove();
                } else {
                    f2 f2Var = z0Var.f1417z;
                    C0088z0.j(f2Var);
                    Object y2 = f2Var.y(next, bundle2.get(next));
                    if (y2 == null) {
                        Z z7 = z0Var.f1414w;
                        C0088z0.l(z7);
                        z7.f902A.g("Param value can't be null", z0Var.f1391A.b(next));
                        it.remove();
                    } else {
                        f2 f2Var2 = z0Var.f1417z;
                        C0088z0.j(f2Var2);
                        f2Var2.G(bundle2, next, y2);
                    }
                }
            }
            wVar = new C0078w(bundle2);
        }
        this.f1328f = wVar;
    }

    public final C0069t a(C0088z0 z0Var, long j) {
        return new C0069t(z0Var, this.f1325c, this.f1323a, this.f1324b, this.f1326d, j, this.f1328f);
    }

    public final String toString() {
        String wVar = this.f1328f.toString();
        String str = this.f1323a;
        int length = String.valueOf(str).length();
        String str2 = this.f1324b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + wVar.length() + 1);
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(wVar);
        sb.append("}");
        return sb.toString();
    }

    public C0069t(C0088z0 z0Var, String str, String str2, String str3, long j, long j5, C0078w wVar) {
        y.e(str2);
        y.e(str3);
        y.h(wVar);
        this.f1323a = str2;
        this.f1324b = str3;
        this.f1325c = true == TextUtils.isEmpty(str) ? null : str;
        this.f1326d = j;
        this.f1327e = j5;
        if (j5 != 0 && j5 > j) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f902A.h(Z.z(str2), Z.z(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f1328f = wVar;
    }
}
