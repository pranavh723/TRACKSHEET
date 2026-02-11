package com.google.android.gms.internal.ads;

import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.zt  reason: case insensitive filesystem */
public final class C2011zt {

    /* renamed from: a  reason: collision with root package name */
    public final String f18086a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18087b;

    public C2011zt(String str, String str2) {
        this.f18086a = str;
        this.f18087b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2011zt) {
            C2011zt ztVar = (C2011zt) obj;
            String str = this.f18086a;
            if (str != null ? str.equals(ztVar.f18086a) : ztVar.f18086a == null) {
                String str2 = this.f18087b;
                if (str2 != null ? str2.equals(ztVar.f18087b) : ztVar.f18087b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        String str = this.f18086a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        String str2 = this.f18087b;
        if (str2 != null) {
            i7 = str2.hashCode();
        }
        return i7 ^ ((i6 ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDisplayDismissRequest{sessionToken=");
        sb.append(this.f18086a);
        sb.append(", appId=");
        return C2477s.h(sb, this.f18087b, "}");
    }
}
