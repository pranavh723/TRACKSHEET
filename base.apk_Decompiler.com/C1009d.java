package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* renamed from: com.google.android.gms.internal.ads.d  reason: case insensitive filesystem */
public final class C1009d extends HandlerThread implements Handler.Callback {

    /* renamed from: r  reason: collision with root package name */
    public Si f13766r;

    /* renamed from: s  reason: collision with root package name */
    public Handler f13767s;

    /* renamed from: t  reason: collision with root package name */
    public Error f13768t;

    /* renamed from: u  reason: collision with root package name */
    public RuntimeException f13769u;

    /* renamed from: v  reason: collision with root package name */
    public C1053e f13770v;

    public final boolean handleMessage(Message message) {
        boolean z3;
        int i6 = message.what;
        if (i6 == 1) {
            try {
                int i7 = message.arg1;
                Si si = this.f13766r;
                if (si != null) {
                    si.a(i7);
                    SurfaceTexture surfaceTexture = this.f13766r.f11863w;
                    surfaceTexture.getClass();
                    if (i7 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.f13770v = new C1053e(this, surfaceTexture, z3);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                }
                throw null;
            } catch (RuntimeException e4) {
                Ih.B("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                this.f13769u = e4;
                synchronized (this) {
                    notify();
                }
            } catch (C0992cj e6) {
                Ih.B("PlaceholderSurface", "Failed to initialize placeholder surface", e6);
                this.f13769u = new IllegalStateException(e6);
                synchronized (this) {
                    notify();
                }
            } catch (Error e7) {
                try {
                    Ih.B("PlaceholderSurface", "Failed to initialize placeholder surface", e7);
                    this.f13768t = e7;
                    synchronized (this) {
                        notify();
                    }
                } catch (Throwable th) {
                    synchronized (this) {
                        notify();
                        throw th;
                    }
                }
            }
        } else if (i6 == 2) {
            try {
                Si si2 = this.f13766r;
                if (si2 != null) {
                    si2.b();
                    quit();
                    return true;
                }
                throw null;
            } catch (Throwable th2) {
                quit();
                throw th2;
            }
        }
        return true;
    }
}
