package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import java.util.HashMap;

public final /* synthetic */ class Xj implements L5 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12735r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0767Ke f12736s;

    public /* synthetic */ Xj(C0767Ke ke, int i6) {
        this.f12735r = i6;
        this.f12736s = ke;
    }

    public final void m0(K5 k5) {
        String str;
        switch (this.f12735r) {
            case 0:
                C0865Ye I = this.f12736s.I();
                Rect rect = k5.f10512d;
                I.c0(rect.left, rect.top);
                return;
            case 1:
                HashMap hashMap = new HashMap();
                if (true != k5.j) {
                    str = "0";
                } else {
                    str = "1";
                }
                hashMap.put("isVisible", str);
                this.f12736s.a("onAdVisibilityChanged", hashMap);
                return;
            default:
                C0865Ye I2 = this.f12736s.I();
                Rect rect2 = k5.f10512d;
                I2.c0(rect2.left, rect2.top);
                return;
        }
    }
}
