package com.google.android.gms.internal.ads;

import M1.r;
import android.os.Bundle;

public final class No implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final int f11146a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f11147b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f11148c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11149d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11150e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11151f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11152g;

    /* renamed from: h  reason: collision with root package name */
    public final int f11153h;

    /* renamed from: i  reason: collision with root package name */
    public final float f11154i;
    public final boolean j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f11155k;

    public No(int i6, boolean z3, boolean z6, int i7, int i8, int i9, int i10, int i11, float f6, boolean z7, boolean z8) {
        this.f11146a = i6;
        this.f11147b = z3;
        this.f11148c = z6;
        this.f11149d = i7;
        this.f11150e = i8;
        this.f11151f = i9;
        this.f11152g = i10;
        this.f11153h = i11;
        this.f11154i = f6;
        this.j = z7;
        this.f11155k = z8;
    }

    public final /* synthetic */ void k(Object obj) {
    }

    public final void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        if (((Boolean) r.f3035d.f3038c.a(H7.Ia)).booleanValue()) {
            bundle.putInt("muv_min", this.f11150e);
            bundle.putInt("muv_max", this.f11151f);
        }
        bundle.putFloat("android_app_volume", this.f11154i);
        bundle.putBoolean("android_app_muted", this.j);
        if (!this.f11155k) {
            bundle.putInt("am", this.f11146a);
            bundle.putBoolean("ma", this.f11147b);
            bundle.putBoolean("sp", this.f11148c);
            bundle.putInt("muv", this.f11149d);
            bundle.putInt("rm", this.f11152g);
            bundle.putInt("riv", this.f11153h);
        }
    }
}
