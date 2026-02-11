package M1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.E5;
import com.google.android.gms.internal.ads.F5;

/* renamed from: M1.w  reason: case insensitive filesystem */
public abstract class C0170w extends E5 implements C0172x {
    public C0170w() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                h();
                break;
            case 2:
                int readInt = parcel.readInt();
                F5.b(parcel);
                y(readInt);
                break;
            case 3:
                break;
            case 4:
                d();
                break;
            case 5:
                i();
                break;
            case 6:
                p();
                break;
            case 7:
                f();
                break;
            case 8:
                F5.b(parcel);
                q((C0171w0) F5.a(parcel, C0171w0.CREATOR));
                break;
            case 9:
                k();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
