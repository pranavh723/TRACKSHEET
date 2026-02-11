package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.yF  reason: case insensitive filesystem */
public final class C1946yF {

    /* renamed from: a  reason: collision with root package name */
    public final String f17721a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f17722b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f17723c;

    public C1946yF(String str, boolean z3, boolean z6) {
        this.f17721a = str;
        this.f17722b = z3;
        this.f17723c = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != C1946yF.class) {
            return false;
        }
        C1946yF yFVar = (C1946yF) obj;
        if (TextUtils.equals(this.f17721a, yFVar.f17721a) && this.f17722b == yFVar.f17722b && this.f17723c == yFVar.f17723c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f17721a.hashCode() + 31;
        int i7 = 1231;
        if (true != this.f17722b) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i8 = ((hashCode * 31) + i6) * 31;
        if (true != this.f17723c) {
            i7 = 1237;
        }
        return i8 + i7;
    }
}
