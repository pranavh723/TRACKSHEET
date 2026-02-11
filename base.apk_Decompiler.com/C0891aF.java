package com.google.android.gms.internal.ads;

import B2.i2;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.LoudnessCodecController;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.aF  reason: case insensitive filesystem */
public final class C0891aF extends C1902xF implements ZD {

    /* renamed from: Q0  reason: collision with root package name */
    public final Context f13223Q0;

    /* renamed from: R0  reason: collision with root package name */
    public final C0956br f13224R0;

    /* renamed from: S0  reason: collision with root package name */
    public final YE f13225S0;

    /* renamed from: T0  reason: collision with root package name */
    public final Xr f13226T0;

    /* renamed from: U0  reason: collision with root package name */
    public int f13227U0;

    /* renamed from: V0  reason: collision with root package name */
    public boolean f13228V0;

    /* renamed from: W0  reason: collision with root package name */
    public boolean f13229W0;
    public WG X0;

    /* renamed from: Y0  reason: collision with root package name */
    public WG f13230Y0;

    /* renamed from: Z0  reason: collision with root package name */
    public long f13231Z0;

    /* renamed from: a1  reason: collision with root package name */
    public boolean f13232a1;

    /* renamed from: b1  reason: collision with root package name */
    public boolean f13233b1;

    /* renamed from: c1  reason: collision with root package name */
    public boolean f13234c1;

    /* renamed from: d1  reason: collision with root package name */
    public int f13235d1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0891aF(Context context, C1702ss ssVar, Handler handler, MD md, YE ye) {
        super(1, ssVar, 44100.0f);
        Xr xr;
        if (So.f11890a >= 35) {
            xr = new Xr(10);
        } else {
            xr = null;
        }
        this.f13223Q0 = context.getApplicationContext();
        this.f13225S0 = ye;
        this.f13226T0 = xr;
        this.f13235d1 = -1000;
        this.f13224R0 = new C0956br(10, handler, md);
        ye.f12846l = new Wt(this);
    }

