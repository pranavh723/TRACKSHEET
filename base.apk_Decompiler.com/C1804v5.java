package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.v5  reason: case insensitive filesystem */
public final class C1804v5 extends C1980z5 {

    /* renamed from: h  reason: collision with root package name */
    public final X4 f17156h;

    /* renamed from: i  reason: collision with root package name */
    public final long f17157i;
    public final long j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1804v5(C1191h5 h5Var, C1190h4 h4Var, int i6, X4 x42, long j5, long j6) {
        super(h5Var, "KjFacdNn5PPWCLQokyVsHYZkpB7lI2vjo8OL1Ig4+GFqroO1kDAlu4WZvBEp2Hv+", "4bybCIkxTAtnHNWCdmL1dmda4M1ht3MZm0TchEEbK5g=", h4Var, i6, 11);
        this.f17156h = x42;
        this.f17157i = j5;
        this.j = j6;
    }

    public final void a() {
        X4 x42 = this.f17156h;
        if (x42 != null) {
            W4 w42 = new W4();
            HashMap d6 = C1554pb.d((String) this.f17970e.invoke((Object) null, new Object[]{(NetworkCapabilities) x42.f12678s, Long.valueOf(this.f17157i), Long.valueOf(this.j)}));
            if (d6 != null) {
                w42.f12504G = (Long) d6.get(0);
                w42.f12505H = (Long) d6.get(1);
                w42.I = (Long) d6.get(2);
            }
            synchronized (this.f17969d) {
                try {
                    C1190h4 h4Var = this.f17969d;
                    long longValue = w42.f12504G.longValue();
                    h4Var.d();
                    C1627r4.A((C1627r4) h4Var.f17338s, longValue);
                    if (((Long) w42.f12505H).longValue() >= 0) {
                        C1190h4 h4Var2 = this.f17969d;
                        long longValue2 = ((Long) w42.f12505H).longValue();
                        h4Var2.d();
                        C1627r4.R((C1627r4) h4Var2.f17338s, longValue2);
                    }
                    if (((Long) w42.I).longValue() >= 0) {
                        C1190h4 h4Var3 = this.f17969d;
                        long longValue3 = ((Long) w42.I).longValue();
                        h4Var3.d();
                        C1627r4.t0((C1627r4) h4Var3.f17338s, longValue3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
