package com.google.android.gms.internal.ads;

import B2.V;
import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.google.android.gms.internal.ads.rt  reason: case insensitive filesystem */
public final class C1659rt extends C1572pt {

    /* renamed from: i  reason: collision with root package name */
    public static C1659rt f16328i;

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.pt, com.google.android.gms.internal.ads.rt] */
    public static final C1659rt g(Context context) {
        C1659rt rtVar;
        synchronized (C1659rt.class) {
            try {
                if (f16328i == null) {
                    f16328i = new C1572pt(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
                }
                rtVar = f16328i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rtVar;
    }

    /* JADX INFO: finally extract failed */
    public final V f(long j, boolean z3) {
        boolean z6;
        synchronized (C1659rt.class) {
            try {
                C1528ot otVar = this.f15996g;
                otVar.getClass();
                synchronized (C1528ot.class) {
                    z6 = ((SharedPreferences) ((Xr) otVar.f15724s).f12763r).getBoolean("paidv2_publisher_option", true);
                }
                if (!z6) {
                    V v6 = new V(11);
                    return v6;
                }
                V a6 = a((String) null, (String) null, j, z3);
                return a6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        synchronized (C1659rt.class) {
            try {
                if (((SharedPreferences) this.f15995f.f12763r).contains(this.f15990a)) {
                    d(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