    /* JADX WARNING: type inference failed for: r1v23, types: [java.lang.Object, C3.b] */
    /* JADX WARNING: type inference failed for: r3v21, types: [java.lang.Object, C3.b] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x01f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int J(com.google.android.gms.internal.ads.C1712t1 r17, com.google.android.gms.internal.ads.WG r18) {
        /*
            r16 = this;
            r0 = r18
            java.lang.String r1 = r0.f12553m
            boolean r1 = com.google.android.gms.internal.ads.O5.h(r1)
            r2 = 128(0x80, float:1.794E-43)
            if (r1 != 0) goto L_0x000d
            return r2
        L_0x000d:
            r3 = 0
            int r4 = r0.f12540J
            if (r4 == 0) goto L_0x0014
            r5 = r3
            goto L_0x0015
        L_0x0014:
            r5 = 1
        L_0x0015:
            java.lang.String r7 = "audio/raw"
            java.lang.String r8 = r0.f12553m
            r9 = 32
            r10 = 2
            r11 = r16
            com.google.android.gms.internal.ads.YE r12 = r11.f13225S0
            int r13 = r0.f12535C
            int r14 = r0.f12536D
            if (r5 == 0) goto L_0x014a
            if (r4 == 0) goto L_0x0040
            java.util.List r4 = com.google.android.gms.internal.ads.CF.b(r7, r3, r3)
            boolean r15 = r4.isEmpty()
            if (r15 == 0) goto L_0x0034
            r4 = 0
            goto L_0x003a
        L_0x0034:
            java.lang.Object r4 = r4.get(r3)
            com.google.android.gms.internal.ads.uF r4 = (com.google.android.gms.internal.ads.C1770uF) r4
        L_0x003a:
            if (r4 == 0) goto L_0x003d
            goto L_0x0040
        L_0x003d:
            r1 = r3
            goto L_0x014b
        L_0x0040:
            boolean r4 = r12.f12830S
            if (r4 == 0) goto L_0x0048
            com.google.android.gms.internal.ads.LE r4 = com.google.android.gms.internal.ads.LE.f10665d
            goto L_0x012b
        L_0x0048:
            com.google.android.gms.internal.ads.ym r4 = r12.f12854t
            com.google.android.gms.internal.ads.Xr r15 = r12.f12835Y
            r15.getClass()
            r4.getClass()
            int r6 = com.google.android.gms.internal.ads.So.f11890a
            r2 = 29
            if (r6 < r2) goto L_0x0129
            r2 = -1
            if (r14 != r2) goto L_0x005d
            goto L_0x0129
        L_0x005d:
            java.lang.Object r2 = r15.f12764s
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L_0x0068
            boolean r2 = r2.booleanValue()
            goto L_0x00a3
        L_0x0068:
            java.lang.Object r2 = r15.f12763r
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x0097
            java.lang.String r3 = "audio"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.media.AudioManager r2 = (android.media.AudioManager) r2
            if (r2 == 0) goto L_0x0092
            java.lang.String r3 = "offloadVariableRateSupported"
            java.lang.String r2 = r2.getParameters(r3)
            if (r2 == 0) goto L_0x008a
            java.lang.String r3 = "offloadVariableRateSupported=1"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x008a
            r2 = 1
            goto L_0x008b
        L_0x008a:
            r2 = 0
        L_0x008b:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r15.f12764s = r2
            goto L_0x009b
        L_0x0092:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r15.f12764s = r2
            goto L_0x009b
        L_0x0097:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r15.f12764s = r2
        L_0x009b:
            java.lang.Object r2 = r15.f12764s
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
        L_0x00a3:
            r8.getClass()
            java.lang.String r3 = r0.j
            int r3 = com.google.android.gms.internal.ads.O5.a(r8, r3)
            if (r3 == 0) goto L_0x0126
            int r15 = com.google.android.gms.internal.ads.So.m(r3)
            if (r6 >= r15) goto L_0x00b6
            goto L_0x0126
        L_0x00b6:
            int r15 = com.google.android.gms.internal.ads.So.n(r13)
            if (r15 != 0) goto L_0x00c0
            com.google.android.gms.internal.ads.LE r4 = com.google.android.gms.internal.ads.LE.f10665d
            goto L_0x012b
        L_0x00c0:
            android.media.AudioFormat$Builder r1 = new android.media.AudioFormat$Builder     // Catch:{ IllegalArgumentException -> 0x0123 }
            r1.<init>()     // Catch:{ IllegalArgumentException -> 0x0123 }
            android.media.AudioFormat$Builder r1 = r1.setSampleRate(r14)     // Catch:{ IllegalArgumentException -> 0x0123 }
            android.media.AudioFormat$Builder r1 = r1.setChannelMask(r15)     // Catch:{ IllegalArgumentException -> 0x0123 }
            android.media.AudioFormat$Builder r1 = r1.setEncoding(r3)     // Catch:{ IllegalArgumentException -> 0x0123 }
            android.media.AudioFormat r1 = r1.build()     // Catch:{ IllegalArgumentException -> 0x0123 }
            r3 = 31
            if (r6 < r3) goto L_0x0103
            com.google.android.gms.internal.ads.X4 r3 = r4.a()
            java.lang.Object r3 = r3.f12678s
            android.media.AudioAttributes r3 = (android.media.AudioAttributes) r3
            int r1 = android.media.AudioManager.getPlaybackOffloadSupport(r1, r3)
            if (r1 != 0) goto L_0x00ea
            com.google.android.gms.internal.ads.LE r4 = com.google.android.gms.internal.ads.LE.f10665d
            goto L_0x012b
        L_0x00ea:
            C3.b r3 = new C3.b
            r3.<init>()
            if (r6 <= r9) goto L_0x00f6
            if (r1 != r10) goto L_0x00f6
            r1 = 1
        L_0x00f4:
            r4 = 1
            goto L_0x00f8
        L_0x00f6:
            r1 = 0
            goto L_0x00f4
        L_0x00f8:
            r3.f1667a = r4
            r3.f1668b = r1
            r3.f1669c = r2
            com.google.android.gms.internal.ads.LE r4 = r3.a()
            goto L_0x012b
        L_0x0103:
            com.google.android.gms.internal.ads.X4 r3 = r4.a()
            java.lang.Object r3 = r3.f12678s
            android.media.AudioAttributes r3 = (android.media.AudioAttributes) r3
            boolean r1 = android.media.AudioManager.isOffloadedPlaybackSupported(r1, r3)
            if (r1 != 0) goto L_0x0114
            com.google.android.gms.internal.ads.LE r4 = com.google.android.gms.internal.ads.LE.f10665d
            goto L_0x012b
        L_0x0114:
            C3.b r1 = new C3.b
            r1.<init>()
            r4 = 1
            r1.f1667a = r4
            r1.f1669c = r2
            com.google.android.gms.internal.ads.LE r4 = r1.a()
            goto L_0x012b
        L_0x0123:
            com.google.android.gms.internal.ads.LE r4 = com.google.android.gms.internal.ads.LE.f10665d
            goto L_0x012b
        L_0x0126:
            com.google.android.gms.internal.ads.LE r4 = com.google.android.gms.internal.ads.LE.f10665d
            goto L_0x012b
        L_0x0129:
            com.google.android.gms.internal.ads.LE r4 = com.google.android.gms.internal.ads.LE.f10665d
        L_0x012b:
            boolean r1 = r4.f10666a
            if (r1 != 0) goto L_0x0131
            r1 = 0
            goto L_0x0141
        L_0x0131:
            boolean r1 = r4.f10667b
            r2 = 1
            if (r2 == r1) goto L_0x0139
            r1 = 512(0x200, float:7.175E-43)
            goto L_0x013b
        L_0x0139:
            r1 = 1536(0x600, float:2.152E-42)
        L_0x013b:
            boolean r2 = r4.f10668c
            if (r2 == 0) goto L_0x0141
            r1 = r1 | 2048(0x800, float:2.87E-42)
        L_0x0141:
            int r2 = r12.l(r0)
            if (r2 == 0) goto L_0x014b
            r0 = r1 | 172(0xac, float:2.41E-43)
            return r0
        L_0x014a:
            r1 = 0
        L_0x014b:
            boolean r2 = r7.equals(r8)
            if (r2 == 0) goto L_0x015d
            int r2 = r12.l(r0)
            if (r2 == 0) goto L_0x0158
            goto L_0x015d
        L_0x0158:
            r0 = 128(0x80, float:1.794E-43)
            r1 = 1
            goto L_0x0204
        L_0x015d:
            com.google.android.gms.internal.ads.yG r2 = new com.google.android.gms.internal.ads.yG
            r2.<init>()
            r2.d(r7)
            r2.f17725B = r13
            r2.f17726C = r14
            r2.f17727D = r10
            com.google.android.gms.internal.ads.WG r3 = new com.google.android.gms.internal.ads.WG
            r3.<init>(r2)
            int r2 = r12.l(r3)
            if (r2 == 0) goto L_0x0201
            if (r8 != 0) goto L_0x017c
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.C0960bv.f13573v
            r4 = 0
            goto L_0x01a6
        L_0x017c:
            int r2 = r12.l(r0)
            if (r2 == 0) goto L_0x01a0
            r4 = 0
            java.util.List r2 = com.google.android.gms.internal.ads.CF.b(r7, r4, r4)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x018f
            r6 = 0
            goto L_0x0196
        L_0x018f:
            java.lang.Object r2 = r2.get(r4)
            r6 = r2
            com.google.android.gms.internal.ads.uF r6 = (com.google.android.gms.internal.ads.C1770uF) r6
        L_0x0196:
            if (r6 == 0) goto L_0x019d
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.Mu.r(r6)
            goto L_0x01a6
        L_0x019d:
            r2 = r17
            goto L_0x01a2
        L_0x01a0:
            r4 = 0
            goto L_0x019d
        L_0x01a2:
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.CF.c(r2, r0, r4, r4)
        L_0x01a6:
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x01ad
            goto L_0x0158
        L_0x01ad:
            if (r5 != 0) goto L_0x01b3
            r1 = r10
        L_0x01b0:
            r0 = 128(0x80, float:1.794E-43)
            goto L_0x0204
        L_0x01b3:
            java.lang.Object r3 = r2.get(r4)
            com.google.android.gms.internal.ads.uF r3 = (com.google.android.gms.internal.ads.C1770uF) r3
            boolean r5 = r3.c(r0)
            if (r5 != 0) goto L_0x01d8
            r6 = 1
        L_0x01c0:
            int r7 = r2.f13575u
            if (r6 >= r7) goto L_0x01d8
            java.lang.Object r7 = r2.get(r6)
            com.google.android.gms.internal.ads.uF r7 = (com.google.android.gms.internal.ads.C1770uF) r7
            boolean r8 = r7.c(r0)
            if (r8 == 0) goto L_0x01d5
            r2 = r4
            r3 = r7
            r5 = 1
        L_0x01d3:
            r6 = 1
            goto L_0x01da
        L_0x01d5:
            int r6 = r6 + 1
            goto L_0x01c0
        L_0x01d8:
            r2 = 1
            goto L_0x01d3
        L_0x01da:
            if (r6 == r5) goto L_0x01de
            r6 = 3
            goto L_0x01df
        L_0x01de:
            r6 = 4
        L_0x01df:
            r7 = 8
            if (r5 == 0) goto L_0x01eb
            boolean r0 = r3.d(r0)
            if (r0 == 0) goto L_0x01eb
            r7 = 16
        L_0x01eb:
            boolean r0 = r3.f16915g
            r3 = 1
            if (r3 == r0) goto L_0x01f2
            r0 = r4
            goto L_0x01f4
        L_0x01f2:
            r0 = 64
        L_0x01f4:
            if (r3 == r2) goto L_0x01f8
            r2 = r4
            goto L_0x01fa
        L_0x01f8:
            r2 = 128(0x80, float:1.794E-43)
        L_0x01fa:
            r3 = r6 | r7
            r3 = r3 | r9
            r0 = r0 | r3
            r0 = r0 | r2
            r0 = r0 | r1
            return r0
        L_0x0201:
            r3 = 1
            r1 = r3
            goto L_0x01b0
        L_0x0204:
            r0 = r0 | r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0891aF.J(com.google.android.gms.internal.ads.t1, com.google.android.gms.internal.ads.WG):int");
    }

    public final C1944yD K(C1770uF uFVar, WG wg, WG wg2) {
        boolean z3;
        int i6;
        int i7;
        C1944yD a6 = uFVar.a(wg, wg2);
        if (this.O0 != null || !a0(wg2)) {
            z3 = false;
        } else {
            z3 = true;
        }
        int i8 = a6.f17719e;
        if (z3) {
            i8 |= 32768;
        }
        if (m0(uFVar, wg2) > this.f13227U0) {
            i8 |= 64;
        }
        if (i8 != 0) {
            i7 = 0;
            i6 = i8;
        } else {
            i7 = a6.f17718d;
            i6 = 0;
        }
        return new C1944yD(uFVar.f16909a, wg, wg2, i7, i6);
    }

    public final C1944yD L(Xr xr) {
        WG wg = (WG) xr.f12763r;
        wg.getClass();
        this.X0 = wg;
        C1944yD L6 = super.L(xr);
        C0956br brVar = this.f13224R0;
        Handler handler = (Handler) brVar.f13568s;
        if (handler != null) {
            handler.post(new C1710t((Object) brVar, (Object) wg, (Object) L6, 10));
        }
        return L6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00cc, code lost:
        if ("AXON 7 mini".equals(r2) == false) goto L_0x00ce;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final M1.C0153n O(com.google.android.gms.internal.ads.C1770uF r13, com.google.android.gms.internal.ads.WG r14, float r15) {
        /*
            r12 = this;
            com.google.android.gms.internal.ads.WG[] r0 = r12.f17496A
            r0.getClass()
            int r1 = r0.length
            int r2 = r12.m0(r13, r14)
            r3 = 1
            r4 = 0
            if (r1 != r3) goto L_0x000f
            goto L_0x0027
        L_0x000f:
            r5 = r4
        L_0x0010:
            if (r5 >= r1) goto L_0x0027
            r6 = r0[r5]
            com.google.android.gms.internal.ads.yD r7 = r13.a(r14, r6)
            int r7 = r7.f17718d
            if (r7 == 0) goto L_0x0024
            int r6 = r12.m0(r13, r6)
            int r2 = java.lang.Math.max(r2, r6)
        L_0x0024:
            int r5 = r5 + 1
            goto L_0x0010
        L_0x0027:
            r12.f13227U0 = r2
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            r1 = 24
            java.lang.String r2 = r13.f16909a
            if (r0 >= r1) goto L_0x005f
            java.lang.String r5 = "OMX.SEC.aac.dec"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x005f
            java.lang.String r5 = "samsung"
            java.lang.String r6 = android.os.Build.MANUFACTURER
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x005f
            java.lang.String r5 = android.os.Build.DEVICE
            java.lang.String r6 = "zeroflte"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x005d
            java.lang.String r6 = "herolte"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x005d
            java.lang.String r6 = "heroqlte"
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L_0x005f
        L_0x005d:
            r5 = r3
            goto L_0x0060
        L_0x005f:
            r5 = r4
        L_0x0060:
            r12.f13228V0 = r5
            java.lang.String r5 = "OMX.google.opus.decoder"
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0082
            java.lang.String r5 = "c2.android.opus.decoder"
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0082
            java.lang.String r5 = "OMX.google.vorbis.decoder"
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0082
            java.lang.String r5 = "c2.android.vorbis.decoder"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x0084
        L_0x0082:
            r2 = r3
            goto L_0x0085
        L_0x0084:
            r2 = r4
        L_0x0085:
            r12.f13229W0 = r2
            int r2 = r12.f13227U0
            android.media.MediaFormat r7 = new android.media.MediaFormat
            r7.<init>()
            java.lang.String r5 = r13.f16911c
            java.lang.String r6 = "mime"
            r7.setString(r6, r5)
            int r5 = r14.f12535C
            java.lang.String r6 = "channel-count"
            r7.setInteger(r6, r5)
            java.lang.String r5 = "sample-rate"
            int r6 = r14.f12536D
            r7.setInteger(r5, r6)
            java.util.List r5 = r14.f12556p
            com.google.android.gms.internal.ads.I7.y(r7, r5)
            java.lang.String r5 = "max-input-size"
            com.google.android.gms.internal.ads.I7.k(r7, r5, r2)
            java.lang.String r2 = "priority"
            r7.setInteger(r2, r4)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x00d3
            r2 = 23
            if (r0 != r2) goto L_0x00ce
            java.lang.String r2 = android.os.Build.MODEL
            java.lang.String r5 = "ZTE B2017G"
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x00d3
            java.lang.String r5 = "AXON 7 mini"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x00d3
        L_0x00ce:
            java.lang.String r2 = "operating-rate"
            r7.setFloat(r2, r15)
        L_0x00d3:
            r15 = 28
            java.lang.String r2 = r14.f12553m
            if (r0 > r15) goto L_0x00e6
            java.lang.String r15 = "audio/ac4"
            boolean r15 = r15.equals(r2)
            if (r15 == 0) goto L_0x00e6
            java.lang.String r15 = "ac4-is-sync"
            r7.setInteger(r15, r3)
        L_0x00e6:
            java.lang.String r15 = "audio/raw"
            if (r0 < r1) goto L_0x010e
            com.google.android.gms.internal.ads.yG r1 = new com.google.android.gms.internal.ads.yG
            r1.<init>()
            r1.d(r15)
            int r3 = r14.f12535C
            r1.f17725B = r3
            r1.f17726C = r6
            r3 = 4
            r1.f17727D = r3
            com.google.android.gms.internal.ads.WG r5 = new com.google.android.gms.internal.ads.WG
            r5.<init>(r1)
            com.google.android.gms.internal.ads.YE r1 = r12.f13225S0
            int r1 = r1.l(r5)
            r5 = 2
            if (r1 != r5) goto L_0x010e
            java.lang.String r1 = "pcm-encoding"
            r7.setInteger(r1, r3)
        L_0x010e:
            r1 = 32
            if (r0 < r1) goto L_0x0119
            java.lang.String r1 = "max-output-channel-count"
            r3 = 99
            r7.setInteger(r1, r3)
        L_0x0119:
            r1 = 35
            if (r0 < r1) goto L_0x0129
            int r0 = r12.f13235d1
            int r0 = -r0
            int r0 = java.lang.Math.max(r4, r0)
            java.lang.String r1 = "importance"
            r7.setInteger(r1, r0)
        L_0x0129:
            java.lang.String r0 = r13.f16910b
            boolean r0 = r15.equals(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0139
            boolean r15 = r15.equals(r2)
            if (r15 != 0) goto L_0x0139
            r1 = r14
        L_0x0139:
            r12.f13230Y0 = r1
            M1.n r5 = new M1.n
            r9 = 0
            com.google.android.gms.internal.ads.Xr r10 = r12.f13226T0
            r11 = 21
            r6 = r13
            r8 = r14
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0891aF.O(com.google.android.gms.internal.ads.uF, com.google.android.gms.internal.ads.WG, float):M1.n");
    }

    public final ArrayList P(C1712t1 t1Var, WG wg) {
        C0960bv bvVar;
        C1770uF uFVar;
        if (wg.f12553m == null) {
            bvVar = C0960bv.f13573v;
        } else {
            if (this.f13225S0.l(wg) != 0) {
                List b6 = CF.b("audio/raw", false, false);
                if (b6.isEmpty()) {
                    uFVar = null;
                } else {
                    uFVar = (C1770uF) b6.get(0);
                }
                if (uFVar != null) {
                    bvVar = Mu.r(uFVar);
                }
            }
            bvVar = CF.c(t1Var, wg, false, false);
        }
        HashMap hashMap = CF.f9109a;
        ArrayList arrayList = new ArrayList(bvVar);
        Collections.sort(arrayList, new C0957bs(1, new C1901xE(wg)));
        return arrayList;
    }

    public final void S(C1856wD wDVar) {
        WG wg;
        if (So.f11890a >= 29 && (wg = wDVar.f17339c) != null && Objects.equals(wg.f12553m, "audio/opus") && this.f17555u0) {
            ByteBuffer byteBuffer = wDVar.f17344h;
            byteBuffer.getClass();
            wDVar.f17339c.getClass();
            if (byteBuffer.remaining() == 8) {
                byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong();
                AudioTrack audioTrack = this.f13225S0.f12850p;
                if (audioTrack != null) {
                    YE.m(audioTrack);
                }
            }
        }
    }

    public final void T(Exception exc) {
        Ih.B("MediaCodecAudioRenderer", "Audio codec error", exc);
        C0956br brVar = this.f13224R0;
        Handler handler = (Handler) brVar.f13568s;
        if (handler != null) {
            handler.post(new ME(brVar, exc, 5));
        }
    }

    public final void U(long j, long j5, String str) {
        C0956br brVar = this.f13224R0;
        Handler handler = (Handler) brVar.f13568s;
        if (handler != null) {
            handler.post(new ME(brVar, str, j, j5));
        }
    }

    public final void V(String str) {
        C0956br brVar = this.f13224R0;
        Handler handler = (Handler) brVar.f13568s;
        if (handler != null) {
            handler.post(new ME(brVar, str, 8));
        }
    }

    public final void W(WG wg, MediaFormat mediaFormat) {
        int i6;
        int i7;
        WG wg2 = this.f13230Y0;
        int[] iArr = null;
        boolean z3 = true;
        if (wg2 != null) {
            wg = wg2;
        } else if (this.f17532Z != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(wg.f12553m)) {
                i6 = wg.E;
            } else if (So.f11890a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i6 = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i6 = So.r(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                i6 = 2;
            }
            C1947yG yGVar = new C1947yG();
            yGVar.d("audio/raw");
            yGVar.f17727D = i6;
            yGVar.E = wg.f12537F;
            yGVar.f17728F = wg.f12538G;
            yGVar.j = wg.f12551k;
            yGVar.f17731a = wg.f12542a;
            yGVar.f17732b = wg.f12543b;
            yGVar.f17733c = Mu.p(wg.f12544c);
            yGVar.f17734d = wg.f12545d;
            yGVar.f17735e = wg.f12546e;
            yGVar.f17736f = wg.f12547f;
            yGVar.f17725B = mediaFormat.getInteger("channel-count");
            yGVar.f17726C = mediaFormat.getInteger("sample-rate");
            WG wg3 = new WG(yGVar);
            boolean z6 = this.f13228V0;
            int i8 = wg3.f12535C;
            if (z6 && i8 == 6 && (i7 = wg.f12535C) < 6) {
                iArr = new int[i7];
                for (int i9 = 0; i9 < i7; i9++) {
                    iArr[i9] = i9;
                }
            } else if (this.f13229W0) {
                if (i8 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i8 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i8 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i8 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i8 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            wg = wg3;
        }
        try {
            int i10 = So.f11890a;
            if (i10 >= 29) {
                if (this.f17555u0) {
                    g0();
                }
                if (i10 < 29) {
                    z3 = false;
                }
                C7.k0(z3);
            }
            this.f13225S0.o(wg, iArr);
        } catch (OE e4) {
            throw d0(e4, e4.f11208r, false, 5001);
        }
    }

    public final void X() {
        this.f13225S0.f12817D = true;
    }

    public final void Y() {
        int i6;
        try {
            YE ye = this.f13225S0;
            if (!ye.f12822K && ye.k() && ye.j()) {
                ye.g();
                ye.f12822K = true;
            }
        } catch (QE e4) {
            if (true != this.f17555u0) {
                i6 = 5002;
            } else {
                i6 = 5003;
            }
            throw d0(e4, e4.f11494t, e4.f11493s, i6);
        }
    }

    public final boolean Z(long j, long j5, C1682sF sFVar, ByteBuffer byteBuffer, int i6, int i7, int i8, long j6, boolean z3, boolean z6, WG wg) {
        byteBuffer.getClass();
        if (this.f13230Y0 == null || (i7 & 2) == 0) {
            YE ye = this.f13225S0;
            if (z3) {
                if (sFVar != null) {
                    sFVar.h(i6);
                }
                this.f17513J0.f17488f += i8;
                ye.f12817D = true;
                return true;
            }
            try {
                if (!ye.s(j6, byteBuffer, i8)) {
                    return false;
                }
                if (sFVar != null) {
                    sFVar.h(i6);
                }
                this.f17513J0.f17487e += i8;
                return true;
            } catch (PE e4) {
                WG wg2 = this.X0;
                if (this.f17555u0) {
                    g0();
                }
                throw d0(e4, wg2, e4.f11358s, 5001);
            } catch (QE e6) {
                if (this.f17555u0) {
                    g0();
                }
                throw d0(e6, wg, e6.f11493s, 5002);
            }
        } else {
            sFVar.getClass();
            sFVar.h(i6);
            return true;
        }
    }

    public final long a() {
        if (this.f17562y == 2) {
            n0();
        }
        return this.f13231Z0;
    }

    public final boolean a0(WG wg) {
        g0();
        if (this.f13225S0.l(wg) != 0) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: android.media.AudioDeviceInfo} */
    /* JADX WARNING: type inference failed for: r0v8, types: [com.google.android.gms.internal.ads.rF, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(int r10, java.lang.Object r11) {
        /*
            r9 = this;
            r0 = 11
            r1 = 2
            com.google.android.gms.internal.ads.YE r2 = r9.f13225S0
            if (r10 == r1) goto L_0x0133
            r1 = 3
            if (r10 == r1) goto L_0x010a
            r1 = 6
            if (r10 == r1) goto L_0x00f0
            r1 = 12
            r3 = 0
            if (r10 == r1) goto L_0x00c5
            r1 = 16
            r4 = 35
            if (r10 == r1) goto L_0x009c
            r1 = 9
            if (r10 == r1) goto L_0x0078
            r1 = 10
            if (r10 == r1) goto L_0x002a
            if (r10 != r0) goto L_0x0151
            com.google.android.gms.internal.ads.QD r11 = (com.google.android.gms.internal.ads.QD) r11
            r11.getClass()
            r9.f17528V = r11
            return
        L_0x002a:
            r11.getClass()
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            int r11 = r2.f12826O
            if (r11 == r10) goto L_0x003c
            r2.f12826O = r10
            r2.p()
        L_0x003c:
            int r11 = com.google.android.gms.internal.ads.So.f11890a
            if (r11 < r4) goto L_0x0151
            com.google.android.gms.internal.ads.Xr r11 = r9.f13226T0
            if (r11 == 0) goto L_0x0151
            java.lang.Object r0 = r11.f12764s
            android.media.LoudnessCodecController r0 = (android.media.LoudnessCodecController) r0
            if (r0 == 0) goto L_0x004f
            r0.close()
            r11.f12764s = r3
        L_0x004f:
            com.google.android.gms.internal.ads.rF r0 = new com.google.android.gms.internal.ads.rF
            r0.<init>()
            android.media.LoudnessCodecController r10 = android.media.LoudnessCodecController.create(r10, com.google.android.gms.internal.ads.C1311jw.f14739r, r0)
            r11.f12764s = r10
            java.lang.Object r11 = r11.f12763r
            java.util.HashSet r11 = (java.util.HashSet) r11
            java.util.Iterator r11 = r11.iterator()
        L_0x0062:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x0151
            java.lang.Object r0 = r11.next()
            android.media.MediaCodec r0 = (android.media.MediaCodec) r0
            boolean r0 = r10.addMediaCodec(r0)
            if (r0 != 0) goto L_0x0062
            r11.remove()
            goto L_0x0062
        L_0x0078:
            r11.getClass()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            r2.f12858x = r10
            com.google.android.gms.internal.ads.z6 r4 = r2.f12857w
            com.google.android.gms.internal.ads.VE r3 = new com.google.android.gms.internal.ads.VE
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r5
            r3.<init>(r4, r5, r7)
            boolean r10 = r2.k()
            if (r10 == 0) goto L_0x0099
            r2.f12855u = r3
            return
        L_0x0099:
            r2.f12856v = r3
            return
        L_0x009c:
            r11.getClass()
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            r9.f13235d1 = r10
            com.google.android.gms.internal.ads.sF r10 = r9.f17532Z
            if (r10 == 0) goto L_0x0151
            int r11 = com.google.android.gms.internal.ads.So.f11890a
            if (r11 < r4) goto L_0x0151
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            int r0 = r9.f13235d1
            int r0 = -r0
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            java.lang.String r1 = "importance"
            r11.putInt(r1, r0)
            r10.o(r11)
            return
        L_0x00c5:
            int r10 = com.google.android.gms.internal.ads.So.f11890a
            android.media.AudioDeviceInfo r11 = (android.media.AudioDeviceInfo) r11
            if (r11 != 0) goto L_0x00cd
            r10 = r3
            goto L_0x00d5
        L_0x00cd:
            r2.getClass()
            com.google.android.gms.internal.ads.iq r10 = new com.google.android.gms.internal.ads.iq
            r10.<init>(r0, r11)
        L_0x00d5:
            r2.f12828Q = r10
            com.google.android.gms.internal.ads.Yb r10 = r2.f12852r
            if (r10 == 0) goto L_0x00de
            r10.h(r11)
        L_0x00de:
            android.media.AudioTrack r10 = r2.f12850p
            if (r10 == 0) goto L_0x0151
            com.google.android.gms.internal.ads.iq r11 = r2.f12828Q
            if (r11 != 0) goto L_0x00e7
            goto L_0x00ec
        L_0x00e7:
            java.lang.Object r11 = r11.f14604s
            r3 = r11
            android.media.AudioDeviceInfo r3 = (android.media.AudioDeviceInfo) r3
        L_0x00ec:
            r10.setPreferredDevice(r3)
            return
        L_0x00f0:
            com.google.android.gms.internal.ads.oq r11 = (com.google.android.gms.internal.ads.C1525oq) r11
            r11.getClass()
            com.google.android.gms.internal.ads.oq r10 = r2.f12827P
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x00fe
            goto L_0x0151
        L_0x00fe:
            android.media.AudioTrack r10 = r2.f12850p
            if (r10 == 0) goto L_0x0107
            com.google.android.gms.internal.ads.oq r10 = r2.f12827P
            r10.getClass()
        L_0x0107:
            r2.f12827P = r11
            return
        L_0x010a:
            com.google.android.gms.internal.ads.ym r11 = (com.google.android.gms.internal.ads.C1960ym) r11
            r11.getClass()
            com.google.android.gms.internal.ads.ym r10 = r2.f12854t
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L_0x0118
            goto L_0x0151
        L_0x0118:
            r2.f12854t = r11
            com.google.android.gms.internal.ads.Yb r10 = r2.f12852r
            if (r10 == 0) goto L_0x012f
            r10.f12880z = r11
            java.lang.Object r0 = r10.f12879y
            com.google.android.gms.internal.ads.iq r0 = (com.google.android.gms.internal.ads.C1262iq) r0
            java.lang.Object r1 = r10.f12872r
            android.content.Context r1 = (android.content.Context) r1
            com.google.android.gms.internal.ads.IE r11 = com.google.android.gms.internal.ads.IE.b(r1, r11, r0)
            r10.i(r11)
        L_0x012f:
            r2.p()
            return
        L_0x0133:
            r11.getClass()
            java.lang.Float r11 = (java.lang.Float) r11
            float r10 = r11.floatValue()
            float r11 = r2.f12819G
            int r11 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r11 == 0) goto L_0x0151
            r2.f12819G = r10
            boolean r10 = r2.k()
            if (r10 == 0) goto L_0x0151
            android.media.AudioTrack r10 = r2.f12850p
            float r11 = r2.f12819G
            r10.setVolume(r11)
        L_0x0151:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0891aF.b(int, java.lang.Object):void");
    }

    public final void c(C1981z6 z6Var) {
        YE ye = this.f13225S0;
        ye.getClass();
        float f6 = z6Var.f17974a;
        int i6 = So.f11890a;
        ye.f12857w = new C1981z6(Math.max(0.1f, Math.min(f6, 8.0f)), Math.max(0.1f, Math.min(z6Var.f17975b, 8.0f)));
        VE ve = new VE(z6Var, -9223372036854775807L, -9223372036854775807L);
        if (ye.k()) {
            ye.f12855u = ve;
        } else {
            ye.f12856v = ve;
        }
    }

    public final void d() {
        Xr xr;
        C0862Yb yb = this.f13225S0.f12852r;
        if (yb != null && yb.f12874t) {
            yb.f12878x = null;
            int i6 = So.f11890a;
            Context context = (Context) yb.f12872r;
            JE je = (JE) yb.f12876v;
            if (je != null) {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                audioManager.getClass();
                audioManager.unregisterAudioDeviceCallback(je);
            }
            context.unregisterReceiver((i2) yb.f12877w);
            KE ke = (KE) yb.f12873s;
            if (ke != null) {
                ke.f10535a.unregisterContentObserver(ke);
            }
            yb.f12874t = false;
        }
        if (So.f11890a >= 35 && (xr = this.f13226T0) != null) {
            ((HashSet) xr.f12763r).clear();
            LoudnessCodecController loudnessCodecController = (LoudnessCodecController) xr.f12764s;
            if (loudnessCodecController != null) {
                loudnessCodecController.close();
            }
        }
    }

    public final void e() {
        YE ye = this.f13225S0;
        this.f13234c1 = false;
        try {
            M();
            x();
            this.O0 = null;
            if (this.f13233b1) {
                this.f13233b1 = false;
                ye.r();
            }
        } catch (Throwable th) {
            if (this.f13233b1) {
                this.f13233b1 = false;
                ye.r();
            }
            throw th;
        }
    }

    public final void f() {
        this.f13225S0.q();
    }

    public final ZD f0() {
        return this;
    }

    public final void g() {
        n0();
        YE ye = this.f13225S0;
        ye.f12825N = false;
        if (ye.k()) {
            SE se = ye.f12841f;
            se.j = 0;
            se.f11814u = 0;
            se.f11813t = 0;
            se.f11804k = 0;
            se.f11791A = 0;
            se.f11794D = 0;
            se.f11803i = false;
            if (se.f11815v == -9223372036854775807L) {
                RE re = se.f11799e;
                re.getClass();
                re.a(0);
            } else {
                se.f11817x = se.d();
                if (!YE.m(ye.f12850p)) {
                    return;
                }
            }
            ye.f12850p.pause();
        }
    }

    public final boolean i() {
        boolean z3 = this.f13234c1;
        this.f13234c1 = false;
        return z3;
    }

    public final C1981z6 j() {
        return this.f13225S0.f12857w;
    }

    public final void j0() {
        C0956br brVar = this.f13224R0;
        this.f13233b1 = true;
        this.X0 = null;
        try {
            this.f13225S0.p();
            super.j0();
            C1900xD xDVar = this.f17513J0;
            brVar.getClass();
            synchronized (xDVar) {
            }
            Handler handler = (Handler) brVar.f13568s;
            if (handler != null) {
                handler.post(new Km(20, brVar, xDVar));
            }
        } catch (Throwable th) {
            C1900xD xDVar2 = this.f17513J0;
            brVar.getClass();
            synchronized (xDVar2) {
                Handler handler2 = (Handler) brVar.f13568s;
                if (handler2 != null) {
                    handler2.post(new Km(20, brVar, xDVar2));
                }
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, com.google.android.gms.internal.ads.xD] */
    public final void k0(boolean z3, boolean z6) {
        ? obj = new Object();
        this.f17513J0 = obj;
        C0956br brVar = this.f13224R0;
        Handler handler = (Handler) brVar.f13568s;
        if (handler != null) {
            handler.post(new ME(brVar, obj, 0));
        }
        g0();
        GE ge = this.f17558w;
        ge.getClass();
        YE ye = this.f13225S0;
        ye.f12845k = ge;
        An an = this.f17560x;
        an.getClass();
        ye.f12841f.E = an;
    }

