package com.google.android.gms.internal.ads;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.br  reason: case insensitive filesystem */
public final class C0956br implements C1531ow, C1385li, C1343kk, C1682sF {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13567r;

    /* renamed from: s  reason: collision with root package name */
    public Object f13568s;

    /* renamed from: t  reason: collision with root package name */
    public Object f13569t;

    public /* synthetic */ C0956br(int i6, Object obj, Object obj2) {
        this.f13567r = i6;
        this.f13568s = obj;
        this.f13569t = obj2;
    }

    public boolean A(int i6) {
        return ((C0892aG) this.f13568s).f13236a.get(i6);
    }

    public int a() {
        return ((MediaCodec) this.f13568s).dequeueInputBuffer(0);
    }

    public void b(int i6) {
        ((MediaCodec) this.f13568s).setVideoScalingMode(i6);
    }

    public void c(long j, int i6) {
        ((MediaCodec) this.f13568s).releaseOutputBuffer(i6, j);
    }

    public void d() {
        ((MediaCodec) this.f13568s).detachOutputSurface();
    }

    public ByteBuffer e(int i6) {
        return ((MediaCodec) this.f13568s).getInputBuffer(i6);
    }

    public void f(int i6, XC xc, long j) {
        ((MediaCodec) this.f13568s).queueSecureInputBuffer(i6, 0, xc.f12696i, j, 0);
    }

    public int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = ((MediaCodec) this.f13568s).dequeueOutputBuffer(bufferInfo, 0);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    public void h(int i6) {
        ((MediaCodec) this.f13568s).releaseOutputBuffer(i6, false);
    }

    public void i() {
        ((MediaCodec) this.f13568s).flush();
    }

    public MediaFormat j() {
        return ((MediaCodec) this.f13568s).getOutputFormat();
    }

    public void k(Object obj) {
        switch (this.f13567r) {
            case 1:
                C1306jr jrVar = (C1306jr) this.f13568s;
                ((C1482nr) obj).j((C1350kr) jrVar.f14727r, jrVar.f14728s, (Throwable) this.f13569t);
                return;
            default:
                ((C1857wE) obj).i((C1813vE) this.f13568s, (TF) this.f13569t);
                return;
        }
    }

    public /* synthetic */ boolean l(C1701sr srVar) {
        return false;
    }

    /* JADX INFO: finally extract failed */
    public void m() {
        Xr xr = (Xr) this.f13569t;
        MediaCodec mediaCodec = (MediaCodec) this.f13568s;
        try {
            int i6 = So.f11890a;
            if (i6 >= 30 && i6 < 33) {
                mediaCodec.stop();
            }
            if (i6 >= 35 && xr != null) {
                xr.f(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (So.f11890a >= 35 && xr != null) {
                xr.f(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    public void n(Surface surface) {
        ((MediaCodec) this.f13568s).setOutputSurface(surface);
    }

    public void o(Bundle bundle) {
        ((MediaCodec) this.f13568s).setParameters(bundle);
    }

    public void p(Object obj) {
        switch (this.f13567r) {
            case 0:
                Void voidR = (Void) obj;
                synchronized (((PG) this.f13569t)) {
                    PG pg = (PG) this.f13569t;
                    pg.f11370v = null;
                    ((ArrayDeque) pg.f11369u).addFirst((Rp) this.f13568s);
                    PG pg2 = (PG) this.f13569t;
                    if (pg2.f11366r == 1) {
                        pg2.e();
                    }
                }
                return;
            default:
                return;
        }
    }

    public void q(int i6, int i7, long j, int i8) {
        ((MediaCodec) this.f13568s).queueInputBuffer(i6, 0, i7, j, i8);
    }

    public synchronized Map r() {
        try {
            if (((Map) this.f13569t) == null) {
                this.f13569t = Collections.unmodifiableMap(new HashMap((HashMap) this.f13568s));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return (Map) this.f13569t;
    }

    public void s(C1636rD rDVar) {
        ((List) this.f13569t).add(rDVar);
    }

    public void t(Throwable th) {
        switch (this.f13567r) {
            case 0:
                synchronized (((PG) this.f13569t)) {
                    ((PG) this.f13569t).f11370v = null;
                }
                return;
            default:
                C1570pr prVar = (C1570pr) this.f13569t;
                prVar.g(th);
                prVar.f0(false);
                ((C1745tr) this.f13568s).a(prVar);
                return;
        }
    }

    public Enum u(Object obj) {
        Enum enumR = (Enum) ((Map) this.f13569t).get(obj);
        if (enumR != null) {
            return enumR;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public void v(C1636rD rDVar) {
        ((List) this.f13568s).add(rDVar);
    }

    public ByteBuffer w(int i6) {
        return ((MediaCodec) this.f13568s).getOutputBuffer(i6);
    }

    public C1680sD y() {
        return new C1680sD((List) this.f13568s, (List) this.f13569t);
    }

    public Object z(Enum enumR) {
        Object obj = ((Map) this.f13568s).get(enumR);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(enumR)));
    }

    public C0956br(Kq kq) {
        this.f13567r = 3;
        this.f13569t = kq;
    }

    public C0956br(PG pg, Rp rp) {
        this.f13567r = 0;
        this.f13568s = rp;
        this.f13569t = pg;
    }

    public C0956br(int i6) {
        this.f13567r = i6;
        switch (i6) {
            case 6:
                this.f13568s = new HashMap();
                return;
            default:
                return;
        }
    }

    public C0956br(int i6, int i7) {
        List list;
        Object obj;
        this.f13567r = 7;
        if (i6 == 0) {
            list = Collections.EMPTY_LIST;
        } else {
            list = new ArrayList(i6);
        }
        this.f13568s = list;
        if (i7 == 0) {
            obj = Collections.EMPTY_LIST;
        } else {
            obj = new ArrayList(i7);
        }
        this.f13569t = obj;
    }

    public C0956br(MediaCodec mediaCodec, Xr xr) {
        this.f13567r = 11;
        this.f13568s = mediaCodec;
        this.f13569t = xr;
        if (So.f11890a >= 35 && xr != null) {
            LoudnessCodecController loudnessCodecController = (LoudnessCodecController) xr.f12764s;
            if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
                C7.k0(((HashSet) xr.f12763r).add(mediaCodec));
            }
        }
    }

    public C0956br(C0892aG aGVar, SparseArray sparseArray) {
        this.f13567r = 8;
        this.f13568s = aGVar;
        SparseBooleanArray sparseBooleanArray = aGVar.f13236a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i6 = 0; i6 < sparseBooleanArray.size(); i6++) {
            int a6 = aGVar.a(i6);
            C1813vE vEVar = (C1813vE) sparseArray.get(a6);
            vEVar.getClass();
            sparseArray2.append(a6, vEVar);
        }
        this.f13569t = sparseArray2;
    }

    private final void x(Object obj) {
    }
}
