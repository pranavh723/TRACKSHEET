package M1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.E5;

/* renamed from: M1.o  reason: case insensitive filesystem */
public final class C0155o extends E5 implements C0166u {

    /* renamed from: r  reason: collision with root package name */
    public final C0127a f3027r;

    public C0155o(C0127a aVar) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.f3027r = aVar;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        r();
        parcel2.writeNoException();
        return true;
    }

    public final void r() {
        this.f3027r.onAdClicked();
    }
}
