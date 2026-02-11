package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;

/* renamed from: com.google.android.gms.internal.ads.m  reason: case insensitive filesystem */
public final class C1403m implements DisplayManager.DisplayListener {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayManager f15153a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1491o f15154b;

    public C1403m(C1491o oVar, DisplayManager displayManager) {
        this.f15154b = oVar;
        this.f15153a = displayManager;
    }

    public final void onDisplayAdded(int i6) {
    }

    public final void onDisplayChanged(int i6) {
        if (i6 == 0) {
            C1491o.a(this.f15154b, this.f15153a.getDisplay(0));
        }
    }

    public final void onDisplayRemoved(int i6) {
    }
}
