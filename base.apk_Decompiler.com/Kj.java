package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0138f0;
import M1.C0142h0;
import M1.r;
import Q1.a;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p2.C2574b;

public final class Kj implements C1693sj {

    /* renamed from: a  reason: collision with root package name */
    public final C0826Ta f10549a;

    /* renamed from: b  reason: collision with root package name */
    public final Ch f10550b;

    /* renamed from: c  reason: collision with root package name */
    public final C1691sh f10551c;

    /* renamed from: d  reason: collision with root package name */
    public final Bi f10552d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f10553e;

    /* renamed from: f  reason: collision with root package name */
    public final C1700sq f10554f;

    /* renamed from: g  reason: collision with root package name */
    public final a f10555g;

    /* renamed from: h  reason: collision with root package name */
    public final Dq f10556h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f10557i = false;
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public boolean f10558k = true;

    /* renamed from: l  reason: collision with root package name */
    public final C0805Qa f10559l;

    /* renamed from: m  reason: collision with root package name */
    public final C0812Ra f10560m;

    public Kj(C0805Qa qa, C0812Ra ra, C0826Ta ta, Ch ch, C1691sh shVar, Bi bi, Context context, C1700sq sqVar, a aVar, Dq dq) {
        this.f10559l = qa;
        this.f10560m = ra;
        this.f10549a = ta;
        this.f10550b = ch;
        this.f10551c = shVar;
        this.f10552d = bi;
        this.f10553e = context;
        this.f10554f = sqVar;
        this.f10555g = aVar;
        this.f10556h = dq;
    }

