package o4;

import A.d;
import android.os.Build;
import java.util.ArrayList;
import n5.h;

/* renamed from: o4.a  reason: case insensitive filesystem */
public final class C2532a {

    /* renamed from: a  reason: collision with root package name */
    public final String f20995a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20996b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20997c;

    /* renamed from: d  reason: collision with root package name */
    public final C2510D f20998d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f20999e;

    public C2532a(String str, String str2, String str3, C2510D d6, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        h.e("versionName", str2);
        h.e("appBuildVersion", str3);
        h.e("deviceManufacturer", str4);
        this.f20995a = str;
        this.f20996b = str2;
        this.f20997c = str3;
        this.f20998d = d6;
        this.f20999e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2532a)) {
            return false;
        }
        C2532a aVar = (C2532a) obj;
        if (!this.f20995a.equals(aVar.f20995a) || !h.a(this.f20996b, aVar.f20996b) || !h.a(this.f20997c, aVar.f20997c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        if (h.a(str, str) && this.f20998d.equals(aVar.f20998d) && this.f20999e.equals(aVar.f20999e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int f6 = d.f(d.f(d.f(this.f20995a.hashCode() * 31, this.f20996b, 31), this.f20997c, 31), Build.MANUFACTURER, 31);
        return this.f20999e.hashCode() + ((this.f20998d.hashCode() + f6) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f20995a + ", versionName=" + this.f20996b + ", appBuildVersion=" + this.f20997c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.f20998d + ", appProcessDetails=" + this.f20999e + ')';
    }
}
