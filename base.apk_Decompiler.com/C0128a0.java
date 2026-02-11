package M1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.C0756Ja;
import com.google.android.gms.internal.ads.D5;
import com.google.android.gms.internal.ads.F5;
import com.google.android.gms.internal.ads.O9;
import com.google.android.gms.internal.ads.T9;
import java.util.ArrayList;
import java.util.List;
import p2.C2573a;

/* renamed from: M1.a0  reason: case insensitive filesystem */
public final class C0128a0 extends D5 implements C0132c0 {
    public C0128a0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager", 0);
    }

    public final void D2(W0 w02) {
        Parcel R6 = R();
        F5.c(R6, w02);
        U2(R6, 14);
    }

    public final void M1(C0148k0 k0Var) {
        Parcel R6 = R();
        F5.e(R6, k0Var);
        U2(R6, 16);
    }

    public final void S0(String str, C2573a aVar) {
        Parcel R6 = R();
        R6.writeString((String) null);
        F5.e(R6, aVar);
        U2(R6, 6);
    }

    public final void T1(T9 t9) {
        Parcel R6 = R();
        F5.e(R6, t9);
        U2(R6, 12);
    }

    public final void Y3(boolean z3) {
        Parcel R6 = R();
        ClassLoader classLoader = F5.f9578a;
        R6.writeInt(z3 ? 1 : 0);
        U2(R6, 4);
    }

    public final void d() {
        U2(R(), 15);
    }

    public final List f() {
        Parcel L12 = L1(R(), 13);
        ArrayList<O9> createTypedArrayList = L12.createTypedArrayList(O9.CREATOR);
        L12.recycle();
        return createTypedArrayList;
    }

    public final void k() {
        U2(R(), 1);
    }

    public final void t1(String str, C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        R6.writeString(str);
        U2(R6, 5);
    }

    public final void v0(C0756Ja ja) {
        Parcel R6 = R();
        F5.e(R6, ja);
        U2(R6, 11);
    }

    public final void x0(float f6) {
        Parcel R6 = R();
        R6.writeFloat(f6);
        U2(R6, 2);
    }

    public final void y0(String str) {
        Parcel R6 = R();
        R6.writeString(str);
        U2(R6, 18);
    }
}
