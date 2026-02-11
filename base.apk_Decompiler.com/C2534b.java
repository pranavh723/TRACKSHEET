package o4;

import A.d;
import android.os.Build;
import n5.h;

/* renamed from: o4.b  reason: case insensitive filesystem */
public final class C2534b {

    /* renamed from: a  reason: collision with root package name */
    public final String f21002a;

    /* renamed from: b  reason: collision with root package name */
    public final C2532a f21003b;

    public C2534b(String str, C2532a aVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        h.e("appId", str);
        h.e("deviceModel", str2);
        h.e("osVersion", str3);
        this.f21002a = str;
        this.f21003b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2534b)) {
            return false;
        }
        C2534b bVar = (C2534b) obj;
        if (!h.a(this.f21002a, bVar.f21002a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!h.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        if (h.a(str2, str2) && this.f21003b.equals(bVar.f21003b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int f6 = d.f((((Build.MODEL.hashCode() + (this.f21002a.hashCode() * 31)) * 31) + 47595001) * 31, Build.VERSION.RELEASE, 31);
        return this.f21003b.hashCode() + ((C2509C.LOG_ENVIRONMENT_PROD.hashCode() + f6) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f21002a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=2.1.2, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + C2509C.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.f21003b + ')';
    }
}
