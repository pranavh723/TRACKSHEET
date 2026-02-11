package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import java.util.Locale;

public final class Si implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: x  reason: collision with root package name */
    public static final int[] f11857x = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: r  reason: collision with root package name */
    public final Handler f11858r;

    /* renamed from: s  reason: collision with root package name */
    public final int[] f11859s = new int[1];

    /* renamed from: t  reason: collision with root package name */
    public EGLDisplay f11860t;

    /* renamed from: u  reason: collision with root package name */
    public EGLContext f11861u;

    /* renamed from: v  reason: collision with root package name */
    public EGLSurface f11862v;

    /* renamed from: w  reason: collision with root package name */
    public SurfaceTexture f11863w;

    public Si(Handler handler) {
        this.f11858r = handler;
    }

    public final void a(int i6) {
        boolean z3;
        boolean z6;
        boolean z7;
        EGLSurface eGLSurface;
        boolean z8;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        I7.o("eglGetDisplay failed", z3);
        int[] iArr = new int[2];
        I7.o("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1));
        this.f11860t = eglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, f11857x, 0, eGLConfigArr, 0, 1, iArr2, 0);
        if (!eglChooseConfig || iArr2[0] <= 0 || eGLConfigArr[0] == null) {
            z6 = false;
        } else {
            z6 = true;
        }
        Object[] objArr = {Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
        int i7 = So.f11890a;
        I7.o(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z6);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext(this.f11860t, eGLConfig, EGL14.EGL_NO_CONTEXT, i6 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eglCreateContext != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        I7.o("eglCreateContext failed", z7);
        this.f11861u = eglCreateContext;
        EGLDisplay eGLDisplay = this.f11860t;
        if (i6 == 1) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i6 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurface != null) {
                z8 = true;
            } else {
                z8 = false;
            }
            I7.o("eglCreatePbufferSurface failed", z8);
        }
        I7.o("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eglCreateContext));
        this.f11862v = eGLSurface;
        int[] iArr3 = this.f11859s;
        GLES20.glGenTextures(1, iArr3, 0);
        StringBuilder sb = new StringBuilder();
        boolean z9 = false;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z9) {
                sb.append(10);
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x".concat(String.valueOf(Integer.toHexString(glGetError)));
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            z9 = true;
        }
        if (!z9) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
            this.f11863w = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(this);
            return;
        }
        throw new Exception(sb.toString());
    }

    /* JADX INFO: finally extract failed */
    public final void b() {
        this.f11858r.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f11863w;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f11859s, 0);
            }
            EGLDisplay eGLDisplay = this.f11860t;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f11860t;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f11862v;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f11860t, this.f11862v);
            }
            EGLContext eGLContext = this.f11861u;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f11860t, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.f11860t;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f11860t);
            }
            this.f11860t = null;
            this.f11861u = null;
            this.f11862v = null;
            this.f11863w = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay4 = this.f11860t;
            if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay5 = this.f11860t;
                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay5, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface4 = this.f11862v;
            if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f11860t, this.f11862v);
            }
            EGLContext eGLContext2 = this.f11861u;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.f11860t, eGLContext2);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay6 = this.f11860t;
            if (eGLDisplay6 != null && !eGLDisplay6.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f11860t);
            }
            this.f11860t = null;
            this.f11861u = null;
            this.f11862v = null;
            this.f11863w = null;
            throw th;
        }
    }

    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f11858r.post(this);
    }

    public final void run() {
        SurfaceTexture surfaceTexture = this.f11863w;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
