package B2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import i2.y;
import j2.C2371a;

/* renamed from: B2.f  reason: case insensitive filesystem */
public final class C0028f extends C2371a {
    public static final Parcelable.Creator<C0028f> CREATOR = new C0025e(1);

    /* renamed from: A  reason: collision with root package name */
    public final long f1028A;

    /* renamed from: B  reason: collision with root package name */
    public final C0081x f1029B;

    /* renamed from: r  reason: collision with root package name */
    public String f1030r;

    /* renamed from: s  reason: collision with root package name */
    public String f1031s;

    /* renamed from: t  reason: collision with root package name */
    public c2 f1032t;

    /* renamed from: u  reason: collision with root package name */
    public long f1033u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f1034v;

    /* renamed from: w  reason: collision with root package name */
    public String f1035w;

    /* renamed from: x  reason: collision with root package name */
    public final C0081x f1036x;

    /* renamed from: y  reason: collision with root package name */
    public long f1037y;

    /* renamed from: z  reason: collision with root package name */
    public C0081x f1038z;

    public C0028f(C0028f fVar) {
        y.h(fVar);
        this.f1030r = fVar.f1030r;
        this.f1031s = fVar.f1031s;
        this.f1032t = fVar.f1032t;
        this.f1033u = fVar.f1033u;
        this.f1034v = fVar.f1034v;
        this.f1035w = fVar.f1035w;
        this.f1036x = fVar.f1036x;
        this.f1037y = fVar.f1037y;
        this.f1038z = fVar.f1038z;
        this.f1028A = fVar.f1028A;
        this.f1029B = fVar.f1029B;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 2, this.f1030r);
        E1.L(parcel, 3, this.f1031s);
        E1.K(parcel, 4, this.f1032t, i6);
        long j = this.f1033u;
        E1.V(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z3 = this.f1034v;
        E1.V(parcel, 6, 4);
        parcel.writeInt(z3 ? 1 : 0);
        E1.L(parcel, 7, this.f1035w);
        E1.K(parcel, 8, this.f1036x, i6);
        long j5 = this.f1037y;
        E1.V(parcel, 9, 8);
        parcel.writeLong(j5);
        E1.K(parcel, 10, this.f1038z, i6);
        E1.V(parcel, 11, 8);
        parcel.writeLong(this.f1028A);
        E1.K(parcel, 12, this.f1029B, i6);
        E1.T(parcel, R6);
    }

    public C0028f(String str, String str2, c2 c2Var, long j, boolean z3, String str3, C0081x xVar, long j5, C0081x xVar2, long j6, C0081x xVar3) {
        this.f1030r = str;
        this.f1031s = str2;
        this.f1032t = c2Var;
        this.f1033u = j;
        this.f1034v = z3;
        this.f1035w = str3;
        this.f1036x = xVar;
        this.f1037y = j5;
        this.f1038z = xVar2;
        this.f1028A = j6;
        this.f1029B = xVar3;
    }
}
