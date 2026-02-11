package com.google.android.gms.internal.ads;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.iv  reason: case insensitive filesystem */
public class C1266iv extends IOException {

    /* renamed from: r  reason: collision with root package name */
    public final int f14612r;

    public C1266iv() {
        this.f14612r = 2008;
    }

    public C1266iv(String str, int i6) {
        super(str);
        this.f14612r = i6;
    }

    public C1266iv(int i6, String str, Exception exc) {
        super(str, exc);
        this.f14612r = i6;
    }

    public C1266iv(int i6, Exception exc) {
        super(exc);
        this.f14612r = i6;
    }
}
