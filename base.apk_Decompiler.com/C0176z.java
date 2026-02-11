package M1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.E5;
import com.google.android.gms.internal.ads.F5;

/* renamed from: M1.z  reason: case insensitive filesystem */
public abstract class C0176z extends E5 implements A {
    public C0176z() {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            p();
        } else if (i6 != 2) {
            return false;
        } else {
            F5.b(parcel);
            X1((C0171w0) F5.a(parcel, C0171w0.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
