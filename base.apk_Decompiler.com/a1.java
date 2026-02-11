package M1;

import F1.B;
import com.google.android.gms.internal.ads.C0939ba;

public final class a1 extends C0176z {

    /* renamed from: r  reason: collision with root package name */
    public final B f2926r;

    /* renamed from: s  reason: collision with root package name */
    public final C0939ba f2927s;

    public a1(B b6, C0939ba baVar) {
        this.f2926r = b6;
        this.f2927s = baVar;
    }

    public final void X1(C0171w0 w0Var) {
        B b6 = this.f2926r;
        if (b6 != null) {
            b6.onAdFailedToLoad(w0Var.c());
        }
    }

    public final void p() {
        C0939ba baVar;
        B b6 = this.f2926r;
        if (b6 != null && (baVar = this.f2927s) != null) {
            b6.onAdLoaded(baVar);
        }
    }
}
