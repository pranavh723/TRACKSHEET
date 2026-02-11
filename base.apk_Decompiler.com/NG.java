package com.google.android.gms.internal.ads;

public final class NG {

    /* renamed from: a  reason: collision with root package name */
    public final C0707Ca f11119a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f11120b;

    public NG(C0707Ca ca, int[] iArr) {
        if (iArr.length == 0) {
            Ih.B("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f11119a = ca;
        this.f11120b = iArr;
    }
}
