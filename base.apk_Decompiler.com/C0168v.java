package M1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.D5;
import com.google.android.gms.internal.ads.F5;

/* renamed from: M1.v  reason: case insensitive filesystem */
public final class C0168v extends D5 implements C0172x {
    public C0168v(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener", 0);
    }

    public final void d() {
        U2(R(), 4);
    }

    public final void f() {
        U2(R(), 7);
    }

    public final void g() {
        U2(R(), 3);
    }

    public final void h() {
        U2(R(), 1);
    }

    public final void i() {
        U2(R(), 5);
    }

    public final void k() {
        U2(R(), 9);
    }

    public final void p() {
        U2(R(), 6);
    }

    public final void q(C0171w0 w0Var) {
        Parcel R6 = R();
        F5.c(R6, w0Var);
        U2(R6, 8);
    }

    public final void y(int i6) {
        Parcel R6 = R();
        R6.writeInt(i6);
        U2(R6, 2);
    }
}
