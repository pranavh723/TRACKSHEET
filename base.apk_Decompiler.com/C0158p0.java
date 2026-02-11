package M1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.D5;
import com.google.android.gms.internal.ads.F5;
import p2.C2573a;

/* renamed from: M1.p0  reason: case insensitive filesystem */
public final class C0158p0 extends D5 implements C0160q0 {
    public C0158p0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester", 0);
    }

    public final void V1(String str, C2573a aVar, C2573a aVar2) {
        Parcel R6 = R();
        R6.writeString(str);
        F5.e(R6, aVar);
        F5.e(R6, aVar2);
        U2(R6, 1);
    }
}
