package com.google.android.gms.internal.ads;

import java.util.Map;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.uu  reason: case insensitive filesystem */
public abstract class C1792uu implements Map.Entry {
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (!J7.r(getKey(), entry.getKey()) || !J7.r(getValue(), entry.getValue())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        Object key = getKey();
        Object value = getValue();
        int i7 = 0;
        if (key == null) {
            i6 = 0;
        } else {
            i6 = key.hashCode();
        }
        if (value != null) {
            i7 = value.hashCode();
        }
        return i6 ^ i7;
    }

    public final String toString() {
        return C2477s.e(String.valueOf(getKey()), "=", String.valueOf(getValue()));
    }
}
