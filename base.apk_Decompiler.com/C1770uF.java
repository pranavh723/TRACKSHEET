package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import androidx.fragment.app.C0564w;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.uF  reason: case insensitive filesystem */
public final class C1770uF {

    /* renamed from: a  reason: collision with root package name */
    public final String f16909a;

    /* renamed from: b  reason: collision with root package name */
    public final String f16910b;

    /* renamed from: c  reason: collision with root package name */
    public final String f16911c;

    /* renamed from: d  reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f16912d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f16913e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f16914f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f16915g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f16916h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f16917i;

    public C1770uF(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z3, boolean z6, boolean z7, boolean z8) {
        str.getClass();
        this.f16909a = str;
        this.f16910b = str2;
        this.f16911c = str3;
        this.f16912d = codecCapabilities;
        this.f16915g = z3;
        this.f16913e = z6;
        this.f16914f = z7;
        this.f16916h = z8;
        this.f16917i = O5.j(str2);
    }

    public static C1770uF b(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z3, boolean z6) {
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        String str4;
        String str5;
        String str6;
        if (codecCapabilities == null || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z7 = false;
        } else {
            int i6 = So.f11890a;
            z7 = true;
        }
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        if (z6 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"))) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (So.f11890a < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            str6 = str;
            str4 = str3;
            codecCapabilities2 = codecCapabilities;
            z10 = z3;
            z9 = false;
            str5 = str2;
        } else {
            str5 = str2;
            str4 = str3;
            codecCapabilities2 = codecCapabilities;
            z10 = z3;
            z9 = true;
            str6 = str;
        }
        return new C1770uF(str6, str5, str4, codecCapabilities2, z10, z7, z8, z9);
    }

    public static Point f(MediaCodecInfo.VideoCapabilities videoCapabilities, int i6, int i7) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i8 = So.f11890a;
        return new Point((((i6 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i7 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    public static boolean h(MediaCodecInfo.VideoCapabilities videoCapabilities, int i6, int i7, double d6) {
        Point f6 = f(videoCapabilities, i6, i7);
        int i8 = f6.x;
        int i9 = f6.y;
        if (d6 == -1.0d || d6 < 1.0d) {
            return videoCapabilities.isSizeSupported(i8, i9);
        }
        return videoCapabilities.areSizeAndRateSupported(i8, i9, Math.floor(d6));
    }

    public final C1944yD a(WG wg, WG wg2) {
        int i6;
        WG wg3;
        WG wg4;
        int i7 = 2;
        String str = wg2.f12553m;
        int i8 = So.f11890a;
        if (true != Objects.equals(wg.f12553m, str)) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        if (this.f16917i) {
            if (wg.f12563w != wg2.f12563w) {
                i6 |= 1024;
            }
            if (!this.f16913e && !(wg.f12560t == wg2.f12560t && wg.f12561u == wg2.f12561u)) {
                i6 |= 512;
            }
            SD sd = wg.f12533A;
            boolean e4 = SD.e(sd);
            SD sd2 = wg2.f12533A;
            if ((!e4 || !SD.e(sd2)) && !Objects.equals(sd, sd2)) {
                i6 |= 2048;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f16909a) && !wg.b(wg2)) {
                i6 |= 2;
            }
            if (i6 == 0) {
                if (true == wg.b(wg2)) {
                    i7 = 3;
                }
                return new C1944yD(this.f16909a, wg, wg2, i7, 0);
            }
            wg3 = wg;
            wg4 = wg2;
        } else {
            wg3 = wg;
            wg4 = wg2;
            if (wg3.f12535C != wg4.f12535C) {
                i6 |= 4096;
            }
            if (wg3.f12536D != wg4.f12536D) {
                i6 |= 8192;
            }
            if (wg3.E != wg4.E) {
                i6 |= 16384;
            }
            String str2 = this.f16910b;
            if (i6 == 0 && "audio/mp4a-latm".equals(str2)) {
                HashMap hashMap = CF.f9109a;
                Pair a6 = C1254ii.a(wg3);
                Pair a7 = C1254ii.a(wg4);
                if (!(a6 == null || a7 == null)) {
                    int intValue = ((Integer) a6.first).intValue();
                    int intValue2 = ((Integer) a7.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C1944yD(this.f16909a, wg3, wg4, 3, 0);
                    }
                }
            }
            if (!wg3.b(wg4)) {
                i6 |= 32;
            }
            if ("audio/opus".equals(str2)) {
                i6 |= 2;
            }
            if (i6 == 0) {
                return new C1944yD(this.f16909a, wg3, wg4, 1, 0);
            }
        }
        return new C1944yD(this.f16909a, wg3, wg4, 0, i6);
    }

    public final boolean c(WG wg) {
        boolean z3;
        int i6;
        int i7;
        String str = wg.f12553m;
        String str2 = this.f16910b;
        if (str2.equals(str) || str2.equals(CF.a(wg))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 || !i(wg, true)) {
            return false;
        }
        if (this.f16917i) {
            int i8 = wg.f12560t;
            if (i8 > 0 && (i7 = wg.f12561u) > 0) {
                return e(i8, i7, (double) wg.f12562v);
            }
        } else {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f16912d;
            int i9 = wg.f12536D;
            if (i9 != -1) {
                if (codecCapabilities == null) {
                    g("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    g("sampleRate.aCaps");
                    return false;
                } else if (!audioCapabilities.isSampleRateSupported(i9)) {
                    g("sampleRate.support, " + i9);
                    return false;
                }
            }
            int i10 = wg.f12535C;
            if (i10 != -1) {
                if (codecCapabilities == null) {
                    g("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    g("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((So.f11890a < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    if ("audio/ac3".equals(str2)) {
                        i6 = 6;
                    } else if ("audio/eac3".equals(str2)) {
                        i6 = 16;
                    } else {
                        i6 = 30;
                    }
                    Ih.M("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f16909a + ", [" + maxInputChannelCount + " to " + i6 + "]");
                    maxInputChannelCount = i6;
                }
                if (maxInputChannelCount < i10) {
                    g("channelCount.support, " + i10);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean d(WG wg) {
        if (this.f16917i) {
            return this.f16913e;
        }
        HashMap hashMap = CF.f9109a;
        Pair a6 = C1254ii.a(wg);
        if (a6 == null || ((Integer) a6.first).intValue() != 42) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0085, code lost:
        if (r2 == false) goto L_0x0088;
     */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(int r12, int r13, double r14) {
        /*
            r11 = this;
            r0 = 0
            android.media.MediaCodecInfo$CodecCapabilities r1 = r11.f16912d
            if (r1 != 0) goto L_0x000b
            java.lang.String r12 = "sizeAndRate.caps"
            r11.g(r12)
            return r0
        L_0x000b:
            android.media.MediaCodecInfo$VideoCapabilities r1 = r1.getVideoCapabilities()
            if (r1 != 0) goto L_0x0017
            java.lang.String r12 = "sizeAndRate.vCaps"
            r11.g(r12)
            return r0
        L_0x0017:
            int r2 = com.google.android.gms.internal.ads.So.f11890a
            r3 = 1
            r4 = 29
            java.lang.String r5 = "@"
            java.lang.String r6 = "x"
            if (r2 < r4) goto L_0x00a0
            r7 = 2
            if (r2 < r4) goto L_0x0087
            java.lang.Boolean r4 = com.google.android.gms.internal.ads.I7.f10257b
            if (r4 == 0) goto L_0x0030
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0030
            goto L_0x0087
        L_0x0030:
            java.util.List r4 = r1.getSupportedPerformancePoints()
            if (r4 == 0) goto L_0x0087
            boolean r8 = r4.isEmpty()
            if (r8 == 0) goto L_0x003d
            goto L_0x0087
        L_0x003d:
            int r8 = (int) r14
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r8 = P5.k.f(r12, r13, r8)
            r9 = r0
        L_0x0043:
            int r10 = r4.size()
            if (r9 >= r10) goto L_0x005c
            java.lang.Object r10 = r4.get(r9)
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r10 = P5.k.g(r10)
            boolean r10 = r10.covers(r8)
            if (r10 == 0) goto L_0x0059
            r4 = r7
            goto L_0x005d
        L_0x0059:
            int r9 = r9 + 1
            goto L_0x0043
        L_0x005c:
            r4 = r3
        L_0x005d:
            if (r4 != r3) goto L_0x0088
            java.lang.Boolean r8 = com.google.android.gms.internal.ads.I7.f10257b
            if (r8 != 0) goto L_0x0088
            r8 = 35
            if (r2 < r8) goto L_0x0069
        L_0x0067:
            r2 = r0
            goto L_0x007f
        L_0x0069:
            int r2 = com.google.android.gms.internal.ads.C7.z(r0)
            int r8 = com.google.android.gms.internal.ads.C7.z(r3)
            if (r2 != 0) goto L_0x0075
        L_0x0073:
            r2 = r3
            goto L_0x007f
        L_0x0075:
            if (r8 != 0) goto L_0x007a
            if (r2 == r7) goto L_0x0067
            goto L_0x0073
        L_0x007a:
            if (r2 != r7) goto L_0x0073
            if (r8 == r7) goto L_0x0067
            goto L_0x0073
        L_0x007f:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            com.google.android.gms.internal.ads.I7.f10257b = r8
            if (r2 == 0) goto L_0x0088
        L_0x0087:
            r4 = r0
        L_0x0088:
            if (r4 != r7) goto L_0x008c
            goto L_0x0114
        L_0x008c:
            if (r4 == r3) goto L_0x008f
            goto L_0x00a0
        L_0x008f:
            java.lang.String r1 = "sizeAndRate.cover, "
            java.lang.StringBuilder r12 = n.C2477s.k(r1, r12, r6, r13, r5)
            r12.append(r14)
            java.lang.String r12 = r12.toString()
            r11.g(r12)
            return r0
        L_0x00a0:
            boolean r2 = h(r1, r12, r13, r14)
            if (r2 != 0) goto L_0x0114
            if (r12 >= r13) goto L_0x0103
            java.lang.String r2 = "OMX.MTK.VIDEO.DECODER.HEVC"
            java.lang.String r4 = r11.f16909a
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x00bc
            java.lang.String r2 = "mcv5a"
            java.lang.String r7 = android.os.Build.DEVICE
            boolean r2 = r2.equals(r7)
            if (r2 != 0) goto L_0x0103
        L_0x00bc:
            boolean r1 = h(r1, r13, r12, r14)
            if (r1 != 0) goto L_0x00c3
            goto L_0x0103
        L_0x00c3:
            java.lang.String r0 = "sizeAndRate.rotated, "
            java.lang.StringBuilder r12 = n.C2477s.k(r0, r12, r6, r13, r5)
            r12.append(r14)
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = com.google.android.gms.internal.ads.So.f11891b
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "AssumedSupport ["
            r14.<init>(r15)
            r14.append(r12)
            java.lang.String r12 = "] ["
            r14.append(r12)
            r14.append(r4)
            java.lang.String r15 = ", "
            r14.append(r15)
            java.lang.String r15 = r11.f16910b
            r14.append(r15)
            r14.append(r12)
            r14.append(r13)
            java.lang.String r12 = "]"
            r14.append(r12)
            java.lang.String r12 = r14.toString()
            java.lang.String r13 = "MediaCodecInfo"
            com.google.android.gms.internal.ads.Ih.o(r13, r12)
            return r3
        L_0x0103:
            java.lang.String r1 = "sizeAndRate.support, "
            java.lang.StringBuilder r12 = n.C2477s.k(r1, r12, r6, r13, r5)
            r12.append(r14)
            java.lang.String r12 = r12.toString()
            r11.g(r12)
            return r0
        L_0x0114:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1770uF.e(int, int, double):boolean");
    }

    public final void g(String str) {
        String str2 = So.f11891b;
        StringBuilder n6 = C0564w.n("NoSupport [", str, "] [");
        n6.append(this.f16909a);
        n6.append(", ");
        n6.append(this.f16910b);
        n6.append("] [");
        n6.append(str2);
        n6.append("]");
        Ih.o("MediaCodecInfo", n6.toString());
    }

    public final boolean i(WG wg, boolean z3) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i6;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        HashMap hashMap = CF.f9109a;
        Pair a6 = C1254ii.a(wg);
        String str = this.f16911c;
        char c2 = 65535;
        String str2 = wg.f12553m;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String e4 = O5.e(str);
            if (!e4.equals("video/mv-hevc")) {
                if (e4.equals("video/hevc")) {
                    String Q6 = Ih.Q(wg.f12556p);
                    if (Q6 == null) {
                        a6 = null;
                    } else {
                        String trim = Q6.trim();
                        int i7 = So.f11890a;
                        a6 = C1254ii.b(Q6, trim.split("\\.", -1), wg.f12533A);
                    }
                }
            }
            return true;
        }
        if (a6 != null) {
            int intValue = ((Integer) a6.first).intValue();
            int intValue2 = ((Integer) a6.second).intValue();
            boolean equals = "video/dolby-vision".equals(str2);
            int i8 = 8;
            String str3 = this.f16910b;
            if (equals) {
                int hashCode = str3.hashCode();
                if (hashCode != -1662735862) {
                    if (hashCode != -1662541442) {
                        if (hashCode == 1331836730 && str3.equals("video/avc")) {
                            c2 = 0;
                        }
                    } else if (str3.equals("video/hevc")) {
                        c2 = 1;
                    }
                } else if (str3.equals("video/av01")) {
                    c2 = 2;
                }
                if (c2 == 0) {
                    intValue2 = 0;
                    intValue = 8;
                } else if (c2 == 1 || c2 == 2) {
                    intValue2 = 0;
                    intValue = 2;
                }
            }
            if (!this.f16917i) {
                if (intValue == 42) {
                    intValue = 42;
                }
            }
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f16912d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            if (So.f11890a <= 23 && "video/x-vnd.on2.vp9".equals(str3) && codecProfileLevelArr.length == 0) {
                if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                    i6 = 0;
                } else {
                    i6 = videoCapabilities.getBitrateRange().getUpper().intValue();
                }
                if (i6 >= 180000000) {
                    i8 = 1024;
                } else if (i6 >= 120000000) {
                    i8 = 512;
                } else if (i6 >= 60000000) {
                    i8 = 256;
                } else if (i6 >= 30000000) {
                    i8 = 128;
                } else if (i6 >= 18000000) {
                    i8 = 64;
                } else if (i6 >= 12000000) {
                    i8 = 32;
                } else if (i6 >= 7200000) {
                    i8 = 16;
                } else if (i6 < 3600000) {
                    if (i6 >= 1800000) {
                        i8 = 4;
                    } else if (i6 >= 800000) {
                        i8 = 2;
                    } else {
                        i8 = 1;
                    }
                }
                MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                codecProfileLevel.profile = 1;
                codecProfileLevel.level = i8;
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z3)) {
                    if ("video/hevc".equals(str3) && intValue == 2) {
                        String str4 = Build.DEVICE;
                        if (!"sailfish".equals(str4) && !"marlin".equals(str4)) {
                        }
                    }
                }
            }
            g("codec.profileLevel, " + wg.j + ", " + str);
            return false;
        }
        return true;
    }

    public final String toString() {
        return this.f16909a;
    }
}
