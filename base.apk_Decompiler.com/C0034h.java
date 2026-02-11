package B2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import i2.y;
import java.lang.reflect.InvocationTargetException;
import o2.C2503b;

/* renamed from: B2.h  reason: case insensitive filesystem */
public final class C0034h extends J0 {

    /* renamed from: t  reason: collision with root package name */
    public Boolean f1114t;

    /* renamed from: u  reason: collision with root package name */
    public String f1115u;

    /* renamed from: v  reason: collision with root package name */
    public C0031g f1116v;

    /* renamed from: w  reason: collision with root package name */
    public Boolean f1117w;

    public final double A(String str, G g6) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) g6.a((Object) null)).doubleValue();
        }
        String b6 = this.f1116v.b(str, g6.f633a);
        if (TextUtils.isEmpty(b6)) {
            return ((Double) g6.a((Object) null)).doubleValue();
        }
        try {
            return ((Double) g6.a(Double.valueOf(Double.parseDouble(b6)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) g6.a((Object) null)).doubleValue();
        }
    }

    public final boolean B(String str, G g6) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) g6.a((Object) null)).booleanValue();
        }
        String b6 = this.f1116v.b(str, g6.f633a);
        if (TextUtils.isEmpty(b6)) {
            return ((Boolean) g6.a((Object) null)).booleanValue();
        }
        return ((Boolean) g6.a(Boolean.valueOf("1".equals(b6)))).booleanValue();
    }

    public final Bundle C() {
        C0088z0 z0Var = (C0088z0) this.f768s;
        try {
            Context context = z0Var.f1409r;
            Context context2 = z0Var.f1409r;
            PackageManager packageManager = context.getPackageManager();
            Z z3 = z0Var.f1414w;
            if (packageManager == null) {
                C0088z0.l(z3);
                z3.f910x.f("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo b6 = C2503b.a(context2).b(128, context2.getPackageName());
            if (b6 != null) {
                return b6.metaData;
            }
            C0088z0.l(z3);
            z3.f910x.f("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e4) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f910x.g("Failed to load metadata: Package name not found", e4);
            return null;
        }
    }

    public final Boolean D(String str) {
        y.e(str);
        Bundle C6 = C();
        if (C6 == null) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.f("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!C6.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(C6.getBoolean(str));
        }
    }

    public final boolean E() {
        ((C0088z0) this.f768s).getClass();
        Boolean D5 = D("firebase_analytics_collection_deactivated");
        if (D5 == null || !D5.booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean F() {
        Boolean D5 = D("google_analytics_automatic_screen_reporting_enabled");
        if (D5 == null || D5.booleanValue()) {
            return true;
        }
        return false;
    }

    public final M0 G(String str, boolean z3) {
        Object obj;
        y.e(str);
        Bundle C6 = C();
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (C6 == null) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f910x.f("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = C6.get(str);
        }
        M0 m02 = M0.UNINITIALIZED;
        if (obj == null) {
            return m02;
        }
        if (Boolean.TRUE.equals(obj)) {
            return M0.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return M0.DENIED;
        }
        if (z3 && "eu_consent_policy".equals(obj)) {
            return M0.POLICY;
        }
        Z z7 = z0Var.f1414w;
        C0088z0.l(z7);
        z7.f902A.g("Invalid manifest metadata for", str);
        return m02;
    }

    public final boolean s(String str) {
        return "1".equals(this.f1116v.b(str, "gaia_collection_enabled"));
    }

    public final boolean t(String str) {
        return "1".equals(this.f1116v.b(str, "measurement.event_sampling_enabled"));
    }

    public final boolean u() {
        if (this.f1114t == null) {
            Boolean D5 = D("app_measurement_lite");
            this.f1114t = D5;
            if (D5 == null) {
                this.f1114t = Boolean.FALSE;
            }
        }
        if (this.f1114t.booleanValue() || !((C0088z0) this.f768s).f1410s) {
            return true;
        }
        return false;
    }

    public final String v(String str) {
        Class<String> cls = String.class;
        C0088z0 z0Var = (C0088z0) this.f768s;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{cls, cls}).invoke((Object) null, new Object[]{str, ""});
            y.h(str2);
            return str2;
        } catch (ClassNotFoundException e4) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.g("Could not find SystemProperties class", e4);
            return "";
        } catch (NoSuchMethodException e6) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f910x.g("Could not find SystemProperties.get() method", e6);
            return "";
        } catch (IllegalAccessException e7) {
            Z z7 = z0Var.f1414w;
            C0088z0.l(z7);
            z7.f910x.g("Could not access SystemProperties.get()", e7);
            return "";
        } catch (InvocationTargetException e8) {
            Z z8 = z0Var.f1414w;
            C0088z0.l(z8);
            z8.f910x.g("SystemProperties.get() threw an exception", e8);
            return "";
        }
    }

    public final void w() {
        ((C0088z0) this.f768s).getClass();
    }

    public final String x(String str, G g6) {
        if (TextUtils.isEmpty(str)) {
            return (String) g6.a((Object) null);
        }
        return (String) g6.a(this.f1116v.b(str, g6.f633a));
    }

    public final long y(String str, G g6) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) g6.a((Object) null)).longValue();
        }
        String b6 = this.f1116v.b(str, g6.f633a);
        if (TextUtils.isEmpty(b6)) {
            return ((Long) g6.a((Object) null)).longValue();
        }
        try {
            return ((Long) g6.a(Long.valueOf(Long.parseLong(b6)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) g6.a((Object) null)).longValue();
        }
    }

    public final int z(String str, G g6) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) g6.a((Object) null)).intValue();
        }
        String b6 = this.f1116v.b(str, g6.f633a);
        if (TextUtils.isEmpty(b6)) {
            return ((Integer) g6.a((Object) null)).intValue();
        }
        try {
            return ((Integer) g6.a(Integer.valueOf(Integer.parseInt(b6)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) g6.a((Object) null)).intValue();
        }
    }
}
