package com.google.android.gms.internal.ads;

import i2.y;

/* renamed from: com.google.android.gms.internal.ads.jD  reason: case insensitive filesystem */
public abstract class C1285jD extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1285jD(String str) {
        super(str);
        y.f(str, "Detail message must not be empty");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1285jD(String str, Throwable th) {
        super(str, th);
        y.f(str, "Detail message must not be empty");
    }
}
