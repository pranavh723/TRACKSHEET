package com.google.android.gms.internal.ads;

import L1.m;
import android.text.TextUtils;
import i2.y;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.x9  reason: case insensitive filesystem */
public final class C1896x9 implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f17481r;

    /* renamed from: s  reason: collision with root package name */
    public final Cl f17482s;

    public C1896x9(Cl cl, int i6) {
        this.f17481r = i6;
        switch (i6) {
            case 1:
                y.i("The Inspector Manager must not be null", cl);
                this.f17482s = cl;
                return;
            default:
                y.i("The Inspector Manager must not be null", cl);
                this.f17482s = cl;
                return;
        }
    }

    public final void b(Object obj, Map map) {
        switch (this.f17481r) {
            case 0:
                if (map != null && map.containsKey("persistentData") && !TextUtils.isEmpty((CharSequence) map.get("persistentData"))) {
                    Cl cl = this.f17482s;
                    String str = (String) map.get("persistentData");
                    synchronized (cl) {
                        cl.f9215x = str;
                        m.f2706B.f2714g.d().b(cl.f9215x);
                    }
                    return;
                }
                return;
            default:
                if (map != null && map.containsKey("extras")) {
                    long j = Long.MAX_VALUE;
                    if (map.containsKey("expires")) {
                        try {
                            j = Long.parseLong((String) map.get("expires"));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    Cl cl2 = this.f17482s;
                    String str2 = (String) map.get("extras");
                    synchronized (cl2) {
                        cl2.f9206o = str2;
                        cl2.f9208q = j;
                        cl2.i();
                    }
                    return;
                }
                return;
        }
    }
}
