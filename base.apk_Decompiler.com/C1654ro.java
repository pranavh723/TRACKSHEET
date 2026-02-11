package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.ro  reason: case insensitive filesystem */
public final class C1654ro implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16305a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f16306b;

    public /* synthetic */ C1654ro(int i6, boolean z3) {
        this.f16305a = i6;
        this.f16306b = z3;
    }

    public final /* synthetic */ void k(Object obj) {
        switch (this.f16305a) {
            case 0:
            case 1:
                return;
            case 2:
                ((C1384lh) obj).f15078b.putBoolean("is_gbid", this.f16306b);
                return;
            default:
                return;
        }
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        String str;
        switch (this.f16305a) {
            case 0:
                Bundle bundle = ((C1384lh) obj).f15077a;
                if (true != this.f16306b) {
                    str = "0";
                } else {
                    str = "1";
                }
                bundle.putString("adid_p", str);
                return;
            case 1:
                ((C1384lh) obj).f15077a.putBoolean("ibrr", this.f16306b);
                return;
            case 2:
                ((C1384lh) obj).f15077a.putBoolean("is_gbid", this.f16306b);
                return;
            default:
                C1384lh lhVar = (C1384lh) obj;
                if (this.f16306b) {
                    lhVar.f15077a.putBoolean("sdk_prefetch", true);
                    return;
                }
                return;
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void c(Object obj) {
    }
}
