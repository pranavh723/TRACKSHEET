package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.HandlerThread;
import f3.C2269b;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.oF  reason: case insensitive filesystem */
public final class C1507oF {

    /* renamed from: g  reason: collision with root package name */
    public static final ArrayDeque f15530g = new ArrayDeque();

    /* renamed from: h  reason: collision with root package name */
    public static final Object f15531h = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final MediaCodec f15532a;

    /* renamed from: b  reason: collision with root package name */
    public final HandlerThread f15533b;

    /* renamed from: c  reason: collision with root package name */
    public C1419mF f15534c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference f15535d = new AtomicReference();

    /* renamed from: e  reason: collision with root package name */
    public final C2269b f15536e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f15537f;

    public C1507oF(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C2269b bVar = new C2269b(4);
        this.f15532a = mediaCodec;
        this.f15533b = handlerThread;
        this.f15536e = bVar;
    }

    public static C1463nF c() {
        ArrayDeque arrayDeque = f15530g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    C1463nF nFVar = new C1463nF();
                    return nFVar;
                }
                C1463nF nFVar2 = (C1463nF) arrayDeque.removeFirst();
                return nFVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        C2269b bVar = this.f15536e;
        if (this.f15537f) {
            try {
                C1419mF mFVar = this.f15534c;
                if (mFVar != null) {
                    mFVar.removeCallbacksAndMessages((Object) null);
                    synchronized (bVar) {
                        bVar.f19456s = false;
                    }
                    C1419mF mFVar2 = this.f15534c;
                    if (mFVar2 != null) {
                        mFVar2.obtainMessage(3).sendToTarget();
                        synchronized (bVar) {
                            while (!bVar.f19456s) {
                                bVar.wait();
                            }
                        }
                        return;
                    }
                    throw null;
                }
                throw null;
            } catch (InterruptedException e4) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e4);
            }
        }
    }

    public final void b() {
        RuntimeException runtimeException = (RuntimeException) this.f15535d.getAndSet((Object) null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }
}
