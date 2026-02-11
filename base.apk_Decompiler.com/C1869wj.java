package com.google.android.gms.internal.ads;

import M1.r;
import Q1.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.wj  reason: case insensitive filesystem */
public final class C1869wj extends O8 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Ij {

    /* renamed from: G  reason: collision with root package name */
    public static final C0960bv f17386G;

    /* renamed from: A  reason: collision with root package name */
    public M5 f17387A;

    /* renamed from: B  reason: collision with root package name */
    public C2573a f17388B;

    /* renamed from: C  reason: collision with root package name */
    public J8 f17389C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f17390D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public GestureDetector f17391F;

    /* renamed from: s  reason: collision with root package name */
    public final String f17392s;

    /* renamed from: t  reason: collision with root package name */
    public HashMap f17393t = new HashMap();

    /* renamed from: u  reason: collision with root package name */
    public FrameLayout f17394u;

    /* renamed from: v  reason: collision with root package name */
    public FrameLayout f17395v;

    /* renamed from: w  reason: collision with root package name */
    public final C0710Cd f17396w;

    /* renamed from: x  reason: collision with root package name */
    public View f17397x;

    /* renamed from: y  reason: collision with root package name */
    public final int f17398y;

    /* renamed from: z  reason: collision with root package name */
    public C1386lj f17399z;

