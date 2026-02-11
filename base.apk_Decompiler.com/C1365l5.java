package com.google.android.gms.internal.ads;

import B2.i2;
import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.l5  reason: case insensitive filesystem */
public final class C1365l5 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* renamed from: D  reason: collision with root package name */
    public static final Handler f14958D = new Handler(Looper.getMainLooper());

    /* renamed from: A  reason: collision with root package name */
    public byte f14959A = -1;

    /* renamed from: B  reason: collision with root package name */
    public int f14960B = -1;

    /* renamed from: C  reason: collision with root package name */
    public long f14961C = -3;

    /* renamed from: r  reason: collision with root package name */
    public final Context f14962r;

    /* renamed from: s  reason: collision with root package name */
    public final Application f14963s;

    /* renamed from: t  reason: collision with root package name */
    public final PowerManager f14964t;

    /* renamed from: u  reason: collision with root package name */
    public final KeyguardManager f14965u;

    /* renamed from: v  reason: collision with root package name */
    public i2 f14966v;

    /* renamed from: w  reason: collision with root package name */
    public final C1015d5 f14967w;

    /* renamed from: x  reason: collision with root package name */
    public WeakReference f14968x;

    /* renamed from: y  reason: collision with root package name */
    public WeakReference f14969y;

    /* renamed from: z  reason: collision with root package name */
    public final C0926b5 f14970z;

    public C1365l5(Context context, C1015d5 d5Var) {
        Context applicationContext = context.getApplicationContext();
        this.f14962r = applicationContext;
        this.f14967w = d5Var;
        this.f14964t = (PowerManager) applicationContext.getSystemService("power");
        this.f14965u = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            Application application = (Application) applicationContext;
            this.f14963s = application;
            this.f14970z = new C0926b5(application, this);
        }
        a((View) null);
    }

    public final void a(View view) {
        View view2;
        long j;
        WeakReference weakReference = this.f14969y;
        if (weakReference != null) {
            view2 = (View) weakReference.get();
        } else {
            view2 = null;
        }
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            e(view2);
        }
        this.f14969y = new WeakReference(view);
        if (view != null) {
            if (!(view.getWindowToken() == null && view.getWindowVisibility() == 8)) {
                d(view);
            }
            view.addOnAttachStateChangeListener(this);
            j = -2;
        } else {
            j = -3;
        }
        this.f14961C = j;
    }

    public final void b(Activity activity, int i6) {
        Window window;
        View view;
        if (this.f14969y != null && (window = activity.getWindow()) != null) {
            View peekDecorView = window.peekDecorView();
            WeakReference weakReference = this.f14969y;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (view != null && peekDecorView != null && view.getRootView() == peekDecorView.getRootView()) {
                this.f14960B = i6;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0084, code lost:
        if ((r2.flags & 524288) != 0) goto L_0x0088;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r10 = this;
            r0 = 1
            java.lang.ref.WeakReference r1 = r10.f14969y
            if (r1 != 0) goto L_0x0007
            goto L_0x00c2
        L_0x0007:
            r2 = 0
            if (r1 == 0) goto L_0x0011
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            goto L_0x0012
        L_0x0011:
            r1 = r2
        L_0x0012:
            r3 = -1
            r4 = -3
            if (r1 != 0) goto L_0x001c
            r10.f14961C = r4
            r10.f14959A = r3
            return
        L_0x001c:
            int r6 = r1.getVisibility()
            r7 = 0
            if (r6 == 0) goto L_0x0025
            r6 = r0
            goto L_0x0026
        L_0x0025:
            r6 = r7
        L_0x0026:
            boolean r8 = r1.isShown()
            if (r8 != 0) goto L_0x002e
            r6 = r6 | 2
        L_0x002e:
            android.os.PowerManager r8 = r10.f14964t
            if (r8 == 0) goto L_0x003a
            boolean r8 = r8.isScreenOn()
            if (r8 != 0) goto L_0x003a
            r6 = r6 | 4
        L_0x003a:
            com.google.android.gms.internal.ads.d5 r8 = r10.f14967w
            boolean r8 = r8.f13835a
            if (r8 != 0) goto L_0x0088
            android.app.KeyguardManager r8 = r10.f14965u
            if (r8 == 0) goto L_0x0086
            boolean r8 = r8.inKeyguardRestrictedInputMode()
            if (r8 == 0) goto L_0x0086
            char[] r8 = com.google.android.gms.internal.ads.C1277j5.f14660a
            android.view.View r8 = r1.getRootView()
            if (r8 != 0) goto L_0x0053
            r8 = r1
        L_0x0053:
            android.content.Context r8 = r8.getContext()
        L_0x0057:
            boolean r9 = r8 instanceof android.content.ContextWrapper
            if (r9 == 0) goto L_0x006e
            r9 = 10
            if (r7 >= r9) goto L_0x006e
            boolean r9 = r8 instanceof android.app.Activity
            if (r9 == 0) goto L_0x0066
            android.app.Activity r8 = (android.app.Activity) r8
            goto L_0x006f
        L_0x0066:
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            int r7 = r7 + r0
            goto L_0x0057
        L_0x006e:
            r8 = r2
        L_0x006f:
            if (r8 != 0) goto L_0x0072
            goto L_0x0086
        L_0x0072:
            android.view.Window r0 = r8.getWindow()
            if (r0 != 0) goto L_0x0079
            goto L_0x007d
        L_0x0079:
            android.view.WindowManager$LayoutParams r2 = r0.getAttributes()
        L_0x007d:
            if (r2 == 0) goto L_0x0086
            int r0 = r2.flags
            r2 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r2
            if (r0 != 0) goto L_0x0088
        L_0x0086:
            r6 = r6 | 8
        L_0x0088:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r0 = r1.getGlobalVisibleRect(r0)
            if (r0 != 0) goto L_0x0095
            r6 = r6 | 16
        L_0x0095:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r0 = r1.getLocalVisibleRect(r0)
            if (r0 != 0) goto L_0x00a2
            r6 = r6 | 32
        L_0x00a2:
            int r0 = r1.getWindowVisibility()
            int r1 = r10.f14960B
            if (r1 == r3) goto L_0x00ab
            r0 = r1
        L_0x00ab:
            if (r0 == 0) goto L_0x00af
            r6 = r6 | 64
        L_0x00af:
            byte r0 = r10.f14959A
            if (r0 == r6) goto L_0x00c2
            byte r0 = (byte) r6
            r10.f14959A = r0
            if (r6 != 0) goto L_0x00bd
            long r0 = android.os.SystemClock.elapsedRealtime()
            goto L_0x00c0
        L_0x00bd:
            long r0 = (long) r6
            long r0 = r4 - r0
        L_0x00c0:
            r10.f14961C = r0
        L_0x00c2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1365l5.c():void");
    }

    public final void d(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f14968x = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f14966v == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            i2 i2Var = new i2(3, this, false);
            this.f14966v = i2Var;
            this.f14962r.registerReceiver(i2Var, intentFilter);
        }
        Application application = this.f14963s;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f14970z);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x001b */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0025 A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x002f A[SYNTHETIC, Splitter:B:17:0x002f] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x003a A[SYNTHETIC, Splitter:B:23:0x003a] */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(android.view.View r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.ref.WeakReference r1 = r3.f14968x     // Catch:{ Exception -> 0x001b }
            if (r1 == 0) goto L_0x001b
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x001b }
            android.view.ViewTreeObserver r1 = (android.view.ViewTreeObserver) r1     // Catch:{ Exception -> 0x001b }
            if (r1 == 0) goto L_0x0019
            boolean r2 = r1.isAlive()     // Catch:{ Exception -> 0x001b }
            if (r2 == 0) goto L_0x0019
            r1.removeOnScrollChangedListener(r3)     // Catch:{ Exception -> 0x001b }
            r1.removeGlobalOnLayoutListener(r3)     // Catch:{ Exception -> 0x001b }
        L_0x0019:
            r3.f14968x = r0     // Catch:{ Exception -> 0x001b }
        L_0x001b:
            android.view.ViewTreeObserver r4 = r4.getViewTreeObserver()     // Catch:{ Exception -> 0x002b }
            boolean r1 = r4.isAlive()     // Catch:{ Exception -> 0x002b }
            if (r1 == 0) goto L_0x002b
            r4.removeOnScrollChangedListener(r3)     // Catch:{ Exception -> 0x002b }
            r4.removeGlobalOnLayoutListener(r3)     // Catch:{ Exception -> 0x002b }
        L_0x002b:
            B2.i2 r4 = r3.f14966v
            if (r4 == 0) goto L_0x0036
            android.content.Context r1 = r3.f14962r     // Catch:{ Exception -> 0x0034 }
            r1.unregisterReceiver(r4)     // Catch:{ Exception -> 0x0034 }
        L_0x0034:
            r3.f14966v = r0
        L_0x0036:
            android.app.Application r4 = r3.f14963s
            if (r4 == 0) goto L_0x003f
            com.google.android.gms.internal.ads.b5 r0 = r3.f14970z     // Catch:{ Exception -> 0x003f }
            r4.unregisterActivityLifecycleCallbacks(r0)     // Catch:{ Exception -> 0x003f }
        L_0x003f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1365l5.e(android.view.View):void");
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, 0);
        c();
    }

    public final void onActivityDestroyed(Activity activity) {
        c();
    }

    public final void onActivityPaused(Activity activity) {
        b(activity, 4);
        c();
    }

    public final void onActivityResumed(Activity activity) {
        b(activity, 0);
        c();
        f14958D.post(new O4(2, (Object) this));
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        c();
    }

    public final void onActivityStarted(Activity activity) {
        b(activity, 0);
        c();
    }

    public final void onActivityStopped(Activity activity) {
        c();
    }

    public final void onGlobalLayout() {
        c();
    }

    public final void onScrollChanged() {
        c();
    }

    public final void onViewAttachedToWindow(View view) {
        this.f14960B = -1;
        d(view);
        c();
    }

    public final void onViewDetachedFromWindow(View view) {
        this.f14960B = -1;
        c();
        f14958D.post(new O4(2, (Object) this));
        e(view);
    }
}
