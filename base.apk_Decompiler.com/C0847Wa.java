package com.google.android.gms.internal.ads;

import F1.C0117b;
import Q1.j;
import S1.c;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.Wa  reason: case insensitive filesystem */
public final class C0847Wa implements c {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12567r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0791Oa f12568s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0854Xa f12569t;

    public /* synthetic */ C0847Wa(C0854Xa xa, C0791Oa oa, int i6) {
        this.f12567r = i6;
        this.f12568s = oa;
        this.f12569t = xa;
    }

    public final void A(C0117b bVar) {
        switch (this.f12567r) {
            case 0:
                int i6 = bVar.f1913a;
                C0791Oa oa = this.f12568s;
                try {
                    String canonicalName = this.f12569t.f12709r.getClass().getCanonicalName();
                    String str = bVar.f1914b;
                    String str2 = bVar.f1915c;
                    j.d(canonicalName + "failed to loaded mediation ad: ErrorCode = " + i6 + ". ErrorMessage = " + str + ". ErrorDomain = " + str2);
                    oa.J0(bVar.b());
                    oa.Z0(i6, str);
                    oa.w(i6);
                    return;
                } catch (RemoteException e4) {
                    j.g("", e4);
                    return;
                }
            case 1:
                int i7 = bVar.f1913a;
                C0791Oa oa2 = this.f12568s;
                try {
                    String canonicalName2 = this.f12569t.f12709r.getClass().getCanonicalName();
                    String str3 = bVar.f1914b;
                    String str4 = bVar.f1915c;
                    j.d(canonicalName2 + "failed to load mediation ad: ErrorCode = " + i7 + ". ErrorMessage = " + str3 + ". ErrorDomain = " + str4);
                    oa2.J0(bVar.b());
                    oa2.Z0(i7, str3);
                    oa2.w(i7);
                    return;
                } catch (RemoteException e6) {
                    j.g("", e6);
                    return;
                }
            default:
                int i8 = bVar.f1913a;
                C0791Oa oa3 = this.f12568s;
                try {
                    String canonicalName3 = this.f12569t.f12709r.getClass().getCanonicalName();
                    String str5 = bVar.f1914b;
                    String str6 = bVar.f1915c;
                    j.d(canonicalName3 + "failed to load mediation ad: ErrorCode = " + i8 + ". ErrorMessage = " + str5 + ". ErrorDomain = " + str6);
                    oa3.J0(bVar.b());
                    oa3.Z0(i8, str5);
                    oa3.w(i8);
                    return;
                } catch (RemoteException e7) {
                    j.g("", e7);
                    return;
                }
        }
    }
}
