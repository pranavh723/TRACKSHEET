package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import O4.C0262d;
import P1.F;
import P1.K;
import Q1.j;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.ce  reason: case insensitive filesystem */
public final class C0987ce extends C0787Nd implements TextureView.SurfaceTextureListener, C0815Rd {

    /* renamed from: A  reason: collision with root package name */
    public String f13675A;

    /* renamed from: B  reason: collision with root package name */
    public String[] f13676B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f13677C;

    /* renamed from: D  reason: collision with root package name */
    public int f13678D = 1;
    public C0836Ud E;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f13679F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f13680G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f13681H;
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public int f13682J;

    /* renamed from: K  reason: collision with root package name */
    public float f13683K;

    /* renamed from: t  reason: collision with root package name */
    public final C0816Re f13684t;

    /* renamed from: u  reason: collision with root package name */
    public final C0850Wd f13685u;

    /* renamed from: v  reason: collision with root package name */
    public final C0843Vd f13686v;

    /* renamed from: w  reason: collision with root package name */
    public final Yk f13687w;

    /* renamed from: x  reason: collision with root package name */
    public C0808Qd f13688x;

    /* renamed from: y  reason: collision with root package name */
    public Surface f13689y;

    /* renamed from: z  reason: collision with root package name */
    public C0697Ae f13690z;

    public C0987ce(Context context, C0850Wd wd, C0816Re re, boolean z3, C0843Vd vd, Yk yk) {
        super(context);
        this.f13684t = re;
        this.f13685u = wd;
        this.f13679F = z3;
        this.f13686v = vd;
        wd.a(this);
        this.f13687w = yk;
    }

    public static String E(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        return str + "/" + canonicalName + ":" + message;
    }

