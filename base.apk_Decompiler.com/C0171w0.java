package M1;

import F1.C0117b;
import F1.p;
import F1.w;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: M1.w0  reason: case insensitive filesystem */
public final class C0171w0 extends C2371a {
    public static final Parcelable.Creator<C0171w0> CREATOR = new C0136e0(3);

    /* renamed from: r  reason: collision with root package name */
    public final int f3040r;

    /* renamed from: s  reason: collision with root package name */
    public final String f3041s;

    /* renamed from: t  reason: collision with root package name */
    public final String f3042t;

    /* renamed from: u  reason: collision with root package name */
    public C0171w0 f3043u;

    /* renamed from: v  reason: collision with root package name */
    public IBinder f3044v;

    public C0171w0(int i6, String str, String str2, C0171w0 w0Var, IBinder iBinder) {
        this.f3040r = i6;
        this.f3041s = str;
        this.f3042t = str2;
        this.f3043u = w0Var;
        this.f3044v = iBinder;
    }

    public final C0117b b() {
        C0171w0 w0Var = this.f3043u;
        C0117b bVar = null;
        if (w0Var != null) {
            bVar = new C0117b(w0Var.f3040r, w0Var.f3041s, w0Var.f3042t, (C0117b) null);
        }
        return new C0117b(this.f3040r, this.f3041s, this.f3042t, bVar);
    }

    public final p c() {
        C0117b bVar;
        C0165t0 t0Var;
        C0171w0 w0Var = this.f3043u;
        w wVar = null;
        if (w0Var == null) {
            bVar = null;
        } else {
            bVar = new C0117b(w0Var.f3040r, w0Var.f3041s, w0Var.f3042t, (C0117b) null);
        }
        IBinder iBinder = this.f3044v;
        if (iBinder == null) {
            t0Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            if (queryLocalInterface instanceof C0165t0) {
                t0Var = (C0165t0) queryLocalInterface;
            } else {
                t0Var = new C0163s0(iBinder);
            }
        }
        if (t0Var != null) {
            wVar = new w(t0Var);
        }
        return new p(this.f3040r, this.f3041s, this.f3042t, bVar, wVar);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f3040r);
        E1.L(parcel, 2, this.f3041s);
        E1.L(parcel, 3, this.f3042t);
        E1.K(parcel, 4, this.f3043u, i6);
        E1.I(parcel, 5, this.f3044v);
        E1.T(parcel, R6);
    }
}
