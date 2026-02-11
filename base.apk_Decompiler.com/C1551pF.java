package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.datastore.preferences.protobuf.C0521k;
import java.util.ArrayDeque;

/* renamed from: com.google.android.gms.internal.ads.pF  reason: case insensitive filesystem */
public final class C1551pF extends MediaCodec.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final Object f15772a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final HandlerThread f15773b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f15774c;

    /* renamed from: d  reason: collision with root package name */
    public final C0521k f15775d;

    /* renamed from: e  reason: collision with root package name */
    public final C0521k f15776e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayDeque f15777f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayDeque f15778g;

    /* renamed from: h  reason: collision with root package name */
    public MediaFormat f15779h;

    /* renamed from: i  reason: collision with root package name */
    public MediaFormat f15780i;
    public MediaCodec.CodecException j;

    /* renamed from: k  reason: collision with root package name */
    public MediaCodec.CryptoException f15781k;

    /* renamed from: l  reason: collision with root package name */
    public long f15782l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f15783m;

    /* renamed from: n  reason: collision with root package name */
    public IllegalStateException f15784n;

    /* renamed from: o  reason: collision with root package name */
    public C1701sr f15785o;

    public C1551pF(HandlerThread handlerThread) {
        this.f15773b = handlerThread;
        this.f15775d = new C0521k();
        this.f15776e = new C0521k();
        this.f15777f = new ArrayDeque();
        this.f15778g = new ArrayDeque();
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f15778g;
        if (!arrayDeque.isEmpty()) {
            this.f15780i = (MediaFormat) arrayDeque.getLast();
        }
        C0521k kVar = this.f15775d;
        kVar.f7730c = kVar.f7729b;
        C0521k kVar2 = this.f15776e;
        kVar2.f7730c = kVar2.f7729b;
        this.f15777f.clear();
        arrayDeque.clear();
    }

    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f15772a) {
            this.f15781k = cryptoException;
        }
    }

    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f15772a) {
            this.j = codecException;
        }
    }

    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i6) {
        QD qd;
        synchronized (this.f15772a) {
            try {
                this.f15775d.a(i6);
                C1701sr srVar = this.f15785o;
                if (!(srVar == null || (qd = ((C1902xF) srVar.f16645s).f17528V) == null)) {
                    qd.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i6, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f15772a) {
            try {
                MediaFormat mediaFormat = this.f15780i;
                if (mediaFormat != null) {
                    this.f15776e.a(-2);
                    this.f15778g.add(mediaFormat);
                    this.f15780i = null;
                }
                this.f15776e.a(i6);
                this.f15777f.add(bufferInfo);
                C1701sr srVar = this.f15785o;
                if (srVar != null) {
                    QD qd = ((C1902xF) srVar.f16645s).f17528V;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f15772a) {
            this.f15776e.a(-2);
            this.f15778g.add(mediaFormat);
            this.f15780i = null;
        }
    }
}
