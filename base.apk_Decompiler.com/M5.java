package com.google.android.gms.internal.ads;

import B2.i2;
import E0.b;
import L1.m;
import M1.r;
import P1.K;
import P1.y;
import Q1.j;
import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.WeakHashMap;

public final class M5 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* renamed from: F  reason: collision with root package name */
    public static final long f10776F = ((Long) r.f3035d.f3038c.a(H7.f10087p1)).longValue();

    /* renamed from: A  reason: collision with root package name */
    public boolean f10777A = false;

    /* renamed from: B  reason: collision with root package name */
    public int f10778B = -1;

    /* renamed from: C  reason: collision with root package name */
    public final HashSet f10779C = new HashSet();

    /* renamed from: D  reason: collision with root package name */
    public final DisplayMetrics f10780D;
    public final Rect E;

    /* renamed from: r  reason: collision with root package name */
    public final Context f10781r;

    /* renamed from: s  reason: collision with root package name */
    public final Application f10782s;

    /* renamed from: t  reason: collision with root package name */
    public final PowerManager f10783t;

    /* renamed from: u  reason: collision with root package name */
    public final KeyguardManager f10784u;

    /* renamed from: v  reason: collision with root package name */
    public i2 f10785v;

    /* renamed from: w  reason: collision with root package name */
    public WeakReference f10786w;

    /* renamed from: x  reason: collision with root package name */
    public final WeakReference f10787x;

    /* renamed from: y  reason: collision with root package name */
    public final C0926b5 f10788y;

    /* renamed from: z  reason: collision with root package name */
    public final y f10789z;

    /* JADX WARNING: type inference failed for: r0v0, types: [P1.y, java.lang.Object] */
    public M5(Context context, View view) {
        View view2;
        long j = f10776F;
        ? obj = new Object();
        obj.f4599s = Long.MIN_VALUE;
        obj.f4600t = new Object();
        obj.f4598r = j;
        this.f10789z = obj;
        Context applicationContext = context.getApplicationContext();
        this.f10781r = applicationContext;
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        this.f10783t = (PowerManager) applicationContext.getSystemService("power");
        this.f10784u = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            Application application = (Application) applicationContext;
            this.f10782s = application;
            this.f10788y = new C0926b5(application, this);
        }
        this.f10780D = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.E = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.f10787x;
        if (weakReference != null) {
            view2 = (View) weakReference.get();
        } else {
            view2 = null;
        }
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            f(view2);
        }
        this.f10787x = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                e(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    public final Rect a(Rect rect) {
        float f6 = this.f10780D.density;
        return new Rect((int) (((float) rect.left) / f6), (int) (((float) rect.top) / f6), (int) (((float) rect.right) / f6), (int) (((float) rect.bottom) / f6));
    }

    public final void b(Activity activity, int i6) {
        Window window;
        WeakReference weakReference = this.f10787x;
        if (weakReference != null && (window = activity.getWindow()) != null) {
            View peekDecorView = window.peekDecorView();
            View view = (View) weakReference.get();
            if (view != null && peekDecorView != null && view.getRootView() == peekDecorView.getRootView()) {
                this.f10778B = i6;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v49, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x012e, code lost:
        if (r10 == 0) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014c, code lost:
        if (r10 == 0) goto L_0x0130;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01d9  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x020b  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x023a A[LOOP:1: B:120:0x0234->B:122:0x023a, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(int r30) {
        /*
            r29 = this;
            r1 = r29
            r2 = r30
            java.util.HashSet r3 = r1.f10779C
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L_0x000e
            goto L_0x0246
        L_0x000e:
            java.lang.ref.WeakReference r0 = r1.f10787x
            if (r0 == 0) goto L_0x0246
            java.lang.Object r0 = r0.get()
            r4 = r0
            android.view.View r4 = (android.view.View) r4
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r0 = 2
            int[] r9 = new int[r0]
            int[] r10 = new int[r0]
            r11 = 1
            r12 = 0
            if (r4 == 0) goto L_0x0085
            boolean r13 = r4.getGlobalVisibleRect(r6)
            boolean r14 = r4.getLocalVisibleRect(r7)
            r4.getHitRect(r8)
            r4.getLocationOnScreen(r9)     // Catch:{ Exception -> 0x0048 }
            r4.getLocationInWindow(r10)     // Catch:{ Exception -> 0x0048 }
            goto L_0x004e
        L_0x0048:
            r0 = move-exception
            java.lang.String r15 = "Failure getting view location."
            Q1.j.g(r15, r0)
        L_0x004e:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9932Q4
            M1.r r15 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r15 = r15.f3038c
            java.lang.Object r0 = r15.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0069
            r0 = r10[r12]
            r5.left = r0
            r0 = r10[r11]
            r5.top = r0
            goto L_0x0071
        L_0x0069:
            r0 = r9[r12]
            r5.left = r0
            r0 = r9[r11]
            r5.top = r0
        L_0x0071:
            int r0 = r5.left
            int r9 = r4.getWidth()
            int r9 = r9 + r0
            r5.right = r9
            int r0 = r5.top
            int r9 = r4.getHeight()
            int r9 = r9 + r0
            r5.bottom = r9
            r9 = r4
            goto L_0x0089
        L_0x0085:
            r0 = 0
            r9 = r0
            r13 = r12
            r14 = r13
        L_0x0089:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10108s1
            M1.r r10 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r10 = r10.f3038c
            java.lang.Object r0 = r10.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00dd
            if (r9 == 0) goto L_0x00dd
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ Exception -> 0x00c6 }
            r0.<init>()     // Catch:{ Exception -> 0x00c6 }
            android.view.ViewParent r10 = r9.getParent()     // Catch:{ Exception -> 0x00c6 }
        L_0x00a6:
            boolean r15 = r10 instanceof android.view.View     // Catch:{ Exception -> 0x00c6 }
            if (r15 == 0) goto L_0x00ce
            r15 = r10
            android.view.View r15 = (android.view.View) r15     // Catch:{ Exception -> 0x00c6 }
            android.graphics.Rect r12 = new android.graphics.Rect     // Catch:{ Exception -> 0x00c6 }
            r12.<init>()     // Catch:{ Exception -> 0x00c6 }
            boolean r16 = r15.isScrollContainer()     // Catch:{ Exception -> 0x00c6 }
            if (r16 == 0) goto L_0x00c8
            boolean r15 = r15.getGlobalVisibleRect(r12)     // Catch:{ Exception -> 0x00c6 }
            if (r15 == 0) goto L_0x00c8
            android.graphics.Rect r12 = r1.a(r12)     // Catch:{ Exception -> 0x00c6 }
            r0.add(r12)     // Catch:{ Exception -> 0x00c6 }
            goto L_0x00c8
        L_0x00c6:
            r0 = move-exception
            goto L_0x00d1
        L_0x00c8:
            android.view.ViewParent r10 = r10.getParent()     // Catch:{ Exception -> 0x00c6 }
            r12 = 0
            goto L_0x00a6
        L_0x00ce:
            r27 = r0
            goto L_0x00e0
        L_0x00d1:
            L1.m r10 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r10 = r10.f2714g
            java.lang.String r12 = "PositionWatcher.getParentScrollViewRects"
            r10.h(r12, r0)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L_0x00ce
        L_0x00dd:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L_0x00ce
        L_0x00e0:
            if (r9 == 0) goto L_0x00e7
            int r10 = r9.getWindowVisibility()
            goto L_0x00e9
        L_0x00e7:
            r10 = 8
        L_0x00e9:
            int r12 = r1.f10778B
            r15 = -1
            if (r12 == r15) goto L_0x00ef
            r10 = r12
        L_0x00ef:
            L1.m r12 = L1.m.f2706B
            P1.K r15 = r12.f2710c
            long r16 = P1.K.J(r9)
            com.google.android.gms.internal.ads.D7 r15 = com.google.android.gms.internal.ads.H7.ma
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r11 = r0.f3038c
            java.lang.Object r11 = r11.a(r15)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            android.app.KeyguardManager r15 = r1.f10784u
            r28 = r3
            android.os.PowerManager r3 = r1.f10783t
            if (r11 == 0) goto L_0x0140
            if (r4 == 0) goto L_0x013e
            boolean r4 = P1.K.o(r9, r3, r15)
            if (r4 == 0) goto L_0x013e
            if (r13 == 0) goto L_0x013b
            if (r14 == 0) goto L_0x0137
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.pa
            com.google.android.gms.internal.ads.F7 r11 = r0.f3038c
            java.lang.Object r4 = r11.a(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            long r13 = (long) r4
            int r4 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            if (r4 < 0) goto L_0x0135
            if (r10 != 0) goto L_0x0135
        L_0x0130:
            r4 = 1
            r10 = 0
        L_0x0132:
            r13 = 1
            r14 = 1
            goto L_0x014f
        L_0x0135:
            r4 = 0
            goto L_0x0132
        L_0x0137:
            r4 = 0
            r13 = 1
            r14 = 0
            goto L_0x014f
        L_0x013b:
            r4 = 0
            r13 = 0
            goto L_0x014f
        L_0x013e:
            r4 = 0
            goto L_0x014f
        L_0x0140:
            if (r4 == 0) goto L_0x013e
            boolean r4 = P1.K.o(r9, r3, r15)
            if (r4 == 0) goto L_0x013e
            if (r13 == 0) goto L_0x013b
            if (r14 == 0) goto L_0x0137
            if (r10 != 0) goto L_0x0135
            goto L_0x0130
        L_0x014f:
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.ra
            r20 = r10
            com.google.android.gms.internal.ads.F7 r10 = r0.f3038c
            java.lang.Object r10 = r10.a(r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x01a8
            boolean r10 = P1.K.o(r9, r3, r15)
            r11 = 1
            if (r11 == r10) goto L_0x016a
            r10 = 0
            goto L_0x016c
        L_0x016a:
            r10 = 64
        L_0x016c:
            if (r11 == r13) goto L_0x0170
            r15 = 0
            goto L_0x0172
        L_0x0170:
            r15 = 8
        L_0x0172:
            if (r11 == r14) goto L_0x0176
            r11 = 0
            goto L_0x0178
        L_0x0176:
            r11 = 16
        L_0x0178:
            if (r20 != 0) goto L_0x017f
            r20 = 128(0x80, float:1.794E-43)
        L_0x017c:
            r21 = r3
            goto L_0x0182
        L_0x017f:
            r20 = 0
            goto L_0x017c
        L_0x0182:
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.pa
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r0 = r0.a(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r3 = r10
            r22 = r11
            long r10 = (long) r0
            int r0 = (r16 > r10 ? 1 : (r16 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x019b
            r0 = 32
            goto L_0x019c
        L_0x019b:
            r0 = 0
        L_0x019c:
            r3 = r3 | r15
            r3 = r3 | r22
            r3 = r3 | r20
            r0 = r0 | r3
            r0 = r0 | r4
            P1.K.i(r9, r0)
        L_0x01a6:
            r11 = 1
            goto L_0x01ab
        L_0x01a8:
            r21 = r3
            goto L_0x01a6
        L_0x01ab:
            if (r2 != r11) goto L_0x01d9
            P1.y r0 = r1.f10789z
            java.lang.Object r3 = r0.f4600t
            monitor-enter(r3)
            m2.a r10 = r12.j     // Catch:{ all -> 0x01d1 }
            r10.getClass()     // Catch:{ all -> 0x01d1 }
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01d1 }
            r22 = r13
            r24 = r14
            long r13 = r0.f4599s     // Catch:{ all -> 0x01d1 }
            r16 = r13
            long r13 = r0.f4598r     // Catch:{ all -> 0x01d1 }
            long r13 = r16 + r13
            int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r13 <= 0) goto L_0x01d3
            monitor-exit(r3)     // Catch:{ all -> 0x01d1 }
            boolean r0 = r1.f10777A
            if (r4 == r0) goto L_0x0246
            goto L_0x01dd
        L_0x01d1:
            r0 = move-exception
            goto L_0x01d7
        L_0x01d3:
            r0.f4599s = r10     // Catch:{ all -> 0x01d1 }
            monitor-exit(r3)     // Catch:{ all -> 0x01d1 }
            goto L_0x01dd
        L_0x01d7:
            monitor-exit(r3)     // Catch:{ all -> 0x01d1 }
            throw r0
        L_0x01d9:
            r22 = r13
            r24 = r14
        L_0x01dd:
            if (r4 != 0) goto L_0x01e7
            boolean r0 = r1.f10777A
            if (r0 != 0) goto L_0x01e7
            r11 = 1
            if (r2 == r11) goto L_0x0246
            goto L_0x01e8
        L_0x01e7:
            r11 = 1
        L_0x01e8:
            com.google.android.gms.internal.ads.K5 r16 = new com.google.android.gms.internal.ads.K5
            m2.a r0 = r12.j
            r0.getClass()
            android.os.SystemClock.elapsedRealtime()
            r21.isScreenOn()
            if (r9 == 0) goto L_0x0200
            boolean r0 = r9.isAttachedToWindow()
            if (r0 == 0) goto L_0x0200
            r17 = r11
            goto L_0x0202
        L_0x0200:
            r17 = 0
        L_0x0202:
            if (r9 == 0) goto L_0x020b
            int r0 = r9.getWindowVisibility()
            r18 = r0
            goto L_0x020d
        L_0x020b:
            r18 = 8
        L_0x020d:
            android.graphics.Rect r0 = r1.E
            android.graphics.Rect r19 = r1.a(r0)
            android.graphics.Rect r20 = r1.a(r5)
            android.graphics.Rect r21 = r1.a(r6)
            android.graphics.Rect r23 = r1.a(r7)
            android.graphics.Rect r25 = r1.a(r8)
            android.util.DisplayMetrics r0 = r1.f10780D
            float r0 = r0.density
            r26 = r4
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r2 = r16
            r0 = r26
            java.util.Iterator r3 = r28.iterator()
        L_0x0234:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0244
            java.lang.Object r4 = r3.next()
            com.google.android.gms.internal.ads.L5 r4 = (com.google.android.gms.internal.ads.L5) r4
            r4.m0(r2)
            goto L_0x0234
        L_0x0244:
            r1.f10777A = r0
        L_0x0246:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.M5.c(int):void");
    }

    public final void d() {
        K.f4520l.post(new O4(4, (Object) this));
    }

    public final void e(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f10786w = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f10785v == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            i2 i2Var = new i2(4, this, false);
            this.f10785v = i2Var;
            Context context = this.f10781r;
            b bVar = m.f2706B.f2731y;
            synchronized (bVar) {
                if (bVar.f1763s) {
                    ((WeakHashMap) bVar.f1766v).put(i2Var, intentFilter);
                } else {
                    H7.a(context);
                    if (!((Boolean) r.f3035d.f3038c.a(H7.Ja)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                        context.registerReceiver(i2Var, intentFilter);
                    } else {
                        context.registerReceiver(i2Var, intentFilter, 4);
                    }
                }
            }
        }
        Application application = this.f10782s;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f10788y);
            } catch (Exception e4) {
                j.g("Error registering activity lifecycle callbacks.", e4);
            }
        }
    }

    public final void f(View view) {
        try {
            WeakReference weakReference = this.f10786w;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f10786w = null;
            }
        } catch (Exception e4) {
            j.g("Error while unregistering listeners from the last ViewTreeObserver.", e4);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e6) {
            j.g("Error while unregistering listeners from the ViewTreeObserver.", e6);
        }
        i2 i2Var = this.f10785v;
        if (i2Var != null) {
            try {
                m.f2706B.f2731y.c(this.f10781r, i2Var);
            } catch (IllegalStateException e7) {
                j.g("Failed trying to unregister the receiver", e7);
            } catch (Exception e8) {
                m.f2706B.f2714g.h("ActiveViewUnit.stopScreenStatusMonitoring", e8);
            }
            this.f10785v = null;
        }
        Application application = this.f10782s;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f10788y);
            } catch (Exception e9) {
                j.g("Error registering activity lifecycle callbacks.", e9);
            }
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, 0);
        c(3);
        d();
    }

    public final void onActivityDestroyed(Activity activity) {
        c(3);
        d();
    }

    public final void onActivityPaused(Activity activity) {
        b(activity, 4);
        c(3);
        d();
    }

    public final void onActivityResumed(Activity activity) {
        b(activity, 0);
        c(3);
        d();
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        c(3);
        d();
    }

    public final void onActivityStarted(Activity activity) {
        b(activity, 0);
        c(3);
        d();
    }

    public final void onActivityStopped(Activity activity) {
        c(3);
        d();
    }

    public final void onGlobalLayout() {
        c(2);
        d();
    }

    public final void onScrollChanged() {
        c(1);
    }

    public final void onViewAttachedToWindow(View view) {
        this.f10778B = -1;
        e(view);
        c(3);
    }

    public final void onViewDetachedFromWindow(View view) {
        this.f10778B = -1;
        c(3);
        d();
        f(view);
    }
}
