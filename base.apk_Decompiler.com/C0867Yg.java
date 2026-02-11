package com.google.android.gms.internal.ads;

import M1.C0127a;

/* renamed from: com.google.android.gms.internal.ads.Yg  reason: case insensitive filesystem */
public final class C0867Yg implements C0127a {

    /* renamed from: r  reason: collision with root package name */
    public final C0946bh f12923r;

    /* renamed from: s  reason: collision with root package name */
    public final Dq f12924s;

    public C0867Yg(C0946bh bhVar, Dq dq) {
        this.f12923r = bhVar;
        this.f12924s = dq;
    }

    public final void onAdClicked() {
        int i6;
        Dq dq = this.f12924s;
        C0946bh bhVar = this.f12923r;
        String str = dq.f9376f;
        synchronized (bhVar.f13513a) {
            try {
                Integer num = (Integer) bhVar.f13514b.get(str);
                if (num == null) {
                    i6 = 1;
                } else {
                    i6 = Integer.valueOf(num.intValue() + 1);
                }
                bhVar.f13514b.put(str, i6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
