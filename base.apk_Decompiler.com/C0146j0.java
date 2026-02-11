package M1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.E5;
import com.google.android.gms.internal.ads.F5;

/* renamed from: M1.j0  reason: case insensitive filesystem */
public abstract class C0146j0 extends E5 implements C0148k0 {
    public C0146j0() {
        super("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        F5.b(parcel);
        v3((C0171w0) F5.a(parcel, C0171w0.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
