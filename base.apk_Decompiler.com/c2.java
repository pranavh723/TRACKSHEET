package B2;

import android.os.Parcel;
import android.os.Parcelable;
import i2.y;
import j2.C2371a;

public final class c2 extends C2371a {
    public static final Parcelable.Creator<c2> CREATOR = new C0025e(9);

    /* renamed from: r  reason: collision with root package name */
    public final int f1006r;

    /* renamed from: s  reason: collision with root package name */
    public final String f1007s;

    /* renamed from: t  reason: collision with root package name */
    public final long f1008t;

    /* renamed from: u  reason: collision with root package name */
    public final Long f1009u;

    /* renamed from: v  reason: collision with root package name */
    public final String f1010v;

    /* renamed from: w  reason: collision with root package name */
    public final String f1011w;

    /* renamed from: x  reason: collision with root package name */
    public final Double f1012x;

    public c2(int i6, String str, long j, Long l5, Float f6, String str2, String str3, Double d6) {
        this.f1006r = i6;
        this.f1007s = str;
        this.f1008t = j;
        this.f1009u = l5;
        this.f1012x = i6 == 1 ? f6 != null ? Double.valueOf(f6.doubleValue()) : null : d6;
        this.f1010v = str2;
        this.f1011w = str3;
    }

    public final Object b() {
        Long l5 = this.f1009u;
        if (l5 != null) {
            return l5;
        }
        Double d6 = this.f1012x;
        if (d6 != null) {
            return d6;
        }
        String str = this.f1010v;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        C0025e.b(this, parcel);
    }

    public c2(long j, Object obj, String str, String str2) {
        y.e(str);
        this.f1006r = 2;
        this.f1007s = str;
        this.f1008t = j;
        this.f1011w = str2;
        if (obj == null) {
            this.f1009u = null;
            this.f1012x = null;
            this.f1010v = null;
        } else if (obj instanceof Long) {
            this.f1009u = (Long) obj;
            this.f1012x = null;
            this.f1010v = null;
        } else if (obj instanceof String) {
            this.f1009u = null;
            this.f1012x = null;
            this.f1010v = (String) obj;
        } else if (obj instanceof Double) {
            this.f1009u = null;
            this.f1012x = (Double) obj;
            this.f1010v = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c2(B2.d2 r7) {
        /*
            r6 = this;
            java.lang.String r4 = r7.f1021c
            java.lang.Object r3 = r7.f1023e
            java.lang.String r5 = r7.f1020b
            long r1 = r7.f1022d
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.c2.<init>(B2.d2):void");
    }
}
