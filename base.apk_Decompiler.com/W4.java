package com.google.android.gms.internal.ads;

import java.util.HashMap;

public final class W4 extends C1554pb {

    /* renamed from: F  reason: collision with root package name */
    public final /* synthetic */ int f12503F = 0;

    /* renamed from: G  reason: collision with root package name */
    public Long f12504G;

    /* renamed from: H  reason: collision with root package name */
    public Object f12505H;
    public Object I;

    public /* synthetic */ W4() {
    }

    public final HashMap j() {
        switch (this.f12503F) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put(0, this.f12504G);
                hashMap.put(1, (Long) this.f12505H);
                hashMap.put(2, (Long) this.I);
                return hashMap;
            default:
                HashMap hashMap2 = new HashMap();
                hashMap2.put(0, this.f12504G);
                hashMap2.put(1, (Boolean) this.f12505H);
                hashMap2.put(2, (Boolean) this.I);
                return hashMap2;
        }
    }

    public W4(String str) {
        HashMap d6 = C1554pb.d(str);
        if (d6 != null) {
            this.f12504G = (Long) d6.get(0);
            this.f12505H = (Boolean) d6.get(1);
            this.I = (Boolean) d6.get(2);
        }
    }
}
