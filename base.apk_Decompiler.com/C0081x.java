package B2;

import android.os.Parcel;
import android.os.Parcelable;
import i2.y;
import j2.C2371a;
import n.C2477s;

/* renamed from: B2.x  reason: case insensitive filesystem */
public final class C0081x extends C2371a {
    public static final Parcelable.Creator<C0081x> CREATOR = new C0025e(4);

    /* renamed from: r  reason: collision with root package name */
    public final String f1377r;

    /* renamed from: s  reason: collision with root package name */
    public final C0078w f1378s;

    /* renamed from: t  reason: collision with root package name */
    public final String f1379t;

    /* renamed from: u  reason: collision with root package name */
    public final long f1380u;

    public C0081x(C0081x xVar, long j) {
        y.h(xVar);
        this.f1377r = xVar.f1377r;
        this.f1378s = xVar.f1378s;
        this.f1379t = xVar.f1379t;
        this.f1380u = j;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f1378s);
        String str = this.f1379t;
        int length = String.valueOf(str).length();
        String str2 = this.f1377r;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + valueOf.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return C2477s.h(sb, ",params=", valueOf);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        C0025e.a(this, parcel, i6);
    }

    public C0081x(String str, C0078w wVar, String str2, long j) {
        this.f1377r = str;
        this.f1378s = wVar;
        this.f1379t = str2;
        this.f1380u = j;
    }
}
