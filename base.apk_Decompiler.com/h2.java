package B2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.E1;
import i2.y;
import j2.C2371a;
import java.util.ArrayList;
import java.util.List;

public final class h2 extends C2371a {
    public static final Parcelable.Creator<h2> CREATOR = new C0025e(10);

    /* renamed from: A  reason: collision with root package name */
    public final long f1123A;

    /* renamed from: B  reason: collision with root package name */
    public final String f1124B;

    /* renamed from: C  reason: collision with root package name */
    public final long f1125C;

    /* renamed from: D  reason: collision with root package name */
    public final int f1126D;
    public final boolean E;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f1127F;

    /* renamed from: G  reason: collision with root package name */
    public final Boolean f1128G;

    /* renamed from: H  reason: collision with root package name */
    public final long f1129H;
    public final List I;

    /* renamed from: J  reason: collision with root package name */
    public final String f1130J;

    /* renamed from: K  reason: collision with root package name */
    public final String f1131K;

    /* renamed from: L  reason: collision with root package name */
    public final String f1132L;

    /* renamed from: M  reason: collision with root package name */
    public final boolean f1133M;

    /* renamed from: N  reason: collision with root package name */
    public final long f1134N;

    /* renamed from: O  reason: collision with root package name */
    public final int f1135O;

    /* renamed from: P  reason: collision with root package name */
    public final String f1136P;

    /* renamed from: Q  reason: collision with root package name */
    public final int f1137Q;

    /* renamed from: R  reason: collision with root package name */
    public final long f1138R;

    /* renamed from: S  reason: collision with root package name */
    public final String f1139S;

    /* renamed from: T  reason: collision with root package name */
    public final String f1140T;
    public final long U;

    /* renamed from: V  reason: collision with root package name */
    public final int f1141V;

    /* renamed from: r  reason: collision with root package name */
    public final String f1142r;

    /* renamed from: s  reason: collision with root package name */
    public final String f1143s;

    /* renamed from: t  reason: collision with root package name */
    public final String f1144t;

    /* renamed from: u  reason: collision with root package name */
    public final String f1145u;

    /* renamed from: v  reason: collision with root package name */
    public final long f1146v;

    /* renamed from: w  reason: collision with root package name */
    public final long f1147w;

    /* renamed from: x  reason: collision with root package name */
    public final String f1148x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f1149y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f1150z;

    public h2(String str, String str2, String str3, long j, String str4, long j5, long j6, String str5, boolean z3, boolean z6, String str6, long j7, int i6, boolean z7, boolean z8, Boolean bool, long j8, List list, String str7, String str8, String str9, boolean z9, long j9, int i7, String str10, int i8, long j10, String str11, String str12, long j11, int i9) {
        y.e(str);
        this.f1142r = str;
        this.f1143s = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f1144t = str3;
        this.f1123A = j;
        this.f1145u = str4;
        this.f1146v = j5;
        this.f1147w = j6;
        this.f1148x = str5;
        this.f1149y = z3;
        this.f1150z = z6;
        this.f1124B = str6;
        this.f1125C = j7;
        this.f1126D = i6;
        this.E = z7;
        this.f1127F = z8;
        this.f1128G = bool;
        this.f1129H = j8;
        this.I = list;
        this.f1130J = str7;
        this.f1131K = str8;
        this.f1132L = str9;
        this.f1133M = z9;
        this.f1134N = j9;
        this.f1135O = i7;
        this.f1136P = str10;
        this.f1137Q = i8;
        this.f1138R = j10;
        this.f1139S = str11;
        this.f1140T = str12;
        this.U = j11;
        this.f1141V = i9;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 2, this.f1142r);
        E1.L(parcel, 3, this.f1143s);
        E1.L(parcel, 4, this.f1144t);
        E1.L(parcel, 5, this.f1145u);
        E1.V(parcel, 6, 8);
        parcel.writeLong(this.f1146v);
        E1.V(parcel, 7, 8);
        parcel.writeLong(this.f1147w);
        E1.L(parcel, 8, this.f1148x);
        E1.V(parcel, 9, 4);
        parcel.writeInt(this.f1149y ? 1 : 0);
        E1.V(parcel, 10, 4);
        parcel.writeInt(this.f1150z ? 1 : 0);
        E1.V(parcel, 11, 8);
        parcel.writeLong(this.f1123A);
        E1.L(parcel, 12, this.f1124B);
        E1.V(parcel, 14, 8);
        parcel.writeLong(this.f1125C);
        E1.V(parcel, 15, 4);
        parcel.writeInt(this.f1126D);
        E1.V(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        E1.V(parcel, 18, 4);
        parcel.writeInt(this.f1127F ? 1 : 0);
        Boolean bool = this.f1128G;
        if (bool != null) {
            E1.V(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        E1.V(parcel, 22, 8);
        parcel.writeLong(this.f1129H);
        E1.N(parcel, 23, this.I);
        E1.L(parcel, 25, this.f1130J);
        E1.L(parcel, 26, this.f1131K);
        E1.L(parcel, 27, this.f1132L);
        E1.V(parcel, 28, 4);
        parcel.writeInt(this.f1133M ? 1 : 0);
        E1.V(parcel, 29, 8);
        parcel.writeLong(this.f1134N);
        E1.V(parcel, 30, 4);
        parcel.writeInt(this.f1135O);
        E1.L(parcel, 31, this.f1136P);
        E1.V(parcel, 32, 4);
        parcel.writeInt(this.f1137Q);
        E1.V(parcel, 34, 8);
        parcel.writeLong(this.f1138R);
        E1.L(parcel, 35, this.f1139S);
        E1.L(parcel, 36, this.f1140T);
        E1.V(parcel, 37, 8);
        parcel.writeLong(this.U);
        E1.V(parcel, 38, 4);
        parcel.writeInt(this.f1141V);
        E1.T(parcel, R6);
    }

    public h2(String str, String str2, String str3, String str4, long j, long j5, String str5, boolean z3, boolean z6, long j6, String str6, long j7, int i6, boolean z7, boolean z8, Boolean bool, long j8, ArrayList arrayList, String str7, String str8, String str9, boolean z9, long j9, int i7, String str10, int i8, long j10, String str11, String str12, long j11, int i9) {
        this.f1142r = str;
        this.f1143s = str2;
        this.f1144t = str3;
        this.f1123A = j6;
        this.f1145u = str4;
        this.f1146v = j;
        this.f1147w = j5;
        this.f1148x = str5;
        this.f1149y = z3;
        this.f1150z = z6;
        this.f1124B = str6;
        this.f1125C = j7;
        this.f1126D = i6;
        this.E = z7;
        this.f1127F = z8;
        this.f1128G = bool;
        this.f1129H = j8;
        this.I = arrayList;
        this.f1130J = str7;
        this.f1131K = str8;
        this.f1132L = str9;
        this.f1133M = z9;
        this.f1134N = j9;
        this.f1135O = i7;
        this.f1136P = str10;
        this.f1137Q = i8;
        this.f1138R = j10;
        this.f1139S = str11;
        this.f1140T = str12;
        this.U = j11;
        this.f1141V = i9;
    }
}
