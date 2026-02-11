package com.google.android.gms.internal.ads;

import M1.C0159q;
import M1.r;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.up  reason: case insensitive filesystem */
public final class C1787up implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final int f17074a;

    /* renamed from: b  reason: collision with root package name */
    public final int f17075b;

    public C1787up(int i6, int i7) {
        this.f17074a = i6;
        this.f17075b = i7;
    }

    public final /* synthetic */ void k(Object obj) {
    }

    public final void p(Object obj) {
        int i6;
        Bundle bundle = ((C1384lh) obj).f15077a;
        int i7 = this.f17074a;
        if (i7 != -1 && (i6 = this.f17075b) != -1) {
            bundle.putInt("sessions_without_flags", i7);
            bundle.putInt("crashes_without_flags", i6);
            C0159q qVar = C0159q.f3029f;
            if (r.f3035d.f3038c.j) {
                bundle.putBoolean("did_reset", true);
            }
        }
    }
}