    public static final HashMap v(Map map) {
        HashMap hashMap = new HashMap();
        if (map == null) {
            return hashMap;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        hashMap.put((String) entry.getKey(), view);
                    }
                }
            } finally {
            }
        }
        return hashMap;
    }

    public final void B() {
    }

    public final boolean D() {
        return true;
    }

    public final void F() {
        this.j = true;
    }

    public final void Y(String str) {
    }

    public final int a() {
        return 0;
    }

    public final void b(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        boolean z3;
        try {
            if (!this.f10557i) {
                this.f10557i = m.f2706B.f2720n.p(this.f10553e, this.f10555g.f5011r, this.f10554f.f16574C.toString(), this.f10556h.f9376f);
            }
            if (this.f10558k) {
                C0826Ta ta = this.f10549a;
                Ch ch = this.f10550b;
                if (ta != null) {
                    if (!ta.D()) {
                        ta.x();
                        ch.a();
                        return;
                    }
                }
                boolean z6 = false;
                C0805Qa qa = this.f10559l;
                if (qa != null) {
                    Parcel L12 = qa.L1(qa.R(), 13);
                    ClassLoader classLoader = F5.f9578a;
                    if (L12.readInt() != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    L12.recycle();
                    if (!z3) {
                        qa.U2(qa.R(), 10);
                        ch.a();
                        return;
                    }
                }
                C0812Ra ra = this.f10560m;
                if (ra != null) {
                    Parcel L13 = ra.L1(ra.R(), 11);
                    ClassLoader classLoader2 = F5.f9578a;
                    if (L13.readInt() != 0) {
                        z6 = true;
                    }
                    L13.recycle();
                    if (!z6) {
                        ra.U2(ra.R(), 8);
                        ch.a();
                    }
                }
            }
        } catch (RemoteException e4) {
            j.j("Failed to call recordImpression", e4);
        }
    }

    public final JSONObject c(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    public final void d() {
    }

    public final void e(View view) {
    }

    public final boolean g(Bundle bundle) {
        return false;
    }

    public final boolean h() {
        return this.f10554f.f16581L;
    }

    public final void i() {
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(android.view.View r14, java.util.Map r15, java.util.Map r16, com.google.android.gms.internal.ads.Ij r17, com.google.android.gms.internal.ads.Ij r18) {
        /*
            r13 = this;
            p2.b r0 = new p2.b     // Catch:{ RemoteException -> 0x0032 }
            r0.<init>(r14)     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.sq r14 = r13.f10554f     // Catch:{ RemoteException -> 0x0032 }
            org.json.JSONObject r14 = r14.f16613j0     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10154z1     // Catch:{ RemoteException -> 0x0032 }
            M1.r r2 = M1.r.f3035d     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ RemoteException -> 0x0032 }
            java.lang.Object r1 = r2.a(r1)     // Catch:{ RemoteException -> 0x0032 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ RemoteException -> 0x0032 }
            boolean r1 = r1.booleanValue()     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.Ta r2 = r13.f10549a
            com.google.android.gms.internal.ads.Ra r3 = r13.f10560m
            com.google.android.gms.internal.ads.Qa r4 = r13.f10559l
            r5 = 1
            if (r1 == 0) goto L_0x00e5
            int r1 = r14.length()     // Catch:{ RemoteException -> 0x0032 }
            if (r1 != 0) goto L_0x002a
            goto L_0x00e5
        L_0x002a:
            if (r15 != 0) goto L_0x0036
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ RemoteException -> 0x0032 }
            r1.<init>()     // Catch:{ RemoteException -> 0x0032 }
            goto L_0x0037
        L_0x0032:
            r0 = move-exception
            r14 = r0
            goto L_0x0153
        L_0x0036:
            r1 = r15
        L_0x0037:
            if (r16 != 0) goto L_0x003f
            java.util.HashMap r6 = new java.util.HashMap     // Catch:{ RemoteException -> 0x0032 }
            r6.<init>()     // Catch:{ RemoteException -> 0x0032 }
            goto L_0x0041
        L_0x003f:
            r6 = r16
        L_0x0041:
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ RemoteException -> 0x0032 }
            r7.<init>()     // Catch:{ RemoteException -> 0x0032 }
            r7.putAll(r1)     // Catch:{ RemoteException -> 0x0032 }
            r7.putAll(r6)     // Catch:{ RemoteException -> 0x0032 }
            java.util.Iterator r1 = r14.keys()     // Catch:{ RemoteException -> 0x0032 }
        L_0x0050:
            boolean r6 = r1.hasNext()     // Catch:{ RemoteException -> 0x0032 }
            if (r6 == 0) goto L_0x00e5
            java.lang.Object r6 = r1.next()     // Catch:{ RemoteException -> 0x0032 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ RemoteException -> 0x0032 }
            org.json.JSONArray r8 = r14.optJSONArray(r6)     // Catch:{ RemoteException -> 0x0032 }
            if (r8 == 0) goto L_0x0050
            java.lang.Object r9 = r7.get(r6)     // Catch:{ RemoteException -> 0x0032 }
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9     // Catch:{ RemoteException -> 0x0032 }
            r10 = 0
            if (r9 != 0) goto L_0x006e
        L_0x006b:
            r5 = r10
            goto L_0x00e5
        L_0x006e:
            java.lang.Object r9 = r9.get()     // Catch:{ RemoteException -> 0x0032 }
            if (r9 != 0) goto L_0x0075
            goto L_0x006b
        L_0x0075:
            java.lang.Class r9 = r9.getClass()     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.f9825A1     // Catch:{ RemoteException -> 0x0032 }
            M1.r r12 = M1.r.f3035d     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F7 r12 = r12.f3038c     // Catch:{ RemoteException -> 0x0032 }
            java.lang.Object r11 = r12.a(r11)     // Catch:{ RemoteException -> 0x0032 }
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch:{ RemoteException -> 0x0032 }
            boolean r11 = r11.booleanValue()     // Catch:{ RemoteException -> 0x0032 }
            if (r11 == 0) goto L_0x00b7
            java.lang.String r11 = "3010"
            boolean r6 = r6.equals(r11)     // Catch:{ RemoteException -> 0x0032 }
            if (r6 == 0) goto L_0x00b7
            r6 = 0
            if (r2 == 0) goto L_0x009b
            p2.a r9 = r2.n()     // Catch:{ RemoteException -> 0x00b0 }
            goto L_0x00aa
        L_0x009b:
            if (r4 == 0) goto L_0x00a2
            p2.a r9 = r4.F3()     // Catch:{ RemoteException -> 0x00b0 }
            goto L_0x00aa
        L_0x00a2:
            if (r3 == 0) goto L_0x00a9
            p2.a r9 = r3.F3()     // Catch:{ RemoteException -> 0x00b0 }
            goto L_0x00aa
        L_0x00a9:
            r9 = r6
        L_0x00aa:
            if (r9 == 0) goto L_0x00b0
            java.lang.Object r6 = p2.C2574b.j2(r9)     // Catch:{  }
        L_0x00b0:
            if (r6 != 0) goto L_0x00b3
            goto L_0x006b
        L_0x00b3:
            java.lang.Class r9 = r6.getClass()     // Catch:{ RemoteException -> 0x0032 }
        L_0x00b7:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ JSONException -> 0x0050 }
            r6.<init>()     // Catch:{ JSONException -> 0x0050 }
            com.google.android.gms.internal.measurement.C2051g2.y(r8, r6)     // Catch:{ JSONException -> 0x0050 }
            L1.m r8 = L1.m.f2706B     // Catch:{ JSONException -> 0x0050 }
            P1.K r8 = r8.f2710c     // Catch:{ JSONException -> 0x0050 }
            android.content.Context r8 = r13.f10553e     // Catch:{ JSONException -> 0x0050 }
            java.lang.ClassLoader r8 = r8.getClassLoader()     // Catch:{ JSONException -> 0x0050 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ JSONException -> 0x0050 }
        L_0x00cd:
            boolean r11 = r6.hasNext()     // Catch:{ JSONException -> 0x0050 }
            if (r11 == 0) goto L_0x006b
            java.lang.Object r11 = r6.next()     // Catch:{ JSONException -> 0x0050 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ JSONException -> 0x0050 }
            java.lang.Class r11 = java.lang.Class.forName(r11, r10, r8)     // Catch:{ all -> 0x00cd }
            boolean r11 = r11.isAssignableFrom(r9)     // Catch:{ all -> 0x00cd }
            if (r11 == 0) goto L_0x00cd
            goto L_0x0050
        L_0x00e5:
            r13.f10558k = r5     // Catch:{ RemoteException -> 0x0032 }
            java.util.HashMap r14 = v(r15)     // Catch:{ RemoteException -> 0x0032 }
            java.util.HashMap r1 = v(r16)     // Catch:{ RemoteException -> 0x0032 }
            if (r2 == 0) goto L_0x00ff
            p2.b r3 = new p2.b     // Catch:{ RemoteException -> 0x0032 }
            r3.<init>(r14)     // Catch:{ RemoteException -> 0x0032 }
            p2.b r14 = new p2.b     // Catch:{ RemoteException -> 0x0032 }
            r14.<init>(r1)     // Catch:{ RemoteException -> 0x0032 }
            r2.r3(r0, r3, r14)     // Catch:{ RemoteException -> 0x0032 }
            goto L_0x0152
        L_0x00ff:
            r2 = 22
            if (r4 == 0) goto L_0x012a
            p2.b r3 = new p2.b     // Catch:{ RemoteException -> 0x0032 }
            r3.<init>(r14)     // Catch:{ RemoteException -> 0x0032 }
            p2.b r14 = new p2.b     // Catch:{ RemoteException -> 0x0032 }
            r14.<init>(r1)     // Catch:{ RemoteException -> 0x0032 }
            android.os.Parcel r1 = r4.R()     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r1, r0)     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r1, r3)     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r1, r14)     // Catch:{ RemoteException -> 0x0032 }
            r4.U2(r1, r2)     // Catch:{ RemoteException -> 0x0032 }
            android.os.Parcel r14 = r4.R()     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r14, r0)     // Catch:{ RemoteException -> 0x0032 }
            r0 = 12
            r4.U2(r14, r0)     // Catch:{ RemoteException -> 0x0032 }
            goto L_0x0152
        L_0x012a:
            if (r3 == 0) goto L_0x0152
            p2.b r4 = new p2.b     // Catch:{ RemoteException -> 0x0032 }
            r4.<init>(r14)     // Catch:{ RemoteException -> 0x0032 }
            p2.b r14 = new p2.b     // Catch:{ RemoteException -> 0x0032 }
            r14.<init>(r1)     // Catch:{ RemoteException -> 0x0032 }
            android.os.Parcel r1 = r3.R()     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r1, r0)     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r1, r4)     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r1, r14)     // Catch:{ RemoteException -> 0x0032 }
            r3.U2(r1, r2)     // Catch:{ RemoteException -> 0x0032 }
            android.os.Parcel r14 = r3.R()     // Catch:{ RemoteException -> 0x0032 }
            com.google.android.gms.internal.ads.F5.e(r14, r0)     // Catch:{ RemoteException -> 0x0032 }
            r0 = 10
            r3.U2(r14, r0)     // Catch:{ RemoteException -> 0x0032 }
        L_0x0152:
            return
        L_0x0153:
            java.lang.String r0 = "Failed to call trackView"
            Q1.j.j(r0, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Kj.k(android.view.View, java.util.Map, java.util.Map, com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.Ij):void");
    }

    public final void l(C0138f0 f0Var) {
        j.i("Mute This Ad is not supported for 3rd party ads");
    }

    public final void m(View view, View view2, Map map, Map map2, boolean z3, ImageView.ScaleType scaleType) {
        if (!this.j || !this.f10554f.f16581L) {
            u(view);
        }
    }

    public final void n(Bundle bundle) {
    }

    public final void o() {
    }

    public final void p(View view) {
        try {
            C2574b bVar = new C2574b(view);
            C0826Ta ta = this.f10549a;
            if (ta != null) {
                ta.v2(bVar);
                return;
            }
            C0805Qa qa = this.f10559l;
            if (qa != null) {
                Parcel R6 = qa.R();
                F5.e(R6, bVar);
                qa.U2(R6, 16);
                return;
            }
            C0812Ra ra = this.f10560m;
            if (ra != null) {
                Parcel R7 = ra.R();
                F5.e(R7, bVar);
                ra.U2(R7, 14);
            }
        } catch (RemoteException e4) {
            j.j("Failed to call untrackView", e4);
        }
    }

    public final void q(C0142h0 h0Var) {
        j.i("Mute This Ad is not supported for 3rd party ads");
    }

    public final void r(Bundle bundle) {
    }

    public final JSONObject s(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    public final void t(View view, View view2, Map map, Map map2, boolean z3, ImageView.ScaleType scaleType, int i6) {
        if (!this.j) {
            j.i("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (!this.f10554f.f16581L) {
            j.i("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        } else {
            u(view2);
        }
    }

    public final void u(View view) {
        boolean z3;
        C0826Ta ta = this.f10549a;
        Bi bi = this.f10552d;
        C1691sh shVar = this.f10551c;
        if (ta != null) {
            try {
                if (!ta.j0()) {
                    ta.Y0(new C2574b(view));
                    shVar.onAdClicked();
                    if (((Boolean) r.f3035d.f3038c.a(H7.wa)).booleanValue()) {
                        bi.A();
                        return;
                    }
                    return;
                }
            } catch (RemoteException e4) {
                j.j("Failed to call handleClick", e4);
                return;
            }
        }
        boolean z6 = false;
        C0805Qa qa = this.f10559l;
        if (qa != null) {
            Parcel L12 = qa.L1(qa.R(), 14);
            ClassLoader classLoader = F5.f9578a;
            if (L12.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            L12.recycle();
            if (!z3) {
                C2574b bVar = new C2574b(view);
                Parcel R6 = qa.R();
                F5.e(R6, bVar);
                qa.U2(R6, 11);
                shVar.onAdClicked();
                if (((Boolean) r.f3035d.f3038c.a(H7.wa)).booleanValue()) {
                    bi.A();
                    return;
                }
                return;
            }
        }
        C0812Ra ra = this.f10560m;
        if (ra != null) {
            Parcel L13 = ra.L1(ra.R(), 12);
            ClassLoader classLoader2 = F5.f9578a;
            if (L13.readInt() != 0) {
                z6 = true;
            }
            L13.recycle();
            if (!z6) {
                C2574b bVar2 = new C2574b(view);
                Parcel R7 = ra.R();
                F5.e(R7, bVar2);
                ra.U2(R7, 9);
                shVar.onAdClicked();
                if (((Boolean) r.f3035d.f3038c.a(H7.wa)).booleanValue()) {
                    bi.A();
                }
            }
        }
    }

    public final void j(C1195h9 h9Var) {
    }

    public final void f(View view, MotionEvent motionEvent) {
    }
}
