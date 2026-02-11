package M1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.D5;
import com.google.android.gms.internal.ads.F5;

/* renamed from: M1.u0  reason: case insensitive filesystem */
public final class C0167u0 extends D5 implements C0173x0 {
    public C0167u0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController", 0);
    }

    public final float b() {
        throw null;
    }

    public final float c() {
        throw null;
    }

    public final void c3(C0175y0 y0Var) {
        Parcel R6 = R();
        F5.e(R6, y0Var);
        U2(R6, 8);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final M1.C0175y0 d() {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.R()
            r1 = 11
            android.os.Parcel r0 = r4.L1(r0, r1)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0012
            r1 = 0
            goto L_0x0026
        L_0x0012:
            java.lang.String r2 = "com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof M1.C0175y0
            if (r3 == 0) goto L_0x0020
            r1 = r2
            M1.y0 r1 = (M1.C0175y0) r1
            goto L_0x0026
        L_0x0020:
            M1.y0 r2 = new M1.y0
            r2.<init>(r1)
            r1 = r2
        L_0x0026:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0167u0.d():M1.y0");
    }

    public final float f() {
        throw null;
    }
}
