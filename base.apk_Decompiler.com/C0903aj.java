package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0138f0;
import M1.C0142h0;
import M1.C0159q;
import M1.K0;
import M1.r;
import P1.K;
import Q1.a;
import Q1.e;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Map;
import m2.C2399a;
import o2.C2502a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.aj  reason: case insensitive filesystem */
public final class C0903aj implements C1693sj {

    /* renamed from: A  reason: collision with root package name */
    public long f13260A = 0;

    /* renamed from: B  reason: collision with root package name */
    public long f13261B = 0;

    /* renamed from: C  reason: collision with root package name */
    public C0138f0 f13262C;

    /* renamed from: D  reason: collision with root package name */
    public final C2001zj f13263D;

    /* renamed from: a  reason: collision with root package name */
    public final Context f13264a;

    /* renamed from: b  reason: collision with root package name */
    public final C1737tj f13265b;

    /* renamed from: c  reason: collision with root package name */
    public final JSONObject f13266c;

    /* renamed from: d  reason: collision with root package name */
    public final C1563pk f13267d;

    /* renamed from: e  reason: collision with root package name */
    public final C1562pj f13268e;

    /* renamed from: f  reason: collision with root package name */
    public final T4 f13269f;

    /* renamed from: g  reason: collision with root package name */
    public final Ch f13270g;

    /* renamed from: h  reason: collision with root package name */
    public final C1691sh f13271h;

    /* renamed from: i  reason: collision with root package name */
    public final Bi f13272i;
    public final C1700sq j;

    /* renamed from: k  reason: collision with root package name */
    public final a f13273k;

    /* renamed from: l  reason: collision with root package name */
    public final Dq f13274l;

    /* renamed from: m  reason: collision with root package name */
    public final C1295jg f13275m;

    /* renamed from: n  reason: collision with root package name */
    public final Bj f13276n;

    /* renamed from: o  reason: collision with root package name */
    public final C2399a f13277o;

    /* renamed from: p  reason: collision with root package name */
    public final Ai f13278p;

    /* renamed from: q  reason: collision with root package name */
    public final Qr f13279q;

    /* renamed from: r  reason: collision with root package name */
    public final Gk f13280r;

    /* renamed from: s  reason: collision with root package name */
    public final C1745tr f13281s;

    /* renamed from: t  reason: collision with root package name */
    public final Em f13282t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f13283u = false;

    /* renamed from: v  reason: collision with root package name */
    public boolean f13284v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f13285w = false;

    /* renamed from: x  reason: collision with root package name */
    public boolean f13286x = false;

    /* renamed from: y  reason: collision with root package name */
    public Point f13287y = new Point();

    /* renamed from: z  reason: collision with root package name */
    public Point f13288z = new Point();

    public C0903aj(Context context, C1737tj tjVar, JSONObject jSONObject, C1563pk pkVar, C1562pj pjVar, T4 t4, Ch ch, C1691sh shVar, Bi bi, C1700sq sqVar, a aVar, Dq dq, C1295jg jgVar, Bj bj, C2399a aVar2, Ai ai, Qr qr, C1745tr trVar, Em em, Gk gk, C2001zj zjVar) {
        this.f13264a = context;
        this.f13265b = tjVar;
        this.f13266c = jSONObject;
        this.f13267d = pkVar;
        this.f13268e = pjVar;
        this.f13269f = t4;
        this.f13270g = ch;
        this.f13271h = shVar;
        this.f13272i = bi;
        this.j = sqVar;
        this.f13273k = aVar;
        this.f13274l = dq;
        this.f13275m = jgVar;
        this.f13276n = bj;
        this.f13277o = aVar2;
        this.f13278p = ai;
        this.f13279q = qr;
        this.f13281s = trVar;
        this.f13282t = em;
        this.f13280r = gk;
        this.f13263D = zjVar;
    }

    public final void B() {
        x((JSONObject) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, (String) null, (JSONObject) null, false, (View) null);
    }

    public final boolean D() {
        if (a() == 0) {
            return true;
        }
        if (!((Boolean) r.f3035d.f3038c.a(H7.kb)).booleanValue()) {
            return true;
        }
        return this.f13274l.f9379i.f9301A;
    }

    public final void F() {
        this.f13286x = true;
    }

    public final void Y(String str) {
        z((View) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, str, (JSONObject) null, (JSONObject) null, false, false);
    }

