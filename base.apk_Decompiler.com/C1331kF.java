package com.google.android.gms.internal.ads;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: com.google.android.gms.internal.ads.kF  reason: case insensitive filesystem */
public final class C1331kF implements C1682sF {

    /* renamed from: r  reason: collision with root package name */
    public final MediaCodec f14810r;

    /* renamed from: s  reason: collision with root package name */
    public final C1551pF f14811s;

    /* renamed from: t  reason: collision with root package name */
    public final C1507oF f14812t;

    /* renamed from: u  reason: collision with root package name */
    public final Xr f14813u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f14814v;

    /* renamed from: w  reason: collision with root package name */
    public int f14815w = 0;

    public /* synthetic */ C1331kF(MediaCodec mediaCodec, HandlerThread handlerThread, C1507oF oFVar, Xr xr) {
        this.f14810r = mediaCodec;
        this.f14811s = new C1551pF(handlerThread);
        this.f14812t = oFVar;
        this.f14813u = xr;
    }

    public static void k(C1331kF kFVar, MediaFormat mediaFormat, Surface surface, int i6) {
        boolean z3;
        Xr xr;
        LoudnessCodecController loudnessCodecController;
        C1551pF pFVar = kFVar.f14811s;
        if (pFVar.f15774c == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        HandlerThread handlerThread = pFVar.f15773b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = kFVar.f14810r;
        mediaCodec.setCallback(pFVar, handler);
        pFVar.f15774c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, i6);
        Trace.endSection();
        C1507oF oFVar = kFVar.f14812t;
        if (!oFVar.f15537f) {
            HandlerThread handlerThread2 = oFVar.f15533b;
            handlerThread2.start();
            oFVar.f15534c = new C1419mF(oFVar, handlerThread2.getLooper());
            oFVar.f15537f = true;
        }
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (So.f11890a >= 35 && (xr = kFVar.f14813u) != null && ((loudnessCodecController = (LoudnessCodecController) xr.f12764s) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            C7.k0(((HashSet) xr.f12763r).add(mediaCodec));
        }
        kFVar.f14815w = 1;
    }

    public static String p(int i6, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i6 == 1) {
            sb.append("Audio");
        } else if (i6 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i6);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x004b, code lost:
        return r5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x002c A[Catch:{ all -> 0x002e }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0030 A[Catch:{ all -> 0x002e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a() {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.oF r0 = r7.f14812t
            r0.b()
            com.google.android.gms.internal.ads.pF r0 = r7.f14811s
            java.lang.Object r1 = r0.f15772a
            monitor-enter(r1)
            java.lang.IllegalStateException r2 = r0.f15784n     // Catch:{ all -> 0x002e }
            r3 = 0
            if (r2 != 0) goto L_0x0058
            android.media.MediaCodec$CodecException r2 = r0.j     // Catch:{ all -> 0x002e }
            if (r2 != 0) goto L_0x0055
            android.media.MediaCodec$CryptoException r2 = r0.f15781k     // Catch:{ all -> 0x002e }
            if (r2 != 0) goto L_0x0052
            long r2 = r0.f15782l     // Catch:{ all -> 0x002e }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L_0x0028
            boolean r2 = r0.f15783m     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0026
            goto L_0x0028
        L_0x0026:
            r2 = r3
            goto L_0x0029
        L_0x0028:
            r2 = r4
        L_0x0029:
            r5 = -1
            if (r2 == 0) goto L_0x0030
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            return r5
        L_0x002e:
            r0 = move-exception
            goto L_0x005b
        L_0x0030:
            androidx.datastore.preferences.protobuf.k r0 = r0.f15775d     // Catch:{ all -> 0x002e }
            int r2 = r0.f7729b     // Catch:{ all -> 0x002e }
            int r6 = r0.f7730c     // Catch:{ all -> 0x002e }
            if (r2 != r6) goto L_0x0039
            r3 = r4
        L_0x0039:
            if (r3 == 0) goto L_0x003c
            goto L_0x004a
        L_0x003c:
            if (r2 == r6) goto L_0x004c
            java.lang.Object r3 = r0.f7732e     // Catch:{ all -> 0x002e }
            int[] r3 = (int[]) r3     // Catch:{ all -> 0x002e }
            r5 = r3[r2]     // Catch:{ all -> 0x002e }
            int r2 = r2 + r4
            int r3 = r0.f7731d     // Catch:{ all -> 0x002e }
            r2 = r2 & r3
            r0.f7729b = r2     // Catch:{ all -> 0x002e }
        L_0x004a:
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            return r5
        L_0x004c:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException     // Catch:{ all -> 0x002e }
            r0.<init>()     // Catch:{ all -> 0x002e }
            throw r0     // Catch:{ all -> 0x002e }
        L_0x0052:
            r0.f15781k = r3     // Catch:{ all -> 0x002e }
            throw r2     // Catch:{ all -> 0x002e }
        L_0x0055:
            r0.j = r3     // Catch:{ all -> 0x002e }
            throw r2     // Catch:{ all -> 0x002e }
        L_0x0058:
            r0.f15784n = r3     // Catch:{ all -> 0x002e }
            throw r2     // Catch:{ all -> 0x002e }
        L_0x005b:
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1331kF.a():int");
    }

    public final void b(int i6) {
        this.f14810r.setVideoScalingMode(i6);
    }

    public final void c(long j, int i6) {
        this.f14810r.releaseOutputBuffer(i6, j);
    }

    public final void d() {
        this.f14810r.detachOutputSurface();
    }

    public final ByteBuffer e(int i6) {
        return this.f14810r.getInputBuffer(i6);
    }

    public final void f(int i6, XC xc, long j) {
        int length;
        int length2;
        int length3;
        int length4;
        C1507oF oFVar = this.f14812t;
        oFVar.b();
        C1463nF c2 = C1507oF.c();
        c2.f15359a = i6;
        c2.f15360b = 0;
        c2.f15362d = j;
        c2.f15363e = 0;
        int i7 = xc.f12693f;
        MediaCodec.CryptoInfo cryptoInfo = c2.f15361c;
        cryptoInfo.numSubSamples = i7;
        int[] iArr = xc.f12691d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < (length4 = iArr.length)) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, length4);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = xc.f12692e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < (length3 = iArr3.length)) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, length3);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = xc.f12689b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < (length2 = bArr.length)) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, length2);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = xc.f12688a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < (length = bArr3.length)) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = xc.f12690c;
        if (So.f11890a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(xc.f12694g, xc.f12695h));
        }
        oFVar.f15534c.obtainMessage(2, c2).sendToTarget();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0077, code lost:
        return r3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x002c A[Catch:{ all -> 0x002e }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0031 A[Catch:{ all -> 0x002e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int g(android.media.MediaCodec.BufferInfo r11) {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.oF r0 = r10.f14812t
            r0.b()
            com.google.android.gms.internal.ads.pF r0 = r10.f14811s
            java.lang.Object r1 = r0.f15772a
            monitor-enter(r1)
            java.lang.IllegalStateException r2 = r0.f15784n     // Catch:{ all -> 0x002e }
            r3 = 0
            if (r2 != 0) goto L_0x0084
            android.media.MediaCodec$CodecException r2 = r0.j     // Catch:{ all -> 0x002e }
            if (r2 != 0) goto L_0x0081
            android.media.MediaCodec$CryptoException r2 = r0.f15781k     // Catch:{ all -> 0x002e }
            if (r2 != 0) goto L_0x007e
            long r2 = r0.f15782l     // Catch:{ all -> 0x002e }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L_0x0028
            boolean r2 = r0.f15783m     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0026
            goto L_0x0028
        L_0x0026:
            r2 = r3
            goto L_0x0029
        L_0x0028:
            r2 = r4
        L_0x0029:
            r5 = -1
            if (r2 == 0) goto L_0x0031
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            return r5
        L_0x002e:
            r0 = move-exception
            r11 = r0
            goto L_0x0087
        L_0x0031:
            androidx.datastore.preferences.protobuf.k r2 = r0.f15776e     // Catch:{ all -> 0x002e }
            int r6 = r2.f7729b     // Catch:{ all -> 0x002e }
            int r7 = r2.f7730c     // Catch:{ all -> 0x002e }
            if (r6 != r7) goto L_0x003a
            r3 = r4
        L_0x003a:
            if (r3 == 0) goto L_0x003e
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            return r5
        L_0x003e:
            if (r6 == r7) goto L_0x0078
            java.lang.Object r3 = r2.f7732e     // Catch:{ all -> 0x002e }
            int[] r3 = (int[]) r3     // Catch:{ all -> 0x002e }
            r3 = r3[r6]     // Catch:{ all -> 0x002e }
            int r6 = r6 + r4
            int r4 = r2.f7731d     // Catch:{ all -> 0x002e }
            r4 = r4 & r6
            r2.f7729b = r4     // Catch:{ all -> 0x002e }
            if (r3 < 0) goto L_0x0068
            android.media.MediaFormat r2 = r0.f15779h     // Catch:{ all -> 0x002e }
            com.google.android.gms.internal.ads.C7.I(r2)     // Catch:{ all -> 0x002e }
            java.util.ArrayDeque r0 = r0.f15777f     // Catch:{ all -> 0x002e }
            java.lang.Object r0 = r0.remove()     // Catch:{ all -> 0x002e }
            android.media.MediaCodec$BufferInfo r0 = (android.media.MediaCodec.BufferInfo) r0     // Catch:{ all -> 0x002e }
            int r5 = r0.offset     // Catch:{ all -> 0x002e }
            int r6 = r0.size     // Catch:{ all -> 0x002e }
            long r7 = r0.presentationTimeUs     // Catch:{ all -> 0x002e }
            int r9 = r0.flags     // Catch:{ all -> 0x002e }
            r4 = r11
            r4.set(r5, r6, r7, r9)     // Catch:{ all -> 0x002e }
            goto L_0x0076
        L_0x0068:
            r11 = -2
            if (r3 != r11) goto L_0x0076
            java.util.ArrayDeque r2 = r0.f15778g     // Catch:{ all -> 0x002e }
            java.lang.Object r2 = r2.remove()     // Catch:{ all -> 0x002e }
            android.media.MediaFormat r2 = (android.media.MediaFormat) r2     // Catch:{ all -> 0x002e }
            r0.f15779h = r2     // Catch:{ all -> 0x002e }
            r3 = r11
        L_0x0076:
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            return r3
        L_0x0078:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException     // Catch:{ all -> 0x002e }
            r11.<init>()     // Catch:{ all -> 0x002e }
            throw r11     // Catch:{ all -> 0x002e }
        L_0x007e:
            r0.f15781k = r3     // Catch:{ all -> 0x002e }
            throw r2     // Catch:{ all -> 0x002e }
        L_0x0081:
            r0.j = r3     // Catch:{ all -> 0x002e }
            throw r2     // Catch:{ all -> 0x002e }
        L_0x0084:
            r0.f15784n = r3     // Catch:{ all -> 0x002e }
            throw r2     // Catch:{ all -> 0x002e }
        L_0x0087:
            monitor-exit(r1)     // Catch:{ all -> 0x002e }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1331kF.g(android.media.MediaCodec$BufferInfo):int");
    }

    public final void h(int i6) {
        this.f14810r.releaseOutputBuffer(i6, false);
    }

    public final void i() {
        this.f14812t.a();
        this.f14810r.flush();
        C1551pF pFVar = this.f14811s;
        synchronized (pFVar.f15772a) {
            pFVar.f15782l++;
            Handler handler = pFVar.f15774c;
            int i6 = So.f11890a;
            handler.post(new Tl(23, (Object) pFVar));
        }
        this.f14810r.start();
    }

    public final MediaFormat j() {
        MediaFormat mediaFormat;
        C1551pF pFVar = this.f14811s;
        synchronized (pFVar.f15772a) {
            try {
                mediaFormat = pFVar.f15779h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public final boolean l(C1701sr srVar) {
        C1551pF pFVar = this.f14811s;
        synchronized (pFVar.f15772a) {
            pFVar.f15785o = srVar;
        }
        return true;
    }

    public final void m() {
        Xr xr;
        Xr xr2;
        Xr xr3;
        try {
            if (this.f14815w == 1) {
                C1507oF oFVar = this.f14812t;
                if (oFVar.f15537f) {
                    oFVar.a();
                    oFVar.f15533b.quit();
                }
                oFVar.f15537f = false;
                C1551pF pFVar = this.f14811s;
                synchronized (pFVar.f15772a) {
                    pFVar.f15783m = true;
                    pFVar.f15773b.quit();
                    pFVar.a();
                }
            }
            this.f14815w = 2;
            if (!this.f14814v) {
                try {
                    int i6 = So.f11890a;
                    if (i6 >= 30 && i6 < 33) {
                        this.f14810r.stop();
                    }
                    if (i6 >= 35 && (xr3 = this.f14813u) != null) {
                        xr3.f(this.f14810r);
                    }
                    this.f14810r.release();
                    this.f14814v = true;
                } catch (Throwable th) {
                    if (So.f11890a >= 35 && (xr = this.f14813u) != null) {
                        xr.f(this.f14810r);
                    }
                    this.f14810r.release();
                    this.f14814v = true;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (!this.f14814v) {
                int i7 = So.f11890a;
                if (i7 >= 30 && i7 < 33) {
                    this.f14810r.stop();
                }
                if (i7 >= 35 && (xr2 = this.f14813u) != null) {
                    xr2.f(this.f14810r);
                }
                this.f14810r.release();
                this.f14814v = true;
            }
            throw th2;
        }
    }

    public final void n(Surface surface) {
        this.f14810r.setOutputSurface(surface);
    }

    public final void o(Bundle bundle) {
        C1507oF oFVar = this.f14812t;
        oFVar.b();
        C1419mF mFVar = oFVar.f15534c;
        int i6 = So.f11890a;
        mFVar.obtainMessage(4, bundle).sendToTarget();
    }

    public final void q(int i6, int i7, long j, int i8) {
        C1507oF oFVar = this.f14812t;
        oFVar.b();
        C1463nF c2 = C1507oF.c();
        c2.f15359a = i6;
        c2.f15360b = i7;
        c2.f15362d = j;
        c2.f15363e = i8;
        C1419mF mFVar = oFVar.f15534c;
        int i9 = So.f11890a;
        mFVar.obtainMessage(1, c2).sendToTarget();
    }

    public final ByteBuffer w(int i6) {
        return this.f14810r.getOutputBuffer(i6);
    }
}
