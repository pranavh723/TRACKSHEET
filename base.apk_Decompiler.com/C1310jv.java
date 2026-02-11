package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* renamed from: com.google.android.gms.internal.ads.jv  reason: case insensitive filesystem */
public final class C1310jv extends C0915av implements Serializable {
    public final int compare(Object obj, Object obj2) {
        return MG.f10805i.compare(obj2, obj);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1310jv)) {
            return false;
        }
        Bu bu = MG.f10805i;
        ((C1310jv) obj).getClass();
        return bu.equals(bu);
    }

    public final int hashCode() {
        return -MG.f10805i.hashCode();
    }

    public final String toString() {
        return MG.f10805i.toString().concat(".reverse()");
    }
}