    public final int a() {
        Dq dq = this.f13274l;
        if (dq.f9379i == null) {
            return 0;
        }
        if (!((Boolean) r.f3035d.f3038c.a(H7.kb)).booleanValue()) {
            return 0;
        }
        return dq.f9379i.f9311z;
    }

    public final void b(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f13264a;
        x(C2502a.z(context, view), C2502a.w(context, map, map2, view, scaleType), C2502a.y(view), C2502a.x(context, view), u(view), (JSONObject) null, C2502a.A(context, this.j), view);
    }

    public final JSONObject c(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f13264a;
        JSONObject w6 = C2502a.w(context, map, map2, view, scaleType);
        JSONObject z3 = C2502a.z(context, view);
        JSONObject y2 = C2502a.y(view);
        JSONObject x6 = C2502a.x(context, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", w6);
            jSONObject.put("ad_view_signal", z3);
            jSONObject.put("scroll_view_signal", y2);
            jSONObject.put("lock_screen_signal", x6);
            return jSONObject;
        } catch (JSONException e4) {
            j.g("Unable to create native ad view signals JSON.", e4);
            return null;
        }
    }

    public final void d() {
        View view;
        if (this.f13266c.optBoolean("custom_one_point_five_click_enabled", false)) {
            Bj bj = this.f13276n;
            if (bj.f8993t != null && bj.f8996w != null) {
                bj.f8995v = null;
                bj.f8996w = null;
                WeakReference weakReference = bj.f8997x;
                if (!(weakReference == null || (view = (View) weakReference.get()) == null)) {
                    view.setClickable(false);
                    view.setOnClickListener((View.OnClickListener) null);
                    bj.f8997x = null;
                }
                try {
                    C1195h9 h9Var = bj.f8993t;
                    h9Var.U2(h9Var.R(), 2);
                } catch (RemoteException e4) {
                    j.k("#007 Could not call remote method.", e4);
                }
            }
        }
    }