    static {
        Ku ku = Mu.f10874s;
        Object[] objArr = {"2011", "1009", "3010"};
        J7.B(3, objArr);
        f17386G = Mu.n(3, objArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0057, code lost:
        r1 = r1.getViewTreeObserver();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1869wj(android.widget.FrameLayout r4, android.widget.FrameLayout r5) {
        /*
            r3 = this;
            r3.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.f17393t = r0
            r0 = 0
            r3.f17388B = r0
            r1 = 0
            r3.E = r1
            r3.f17394u = r4
            r3.f17395v = r5
            r5 = 250930000(0xef4e350, float:6.0369538E-30)
            r3.f17398y = r5
            java.lang.Class r5 = r4.getClass()
            java.lang.String r5 = r5.getCanonicalName()
            java.lang.String r1 = "com.google.android.gms.ads.formats.NativeContentAdView"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x002c
            java.lang.String r5 = "1007"
            goto L_0x003e
        L_0x002c:
            java.lang.String r1 = "com.google.android.gms.ads.formats.NativeAppInstallAdView"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x0037
            java.lang.String r5 = "2009"
            goto L_0x003e
        L_0x0037:
            java.lang.String r1 = "com.google.android.gms.ads.formats.UnifiedNativeAdView"
            r1.equals(r5)
            java.lang.String r5 = "3012"
        L_0x003e:
            r3.f17392s = r5
            L1.m r5 = L1.m.f2706B
            com.google.android.gms.internal.ads.oa r5 = r5.f2707A
            com.google.android.gms.internal.ads.Id r5 = new com.google.android.gms.internal.ads.Id
            r5.<init>(r4, r3)
            java.lang.Object r1 = r5.f15191r
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 != 0) goto L_0x0057
        L_0x0055:
            r1 = r0
            goto L_0x0064
        L_0x0057:
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            if (r1 == 0) goto L_0x0055
            boolean r2 = r1.isAlive()
            if (r2 != 0) goto L_0x0064
            goto L_0x0055
        L_0x0064:
            if (r1 == 0) goto L_0x0069
            r5.m1(r1)
        L_0x0069:
            com.google.android.gms.internal.ads.Jd r5 = new com.google.android.gms.internal.ads.Jd
            r5.<init>(r4, r3)
            java.lang.Object r1 = r5.f15191r
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 != 0) goto L_0x007b
            goto L_0x0089
        L_0x007b:
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            if (r1 == 0) goto L_0x0089
            boolean r2 = r1.isAlive()
            if (r2 != 0) goto L_0x0088
            goto L_0x0089
        L_0x0088:
            r0 = r1
        L_0x0089:
            if (r0 == 0) goto L_0x008e
            r5.m1(r0)
        L_0x008e:
            com.google.android.gms.internal.ads.Cd r5 = com.google.android.gms.internal.ads.C0724Ed.f9486f
            r3.f17396w = r5
            com.google.android.gms.internal.ads.M5 r5 = new com.google.android.gms.internal.ads.M5
            android.widget.FrameLayout r0 = r3.f17394u
            android.content.Context r0 = r0.getContext()
            android.widget.FrameLayout r1 = r3.f17394u
            r5.<init>(r0, r1)
            r3.f17387A = r5
            r4.setOnTouchListener(r3)
            r4.setOnClickListener(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1869wj.<init>(android.widget.FrameLayout, android.widget.FrameLayout):void");
    }

    public final synchronized C2573a E(String str) {
        return new C2574b(N(str));
    }

    public final synchronized void H2(C2573a aVar) {
        if (!this.E) {
            this.f17388B = aVar;
        }
    }

    public final synchronized void H3(C2574b bVar, int i6) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x001b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void I0(com.google.android.gms.internal.ads.J8 r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.E     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0006
            goto L_0x001a
        L_0x0006:
            r0 = 1
            r1.f17390D = r0     // Catch:{ all -> 0x001c }
            r1.f17389C = r2     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.lj r0 = r1.f17399z     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x001a
            com.google.android.gms.internal.ads.nj r0 = r0.f15082C     // Catch:{ all -> 0x001c }
            monitor-enter(r0)     // Catch:{ all -> 0x001c }
            r0.f15420a = r2     // Catch:{ all -> 0x0017 }
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            monitor-exit(r1)
            return
        L_0x0017:
            r2 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            throw r2     // Catch:{ all -> 0x001c }
        L_0x001a:
            monitor-exit(r1)
            return
        L_0x001c:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x001c }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1869wj.I0(com.google.android.gms.internal.ads.J8):void");
    }

    public final synchronized void J3(C2573a aVar) {
        C1386lj ljVar = this.f17399z;
        View view = (View) C2574b.j2(aVar);
        synchronized (ljVar) {
            ljVar.f15086l.e(view);
        }
    }

    public final void K2(C2573a aVar) {
        onTouch(this.f17394u, (MotionEvent) C2574b.j2(aVar));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.view.View N(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.E     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x0006
            goto L_0x001a
        L_0x0006:
            java.util.HashMap r0 = r1.f17393t     // Catch:{ all -> 0x0018 }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x0018 }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x001a
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x0018 }
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x0018 }
            monitor-exit(r1)
            return r2
        L_0x0018:
            r2 = move-exception
            goto L_0x001d
        L_0x001a:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x001d:
            monitor-exit(r1)     // Catch:{ all -> 0x0018 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1869wj.N(java.lang.String):android.view.View");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0040, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void O(android.view.View r3, java.lang.String r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.E     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0006
            goto L_0x003f
        L_0x0006:
            if (r3 != 0) goto L_0x0011
            java.util.HashMap r3 = r2.f17393t     // Catch:{ all -> 0x000f }
            r3.remove(r4)     // Catch:{ all -> 0x000f }
            monitor-exit(r2)
            return
        L_0x000f:
            r3 = move-exception
            goto L_0x0041
        L_0x0011:
            java.util.HashMap r0 = r2.f17393t     // Catch:{ all -> 0x000f }
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x000f }
            r1.<init>(r3)     // Catch:{ all -> 0x000f }
            r0.put(r4, r1)     // Catch:{ all -> 0x000f }
            java.lang.String r0 = "1098"
            boolean r0 = r0.equals(r4)     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x003f
            java.lang.String r0 = "3011"
            boolean r4 = r0.equals(r4)     // Catch:{ all -> 0x000f }
            if (r4 != 0) goto L_0x003f
            int r4 = r2.f17398y     // Catch:{ all -> 0x000f }
            boolean r4 = o2.C2502a.B(r4)     // Catch:{ all -> 0x000f }
            if (r4 == 0) goto L_0x0036
            r3.setOnTouchListener(r2)     // Catch:{ all -> 0x000f }
        L_0x0036:
            r4 = 1
            r3.setClickable(r4)     // Catch:{ all -> 0x000f }
            r3.setOnClickListener(r2)     // Catch:{ all -> 0x000f }
            monitor-exit(r2)
            return
        L_0x003f:
            monitor-exit(r2)
            return
        L_0x0041:
            monitor-exit(r2)     // Catch:{ all -> 0x000f }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1869wj.O(android.view.View, java.lang.String):void");
    }

    public final synchronized JSONObject a() {
        JSONObject c2;
        C1386lj ljVar = this.f17399z;
        if (ljVar == null) {
            return null;
        }
        FrameLayout frameLayout = this.f17394u;
        Map l5 = l();
        Map m6 = m();
        synchronized (ljVar) {
            c2 = ljVar.f15086l.c(frameLayout, l5, m6, ljVar.j());
        }
        return c2;
    }

    public final /* synthetic */ View c() {
        return this.f17394u;
    }

    public final synchronized void c4(String str) {
        FrameLayout frameLayout;
        DisplayMetrics displayMetrics;
        try {
            frameLayout = new FrameLayout(this.f17395v.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.f17395v.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (!(resources == null || (displayMetrics = resources.getDisplayMetrics()) == null)) {
                    byte[] decode = Base64.decode(str, 0);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(decode, 0, decode.length));
                    bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                    Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                    bitmapDrawable.setTileModeXY(tileMode, tileMode);
                    frameLayout.setBackground(bitmapDrawable);
                }
            }
        } catch (IllegalArgumentException e4) {
            j.j("Encountered invalid base64 watermark.", e4);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        this.f17395v.addView(frameLayout);
    }

    public final M5 d() {
        return this.f17387A;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void d4() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.kb     // Catch:{ all -> 0x0035 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0035 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0035 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0035 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x003a
            com.google.android.gms.internal.ads.lj r0 = r4.f17399z     // Catch:{ all -> 0x0035 }
            monitor-enter(r0)     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.sj r1 = r0.f15086l     // Catch:{ all -> 0x0037 }
            int r1 = r1.a()     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x0035 }
            if (r1 == 0) goto L_0x003a
            android.view.GestureDetector r0 = new android.view.GestureDetector     // Catch:{ all -> 0x0035 }
            android.widget.FrameLayout r1 = r4.f17394u     // Catch:{ all -> 0x0035 }
            android.content.Context r1 = r1.getContext()     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.Aj r2 = new com.google.android.gms.internal.ads.Aj     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.lj r3 = r4.f17399z     // Catch:{ all -> 0x0035 }
            r2.<init>(r3, r4)     // Catch:{ all -> 0x0035 }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x0035 }
            r4.f17391F = r0     // Catch:{ all -> 0x0035 }
            monitor-exit(r4)
            return
        L_0x0035:
            r0 = move-exception
            goto L_0x003c
        L_0x0037:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0037 }
            throw r1     // Catch:{ all -> 0x0035 }
        L_0x003a:
            monitor-exit(r4)
            return
        L_0x003c:
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1869wj.d4():void");
    }

    public final FrameLayout g() {
        return this.f17395v;
    }

    public final C2573a i() {
        return this.f17388B;
    }

    public final synchronized String k() {
        return this.f17392s;
    }

    public final synchronized Map l() {
        return this.f17393t;
    }

    public final synchronized Map m() {
        return this.f17393t;
    }

    public final synchronized Map n() {
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0032, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0037, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void onClick(android.view.View r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            com.google.android.gms.internal.ads.lj r1 = r8.f17399z     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x0036
            monitor-enter(r1)     // Catch:{ all -> 0x002b }
            com.google.android.gms.internal.ads.sj r0 = r1.f15086l     // Catch:{ all -> 0x0032 }
            boolean r0 = r0.D()     // Catch:{ all -> 0x0032 }
            monitor-exit(r1)     // Catch:{ all -> 0x002b }
            if (r0 == 0) goto L_0x0036
            com.google.android.gms.internal.ads.lj r1 = r8.f17399z     // Catch:{ all -> 0x002b }
            monitor-enter(r1)     // Catch:{ all -> 0x002b }
            com.google.android.gms.internal.ads.sj r0 = r1.f15086l     // Catch:{ all -> 0x002e }
            r0.d()     // Catch:{ all -> 0x002e }
            monitor-exit(r1)     // Catch:{ all -> 0x002b }
            com.google.android.gms.internal.ads.lj r2 = r8.f17399z     // Catch:{ all -> 0x002b }
            android.widget.FrameLayout r4 = r8.f17394u     // Catch:{ all -> 0x002b }
            java.util.Map r5 = r8.l()     // Catch:{ all -> 0x002b }
            java.util.Map r6 = r8.m()     // Catch:{ all -> 0x002b }
            r7 = 0
            r3 = r9
            r2.c(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x002b }
            monitor-exit(r8)
            return
        L_0x002b:
            r0 = move-exception
            r9 = r0
            goto L_0x0038
        L_0x002e:
            r0 = move-exception
            r9 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            throw r9     // Catch:{ all -> 0x002b }
        L_0x0032:
            r0 = move-exception
            r9 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x0032 }
            throw r9     // Catch:{ all -> 0x002b }
        L_0x0036:
            monitor-exit(r8)
            return
        L_0x0038:
            monitor-exit(r8)     // Catch:{ all -> 0x002b }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1869wj.onClick(android.view.View):void");
    }

    public final synchronized void onGlobalLayout() {
        C1386lj ljVar = this.f17399z;
        if (ljVar != null) {
            FrameLayout frameLayout = this.f17394u;
            ljVar.b(frameLayout, l(), m(), C1386lj.h(frameLayout));
        }
    }

    public final synchronized void onScrollChanged() {
        C1386lj ljVar = this.f17399z;
        if (ljVar != null) {
            FrameLayout frameLayout = this.f17394u;
            ljVar.b(frameLayout, l(), m(), C1386lj.h(frameLayout));
        }
    }

    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        int a6;
        C1386lj ljVar = this.f17399z;
        if (ljVar != null) {
            FrameLayout frameLayout = this.f17394u;
            synchronized (ljVar) {
                ljVar.f15086l.f(frameLayout, motionEvent);
            }
            if (((Boolean) r.f3035d.f3038c.a(H7.kb)).booleanValue() && this.f17391F != null) {
                C1386lj ljVar2 = this.f17399z;
                synchronized (ljVar2) {
                    a6 = ljVar2.f15086l.a();
                }
                if (a6 != 0) {
                    this.f17391F.onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    public final synchronized void p() {
        try {
            if (!this.E) {
                C1386lj ljVar = this.f17399z;
                if (ljVar != null) {
                    ljVar.g(this);
                    this.f17399z = null;
                }
                this.f17393t.clear();
                this.f17394u.removeAllViews();
                this.f17395v.removeAllViews();
                this.f17393t = null;
                this.f17394u = null;
                this.f17395v = null;
                this.f17397x = null;
                this.f17387A = null;
                this.E = true;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized JSONObject s() {
        JSONObject s6;
        C1386lj ljVar = this.f17399z;
        if (ljVar == null) {
            return null;
        }
        FrameLayout frameLayout = this.f17394u;
        Map l5 = l();
        Map m6 = m();
        synchronized (ljVar) {
            s6 = ljVar.f15086l.s(frameLayout, l5, m6, ljVar.j());
        }
        return s6;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void s1(p2.C2573a r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.E     // Catch:{ all -> 0x0016 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r3)
            return
        L_0x0007:
            java.lang.Object r4 = p2.C2574b.j2(r4)     // Catch:{ all -> 0x0016 }
            boolean r0 = r4 instanceof com.google.android.gms.internal.ads.C1386lj     // Catch:{ all -> 0x0016 }
            if (r0 != 0) goto L_0x0019
            java.lang.String r4 = "Not an instance of native engine. This is most likely a transient error"
            Q1.j.i(r4)     // Catch:{ all -> 0x0016 }
            monitor-exit(r3)
            return
        L_0x0016:
            r4 = move-exception
            goto L_0x00a9
        L_0x0019:
            com.google.android.gms.internal.ads.lj r0 = r3.f17399z     // Catch:{ all -> 0x0016 }
            if (r0 == 0) goto L_0x0020
            r0.g(r3)     // Catch:{ all -> 0x0016 }
        L_0x0020:
            monitor-enter(r3)     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.O4 r0 = new com.google.android.gms.internal.ads.O4     // Catch:{ all -> 0x00a6 }
            r1 = 27
            r0.<init>((int) r1, (java.lang.Object) r3)     // Catch:{ all -> 0x00a6 }
            com.google.android.gms.internal.ads.Cd r1 = r3.f17396w     // Catch:{ all -> 0x00a6 }
            r1.execute(r0)     // Catch:{ all -> 0x00a6 }
            monitor-exit(r3)     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.lj r4 = (com.google.android.gms.internal.ads.C1386lj) r4     // Catch:{ all -> 0x0016 }
            r3.f17399z = r4     // Catch:{ all -> 0x0016 }
            r4.f(r3)     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.lj r4 = r3.f17399z     // Catch:{ all -> 0x0016 }
            android.widget.FrameLayout r0 = r3.f17394u     // Catch:{ all -> 0x0016 }
            r4.e(r0)     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.lj r4 = r3.f17399z     // Catch:{ all -> 0x0016 }
            android.widget.FrameLayout r0 = r3.f17395v     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.pj r1 = r4.f15085k     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.Mm r1 = r1.o()     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.rj r4 = r4.f15088n     // Catch:{ all -> 0x0016 }
            boolean r4 = r4.c()     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0064
            if (r1 == 0) goto L_0x0064
            if (r0 == 0) goto L_0x0064
            L1.m r4 = L1.m.f2706B     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.Fi r4 = r4.f2729w     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.fs r1 = r1.f10849a     // Catch:{ all -> 0x0016 }
            r4.getClass()     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.Fm r4 = new com.google.android.gms.internal.ads.Fm     // Catch:{ all -> 0x0016 }
            r2 = 0
            r4.<init>(r1, r0, r2)     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.Fi.u(r4)     // Catch:{ all -> 0x0016 }
        L_0x0064:
            boolean r4 = r3.f17390D     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0076
            com.google.android.gms.internal.ads.lj r4 = r3.f17399z     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.nj r4 = r4.f15082C     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.J8 r0 = r3.f17389C     // Catch:{ all -> 0x0016 }
            monitor-enter(r4)     // Catch:{ all -> 0x0016 }
            r4.f15420a = r0     // Catch:{ all -> 0x0073 }
            monitor-exit(r4)     // Catch:{ all -> 0x0016 }
            goto L_0x0076
        L_0x0073:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0073 }
            throw r0     // Catch:{ all -> 0x0016 }
        L_0x0076:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9957U3     // Catch:{ all -> 0x0016 }
            M1.r r0 = M1.r.f3035d     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c     // Catch:{ all -> 0x0016 }
            java.lang.Object r4 = r0.a(r4)     // Catch:{ all -> 0x0016 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0016 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x00a1
            com.google.android.gms.internal.ads.lj r4 = r3.f17399z     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.rj r4 = r4.f15088n     // Catch:{ all -> 0x0016 }
            java.lang.String r4 = r4.b()     // Catch:{ all -> 0x0016 }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x0016 }
            if (r4 != 0) goto L_0x00a1
            com.google.android.gms.internal.ads.lj r4 = r3.f17399z     // Catch:{ all -> 0x0016 }
            com.google.android.gms.internal.ads.rj r4 = r4.f15088n     // Catch:{ all -> 0x0016 }
            java.lang.String r4 = r4.b()     // Catch:{ all -> 0x0016 }
            r3.c4(r4)     // Catch:{ all -> 0x0016 }
        L_0x00a1:
            r3.d4()     // Catch:{ all -> 0x0016 }
            monitor-exit(r3)
            return
        L_0x00a6:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00a6 }
            throw r4     // Catch:{ all -> 0x0016 }
        L_0x00a9:
            monitor-exit(r3)     // Catch:{ all -> 0x0016 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1869wj.s1(p2.a):void");
    }

    public final synchronized void t2(String str, C2573a aVar) {
        O((View) C2574b.j2(aVar), str);
    }
}
