package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;

/* renamed from: com.google.android.gms.internal.ads.o  reason: case insensitive filesystem */
public final class C1491o {

    /* renamed from: a  reason: collision with root package name */
    public final C0982cH f15472a;

    /* renamed from: b  reason: collision with root package name */
    public final C1403m f15473b;

    /* renamed from: c  reason: collision with root package name */
    public final C1447n f15474c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f15475d;

    /* renamed from: e  reason: collision with root package name */
    public Surface f15476e;

    /* renamed from: f  reason: collision with root package name */
    public float f15477f;

    /* renamed from: g  reason: collision with root package name */
    public float f15478g;

    /* renamed from: h  reason: collision with root package name */
    public float f15479h;

    /* renamed from: i  reason: collision with root package name */
    public float f15480i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public long f15481k;

    /* renamed from: l  reason: collision with root package name */
    public long f15482l;

    /* renamed from: m  reason: collision with root package name */
    public long f15483m;

    /* renamed from: n  reason: collision with root package name */
    public long f15484n;

    /* renamed from: o  reason: collision with root package name */
    public long f15485o;

    /* renamed from: p  reason: collision with root package name */
    public long f15486p;

    /* renamed from: q  reason: collision with root package name */
    public long f15487q;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.cH, java.lang.Object] */
    public C1491o(Context context) {
        C1403m mVar;
        DisplayManager displayManager;
        ? obj = new Object();
        obj.f13662a = new C0938bH();
        obj.f13663b = new C0938bH();
        obj.f13665d = -9223372036854775807L;
        this.f15472a = obj;
        C1447n nVar = null;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            mVar = null;
        } else {
            mVar = new C1403m(this, displayManager);
        }
        this.f15473b = mVar;
        this.f15474c = mVar != null ? C1447n.f15319v : nVar;
        this.f15481k = -9223372036854775807L;
        this.f15482l = -9223372036854775807L;
        this.f15477f = -1.0f;
        this.f15480i = 1.0f;
        this.j = 0;
    }

    public static /* bridge */ /* synthetic */ void a(C1491o oVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            oVar.f15481k = refreshRate;
            oVar.f15482l = (refreshRate * 80) / 100;
            return;
        }
        Ih.M("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        oVar.f15481k = -9223372036854775807L;
        oVar.f15482l = -9223372036854775807L;
    }

    public final void b() {
        Surface surface;
        if (So.f11890a >= 30 && (surface = this.f15476e) != null && this.j != Integer.MIN_VALUE && this.f15479h != 0.0f) {
            this.f15479h = 0.0f;
            try {
                surface.setFrameRate(0.0f, 0);
            } catch (IllegalStateException e4) {
                Ih.B("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e4);
            }
        }
    }

    public final void c() {
        float f6;
        long j5;
        if (So.f11890a >= 30 && this.f15476e != null) {
            C0982cH cHVar = this.f15472a;
            if (!cHVar.f13662a.c()) {
                f6 = this.f15477f;
            } else if (cHVar.f13662a.c()) {
                C0938bH bHVar = cHVar.f13662a;
                long j6 = bHVar.f13442e;
                long j7 = 0;
                if (j6 != 0) {
                    j7 = bHVar.f13443f / j6;
                }
                f6 = (float) (1.0E9d / ((double) j7));
            } else {
                f6 = -1.0f;
            }
            float f7 = this.f15478g;
            if (f6 != f7) {
                int i6 = (f6 > -1.0f ? 1 : (f6 == -1.0f ? 0 : -1));
                if (i6 != 0 && f7 != -1.0f) {
                    float f8 = 1.0f;
                    if (cHVar.f13662a.c()) {
                        if (cHVar.f13662a.c()) {
                            j5 = cHVar.f13662a.f13443f;
                        } else {
                            j5 = -9223372036854775807L;
                        }
                        if (j5 >= 5000000000L) {
                            f8 = 0.02f;
                        }
                    }
                    if (Math.abs(f6 - this.f15478g) < f8) {
                        return;
                    }
                } else if (i6 == 0 && cHVar.f13666e < 30) {
                    return;
                }
                this.f15478g = f6;
                d(false);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(boolean r5) {
        /*
            r4 = this;
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            r1 = 30
            if (r0 < r1) goto L_0x0040
            android.view.Surface r0 = r4.f15476e
            if (r0 == 0) goto L_0x0040
            int r1 = r4.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L_0x0011
            goto L_0x0040
        L_0x0011:
            boolean r1 = r4.f15475d
            r2 = 0
            if (r1 == 0) goto L_0x0022
            float r1 = r4.f15478g
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0022
            float r3 = r4.f15480i
            float r1 = r1 * r3
            goto L_0x0023
        L_0x0022:
            r1 = r2
        L_0x0023:
            if (r5 != 0) goto L_0x002b
            float r5 = r4.f15479h
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x0040
        L_0x002b:
            r4.f15479h = r1
            int r5 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r5 != 0) goto L_0x0033
            r5 = 0
            goto L_0x0034
        L_0x0033:
            r5 = 1
        L_0x0034:
            r0.setFrameRate(r1, r5)     // Catch:{ IllegalStateException -> 0x0038 }
            return
        L_0x0038:
            r5 = move-exception
            java.lang.String r0 = "VideoFrameReleaseHelper"
            java.lang.String r1 = "Failed to call Surface.setFrameRate"
            com.google.android.gms.internal.ads.Ih.B(r0, r1, r5)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1491o.d(boolean):void");
    }
}