    public final void e(View view) {
        if (!this.f13266c.optBoolean("custom_one_point_five_click_enabled", false)) {
            j.i("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        } else if (view != null) {
            Bj bj = this.f13276n;
            view.setOnClickListener(bj);
            view.setClickable(true);
            bj.f8997x = new WeakReference(view);
        }
    }

    public final void f(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        this.f13287y = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        this.f13277o.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        this.f13261B = currentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.f13280r.f9774a = motionEvent;
            this.f13260A = currentTimeMillis;
            this.f13288z = this.f13287y;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Point point = this.f13287y;
        obtain.setLocation((float) point.x, (float) point.y);
        this.f13269f.f11951b.a(obtain);
        obtain.recycle();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(android.os.Bundle r12) {
        /*
            r11 = this;
            java.lang.String r0 = "impression_reporting"
            boolean r0 = r11.w(r0)
            if (r0 != 0) goto L_0x000f
            java.lang.String r12 = "The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events."
            Q1.j.f(r12)
            r12 = 0
            return r12
        L_0x000f:
            M1.q r0 = M1.C0159q.f3029f
            Q1.e r0 = r0.f3030a
            r0.getClass()
            r1 = 0
            if (r12 == 0) goto L_0x0026
            org.json.JSONObject r12 = r0.i(r12)     // Catch:{ JSONException -> 0x001f }
            r8 = r12
            goto L_0x0027
        L_0x001f:
            r0 = move-exception
            r12 = r0
            java.lang.String r0 = "Error converting Bundle to JSON"
            Q1.j.g(r0, r12)
        L_0x0026:
            r8 = r1
        L_0x0027:
            com.google.android.gms.internal.ads.D7 r12 = com.google.android.gms.internal.ads.H7.gb
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r12 = r0.a(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x003d
            java.lang.String r1 = r11.u(r1)
        L_0x003d:
            r7 = r1
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r9 = 0
            r10 = 0
            r2 = r11
            boolean r12 = r2.x(r3, r4, r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0903aj.g(android.os.Bundle):boolean");
    }

    public final boolean h() {
        return this.f13266c.optBoolean("allow_custom_click_gesture", false);
    }

    public final void i() {
        C1563pk pkVar = this.f13267d;
        synchronized (pkVar) {
            Xv xv = pkVar.f15966m;
            if (xv != null) {
                Fi fi = new Fi(5, (byte) 0);
                xv.a(new C1575pw(0, xv, fi), pkVar.f15959e);
                pkVar.f15966m = null;
            }
        }
    }

    public final void j(C1195h9 h9Var) {
        if (!this.f13266c.optBoolean("custom_one_point_five_click_enabled", false)) {
            j.i("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        Bj bj = this.f13276n;
        bj.f8993t = h9Var;
        C1720t9 t9Var = bj.f8994u;
        C1563pk pkVar = bj.f8991r;
        if (t9Var != null) {
            pkVar.d("/unconfirmedClick", t9Var);
        }
        C1720t9 t9Var2 = new C1720t9(4, bj, h9Var);
        bj.f8994u = t9Var2;
        pkVar.c("/unconfirmedClick", t9Var2);
    }

    public final void k(View view, Map map, Map map2, Ij ij, Ij ij2) {
        this.f13287y = new Point();
        this.f13288z = new Point();
        if (!this.f13284v) {
            this.f13278p.m1(view);
            this.f13284v = true;
        }
        view.setOnTouchListener(ij);
        view.setClickable(true);
        view.setOnClickListener(ij2);
        C1295jg jgVar = this.f13275m;
        jgVar.getClass();
        jgVar.f14688A = new WeakReference(this);
        boolean B6 = C2502a.B(this.f13273k.f5013t);
        if (map != null) {
            for (Map.Entry value : map.entrySet()) {
                View view2 = (View) ((WeakReference) value.getValue()).get();
                if (view2 != null) {
                    if (B6) {
                        view2.setOnTouchListener(ij);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(ij2);
                }
            }
        }
        if (map2 != null) {
            for (Map.Entry value2 : map2.entrySet()) {
                View view3 = (View) ((WeakReference) value2.getValue()).get();
                if (view3 != null) {
                    if (B6) {
                        view3.setOnTouchListener(ij);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    public final void l(C0138f0 f0Var) {
        this.f13262C = f0Var;
    }

    public final void m(View view, View view2, Map map, Map map2, boolean z3, ImageView.ScaleType scaleType) {
        View view3;
        Context context = this.f13264a;
        JSONObject w6 = C2502a.w(context, map, map2, view2, scaleType);
        JSONObject z6 = C2502a.z(context, view2);
        JSONObject jSONObject = w6;
        JSONObject y2 = C2502a.y(view2);
        JSONObject jSONObject2 = z6;
        JSONObject x6 = C2502a.x(context, view2);
        String v6 = v(view, map);
        JSONObject v7 = C2502a.v(v6, context, this.f13288z, this.f13287y);
        if (true == ((Boolean) r.f3035d.f3038c.a(H7.H3)).booleanValue()) {
            view3 = view2;
        } else {
            view3 = view;
        }
        JSONObject jSONObject3 = jSONObject;
        String str = v6;
        JSONObject jSONObject4 = jSONObject2;
        JSONObject jSONObject5 = v7;
        z(view3, jSONObject4, jSONObject3, y2, x6, str, jSONObject5, (JSONObject) null, z3, false);
    }

    public final void n(Bundle bundle) {
        String str;
        if (bundle == null) {
            j.d("Click data is null. No click is reported.");
        } else if (!w("click_reporting")) {
            j.f("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
        } else {
            Bundle bundle2 = bundle.getBundle("click_signal");
            JSONObject jSONObject = null;
            if (bundle2 != null) {
                str = bundle2.getString("asset_id");
            } else {
                str = null;
            }
            e eVar = C0159q.f3029f.f3030a;
            eVar.getClass();
            try {
                jSONObject = eVar.i(bundle);
            } catch (JSONException e4) {
                j.g("Error converting Bundle to JSON", e4);
            }
            z((View) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, (JSONObject) null, str, (JSONObject) null, jSONObject, false, false);
        }
    }

    public final void o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f13266c);
            C7.n(this.f13267d.a("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression");
        } catch (JSONException e4) {
            j.g("", e4);
        }
    }

    public final void p(View view) {
        this.f13287y = new Point();
        this.f13288z = new Point();
        if (view != null) {
            Ai ai = this.f13278p;
            synchronized (ai) {
                if (ai.f8879t.containsKey(view)) {
                    ((M5) ai.f8879t.get(view)).f10779C.remove(ai);
                    ai.f8879t.remove(view);
                }
            }
        }
        this.f13284v = false;
    }

    public final void q(C0142h0 h0Var) {
        K0 k0;
        K0 k02;
        try {
            if (!this.f13285w) {
                C1745tr trVar = this.f13281s;
                C1700sq sqVar = this.j;
                Qr qr = this.f13279q;
                if (h0Var == null) {
                    C1562pj pjVar = this.f13268e;
                    synchronized (pjVar) {
                        k0 = pjVar.f15937g;
                    }
                    if (k0 != null) {
                        this.f13285w = true;
                        synchronized (pjVar) {
                            k02 = pjVar.f15937g;
                        }
                        qr.b(k02.f2902s, sqVar.f16639x0, trVar);
                        y();
                        return;
                    }
                }
                this.f13285w = true;
                qr.b(h0Var.c(), sqVar.f16639x0, trVar);
                y();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void r(Bundle bundle) {
        if (bundle == null) {
            j.d("Touch event data is null. No touch event is reported.");
        } else if (!w("touch_reporting")) {
            j.f("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
        } else {
            int i6 = bundle.getInt("duration_ms");
            this.f13269f.f11951b.i((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), i6);
        }
    }

    public final JSONObject s(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        JSONObject c2 = c(view, map, map2, scaleType);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f13286x && this.f13266c.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject.put("custom_click_gesture_eligible", true);
            }
            if (c2 != null) {
                jSONObject.put("nas", c2);
                return jSONObject;
            }
        } catch (JSONException e4) {
            j.g("Unable to create native click meta data JSON.", e4);
        }
        return jSONObject;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t(android.view.View r17, android.view.View r18, java.util.Map r19, java.util.Map r20, boolean r21, android.widget.ImageView.ScaleType r22, int r23) {
        /*
            r16 = this;
            r1 = r16
            r2 = r18
            r0 = r19
            org.json.JSONObject r3 = r1.f13266c
            java.lang.String r4 = "allow_sdk_custom_click_gesture"
            r5 = 0
            boolean r4 = r3.optBoolean(r4, r5)
            if (r4 == 0) goto L_0x0025
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.kb
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r4 = r6.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0025
            r4 = 1
            goto L_0x0026
        L_0x0025:
            r4 = r5
        L_0x0026:
            if (r4 != 0) goto L_0x0041
            boolean r6 = r1.f13286x
            if (r6 != 0) goto L_0x0032
            java.lang.String r0 = "Custom click reporting failed. enableCustomClickGesture is not set."
            Q1.j.d(r0)
            return
        L_0x0032:
            java.lang.String r6 = "allow_custom_click_gesture"
            boolean r5 = r3.optBoolean(r6, r5)
            if (r5 == 0) goto L_0x003b
            goto L_0x0041
        L_0x003b:
            java.lang.String r0 = "Custom click reporting failed. Ad unit id not in the allow list."
            Q1.j.d(r0)
            return
        L_0x0041:
            android.content.Context r5 = r1.f13264a
            r6 = r20
            r7 = r22
            org.json.JSONObject r6 = o2.C2502a.w(r5, r0, r6, r2, r7)
            org.json.JSONObject r7 = o2.C2502a.z(r5, r2)
            org.json.JSONObject r8 = o2.C2502a.y(r2)
            r9 = r4
            r4 = r6
            org.json.JSONObject r6 = o2.C2502a.x(r5, r2)
            r10 = r17
            java.lang.String r10 = r1.v(r10, r0)
            android.graphics.Point r0 = r1.f13288z
            android.graphics.Point r11 = r1.f13287y
            org.json.JSONObject r5 = o2.C2502a.v(r10, r5, r0, r11)
            if (r9 == 0) goto L_0x00c9
            java.lang.String r9 = "custom_click_gesture_signal"
            android.graphics.Point r0 = r1.f13288z     // Catch:{ JSONException -> 0x00ba }
            android.graphics.Point r11 = r1.f13287y     // Catch:{ JSONException -> 0x00ba }
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ Exception -> 0x00af }
            r12.<init>()     // Catch:{ Exception -> 0x00af }
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ Exception -> 0x008f }
            r13.<init>()     // Catch:{ Exception -> 0x008f }
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ Exception -> 0x008f }
            r14.<init>()     // Catch:{ Exception -> 0x008f }
            java.lang.String r15 = "y"
            java.lang.String r1 = "x"
            if (r0 == 0) goto L_0x0091
            int r2 = r0.x     // Catch:{ Exception -> 0x008f }
            r13.put(r1, r2)     // Catch:{ Exception -> 0x008f }
            int r0 = r0.y     // Catch:{ Exception -> 0x008f }
            r13.put(r15, r0)     // Catch:{ Exception -> 0x008f }
            goto L_0x0091
        L_0x008f:
            r0 = move-exception
            goto L_0x00b1
        L_0x0091:
            if (r11 == 0) goto L_0x009d
            int r0 = r11.x     // Catch:{ Exception -> 0x008f }
            r14.put(r1, r0)     // Catch:{ Exception -> 0x008f }
            int r0 = r11.y     // Catch:{ Exception -> 0x008f }
            r14.put(r15, r0)     // Catch:{ Exception -> 0x008f }
        L_0x009d:
            java.lang.String r0 = "start_point"
            r12.put(r0, r13)     // Catch:{ Exception -> 0x008f }
            java.lang.String r0 = "end_point"
            r12.put(r0, r14)     // Catch:{ Exception -> 0x008f }
            java.lang.String r0 = "duration_ms"
            r1 = r23
            r12.put(r0, r1)     // Catch:{ Exception -> 0x008f }
            goto L_0x00b6
        L_0x00af:
            r0 = move-exception
            r12 = 0
        L_0x00b1:
            java.lang.String r1 = "Error occurred while grabbing custom click gesture signals."
            Q1.j.g(r1, r0)     // Catch:{ JSONException -> 0x00ba }
        L_0x00b6:
            r3.put(r9, r12)     // Catch:{ JSONException -> 0x00ba }
            goto L_0x00c9
        L_0x00ba:
            r0 = move-exception
            java.lang.String r1 = "Error occurred while adding CustomClickGestureSignals to adJson."
            Q1.j.g(r1, r0)
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "FirstPartyNativeAdCore.performCustomClickGesture"
            r1.h(r2, r0)
        L_0x00c9:
            r9 = 0
            r11 = 1
            r1 = r8
            r8 = r5
            r5 = r1
            r1 = r16
            r2 = r18
            r3 = r7
            r7 = r10
            r10 = r21
            r1.z(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0903aj.t(android.view.View, android.view.View, java.util.Map, java.util.Map, boolean, android.widget.ImageView$ScaleType, int):void");
    }

    public final String u(View view) {
        if (!((Boolean) r.f3035d.f3038c.a(H7.f9826A3)).booleanValue()) {
            return null;
        }
        try {
            return this.f13269f.f11951b.e(this.f13264a, view, (Activity) null);
        } catch (Exception unused) {
            j.f("Exception getting data.");
            return null;
        }
    }

    public final String v(View view, Map map) {
        if (!(map == null || view == null)) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    return (String) entry.getKey();
                }
            }
        }
        int g6 = this.f13268e.g();
        if (g6 == 1) {
            return "1099";
        }
        if (g6 == 2) {
            return "2099";
        }
        if (g6 != 6) {
            return null;
        }
        return "3099";
    }

    public final boolean w(String str) {
        JSONObject optJSONObject = this.f13266c.optJSONObject("allow_pub_event_reporting");
        if (optJSONObject == null || !optJSONObject.optBoolean(str, false)) {
            return false;
        }
        return true;
    }

    public final boolean x(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, boolean z3, View view) {
        Context context = this.f13264a;
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.f13266c);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            if (((Boolean) r.f3035d.f3038c.a(H7.f9826A3)).booleanValue()) {
                jSONObject6.put("view_signals", str);
            }
            jSONObject6.put("policy_validator_enabled", z3);
            JSONObject jSONObject7 = new JSONObject();
            K k5 = m.f2706B.f2710c;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            try {
                int i6 = displayMetrics.widthPixels;
                C0159q qVar = C0159q.f3029f;
                jSONObject7.put("width", qVar.f3030a.f(context, i6));
                jSONObject7.put("height", qVar.f3030a.f(context, displayMetrics.heightPixels));
            } catch (JSONException unused) {
                jSONObject7 = null;
            }
            jSONObject6.put("screen", jSONObject7);
            boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.q8)).booleanValue();
            C1563pk pkVar = this.f13267d;
            if (booleanValue) {
                pkVar.c("/clickRecorded", new Zi(this, 1));
            } else {
                pkVar.c("/logScionEvent", new Zi(this, 0));
            }
            pkVar.c("/nativeImpression", new C1720t9(this, view));
            C7.n(pkVar.a("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression");
            if (this.f13283u) {
                return true;
            }
            this.f13283u = m.f2706B.f2720n.p(context, this.f13273k.f5011r, this.j.f16574C.toString(), this.f13274l.f9376f);
            return true;
        } catch (JSONException e4) {
            j.g("Unable to create impression JSON.", e4);
            return false;
        }
    }

    public final void y() {
        try {
            C0138f0 f0Var = this.f13262C;
            if (f0Var != null) {
                f0Var.U2(f0Var.R(), 1);
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d6 A[Catch:{ all -> 0x01a8, all -> 0x009b, JSONException -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e9 A[Catch:{ all -> 0x01a8, all -> 0x009b, JSONException -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00f6 A[Catch:{ Exception -> 0x00fc }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0185 A[Catch:{ all -> 0x01a8, all -> 0x009b, JSONException -> 0x007e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(android.view.View r13, org.json.JSONObject r14, org.json.JSONObject r15, org.json.JSONObject r16, org.json.JSONObject r17, java.lang.String r18, org.json.JSONObject r19, org.json.JSONObject r20, boolean r21, boolean r22) {
        /*
            r12 = this;
            java.lang.String r1 = "tracking_urls_and_actions"
            m2.a r2 = r12.f13277o
            com.google.android.gms.internal.ads.tj r0 = r12.f13265b
            java.lang.String r3 = "has_custom_click_handler"
            org.json.JSONObject r4 = r12.f13266c
            com.google.android.gms.internal.ads.pj r5 = r12.f13268e
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007e }
            r6.<init>()     // Catch:{ JSONException -> 0x007e }
            java.lang.String r7 = "ad"
            r6.put(r7, r4)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r7 = "asset_view_signal"
            r6.put(r7, r15)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r7 = "ad_view_signal"
            r6.put(r7, r14)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "click_signal"
            r7 = r19
            r6.put(r14, r7)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "scroll_view_signal"
            r7 = r16
            r6.put(r14, r7)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "lock_screen_signal"
            r7 = r17
            r6.put(r14, r7)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = r5.a()     // Catch:{ JSONException -> 0x007e }
            s.j r7 = r0.f16768g     // Catch:{ JSONException -> 0x007e }
            java.lang.Object r14 = r7.get(r14)     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.a9 r14 = (com.google.android.gms.internal.ads.C0885a9) r14     // Catch:{ JSONException -> 0x007e }
            r7 = 0
            r8 = 1
            if (r14 == 0) goto L_0x0047
            r14 = r8
            goto L_0x0048
        L_0x0047:
            r14 = r7
        L_0x0048:
            r6.put(r3, r14)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "provided_signals"
            r9 = r20
            r6.put(r14, r9)     // Catch:{ JSONException -> 0x007e }
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007e }
            r14.<init>()     // Catch:{ JSONException -> 0x007e }
            java.lang.String r9 = "asset_id"
            r10 = r18
            r14.put(r9, r10)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r9 = "template"
            int r10 = r5.g()     // Catch:{ JSONException -> 0x007e }
            r14.put(r9, r10)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r9 = "view_aware_api_used"
            r10 = r21
            r14.put(r9, r10)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r9 = "custom_mute_requested"
            com.google.android.gms.internal.ads.Dq r10 = r12.f13274l     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.D8 r10 = r10.f9379i     // Catch:{ JSONException -> 0x007e }
            if (r10 == 0) goto L_0x007c
            boolean r10 = r10.f9309x     // Catch:{ JSONException -> 0x007e }
            if (r10 == 0) goto L_0x007c
            r10 = r8
            goto L_0x0082
        L_0x007c:
            r10 = r7
            goto L_0x0082
        L_0x007e:
            r0 = move-exception
            r13 = r0
            goto L_0x01ac
        L_0x0082:
            r14.put(r9, r10)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r9 = "custom_mute_enabled"
            monitor-enter(r5)     // Catch:{ JSONException -> 0x007e }
            java.util.List r10 = r5.f15936f     // Catch:{ all -> 0x01a8 }
            monitor-exit(r5)     // Catch:{ JSONException -> 0x007e }
            boolean r10 = r10.isEmpty()     // Catch:{ JSONException -> 0x007e }
            if (r10 != 0) goto L_0x0099
            monitor-enter(r5)     // Catch:{ JSONException -> 0x007e }
            M1.K0 r10 = r5.f15937g     // Catch:{ all -> 0x009b }
            monitor-exit(r5)     // Catch:{ JSONException -> 0x007e }
            if (r10 == 0) goto L_0x0099
            r10 = r8
            goto L_0x009f
        L_0x0099:
            r10 = r7
            goto L_0x009f
        L_0x009b:
            r0 = move-exception
            r13 = r0
            monitor-exit(r5)     // Catch:{ all -> 0x009b }
            throw r13     // Catch:{ JSONException -> 0x007e }
        L_0x009f:
            r14.put(r9, r10)     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.Bj r9 = r12.f13276n     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.h9 r9 = r9.f8993t     // Catch:{ JSONException -> 0x007e }
            if (r9 == 0) goto L_0x00b5
            java.lang.String r9 = "custom_one_point_five_click_enabled"
            boolean r9 = r4.optBoolean(r9, r7)     // Catch:{ JSONException -> 0x007e }
            if (r9 == 0) goto L_0x00b5
            java.lang.String r9 = "custom_one_point_five_click_eligible"
            r14.put(r9, r8)     // Catch:{ JSONException -> 0x007e }
        L_0x00b5:
            java.lang.String r9 = "timestamp"
            r2.getClass()     // Catch:{ JSONException -> 0x007e }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ JSONException -> 0x007e }
            r14.put(r9, r10)     // Catch:{ JSONException -> 0x007e }
            boolean r9 = r12.f13286x     // Catch:{ JSONException -> 0x007e }
            if (r9 == 0) goto L_0x00d4
            java.lang.String r9 = "allow_custom_click_gesture"
            org.json.JSONObject r10 = r12.f13266c     // Catch:{ JSONException -> 0x007e }
            boolean r9 = r10.optBoolean(r9, r7)     // Catch:{ JSONException -> 0x007e }
            if (r9 == 0) goto L_0x00d4
            java.lang.String r9 = "custom_click_gesture_eligible"
            r14.put(r9, r8)     // Catch:{ JSONException -> 0x007e }
        L_0x00d4:
            if (r22 == 0) goto L_0x00db
            java.lang.String r9 = "is_custom_click_gesture"
            r14.put(r9, r8)     // Catch:{ JSONException -> 0x007e }
        L_0x00db:
            java.lang.String r9 = r5.a()     // Catch:{ JSONException -> 0x007e }
            s.j r0 = r0.f16768g     // Catch:{ JSONException -> 0x007e }
            java.lang.Object r0 = r0.get(r9)     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.a9 r0 = (com.google.android.gms.internal.ads.C0885a9) r0     // Catch:{ JSONException -> 0x007e }
            if (r0 == 0) goto L_0x00ea
            r7 = r8
        L_0x00ea:
            r14.put(r3, r7)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r3 = "click_signals"
            r7 = 0
            org.json.JSONObject r0 = r4.optJSONObject(r1)     // Catch:{ Exception -> 0x00fc }
            if (r0 != 0) goto L_0x00ff
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x00fc }
            r0.<init>()     // Catch:{ Exception -> 0x00fc }
            goto L_0x00ff
        L_0x00fc:
            r0 = move-exception
            r13 = r0
            goto L_0x0110
        L_0x00ff:
            java.lang.String r9 = "click_string"
            java.lang.String r0 = r0.optString(r9)     // Catch:{ Exception -> 0x00fc }
            com.google.android.gms.internal.ads.T4 r9 = r12.f13269f     // Catch:{ Exception -> 0x00fc }
            com.google.android.gms.internal.ads.R4 r9 = r9.f11951b     // Catch:{ Exception -> 0x00fc }
            android.content.Context r10 = r12.f13264a     // Catch:{ Exception -> 0x00fc }
            java.lang.String r13 = r9.g(r10, r0, r13)     // Catch:{ Exception -> 0x00fc }
            goto L_0x0116
        L_0x0110:
            java.lang.String r0 = "Exception obtaining click signals"
            Q1.j.g(r0, r13)     // Catch:{ JSONException -> 0x007e }
            r13 = r7
        L_0x0116:
            r14.put(r3, r13)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r13 = "open_chrome_custom_tab"
            r14.put(r13, r8)     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.D7 r13 = com.google.android.gms.internal.ads.H7.u8     // Catch:{ JSONException -> 0x007e }
            M1.r r0 = M1.r.f3035d     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.F7 r3 = r0.f3038c     // Catch:{ JSONException -> 0x007e }
            java.lang.Object r13 = r3.a(r13)     // Catch:{ JSONException -> 0x007e }
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch:{ JSONException -> 0x007e }
            boolean r13 = r13.booleanValue()     // Catch:{ JSONException -> 0x007e }
            if (r13 == 0) goto L_0x013b
            boolean r13 = m2.b.i()     // Catch:{ JSONException -> 0x007e }
            if (r13 == 0) goto L_0x013b
            java.lang.String r13 = "try_fallback_for_deep_link"
            r14.put(r13, r8)     // Catch:{ JSONException -> 0x007e }
        L_0x013b:
            com.google.android.gms.internal.ads.D7 r13 = com.google.android.gms.internal.ads.H7.v8     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c     // Catch:{ JSONException -> 0x007e }
            java.lang.Object r13 = r0.a(r13)     // Catch:{ JSONException -> 0x007e }
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch:{ JSONException -> 0x007e }
            boolean r13 = r13.booleanValue()     // Catch:{ JSONException -> 0x007e }
            if (r13 == 0) goto L_0x0156
            boolean r13 = m2.b.i()     // Catch:{ JSONException -> 0x007e }
            if (r13 == 0) goto L_0x0156
            java.lang.String r13 = "in_app_link_handling_for_android_11_enabled"
            r14.put(r13, r8)     // Catch:{ JSONException -> 0x007e }
        L_0x0156:
            java.lang.String r13 = "click"
            r6.put(r13, r14)     // Catch:{ JSONException -> 0x007e }
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007e }
            r13.<init>()     // Catch:{ JSONException -> 0x007e }
            r2.getClass()     // Catch:{ JSONException -> 0x007e }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "time_from_last_touch_down"
            long r8 = r12.f13260A     // Catch:{ JSONException -> 0x007e }
            long r8 = r2 - r8
            r13.put(r14, r8)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "time_from_last_touch"
            long r8 = r12.f13261B     // Catch:{ JSONException -> 0x007e }
            long r2 = r2 - r8
            r13.put(r14, r2)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "touch_signal"
            r6.put(r14, r13)     // Catch:{ JSONException -> 0x007e }
            com.google.android.gms.internal.ads.sq r13 = r12.j     // Catch:{ JSONException -> 0x007e }
            boolean r13 = r13.b()     // Catch:{ JSONException -> 0x007e }
            if (r13 == 0) goto L_0x019a
            java.lang.Object r13 = r4.get(r1)     // Catch:{ JSONException -> 0x007e }
            org.json.JSONObject r13 = (org.json.JSONObject) r13     // Catch:{ JSONException -> 0x007e }
            if (r13 == 0) goto L_0x0193
            java.lang.String r14 = "gws_query_id"
            java.lang.String r7 = r13.getString(r14)     // Catch:{ JSONException -> 0x007e }
        L_0x0193:
            if (r7 == 0) goto L_0x019a
            com.google.android.gms.internal.ads.Em r13 = r12.f13282t     // Catch:{ JSONException -> 0x007e }
            r13.d4(r7, r5)     // Catch:{ JSONException -> 0x007e }
        L_0x019a:
            com.google.android.gms.internal.ads.pk r13 = r12.f13267d     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "google.afma.nativeAds.handleClick"
            N2.c r13 = r13.a(r14, r6)     // Catch:{ JSONException -> 0x007e }
            java.lang.String r14 = "Error during performing handleClick"
            com.google.android.gms.internal.ads.C7.n(r13, r14)     // Catch:{ JSONException -> 0x007e }
            return
        L_0x01a8:
            r0 = move-exception
            r13 = r0
            monitor-exit(r5)     // Catch:{ all -> 0x01a8 }
            throw r13     // Catch:{ JSONException -> 0x007e }
        L_0x01ac:
            java.lang.String r14 = "Unable to create click JSON."
            Q1.j.g(r14, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0903aj.z(android.view.View, org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, java.lang.String, org.json.JSONObject, org.json.JSONObject, boolean, boolean):void");
    }
}
