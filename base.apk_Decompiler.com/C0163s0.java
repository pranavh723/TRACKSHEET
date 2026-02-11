package M1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.D5;
import com.google.android.gms.internal.ads.F5;
import java.util.ArrayList;
import java.util.List;

/* renamed from: M1.s0  reason: case insensitive filesystem */
public final class C0163s0 extends D5 implements C0165t0 {
    public C0163s0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo", 0);
    }

    public final Bundle b() {
        Parcel L12 = L1(R(), 5);
        Bundle bundle = (Bundle) F5.a(L12, Bundle.CREATOR);
        L12.recycle();
        return bundle;
    }

    public final g1 c() {
        Parcel L12 = L1(R(), 4);
        g1 g1Var = (g1) F5.a(L12, g1.CREATOR);
        L12.recycle();
        return g1Var;
    }

    public final String d() {
        Parcel L12 = L1(R(), 2);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String f() {
        Parcel L12 = L1(R(), 1);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String g() {
        Parcel L12 = L1(R(), 6);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final List i() {
        Parcel L12 = L1(R(), 3);
        ArrayList<g1> createTypedArrayList = L12.createTypedArrayList(g1.CREATOR);
        L12.recycle();
        return createTypedArrayList;
    }
}
