package com.google.android.gms.internal.ads;

import N2.c;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final /* synthetic */ class Oj implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f11236a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f11237b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f11238c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f11239d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ c f11240e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ JSONObject f11241f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ c f11242g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ c f11243h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ c f11244i;
    public final /* synthetic */ c j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ c f11245k;

    public /* synthetic */ Oj(Kq kq, c cVar, c cVar2, c cVar3, c cVar4, c cVar5, JSONObject jSONObject, c cVar6, c cVar7, c cVar8, c cVar9, c cVar10) {
        this.f11236a = cVar;
        this.f11237b = cVar2;
        this.f11238c = cVar3;
        this.f11239d = cVar4;
        this.f11240e = cVar5;
        this.f11241f = jSONObject;
        this.f11242g = cVar6;
        this.f11243h = cVar7;
        this.f11244i = cVar8;
        this.j = cVar9;
        this.f11245k = cVar10;
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 275 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r12 = this;
            r0 = 1
            N2.c r1 = r12.f11236a
            N2.c r2 = r12.f11237b
            N2.c r3 = r12.f11238c
            N2.c r4 = r12.f11239d
            N2.c r5 = r12.f11240e
            org.json.JSONObject r6 = r12.f11241f
            N2.c r7 = r12.f11242g
            N2.c r8 = r12.f11243h
            N2.c r9 = r12.f11244i
            N2.c r10 = r12.j
            N2.c r11 = r12.f11245k
            java.lang.Object r1 = r1.get()
            com.google.android.gms.internal.ads.pj r1 = (com.google.android.gms.internal.ads.C1562pj) r1
            java.lang.Object r2 = r2.get()
            java.util.List r2 = (java.util.List) r2
            monitor-enter(r1)
            r1.f15935e = r2     // Catch:{ all -> 0x017e }
            monitor-exit(r1)
            java.lang.Object r2 = r3.get()
            com.google.android.gms.internal.ads.L8 r2 = (com.google.android.gms.internal.ads.L8) r2
            monitor-enter(r1)
            r1.f15948s = r2     // Catch:{ all -> 0x017b }
            monitor-exit(r1)
            java.lang.Object r2 = r4.get()
            com.google.android.gms.internal.ads.L8 r2 = (com.google.android.gms.internal.ads.L8) r2
            monitor-enter(r1)
            r1.f15949t = r2     // Catch:{ all -> 0x0178 }
            monitor-exit(r1)
            java.lang.Object r2 = r5.get()
            com.google.android.gms.internal.ads.H8 r2 = (com.google.android.gms.internal.ads.H8) r2
            monitor-enter(r1)
            r1.f15933c = r2     // Catch:{ all -> 0x0175 }
            monitor-exit(r1)
            java.lang.String r2 = "mute"
            org.json.JSONObject r2 = r6.optJSONObject(r2)
            if (r2 != 0) goto L_0x0052
            com.google.android.gms.internal.ads.Ku r2 = com.google.android.gms.internal.ads.Mu.f10874s
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.C0960bv.f13573v
            goto L_0x0085
        L_0x0052:
            java.lang.String r3 = "reasons"
            org.json.JSONArray r2 = r2.optJSONArray(r3)
            if (r2 == 0) goto L_0x0081
            int r3 = r2.length()
            if (r3 > 0) goto L_0x0061
            goto L_0x0081
        L_0x0061:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 0
        L_0x0067:
            int r5 = r2.length()
            if (r4 >= r5) goto L_0x007c
            org.json.JSONObject r5 = r2.optJSONObject(r4)
            M1.K0 r5 = com.google.android.gms.internal.ads.Tj.e(r5)
            if (r5 == 0) goto L_0x007a
            r3.add(r5)
        L_0x007a:
            int r4 = r4 + r0
            goto L_0x0067
        L_0x007c:
            com.google.android.gms.internal.ads.Mu r2 = com.google.android.gms.internal.ads.Mu.p(r3)
            goto L_0x0085
        L_0x0081:
            com.google.android.gms.internal.ads.Ku r2 = com.google.android.gms.internal.ads.Mu.f10874s
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.C0960bv.f13573v
        L_0x0085:
            monitor-enter(r1)
            r1.f15936f = r2     // Catch:{ all -> 0x0172 }
            monitor-exit(r1)
            java.lang.String r2 = "mute"
            org.json.JSONObject r2 = r6.optJSONObject(r2)
            if (r2 != 0) goto L_0x0092
            goto L_0x009f
        L_0x0092:
            java.lang.String r3 = "default_reason"
            org.json.JSONObject r2 = r2.optJSONObject(r3)
            if (r2 == 0) goto L_0x009f
            M1.K0 r2 = com.google.android.gms.internal.ads.Tj.e(r2)
            goto L_0x00a0
        L_0x009f:
            r2 = 0
        L_0x00a0:
            monitor-enter(r1)
            r1.f15937g = r2     // Catch:{ all -> 0x016f }
            monitor-exit(r1)
            java.lang.Object r2 = r7.get()
            com.google.android.gms.internal.ads.Ke r2 = (com.google.android.gms.internal.ads.C0767Ke) r2
            if (r2 == 0) goto L_0x00cb
            monitor-enter(r1)
            r1.f15939i = r2     // Catch:{ all -> 0x00c8 }
            monitor-exit(r1)
            android.view.View r3 = r2.L()
            monitor-enter(r1)
            r1.f15944o = r3     // Catch:{ all -> 0x00c5 }
            monitor-exit(r1)
            com.google.android.gms.internal.ads.We r2 = r2.o()
            monitor-enter(r1)
            r1.f15932b = r2     // Catch:{ all -> 0x00c3 }
            monitor-exit(r1)
            goto L_0x00cb
        L_0x00c1:
            monitor-exit(r1)     // Catch:{ all -> 0x00c3 }
            throw r0
        L_0x00c3:
            r0 = move-exception
            goto L_0x00c1
        L_0x00c5:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00c5 }
            throw r0
        L_0x00c8:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00c8 }
            throw r0
        L_0x00cb:
            android.os.Bundle r2 = r1.h()
            java.lang.Object r3 = r8.get()
            android.os.Bundle r3 = (android.os.Bundle) r3
            r2.putAll(r3)
            java.lang.Object r2 = r9.get()
            com.google.android.gms.internal.ads.Ke r2 = (com.google.android.gms.internal.ads.C0767Ke) r2
            if (r2 == 0) goto L_0x00f3
            monitor-enter(r1)
            r1.j = r2     // Catch:{ all -> 0x00f0 }
            monitor-exit(r1)
            android.view.View r2 = r2.L()
            monitor-enter(r1)
            r1.f15945p = r2     // Catch:{ all -> 0x00ed }
            monitor-exit(r1)
            goto L_0x00f3
        L_0x00ed:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00ed }
            throw r0
        L_0x00f0:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00f0 }
            throw r0
        L_0x00f3:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10029f5
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0123
            java.lang.String r2 = "template_id"
            int r2 = r6.optInt(r2)
            r3 = 3
            if (r2 != r3) goto L_0x010f
            goto L_0x0123
        L_0x010f:
            monitor-enter(r1)
            r1.f15942m = r10     // Catch:{ all -> 0x0120 }
            monitor-exit(r1)
            com.google.android.gms.internal.ads.Fd r2 = new com.google.android.gms.internal.ads.Fd
            r2.<init>()
            monitor-enter(r1)
            r1.f15943n = r2     // Catch:{ all -> 0x011d }
            monitor-exit(r1)
            goto L_0x0133
        L_0x011d:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x011d }
            throw r0
        L_0x0120:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0120 }
            throw r0
        L_0x0123:
            java.lang.Object r2 = r10.get()
            com.google.android.gms.internal.ads.Ke r2 = (com.google.android.gms.internal.ads.C0767Ke) r2
            if (r2 == 0) goto L_0x0133
            monitor-enter(r1)
            r1.f15940k = r2     // Catch:{ all -> 0x0130 }
            monitor-exit(r1)
            goto L_0x0133
        L_0x0130:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0130 }
            throw r0
        L_0x0133:
            java.lang.Object r2 = r11.get()
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x013d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x016e
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.ads.Vj r3 = (com.google.android.gms.internal.ads.Vj) r3
            int r4 = r3.f12456a
            if (r4 == r0) goto L_0x0166
            java.lang.String r4 = r3.f12457b
            com.google.android.gms.internal.ads.B8 r3 = r3.f12459d
            monitor-enter(r1)
            if (r3 != 0) goto L_0x015d
            s.j r3 = r1.f15951v     // Catch:{ all -> 0x015b }
            r3.remove(r4)     // Catch:{ all -> 0x015b }
            monitor-exit(r1)
            goto L_0x013d
        L_0x015b:
            r0 = move-exception
            goto L_0x0164
        L_0x015d:
            s.j r5 = r1.f15951v     // Catch:{ all -> 0x015b }
            r5.put(r4, r3)     // Catch:{ all -> 0x015b }
            monitor-exit(r1)
            goto L_0x013d
        L_0x0164:
            monitor-exit(r1)     // Catch:{ all -> 0x015b }
            throw r0
        L_0x0166:
            java.lang.String r4 = r3.f12457b
            java.lang.String r3 = r3.f12458c
            r1.d(r4, r3)
            goto L_0x013d
        L_0x016e:
            return r1
        L_0x016f:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x016f }
            throw r0
        L_0x0172:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0172 }
            throw r0
        L_0x0175:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0175 }
            throw r0
        L_0x0178:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0178 }
            throw r0
        L_0x017b:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x017b }
            throw r0
        L_0x017e:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x017e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Oj.call():java.lang.Object");
    }
}
