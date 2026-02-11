package M1;

import Q1.j;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import i2.y;
import j2.C2371a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class b1 extends C2371a {
    public static final Parcelable.Creator<b1> CREATOR = new C0136e0(8);

    /* renamed from: A  reason: collision with root package name */
    public final X0 f2931A;

    /* renamed from: B  reason: collision with root package name */
    public final Location f2932B;

    /* renamed from: C  reason: collision with root package name */
    public final String f2933C;

    /* renamed from: D  reason: collision with root package name */
    public final Bundle f2934D;
    public final Bundle E;

    /* renamed from: F  reason: collision with root package name */
    public final List f2935F;

    /* renamed from: G  reason: collision with root package name */
    public final String f2936G;

    /* renamed from: H  reason: collision with root package name */
    public final String f2937H;
    public final boolean I;

    /* renamed from: J  reason: collision with root package name */
    public final N f2938J;

    /* renamed from: K  reason: collision with root package name */
    public final int f2939K;

    /* renamed from: L  reason: collision with root package name */
    public final String f2940L;

    /* renamed from: M  reason: collision with root package name */
    public final List f2941M;

    /* renamed from: N  reason: collision with root package name */
    public final int f2942N;

    /* renamed from: O  reason: collision with root package name */
    public final String f2943O;

    /* renamed from: P  reason: collision with root package name */
    public final int f2944P;

    /* renamed from: Q  reason: collision with root package name */
    public final long f2945Q;

    /* renamed from: r  reason: collision with root package name */
    public final int f2946r;

    /* renamed from: s  reason: collision with root package name */
    public final long f2947s;

    /* renamed from: t  reason: collision with root package name */
    public final Bundle f2948t;

    /* renamed from: u  reason: collision with root package name */
    public final int f2949u;

    /* renamed from: v  reason: collision with root package name */
    public final List f2950v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f2951w;

    /* renamed from: x  reason: collision with root package name */
    public final int f2952x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f2953y;

    /* renamed from: z  reason: collision with root package name */
    public final String f2954z;

    public b1(int i6, long j, Bundle bundle, int i7, List list, boolean z3, int i8, boolean z6, String str, X0 x02, Location location, String str2, Bundle bundle2, Bundle bundle3, List list2, String str3, String str4, boolean z7, N n6, int i9, String str5, List list3, int i10, String str6, int i11, long j5) {
        this.f2946r = i6;
        this.f2947s = j;
        this.f2948t = bundle == null ? new Bundle() : bundle;
        this.f2949u = i7;
        this.f2950v = list;
        this.f2951w = z3;
        this.f2952x = i8;
        this.f2953y = z6;
        this.f2954z = str;
        this.f2931A = x02;
        this.f2932B = location;
        this.f2933C = str2;
        this.f2934D = bundle2 == null ? new Bundle() : bundle2;
        this.E = bundle3;
        this.f2935F = list2;
        this.f2936G = str3;
        this.f2937H = str4;
        this.I = z7;
        this.f2938J = n6;
        this.f2939K = i9;
        this.f2940L = str5;
        this.f2941M = list3 == null ? new ArrayList() : list3;
        this.f2942N = i10;
        this.f2943O = str6;
        this.f2944P = i11;
        this.f2945Q = j5;
    }

    public final boolean b(b1 b1Var) {
        if (b1Var != null && this.f2946r == b1Var.f2946r && this.f2947s == b1Var.f2947s && j.a(this.f2948t, b1Var.f2948t) && this.f2949u == b1Var.f2949u && y.l(this.f2950v, b1Var.f2950v) && this.f2951w == b1Var.f2951w && this.f2952x == b1Var.f2952x && this.f2953y == b1Var.f2953y && y.l(this.f2954z, b1Var.f2954z) && y.l(this.f2931A, b1Var.f2931A) && y.l(this.f2932B, b1Var.f2932B) && y.l(this.f2933C, b1Var.f2933C) && j.a(this.f2934D, b1Var.f2934D) && j.a(this.E, b1Var.E) && y.l(this.f2935F, b1Var.f2935F) && y.l(this.f2936G, b1Var.f2936G) && y.l(this.f2937H, b1Var.f2937H) && this.I == b1Var.I && this.f2939K == b1Var.f2939K && y.l(this.f2940L, b1Var.f2940L) && y.l(this.f2941M, b1Var.f2941M) && this.f2942N == b1Var.f2942N && y.l(this.f2943O, b1Var.f2943O) && this.f2944P == b1Var.f2944P) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        if (!b((b1) obj) || this.f2945Q != b1Var.f2945Q) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2946r), Long.valueOf(this.f2947s), this.f2948t, Integer.valueOf(this.f2949u), this.f2950v, Boolean.valueOf(this.f2951w), Integer.valueOf(this.f2952x), Boolean.valueOf(this.f2953y), this.f2954z, this.f2931A, this.f2932B, this.f2933C, this.f2934D, this.E, this.f2935F, this.f2936G, this.f2937H, Boolean.valueOf(this.I), Integer.valueOf(this.f2939K), this.f2940L, this.f2941M, Integer.valueOf(this.f2942N), this.f2943O, Integer.valueOf(this.f2944P), Long.valueOf(this.f2945Q)});
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f2946r);
        E1.V(parcel, 2, 8);
        parcel.writeLong(this.f2947s);
        E1.G(parcel, 3, this.f2948t);
        E1.V(parcel, 4, 4);
        parcel.writeInt(this.f2949u);
        E1.N(parcel, 5, this.f2950v);
        E1.V(parcel, 6, 4);
        parcel.writeInt(this.f2951w ? 1 : 0);
        E1.V(parcel, 7, 4);
        parcel.writeInt(this.f2952x);
        E1.V(parcel, 8, 4);
        parcel.writeInt(this.f2953y ? 1 : 0);
        E1.L(parcel, 9, this.f2954z);
        E1.K(parcel, 10, this.f2931A, i6);
        E1.K(parcel, 11, this.f2932B, i6);
        E1.L(parcel, 12, this.f2933C);
        E1.G(parcel, 13, this.f2934D);
        E1.G(parcel, 14, this.E);
        E1.N(parcel, 15, this.f2935F);
        E1.L(parcel, 16, this.f2936G);
        E1.L(parcel, 17, this.f2937H);
        E1.V(parcel, 18, 4);
        parcel.writeInt(this.I ? 1 : 0);
        E1.K(parcel, 19, this.f2938J, i6);
        E1.V(parcel, 20, 4);
        parcel.writeInt(this.f2939K);
        E1.L(parcel, 21, this.f2940L);
        E1.N(parcel, 22, this.f2941M);
        E1.V(parcel, 23, 4);
        parcel.writeInt(this.f2942N);
        E1.L(parcel, 24, this.f2943O);
        E1.V(parcel, 25, 4);
        parcel.writeInt(this.f2944P);
        E1.V(parcel, 26, 8);
        parcel.writeLong(this.f2945Q);
        E1.T(parcel, R6);
    }
}
