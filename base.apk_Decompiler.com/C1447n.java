package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;

/* renamed from: com.google.android.gms.internal.ads.n  reason: case insensitive filesystem */
public final class C1447n implements Choreographer.FrameCallback, Handler.Callback {

    /* renamed from: v  reason: collision with root package name */
    public static final C1447n f15319v = new C1447n();

    /* renamed from: r  reason: collision with root package name */
    public volatile long f15320r = -9223372036854775807L;

    /* renamed from: s  reason: collision with root package name */
    public final Handler f15321s;

    /* renamed from: t  reason: collision with root package name */
    public Choreographer f15322t;

    /* renamed from: u  reason: collision with root package name */
    public int f15323u;

    public C1447n() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i6 = So.f11890a;
        Handler handler = new Handler(looper, this);
        this.f15321s = handler;
        handler.sendEmptyMessage(1);
    }

    public final void doFrame(long j) {
        this.f15320r = j;
        Choreographer choreographer = this.f15322t;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500);
    }

    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 == 1) {
            try {
                this.f15322t = Choreographer.getInstance();
            } catch (RuntimeException e4) {
                Ih.P("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e4);
            }
            return true;
        } else if (i6 == 2) {
            Choreographer choreographer = this.f15322t;
            if (choreographer != null) {
                int i7 = this.f15323u + 1;
                this.f15323u = i7;
                if (i7 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
            return true;
        } else if (i6 != 3) {
            return false;
        } else {
            Choreographer choreographer2 = this.f15322t;
            if (choreographer2 != null) {
                int i8 = this.f15323u - 1;
                this.f15323u = i8;
                if (i8 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.f15320r = -9223372036854775807L;
                }
            }
            return true;
        }
    }
}
