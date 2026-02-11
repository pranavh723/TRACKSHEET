package com.google.android.gms.internal.ads;

import java.util.Locale;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.xD  reason: case insensitive filesystem */
public final class C1900xD {

    /* renamed from: a  reason: collision with root package name */
    public int f17483a;

    /* renamed from: b  reason: collision with root package name */
    public int f17484b;

    /* renamed from: c  reason: collision with root package name */
    public int f17485c;

    /* renamed from: d  reason: collision with root package name */
    public int f17486d;

    /* renamed from: e  reason: collision with root package name */
    public int f17487e;

    /* renamed from: f  reason: collision with root package name */
    public int f17488f;

    /* renamed from: g  reason: collision with root package name */
    public int f17489g;

    /* renamed from: h  reason: collision with root package name */
    public int f17490h;

    /* renamed from: i  reason: collision with root package name */
    public int f17491i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public long f17492k;

    /* renamed from: l  reason: collision with root package name */
    public int f17493l;

    public final synchronized void a() {
    }

    public final String toString() {
        int i6 = this.f17483a;
        int i7 = this.f17484b;
        int i8 = this.f17485c;
        int i9 = this.f17486d;
        int i10 = this.f17487e;
        int i11 = this.f17488f;
        int i12 = this.f17489g;
        int i13 = this.f17490h;
        int i14 = this.f17491i;
        int i15 = this.j;
        long j5 = this.f17492k;
        int i16 = this.f17493l;
        int i17 = So.f11890a;
        Locale locale = Locale.US;
        StringBuilder k5 = C2477s.k("DecoderCounters {\n decoderInits=", i6, ",\n decoderReleases=", i7, "\n queuedInputBuffers=");
        k5.append(i8);
        k5.append("\n skippedInputBuffers=");
        k5.append(i9);
        k5.append("\n renderedOutputBuffers=");
        k5.append(i10);
        k5.append("\n skippedOutputBuffers=");
        k5.append(i11);
        k5.append("\n droppedBuffers=");
        k5.append(i12);
        k5.append("\n droppedInputBuffers=");
        k5.append(i13);
        k5.append("\n maxConsecutiveDroppedBuffers=");
        k5.append(i14);
        k5.append("\n droppedToKeyframeEvents=");
        k5.append(i15);
        k5.append("\n totalVideoFrameProcessingOffsetUs=");
        k5.append(j5);
        k5.append("\n videoFrameProcessingOffsetCount=");
        k5.append(i16);
        k5.append("\n}");
        return k5.toString();
    }
}
