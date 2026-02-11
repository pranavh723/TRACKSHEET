package com.google.android.gms.internal.ads;

import M1.r;
import android.util.DisplayMetrics;
import android.view.View;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.t5  reason: case insensitive filesystem */
public final class C1716t5 extends C1980z5 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f16695h = 3;

    /* renamed from: i  reason: collision with root package name */
    public final Object f16696i;

    public C1716t5(C1191h5 h5Var, C1190h4 h4Var, int i6, View view) {
        super(h5Var, "qdXdYKGIDEc2nBTvoPjz+CgR+4W5sp2yvVwp3UKT3AUX5lHNEM0A4zI5MI07tN9G", "GvtK8JGCkHfavcPlTIA1koV/bSO3r4QwG/aY/ttYw/o=", h4Var, i6, 57);
        this.f16696i = view;
    }

    /* JADX WARNING: type inference failed for: r3v20, types: [com.google.android.gms.internal.ads.pb, com.google.android.gms.internal.ads.k5] */
    public final void a() {
        switch (this.f16695h) {
            case 0:
                long[] jArr = (long[]) this.f17970e.invoke((Object) null, new Object[]{Long.valueOf(((C1974z) this.f16696i).f17918c), Long.valueOf(((C1974z) this.f16696i).f17919d), Long.valueOf(((C1974z) this.f16696i).f17920e), Long.valueOf(((C1974z) this.f16696i).f17921f)});
                synchronized (this.f17969d) {
                    C1190h4 h4Var = this.f17969d;
                    long j = jArr[0];
                    h4Var.d();
                    C1627r4.w((C1627r4) h4Var.f17338s, j);
                    C1190h4 h4Var2 = this.f17969d;
                    long j5 = jArr[1];
                    h4Var2.d();
                    C1627r4.G0((C1627r4) h4Var2.f17338s, j5);
                }
                return;
            case 1:
                Method method = this.f17970e;
                Sn sn = (Sn) this.f16696i;
                sn.f11889s = Collections.EMPTY_LIST;
                int intValue = ((Integer) method.invoke((Object) null, new Object[]{(List) sn.f11889s})).intValue();
                synchronized (this.f17969d) {
                    C1190h4 h4Var3 = this.f17969d;
                    int a6 = C1766uB.a(intValue);
                    h4Var3.d();
                    C1627r4.h0((C1627r4) h4Var3.f17338s, a6);
                }
                return;
            case 2:
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) this.f16696i;
                if (stackTraceElementArr != null) {
                    W4 w42 = new W4((String) this.f17970e.invoke((Object) null, new Object[]{stackTraceElementArr}));
                    synchronized (this.f17969d) {
                        try {
                            C1190h4 h4Var4 = this.f17969d;
                            long longValue = w42.f12504G.longValue();
                            h4Var4.d();
                            C1627r4.G((C1627r4) h4Var4.f17338s, longValue);
                            if (((Boolean) w42.f12505H).booleanValue()) {
                                C1190h4 h4Var5 = this.f17969d;
                                int i6 = 1;
                                if (true != ((Boolean) w42.I).booleanValue()) {
                                    i6 = 2;
                                }
                                h4Var5.d();
                                C1627r4.f0((C1627r4) h4Var5.f17338s, i6);
                            } else {
                                C1190h4 h4Var6 = this.f17969d;
                                h4Var6.d();
                                C1627r4.f0((C1627r4) h4Var6.f17338s, 3);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            default:
                View view = (View) this.f16696i;
                if (view != null) {
                    D7 d7 = H7.f10123u3;
                    r rVar = r.f3035d;
                    Boolean bool = (Boolean) rVar.f3038c.a(d7);
                    Boolean bool2 = (Boolean) rVar.f3038c.a(H7.Ha);
                    DisplayMetrics displayMetrics = this.f17966a.f14368a.getResources().getDisplayMetrics();
                    ? pbVar = new C1554pb();
                    HashMap d6 = C1554pb.d((String) this.f17970e.invoke((Object) null, new Object[]{view, displayMetrics, bool, bool2}));
                    if (d6 != null) {
                        pbVar.f14790F = (Long) d6.get(0);
                        pbVar.f14791G = (Long) d6.get(1);
                        pbVar.f14792H = (Long) d6.get(2);
                        pbVar.I = (Long) d6.get(3);
                        pbVar.f14793J = (Long) d6.get(4);
                    }
                    C1540p4 w6 = C1584q4.w();
                    long longValue2 = pbVar.f14790F.longValue();
                    w6.d();
                    C1584q4.y((C1584q4) w6.f17338s, longValue2);
                    long longValue3 = pbVar.f14791G.longValue();
                    w6.d();
                    C1584q4.A((C1584q4) w6.f17338s, longValue3);
                    long longValue4 = pbVar.f14792H.longValue();
                    w6.d();
                    C1584q4.B((C1584q4) w6.f17338s, longValue4);
                    if (bool2.booleanValue()) {
                        long longValue5 = pbVar.f14793J.longValue();
                        w6.d();
                        C1584q4.z((C1584q4) w6.f17338s, longValue5);
                    }
                    if (bool.booleanValue()) {
                        long longValue6 = pbVar.I.longValue();
                        w6.d();
                        C1584q4.x((C1584q4) w6.f17338s, longValue6);
                    }
                    C1190h4 h4Var7 = this.f17969d;
                    h4Var7.d();
                    C1627r4.a0((C1627r4) h4Var7.f17338s, (C1584q4) w6.b());
                    return;
                }
                return;
        }
    }

    public C1716t5(C1191h5 h5Var, C1190h4 h4Var, int i6, C1974z zVar) {
        super(h5Var, "mkxT9wGwpYvc37eJUy/mO8MzFK5vy/fyoqxDYyLTauyqugfjwzRoZnGwCYMOffWM", "yrKApWIiogD/j2z8LlUnSlw79Wsq7FxRW56QjqqoswM=", h4Var, i6, 85);
        this.f16696i = zVar;
    }

    public C1716t5(C1191h5 h5Var, C1190h4 h4Var, int i6, Sn sn) {
        super(h5Var, "YKQeaDOOJVYHYUK9Ci1tFvlnBAOpZht8/yLFuhAxLhcKuJay9vHjP+2zexHIKVEK", "wbzNkREEDJTKf6ocL1NI4RyoZkRM8VXZy0kVyFaQp5o=", h4Var, i6, 94);
        this.f16696i = sn;
    }

    public C1716t5(C1191h5 h5Var, C1190h4 h4Var, int i6, StackTraceElement[] stackTraceElementArr) {
        super(h5Var, "DRZosogAisEOArK1SbKuv10KbVGKzJ5DHp2JnkR+iImfs1q87b6G3b1Ooqruee6b", "2FHp0bJQtrPbapHMX5Elki045HOFEBY5oxw0JLn9yqA=", h4Var, i6, 45);
        this.f16696i = stackTraceElementArr;
    }
}