    public final Integer A() {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            return ae.f8775H;
        }
        return null;
    }

    public final void B(int i6) {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            C1820ve veVar = ae.f8779s;
            synchronized (veVar) {
                veVar.f17222d = ((long) i6) * 1000;
            }
        }
    }

    public final void C(int i6) {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            C1820ve veVar = ae.f8779s;
            synchronized (veVar) {
                veVar.f17223e = ((long) i6) * 1000;
            }
        }
    }

    public final void D(int i6) {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            C1820ve veVar = ae.f8779s;
            synchronized (veVar) {
                veVar.f17221c = ((long) i6) * 1000;
            }
        }
    }

    public final void F() {
        if (!this.f13680G) {
            this.f13680G = true;
            K.f4520l.post(new C0871Zd(this, 7));
            n();
            C0850Wd wd = this.f13685u;
            if (wd.f12581i && !wd.j) {
                C7.p(wd.f12577e, wd.f12576d, "vfr2");
                wd.j = true;
            }
            if (this.f13681H) {
                t();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: com.google.android.gms.internal.ads.se} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v31, resolved type: com.google.android.gms.internal.ads.re} */
    /* JADX WARNING: type inference failed for: r0v18, types: [com.google.android.gms.internal.ads.oe] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G(boolean r7, java.lang.Integer r8) {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.Ae r0 = r6.f13690z
            if (r0 == 0) goto L_0x000a
            if (r7 == 0) goto L_0x0007
            goto L_0x000a
        L_0x0007:
            r0.f8775H = r8
            return
        L_0x000a:
            java.lang.String r1 = r6.f13675A
            if (r1 == 0) goto L_0x0153
            android.view.Surface r1 = r6.f13689y
            if (r1 != 0) goto L_0x0014
            goto L_0x0153
        L_0x0014:
            if (r7 == 0) goto L_0x0032
            boolean r7 = r6.K()
            if (r7 == 0) goto L_0x002c
            com.google.android.gms.internal.ads.tE r7 = r0.f8784x
            f3.b r0 = r7.f16710u
            r0.a()
            com.google.android.gms.internal.ads.PD r7 = r7.f16709t
            r7.u()
            r6.H()
            goto L_0x0032
        L_0x002c:
            java.lang.String r7 = "No valid ExoPlayerAdapter exists when switch source."
            Q1.j.i(r7)
            return
        L_0x0032:
            java.lang.String r7 = r6.f13675A
            java.lang.String r0 = "cache:"
            boolean r7 = r7.startsWith(r0)
            if (r7 == 0) goto L_0x00ee
            com.google.android.gms.internal.ads.Re r7 = r6.f13684t
            java.lang.String r0 = r6.f13675A
            com.google.android.gms.internal.ads.Ue r7 = r7.f11636r
            monitor-enter(r7)
            java.util.HashMap r1 = r7.f12244p0     // Catch:{ all -> 0x00eb }
            if (r1 != 0) goto L_0x004a
            monitor-exit(r7)
            r7 = 0
            goto L_0x0052
        L_0x004a:
            java.lang.Object r0 = r1.get(r0)     // Catch:{ all -> 0x00eb }
            com.google.android.gms.internal.ads.oe r0 = (com.google.android.gms.internal.ads.C1513oe) r0     // Catch:{ all -> 0x00eb }
            monitor-exit(r7)
            r7 = r0
        L_0x0052:
            boolean r0 = r7 instanceof com.google.android.gms.internal.ads.C1688se
            r1 = 1
            if (r0 == 0) goto L_0x007c
            r0 = r7
            com.google.android.gms.internal.ads.se r0 = (com.google.android.gms.internal.ads.C1688se) r0
            monitor-enter(r0)
            r0.f16455x = r1     // Catch:{ all -> 0x0079 }
            r0.notify()     // Catch:{ all -> 0x0079 }
            monitor-exit(r0)     // Catch:{ all -> 0x0079 }
            com.google.android.gms.internal.ads.Ae r7 = r0.f16452u
            r1 = 0
            r7.f8769A = r1
            r0.f16452u = r1
            r6.f13690z = r7
            r7.f8775H = r8
            com.google.android.gms.internal.ads.tE r7 = r7.f8784x
            if (r7 == 0) goto L_0x0073
            goto L_0x0138
        L_0x0073:
            java.lang.String r7 = "Precached video player has been released."
            Q1.j.i(r7)
            return
        L_0x0079:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0079 }
            throw r7
        L_0x007c:
            boolean r0 = r7 instanceof com.google.android.gms.internal.ads.C1644re
            if (r0 == 0) goto L_0x00db
            com.google.android.gms.internal.ads.re r7 = (com.google.android.gms.internal.ads.C1644re) r7
            L1.m r0 = L1.m.f2706B
            P1.K r0 = r0.f2710c
            com.google.android.gms.internal.ads.Re r2 = r6.f13684t
            android.content.Context r3 = r2.getContext()
            com.google.android.gms.internal.ads.Ue r2 = r2.f11636r
            Q1.a r2 = r2.f12252v
            java.lang.String r2 = r2.f5011r
            r0.x(r3, r2)
            java.lang.Object r0 = r7.f16243B
            monitor-enter(r0)
            java.nio.ByteBuffer r2 = r7.f16251z     // Catch:{ all -> 0x00a6 }
            if (r2 == 0) goto L_0x00a8
            boolean r3 = r7.f16242A     // Catch:{ all -> 0x00a6 }
            if (r3 != 0) goto L_0x00a8
            r2.flip()     // Catch:{ all -> 0x00a6 }
            r7.f16242A = r1     // Catch:{ all -> 0x00a6 }
            goto L_0x00a8
        L_0x00a6:
            r7 = move-exception
            goto L_0x00d9
        L_0x00a8:
            r7.f16248w = r1     // Catch:{ all -> 0x00a6 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a6 }
            java.nio.ByteBuffer r0 = r7.f16251z
            boolean r1 = r7.E
            java.lang.String r7 = r7.f16246u
            if (r7 != 0) goto L_0x00b9
            java.lang.String r7 = "Stream cache URL is null."
            Q1.j.i(r7)
            return
        L_0x00b9:
            com.google.android.gms.internal.ads.Ae r2 = new com.google.android.gms.internal.ads.Ae
            com.google.android.gms.internal.ads.Re r3 = r6.f13684t
            android.content.Context r4 = r3.getContext()
            com.google.android.gms.internal.ads.Vd r5 = r6.f13686v
            r2.<init>(r4, r5, r3, r8)
            java.lang.String r8 = "ExoPlayerAdapter initialized."
            Q1.j.h(r8)
            r6.f13690z = r2
            android.net.Uri r7 = android.net.Uri.parse(r7)
            android.net.Uri[] r7 = new android.net.Uri[]{r7}
            r2.p(r7, r0, r1)
            goto L_0x0138
        L_0x00d9:
            monitor-exit(r0)     // Catch:{ all -> 0x00a6 }
            throw r7
        L_0x00db:
            java.lang.String r7 = r6.f13675A
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "Stream cache miss: "
            java.lang.String r7 = r8.concat(r7)
            Q1.j.i(r7)
            return
        L_0x00eb:
            r8 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x00eb }
            throw r8
        L_0x00ee:
            com.google.android.gms.internal.ads.Ae r7 = new com.google.android.gms.internal.ads.Ae
            com.google.android.gms.internal.ads.Re r0 = r6.f13684t
            android.content.Context r1 = r0.getContext()
            com.google.android.gms.internal.ads.Vd r2 = r6.f13686v
            r7.<init>(r1, r2, r0, r8)
            java.lang.String r8 = "ExoPlayerAdapter initialized."
            Q1.j.h(r8)
            r6.f13690z = r7
            L1.m r7 = L1.m.f2706B
            P1.K r7 = r7.f2710c
            com.google.android.gms.internal.ads.Re r8 = r6.f13684t
            android.content.Context r0 = r8.getContext()
            com.google.android.gms.internal.ads.Ue r8 = r8.f11636r
            Q1.a r8 = r8.f12252v
            java.lang.String r8 = r8.f5011r
            r7.x(r0, r8)
            java.lang.String[] r7 = r6.f13676B
            int r7 = r7.length
            android.net.Uri[] r7 = new android.net.Uri[r7]
            r8 = 0
            r0 = r8
        L_0x011c:
            java.lang.String[] r1 = r6.f13676B
            int r2 = r1.length
            if (r0 >= r2) goto L_0x012c
            r1 = r1[r0]
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r7[r0] = r1
            int r0 = r0 + 1
            goto L_0x011c
        L_0x012c:
            com.google.android.gms.internal.ads.Ae r0 = r6.f13690z
            r0.getClass()
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r8)
            r0.p(r7, r1, r8)
        L_0x0138:
            com.google.android.gms.internal.ads.Ae r7 = r6.f13690z
            r7.f8769A = r6
            android.view.Surface r7 = r6.f13689y
            r6.I(r7)
            com.google.android.gms.internal.ads.Ae r7 = r6.f13690z
            com.google.android.gms.internal.ads.tE r7 = r7.f8784x
            if (r7 == 0) goto L_0x0153
            int r7 = r7.f()
            r6.f13678D = r7
            r8 = 3
            if (r7 != r8) goto L_0x0153
            r6.F()
        L_0x0153:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0987ce.G(boolean, java.lang.Integer):void");
    }

    public final void H() {
        if (this.f13690z != null) {
            I((Surface) null);
            C0697Ae ae = this.f13690z;
            if (ae != null) {
                ae.f8769A = null;
                C1725tE tEVar = ae.f8784x;
                if (tEVar != null) {
                    tEVar.f16710u.a();
                    tEVar.f16709t.n1(ae);
                    C1725tE tEVar2 = ae.f8784x;
                    tEVar2.f16710u.a();
                    tEVar2.f16709t.m1();
                    ae.f8784x = null;
                    C0697Ae.f8768M.decrementAndGet();
                }
                this.f13690z = null;
            }
            this.f13678D = 1;
            this.f13677C = false;
            this.f13680G = false;
            this.f13681H = false;
        }
    }

    public final void I(Surface surface) {
        int i6;
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            try {
                C1725tE tEVar = ae.f8784x;
                if (tEVar != null) {
                    tEVar.f16710u.a();
                    PD pd = tEVar.f16709t;
                    pd.C1();
                    pd.y1(surface);
                    if (surface == null) {
                        i6 = 0;
                    } else {
                        i6 = -1;
                    }
                    pd.w1(i6, i6);
                }
            } catch (IOException e4) {
                j.j("", e4);
            }
        } else {
            j.i("Trying to set surface before player is initialized.");
        }
    }

    public final boolean J() {
        return K() && this.f13678D != 1;
    }

    public final boolean K() {
        C0697Ae ae = this.f13690z;
        if (ae == null || ae.f8784x == null || this.f13677C) {
            return false;
        }
        return true;
    }

    public final void a(int i6) {
        C0697Ae ae;
        if (this.f13678D != i6) {
            this.f13678D = i6;
            if (i6 == 3) {
                F();
            } else if (i6 == 4) {
                if (this.f13686v.f12415a && (ae = this.f13690z) != null) {
                    ae.q(false);
                }
                this.f13685u.f12584m = false;
                C0864Yd yd = this.f11122s;
                yd.f12887d = false;
                yd.a();
                K.f4520l.post(new C0871Zd(this, 6));
            }
        }
    }

    public final void b(int i6, int i7) {
        float f6;
        this.I = i6;
        this.f13682J = i7;
        if (i7 > 0) {
            f6 = ((float) i6) / ((float) i7);
        } else {
            f6 = 1.0f;
        }
        if (this.f13683K != f6) {
            this.f13683K = f6;
            requestLayout();
        }
    }

    public final void c(long j, boolean z3) {
        if (this.f13684t != null) {
            C0724Ed.f9486f.execute(new C0898ae(this, z3, j, 0));
        }
    }

    public final void d(IOException iOException) {
        String E6 = E("onLoadException", iOException);
        j.i("ExoPlayerAdapter exception: ".concat(E6));
        m.f2706B.f2714g.g("AdExoPlayerView.onException", iOException);
        K.f4520l.post(new C0943be(this, E6, 0));
    }

    public final void e(int i6) {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            C1820ve veVar = ae.f8779s;
            synchronized (veVar) {
                veVar.f17220b = ((long) i6) * 1000;
            }
        }
    }

    public final void f(String str, Exception exc) {
        C0697Ae ae;
        String E6 = E(str, exc);
        j.i("ExoPlayerAdapter error: ".concat(E6));
        this.f13677C = true;
        if (this.f13686v.f12415a && (ae = this.f13690z) != null) {
            ae.q(false);
        }
        K.f4520l.post(new C0943be(this, E6, 1));
        m.f2706B.f2714g.g("AdExoPlayerView.onError", exc);
    }

    public final void g(int i6) {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            Iterator it = ae.f8777K.iterator();
            while (it.hasNext()) {
                C1776ue ueVar = (C1776ue) ((WeakReference) it.next()).get();
                if (ueVar != null) {
                    ueVar.I = i6;
                    Iterator it2 = ueVar.f16945J.iterator();
                    while (it2.hasNext()) {
                        Socket socket = (Socket) it2.next();
                        if (!socket.isClosed()) {
                            try {
                                socket.setReceiveBufferSize(ueVar.I);
                            } catch (SocketException e4) {
                                j.j("Failed to update receive buffer size.", e4);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void h(String str, String[] strArr, Integer num) {
        if (str != null) {
            if (strArr == null) {
                this.f13676B = new String[]{str};
            } else {
                this.f13676B = (String[]) Arrays.copyOf(strArr, strArr.length);
            }
            String str2 = this.f13675A;
            boolean z3 = false;
            if (this.f13686v.f12424k && str2 != null && !str.equals(str2) && this.f13678D == 4) {
                z3 = true;
            }
            this.f13675A = str;
            G(z3, num);
        }
    }

    public final int i() {
        if (J()) {
            return (int) this.f13690z.f8784x.p1();
        }
        return 0;
    }

    public final int j() {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            return ae.f8771C;
        }
        return -1;
    }

    public final int k() {
        if (J()) {
            return (int) this.f13690z.f8784x.r1();
        }
        return 0;
    }

    public final int l() {
        return this.f13682J;
    }

    public final int m() {
        return this.I;
    }

    public final void n() {
        K.f4520l.post(new C0871Zd(this, 2));
    }

    public final long o() {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            return ae.t();
        }
        return -1;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f6 = this.f13683K;
        if (f6 != 0.0f && this.E == null) {
            float f7 = (float) measuredWidth;
            float f8 = f7 / ((float) measuredHeight);
            if (f6 > f8) {
                measuredHeight = (int) (f7 / f6);
            }
            if (f6 < f8) {
                measuredWidth = (int) (((float) measuredHeight) * f6);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.a(measuredWidth, measuredHeight);
        }
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i7) {
        int i8;
        C0697Ae ae;
        SurfaceTexture surfaceTexture2;
        Yk yk;
        if (this.f13679F) {
            if (((Boolean) r.f3035d.f3038c.a(H7.Sc)).booleanValue() && (yk = this.f13687w) != null) {
                C0841Vb a6 = yk.a();
                a6.l("action", "svp_aepv");
                a6.s();
            }
            C0836Ud ud = new C0836Ud(getContext());
            this.E = ud;
            ud.f12188D = i6;
            ud.f12187C = i7;
            ud.f12189F = surfaceTexture;
            ud.start();
            if (ud.f12189F == null) {
                surfaceTexture2 = null;
            } else {
                try {
                    ud.f12193K.await();
                } catch (InterruptedException unused) {
                }
                surfaceTexture2 = ud.E;
            }
            if (surfaceTexture2 != null) {
                surfaceTexture = surfaceTexture2;
            } else {
                this.E.b();
                this.E = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.f13689y = surface;
        if (this.f13690z == null) {
            G(false, (Integer) null);
        } else {
            I(surface);
            if (!this.f13686v.f12415a && (ae = this.f13690z) != null) {
                ae.q(true);
            }
        }
        int i9 = this.I;
        float f6 = 1.0f;
        if (i9 == 0 || (i8 = this.f13682J) == 0) {
            if (i7 > 0) {
                f6 = ((float) i6) / ((float) i7);
            }
            if (this.f13683K != f6) {
                this.f13683K = f6;
                requestLayout();
            }
        } else {
            if (i8 > 0) {
                f6 = ((float) i9) / ((float) i8);
            }
            if (this.f13683K != f6) {
                this.f13683K = f6;
                requestLayout();
            }
        }
        K.f4520l.post(new C0871Zd(this, 5));
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        s();
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.b();
            this.E = null;
        }
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            if (ae != null) {
                ae.q(false);
            }
            Surface surface = this.f13689y;
            if (surface != null) {
                surface.release();
            }
            this.f13689y = null;
            I((Surface) null);
        }
        K.f4520l.post(new C0871Zd(this, 3));
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i7) {
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.a(i6, i7);
        }
        K.f4520l.post(new C0773Ld(this, i6, i7, 1));
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f13685u.d(this);
        this.f11121r.a(surfaceTexture, this.f13688x);
    }

    public final void onWindowVisibilityChanged(int i6) {
        F.m("AdExoPlayerView3 window visibility changed to " + i6);
        K.f4520l.post(new C0262d((Object) this, i6, 6));
        super.onWindowVisibilityChanged(i6);
    }

    public final long p() {
        C0697Ae ae = this.f13690z;
        if (ae == null) {
            return -1;
        }
        if (ae.f8776J == null || !ae.f8776J.f17368F) {
            return (long) ae.f8770B;
        }
        return 0;
    }

    public final long q() {
        C0697Ae ae = this.f13690z;
        if (ae != null) {
            return ae.o();
        }
        return -1;
    }

    public final String r() {
        return "ExoPlayer/2".concat(true != this.f13679F ? "" : " spherical");
    }

    public final void s() {
        C0697Ae ae;
        if (J()) {
            if (this.f13686v.f12415a && (ae = this.f13690z) != null) {
                ae.q(false);
            }
            C1725tE tEVar = this.f13690z.f8784x;
            tEVar.f16710u.a();
            tEVar.f16709t.F1(false);
            this.f13685u.f12584m = false;
            C0864Yd yd = this.f11122s;
            yd.f12887d = false;
            yd.a();
            K.f4520l.post(new C0871Zd(this, 4));
        }
    }

    public final void t() {
        C0697Ae ae;
        if (J()) {
            if (this.f13686v.f12415a && (ae = this.f13690z) != null) {
                ae.q(true);
            }
            C1725tE tEVar = this.f13690z.f8784x;
            tEVar.f16710u.a();
            tEVar.f16709t.F1(true);
            this.f13685u.b();
            C0864Yd yd = this.f11122s;
            yd.f12887d = true;
            yd.a();
            this.f11121r.f11836c = true;
            K.f4520l.post(new C0871Zd(this, 1));
            return;
        }
        this.f13681H = true;
    }

    public final void u(int i6) {
        if (J()) {
            long j = (long) i6;
            C1725tE tEVar = this.f13690z.f8784x;
            tEVar.Z0(j, tEVar.c1());
        }
    }

    public final void v(C0808Qd qd) {
        this.f13688x = qd;
    }

    public final void w(String str) {
        if (str != null) {
            h(str, (String[]) null, (Integer) null);
        }
    }

    public final void x() {
        if (K()) {
            C1725tE tEVar = this.f13690z.f8784x;
            tEVar.f16710u.a();
            tEVar.f16709t.u();
            H();
        }
        C0850Wd wd = this.f13685u;
        wd.f12584m = false;
        C0864Yd yd = this.f11122s;
        yd.f12887d = false;
        yd.a();
        wd.c();
    }

    public final void y(float f6, float f7) {
        C0836Ud ud = this.E;
        if (ud != null) {
            ud.c(f6, f7);
        }
    }

    public final void z() {
        K.f4520l.post(new C0871Zd(this, 0));
    }
}
