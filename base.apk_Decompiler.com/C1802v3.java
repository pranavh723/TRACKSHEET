package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.v3  reason: case insensitive filesystem */
public final class C1802v3 {

    /* renamed from: a  reason: collision with root package name */
    public final String f17154a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17155b;

    public C1802v3(String str, String str2) {
        this.f17154a = str;
        this.f17155b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1802v3.class == obj.getClass()) {
            C1802v3 v3Var = (C1802v3) obj;
            if (!TextUtils.equals(this.f17154a, v3Var.f17154a) || !TextUtils.equals(this.f17155b, v3Var.f17155b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17155b.hashCode() + (this.f17154a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Header[name=");
        sb.append(this.f17154a);
        sb.append(",value=");
        return C2477s.h(sb, this.f17155b, "]");
    }
}
