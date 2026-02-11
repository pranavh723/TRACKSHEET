package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.ads.ms  reason: case insensitive filesystem */
public final class C1439ms extends C1571ps {

    /* renamed from: u  reason: collision with root package name */
    public static final C1439ms f15310u = new Object();

    public final void a(boolean z3) {
        String str;
        for (C1133fs fsVar : Collections.unmodifiableCollection(C1483ns.f15461c.f15462a)) {
            C1834vs vsVar = fsVar.f14211d;
            if (vsVar.f17306b.get() != null) {
                if (true != z3) {
                    str = "backgrounded";
                } else {
                    str = "foregrounded";
                }
                I7.z(vsVar.a(), "setState", str, vsVar.f17305a);
            }
        }
    }

    public final boolean b() {
        for (C1133fs fsVar : Collections.unmodifiableCollection(C1483ns.f15461c.f15463b)) {
            View view = (View) fsVar.f14210c.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
