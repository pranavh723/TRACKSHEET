package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;

/* renamed from: com.google.android.gms.internal.ads.e  reason: case insensitive filesystem */
public final class C1053e extends Surface {

    /* renamed from: u  reason: collision with root package name */
    public static int f13969u;

    /* renamed from: v  reason: collision with root package name */
    public static boolean f13970v;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f13971r;

    /* renamed from: s  reason: collision with root package name */
    public final C1009d f13972s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f13973t;

    public /* synthetic */ C1053e(C1009d dVar, SurfaceTexture surfaceTexture, boolean z3) {
        super(surfaceTexture);
        this.f13972s = dVar;
        this.f13971r = z3;
    }

    public static synchronized boolean a(Context context) {
        int i6;
        int i7;
        String eglQueryString;
        boolean z3;
        synchronized (C1053e.class) {
            try {
                if (!f13970v) {
                    int i8 = So.f11890a;
                    if (i8 >= 24) {
                        if ((i8 >= 26 || (!"samsung".equals(Build.MANUFACTURER) && !"XT1650".equals(Build.MODEL))) && ((i8 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content"))) {
                            String eglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                            if (eglQueryString2 == null || !eglQueryString2.contains("EGL_KHR_surfaceless_context")) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                i7 = 1;
                            } else {
                                i7 = 2;
                            }
                            f13969u = i7;
                            f13970v = true;
                        }
                    }
                    i7 = 0;
                    f13969u = i7;
                    f13970v = true;
                }
                i6 = f13969u;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public final void release() {
        super.release();
        synchronized (this.f13972s) {
            try {
                if (!this.f13973t) {
                    Handler handler = this.f13972s.f13767s;
                    handler.getClass();
                    handler.sendEmptyMessage(2);
                    this.f13973t = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