    public final void l0(long j, boolean z3) {
        super.l0(j, z3);
        this.f13225S0.p();
        this.f13231Z0 = j;
        this.f13234c1 = false;
        this.f13232a1 = true;
    }

    public final int m0(C1770uF uFVar, WG wg) {
        int i6;
        if (!"OMX.google.raw.decoder".equals(uFVar.f16909a) || (i6 = So.f11890a) >= 24 || (i6 == 23 && So.e(this.f13223Q0))) {
            return wg.f12554n;
        }
        return -1;
    }

    public final String n() {
        return "MediaCodecAudioRenderer";
    }

    public final void n0() {
        long j;
        ArrayDeque arrayDeque;
        long j5;
        boolean p6 = p();
        YE ye = this.f13225S0;
        if (!ye.k() || ye.E) {
            j = Long.MIN_VALUE;
        } else {
            long min = Math.min(ye.f12841f.a(p6), So.u(ye.b(), ye.f12848n.f12164e));
            while (true) {
                arrayDeque = ye.f12842g;
                if (arrayDeque.isEmpty() || min < ((VE) arrayDeque.getFirst()).f12380c) {
                    VE ve = ye.f12856v;
                    long j6 = min - ve.f12380c;
                    long s6 = So.s(j6, ve.f12378a.f17974a);
                    boolean isEmpty = arrayDeque.isEmpty();
                    C1663rx rxVar = ye.f12834X;
                } else {
                    ye.f12856v = (VE) arrayDeque.remove();
                }
            }
            VE ve2 = ye.f12856v;
            long j62 = min - ve2.f12380c;
            long s62 = So.s(j62, ve2.f12378a.f17974a);
            boolean isEmpty2 = arrayDeque.isEmpty();
            C1663rx rxVar2 = ye.f12834X;
            if (isEmpty2) {
                C0733Ff ff = (C0733Ff) rxVar2.f16343s;
                if (ff.f()) {
                    long j7 = ff.f9645o;
                    if (j7 >= 1024) {
                        long j8 = ff.f9644n;
                        C1821vf vfVar = ff.j;
                        vfVar.getClass();
                        int i6 = vfVar.f17235k * vfVar.f17227b;
                        long j9 = j8 - ((long) (i6 + i6));
                        int i7 = ff.f9639h.f10283a;
                        int i8 = ff.f9638g.f10283a;
                        if (i7 == i8) {
                            j62 = So.v(j62, j9, j7, RoundingMode.DOWN);
                        } else {
                            j62 = So.v(j62, j9 * ((long) i7), j7 * ((long) i8), RoundingMode.DOWN);
                        }
                    } else {
                        j62 = (long) (((double) ff.f9634c) * ((double) j62));
                    }
                }
                VE ve3 = ye.f12856v;
                j5 = ve3.f12379b + j62;
                ve3.f12381d = j62 - s62;
            } else {
                VE ve4 = ye.f12856v;
                j5 = ve4.f12379b + s62 + ve4.f12381d;
            }
            long j10 = ((C0936bF) rxVar2.f16342r).f13432l;
            j = So.u(j10, ye.f12848n.f12164e) + j5;
            long j11 = ye.U;
            if (j10 > j11) {
                long u6 = So.u(j10 - j11, ye.f12848n.f12164e);
                ye.U = j10;
                ye.f12832V += u6;
                if (ye.f12833W == null) {
                    ye.f12833W = new Handler(Looper.myLooper());
                }
                ye.f12833W.removeCallbacksAndMessages((Object) null);
                ye.f12833W.postDelayed(new Tl(22, (Object) ye), 100);
            }
        }
        if (j != Long.MIN_VALUE) {
            if (!this.f13232a1) {
                j = Math.max(this.f13231Z0, j);
            }
            this.f13231Z0 = j;
            this.f13232a1 = false;
        }
    }

    public final boolean p() {
        if (!this.f17510H0) {
            return false;
        }
        YE ye = this.f13225S0;
        if (!ye.k()) {
            return true;
        }
        if (!ye.f12822K || ye.t()) {
            return false;
        }
        return true;
    }

    public final boolean q() {
        if (this.f13225S0.t() || super.q()) {
            return true;
        }
        return false;
    }

    public final float s(float f6, WG[] wgArr) {
        int i6 = -1;
        for (WG wg : wgArr) {
            int i7 = wg.f12536D;
            if (i7 != -1) {
                i6 = Math.max(i6, i7);
            }
        }
        if (i6 == -1) {
            return -1.0f;
        }
        return ((float) i6) * f6;
    }
}
