package M1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.D5;
import com.google.android.gms.internal.ads.F5;

/* renamed from: M1.n0  reason: case insensitive filesystem */
public final class C0154n0 extends D5 implements C0156o0 {
    public C0154n0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener", 0);
    }

    public final boolean c() {
        boolean z3;
        Parcel L12 = L1(R(), 2);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final void o1(f1 f1Var) {
        Parcel R6 = R();
        F5.c(R6, f1Var);
        U2(R6, 1);
    }
}
