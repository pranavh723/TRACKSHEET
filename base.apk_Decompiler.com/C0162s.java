package M1;

import F1.o;
import android.os.Parcel;
import com.google.android.gms.internal.ads.E5;
import com.google.android.gms.internal.ads.F5;

/* renamed from: M1.s  reason: case insensitive filesystem */
public final class C0162s extends E5 implements W {

    /* renamed from: r  reason: collision with root package name */
    public final o f3039r;

    public C0162s(o oVar) {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
        this.f3039r = oVar;
    }

    public final void J(C0171w0 w0Var) {
        o oVar = this.f3039r;
        if (oVar != null) {
            oVar.onAdFailedToShowFullScreenContent(w0Var.b());
        }
    }

    public final void b() {
        o oVar = this.f3039r;
        if (oVar != null) {
            oVar.onAdImpression();
        }
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            F5.b(parcel);
            J((C0171w0) F5.a(parcel, C0171w0.CREATOR));
        } else if (i6 == 2) {
            c();
        } else if (i6 == 3) {
            p();
        } else if (i6 == 4) {
            b();
        } else if (i6 != 5) {
            return false;
        } else {
            r();
        }
        parcel2.writeNoException();
        return true;
    }

    public final void c() {
        o oVar = this.f3039r;
        if (oVar != null) {
            oVar.onAdShowedFullScreenContent();
        }
    }

    public final void p() {
        o oVar = this.f3039r;
        if (oVar != null) {
            oVar.onAdDismissedFullScreenContent();
        }
    }

    public final void r() {
        o oVar = this.f3039r;
        if (oVar != null) {
            oVar.onAdClicked();
        }
    }
}
