package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.tc  reason: case insensitive filesystem */
public final class C1730tc {

    /* renamed from: b  reason: collision with root package name */
    public static final C1730tc f16718b = new C1730tc(C0960bv.f13573v);

    /* renamed from: a  reason: collision with root package name */
    public final Mu f16719a;

    static {
        Ku ku = Mu.f10874s;
        int i6 = So.f11890a;
        Integer.toString(0, 36);
    }

    public C1730tc(Mu mu) {
        this.f16719a = Mu.p(mu);
    }

    public final boolean a(int i6) {
        int i7 = 0;
        while (true) {
            Mu mu = this.f16719a;
            if (i7 >= mu.size()) {
                return false;
            }
            C1073ec ecVar = (C1073ec) mu.get(i7);
            boolean[] zArr = ecVar.f14017e;
            int length = zArr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                } else if (!zArr[i8]) {
                    i8++;
                } else if (ecVar.f14014b.f9129c == i6) {
                    return true;
                }
            }
            i7++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1730tc.class != obj.getClass()) {
            return false;
        }
        return this.f16719a.equals(((C1730tc) obj).f16719a);
    }

    public final int hashCode() {
        return this.f16719a.hashCode();
    }
}
