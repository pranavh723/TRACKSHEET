package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.q  reason: case insensitive filesystem */
public final class C1579q {

    /* renamed from: a  reason: collision with root package name */
    public final String f16017a;

    /* renamed from: b  reason: collision with root package name */
    public final String f16018b;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C1579q(String str, String str2) {
        this.f16017a = So.a(str);
        this.f16018b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1579q.class == obj.getClass()) {
            C1579q qVar = (C1579q) obj;
            int i6 = So.f11890a;
            if (!Objects.equals(this.f16017a, qVar.f16017a) || !Objects.equals(this.f16018b, qVar.f16018b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f16018b.hashCode() * 31;
        String str = this.f16017a;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }
}
