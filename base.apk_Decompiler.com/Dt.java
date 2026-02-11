package com.google.android.gms.internal.ads;

import n.C2477s;

public final class Dt {

    /* renamed from: a  reason: collision with root package name */
    public final String f9390a;

    /* renamed from: b  reason: collision with root package name */
    public final String f9391b;

    public Dt(String str, String str2) {
        this.f9390a = str;
        this.f9391b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Dt) {
            Dt dt = (Dt) obj;
            String str = this.f9390a;
            if (str != null ? str.equals(dt.f9390a) : dt.f9390a == null) {
                String str2 = this.f9391b;
                if (str2 != null ? str2.equals(dt.f9391b) : dt.f9391b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        String str = this.f9390a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        String str2 = this.f9391b;
        if (str2 != null) {
            i7 = str2.hashCode();
        }
        return i7 ^ ((i6 ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDisplayUpdateRequest{sessionToken=");
        sb.append(this.f9390a);
        sb.append(", appId=");
        return C2477s.h(sb, this.f9391b, "}");
    }
}
