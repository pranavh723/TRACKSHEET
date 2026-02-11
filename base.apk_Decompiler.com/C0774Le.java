package com.google.android.gms.internal.ads;

import android.view.View;

/* renamed from: com.google.android.gms.internal.ads.Le  reason: case insensitive filesystem */
public final class C0774Le implements View.OnAttachStateChangeListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0849Wc f10690r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0865Ye f10691s;

    public C0774Le(C0865Ye ye, C0849Wc wc) {
        this.f10690r = wc;
        this.f10691s = ye;
    }

    public final void onViewAttachedToWindow(View view) {
        this.f10691s.B(view, this.f10690r, 10);
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
