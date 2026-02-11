package com.google.android.gms.internal.ads;

import F1.o;
import M1.C0171w0;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.e6  reason: case insensitive filesystem */
public final class C1060e6 extends E5 implements C1366l6 {

    /* renamed from: r  reason: collision with root package name */
    public o f13991r;

    public final void J(C0171w0 w0Var) {
        o oVar = this.f13991r;
        if (oVar != null) {
            oVar.onAdFailedToShowFullScreenContent(w0Var.b());
        }
    }

    public final void b() {
        o oVar = this.f13991r;
        if (oVar != null) {
            oVar.onAdImpression();
        }
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            c();
        } else if (i6 == 2) {
            p();
        } else if (i6 == 3) {
            F5.b(parcel);
            J((C0171w0) F5.a(parcel, C0171w0.CREATOR));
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
        o oVar = this.f13991r;
        if (oVar != null) {
            oVar.onAdShowedFullScreenContent();
        }
    }

    public final void p() {
        o oVar = this.f13991r;
        if (oVar != null) {
            oVar.onAdDismissedFullScreenContent();
        }
    }

    public final void r() {
        o oVar = this.f13991r;
        if (oVar != null) {
            oVar.onAdClicked();
        }
    }
}
