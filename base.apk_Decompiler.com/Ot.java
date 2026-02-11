package com.google.android.gms.internal.ads;

import A.d;

public final class Ot implements Tt {

    /* renamed from: r  reason: collision with root package name */
    public final char f11265r;

    public Ot(char c2) {
        this.f11265r = c2;
    }

    public final boolean a(char c2) {
        return c2 == this.f11265r;
    }

    public final /* synthetic */ boolean k(Object obj) {
        return a(((Character) obj).charValue());
    }

    public final String toString() {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        int i6 = this.f11265r;
        for (int i7 = 0; i7 < 4; i7++) {
            cArr[5 - i7] = "0123456789ABCDEF".charAt(i6 & 15);
            i6 >>= 4;
        }
        return d.k("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }
}
