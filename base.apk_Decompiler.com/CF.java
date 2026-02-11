package com.google.android.gms.internal.ads;

import K.h;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public abstract class CF {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f9109a = new HashMap();

    public static String a(WG wg) {
        Pair a6;
        if ("audio/eac3-joc".equals(wg.f12553m)) {
            return "audio/eac3";
        }
        String str = wg.f12553m;
        if ("video/dolby-vision".equals(str) && (a6 = C1254ii.a(wg)) != null) {
            int intValue = ((Integer) a6.first).intValue();
            if (intValue == 16 || intValue == 256) {
                return "video/hevc";
            }
            if (intValue == 512) {
                return "video/avc";
            }
            if (intValue == 1024) {
                return "video/av01";
            }
        }
        if (!"video/mv-hevc".equals(str)) {
            return null;
        }
        return "video/hevc";
    }

    public static synchronized List b(String str, boolean z3, boolean z6) {
        synchronized (CF.class) {
            try {
                C1946yF yFVar = new C1946yF(str, z3, z6);
                HashMap hashMap = f9109a;
                List list = (List) hashMap.get(yFVar);
                if (list != null) {
                    return list;
                }
                ArrayList d6 = d(yFVar, new h(z3, z6, str.equals("video/mv-hevc")));
                if (z3 && d6.isEmpty() && So.f11890a <= 23) {
                    d6 = d(yFVar, new C1945yE(13));
                    if (!d6.isEmpty()) {
                        String str2 = ((C1770uF) d6.get(0)).f16909a;
                        Ih.M("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + str2);
                    }
                }
                if ("audio/raw".equals(str)) {
                    if (So.f11890a < 26 && Build.DEVICE.equals("R9") && d6.size() == 1 && ((C1770uF) d6.get(0)).f16909a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                        d6.add(C1770uF.b("OMX.google.raw.decoder", "audio/raw", "audio/raw", (MediaCodecInfo.CodecCapabilities) null, false, false));
                    }
                    Collections.sort(d6, new C0957bs(1, new C1945yE(12)));
                }
                if (So.f11890a < 32 && d6.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((C1770uF) d6.get(0)).f16909a)) {
                    d6.add((C1770uF) d6.remove(0));
                }
                Mu p6 = Mu.p(d6);
                hashMap.put(yFVar, p6);
                return p6;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    public static C0960bv c(C1712t1 t1Var, WG wg, boolean z3, boolean z6) {
        Iterable iterable;
        String str = wg.f12553m;
        t1Var.getClass();
        List b6 = b(str, z3, z6);
        String a6 = a(wg);
        if (a6 == null) {
            iterable = C0960bv.f13573v;
        } else {
            t1Var.getClass();
            iterable = b(a6, z3, z6);
        }
        Ku ku = Mu.f10874s;
        ? gu = new Gu(4);
        gu.c(b6);
        gu.c(iterable);
        return gu.f();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0245, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (r9.endsWith(".secure") == false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a0, code lost:
        if ("SCV31".equals(r11) == false) goto L_0x00a2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x01fb A[SYNTHETIC, Splitter:B:140:0x01fb] */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x021b A[EDGE_INSN: B:153:0x021b->B:144:0x021b ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList d(com.google.android.gms.internal.ads.C1946yF r19, com.google.android.gms.internal.ads.AF r20) {
        /*
            r1 = r19
            r2 = r20
            java.lang.String r3 = "secure-playback"
            java.lang.String r4 = "tunneled-playback"
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x0246 }
            r5.<init>()     // Catch:{ Exception -> 0x0246 }
            java.lang.String r7 = r1.f17721a     // Catch:{ Exception -> 0x0246 }
            int r12 = r2.a()     // Catch:{ Exception -> 0x0246 }
            boolean r13 = r2.b()     // Catch:{ Exception -> 0x0246 }
            r15 = 0
        L_0x0018:
            if (r15 >= r12) goto L_0x0245
            android.media.MediaCodecInfo r0 = r2.A(r15)     // Catch:{ Exception -> 0x0246 }
            int r6 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ Exception -> 0x0246 }
            r8 = 29
            if (r6 < r8) goto L_0x002e
            boolean r9 = r0.isAlias()     // Catch:{ Exception -> 0x0246 }
            if (r9 == 0) goto L_0x002e
        L_0x002a:
            r16 = r4
            goto L_0x023d
        L_0x002e:
            java.lang.String r9 = r0.getName()     // Catch:{ Exception -> 0x0246 }
            boolean r10 = r0.isEncoder()     // Catch:{ Exception -> 0x0246 }
            if (r10 != 0) goto L_0x002a
            java.lang.String r10 = ".secure"
            if (r13 != 0) goto L_0x0042
            boolean r11 = r9.endsWith(r10)     // Catch:{ Exception -> 0x0246 }
            if (r11 != 0) goto L_0x002a
        L_0x0042:
            r11 = 24
            if (r6 >= r11) goto L_0x00a2
            java.lang.String r11 = "OMX.SEC.aac.dec"
            boolean r11 = r11.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r11 != 0) goto L_0x0056
            java.lang.String r11 = "OMX.Exynos.AAC.Decoder"
            boolean r11 = r11.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r11 == 0) goto L_0x00a2
        L_0x0056:
            java.lang.String r11 = "samsung"
            java.lang.String r14 = android.os.Build.MANUFACTURER     // Catch:{ Exception -> 0x0246 }
            boolean r11 = r11.equals(r14)     // Catch:{ Exception -> 0x0246 }
            if (r11 == 0) goto L_0x00a2
            java.lang.String r11 = android.os.Build.DEVICE     // Catch:{ Exception -> 0x0246 }
            java.lang.String r14 = "zeroflte"
            boolean r14 = r11.startsWith(r14)     // Catch:{ Exception -> 0x0246 }
            if (r14 != 0) goto L_0x002a
            java.lang.String r14 = "zerolte"
            boolean r14 = r11.startsWith(r14)     // Catch:{ Exception -> 0x0246 }
            if (r14 != 0) goto L_0x002a
            java.lang.String r14 = "zenlte"
            boolean r14 = r11.startsWith(r14)     // Catch:{ Exception -> 0x0246 }
            if (r14 != 0) goto L_0x002a
            java.lang.String r14 = "SC-05G"
            boolean r14 = r14.equals(r11)     // Catch:{ Exception -> 0x0246 }
            if (r14 != 0) goto L_0x002a
            java.lang.String r14 = "marinelteatt"
            boolean r14 = r14.equals(r11)     // Catch:{ Exception -> 0x0246 }
            if (r14 != 0) goto L_0x002a
            java.lang.String r14 = "404SC"
            boolean r14 = r14.equals(r11)     // Catch:{ Exception -> 0x0246 }
            if (r14 != 0) goto L_0x002a
            java.lang.String r14 = "SC-04G"
            boolean r14 = r14.equals(r11)     // Catch:{ Exception -> 0x0246 }
            if (r14 != 0) goto L_0x002a
            java.lang.String r14 = "SCV31"
            boolean r11 = r14.equals(r11)     // Catch:{ Exception -> 0x0246 }
            if (r11 != 0) goto L_0x002a
        L_0x00a2:
            r14 = 23
            if (r6 > r14) goto L_0x00b6
            java.lang.String r6 = "audio/eac3-joc"
            boolean r6 = r6.equals(r7)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x00b6
            java.lang.String r6 = "OMX.MTK.AUDIO.DECODER.DSPAC3"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 != 0) goto L_0x002a
        L_0x00b6:
            java.lang.String[] r6 = r0.getSupportedTypes()     // Catch:{ Exception -> 0x0246 }
            int r11 = r6.length     // Catch:{ Exception -> 0x0246 }
            r14 = 0
        L_0x00bc:
            if (r14 >= r11) goto L_0x00cd
            r8 = r6[r14]     // Catch:{ Exception -> 0x0246 }
            boolean r16 = r8.equalsIgnoreCase(r7)     // Catch:{ Exception -> 0x0246 }
            if (r16 == 0) goto L_0x00c8
            goto L_0x0147
        L_0x00c8:
            int r14 = r14 + 1
            r8 = 29
            goto L_0x00bc
        L_0x00cd:
            java.lang.String r6 = "video/dolby-vision"
            boolean r6 = r7.equals(r6)     // Catch:{ Exception -> 0x0246 }
            r8 = 0
            if (r6 == 0) goto L_0x00f4
            java.lang.String r6 = "OMX.MS.HEVCDV.Decoder"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x00e1
            java.lang.String r8 = "video/hevcdv"
            goto L_0x0147
        L_0x00e1:
            java.lang.String r6 = "OMX.RTK.video.decoder"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 != 0) goto L_0x00f1
            java.lang.String r6 = "OMX.realtek.video.decoder.tunneled"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0147
        L_0x00f1:
            java.lang.String r8 = "video/dv_hevc"
            goto L_0x0147
        L_0x00f4:
            java.lang.String r6 = "video/mv-hevc"
            boolean r6 = r7.equals(r6)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x010f
            java.lang.String r6 = "c2.qti.mvhevc.decoder"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 != 0) goto L_0x010c
            java.lang.String r6 = "c2.qti.mvhevc.decoder.secure"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0147
        L_0x010c:
            java.lang.String r8 = "video/x-mvhevc"
            goto L_0x0147
        L_0x010f:
            java.lang.String r6 = "audio/alac"
            boolean r6 = r7.equals(r6)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0122
            java.lang.String r6 = "OMX.lge.alac.decoder"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0122
            java.lang.String r8 = "audio/x-lg-alac"
            goto L_0x0147
        L_0x0122:
            java.lang.String r6 = "audio/flac"
            boolean r6 = r7.equals(r6)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0135
            java.lang.String r6 = "OMX.lge.flac.decoder"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0135
            java.lang.String r8 = "audio/x-lg-flac"
            goto L_0x0147
        L_0x0135:
            java.lang.String r6 = "audio/ac3"
            boolean r6 = r7.equals(r6)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0147
            java.lang.String r6 = "OMX.lge.ac3.decoder"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x0246 }
            if (r6 == 0) goto L_0x0147
            java.lang.String r8 = "audio/lg-ac3"
        L_0x0147:
            if (r8 == 0) goto L_0x002a
            r6 = r9
            android.media.MediaCodecInfo$CodecCapabilities r9 = r0.getCapabilitiesForType(r8)     // Catch:{ Exception -> 0x01ef }
            boolean r11 = r2.c(r4, r8, r9)     // Catch:{ Exception -> 0x01ef }
            boolean r14 = r2.e(r4, r9)     // Catch:{ Exception -> 0x01ef }
            r16 = r4
            boolean r4 = r1.f17723c     // Catch:{ Exception -> 0x0185 }
            if (r4 != 0) goto L_0x015f
            if (r14 != 0) goto L_0x023d
            goto L_0x0163
        L_0x015f:
            if (r11 != 0) goto L_0x0163
            goto L_0x023d
        L_0x0163:
            boolean r4 = r2.c(r3, r8, r9)     // Catch:{ Exception -> 0x0185 }
            boolean r11 = r2.e(r3, r9)     // Catch:{ Exception -> 0x0185 }
            boolean r14 = r1.f17722b
            if (r14 != 0) goto L_0x0172
            if (r11 != 0) goto L_0x023d
            goto L_0x0175
        L_0x0172:
            if (r4 == 0) goto L_0x023d
            r4 = 1
        L_0x0175:
            int r11 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ Exception -> 0x0185 }
            r1 = 29
            if (r11 < r1) goto L_0x0189
            boolean r1 = r0.isHardwareAccelerated()     // Catch:{ Exception -> 0x0185 }
            r18 = r10
            r10 = r1
            r1 = r18
            goto L_0x0194
        L_0x0185:
            r0 = move-exception
        L_0x0186:
            r14 = r6
            goto L_0x01f3
        L_0x0189:
            boolean r1 = e(r0, r7)     // Catch:{ Exception -> 0x0185 }
            if (r1 != 0) goto L_0x0192
            r1 = r10
            r10 = 1
            goto L_0x0194
        L_0x0192:
            r1 = r10
            r10 = 0
        L_0x0194:
            e(r0, r7)     // Catch:{ Exception -> 0x0185 }
            r17 = r0
            r0 = 29
            if (r11 < r0) goto L_0x01a1
            boolean unused = r17.isVendor()     // Catch:{ Exception -> 0x0185 }
            goto L_0x01be
        L_0x01a1:
            java.lang.String r0 = r17.getName()     // Catch:{ Exception -> 0x0185 }
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.l(r0)     // Catch:{ Exception -> 0x0185 }
            java.lang.String r11 = "omx.google."
            boolean r11 = r0.startsWith(r11)     // Catch:{ Exception -> 0x0185 }
            if (r11 != 0) goto L_0x01be
            java.lang.String r11 = "c2.android."
            boolean r11 = r0.startsWith(r11)     // Catch:{ Exception -> 0x0185 }
            if (r11 != 0) goto L_0x01be
            java.lang.String r11 = "c2.google."
            r0.startsWith(r11)     // Catch:{ Exception -> 0x0185 }
        L_0x01be:
            if (r13 == 0) goto L_0x01c2
            if (r14 == r4) goto L_0x01c6
        L_0x01c2:
            if (r13 != 0) goto L_0x01d2
            if (r14 != 0) goto L_0x01d2
        L_0x01c6:
            r11 = 0
            com.google.android.gms.internal.ads.uF r0 = com.google.android.gms.internal.ads.C1770uF.b(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x0185 }
            r14 = r6
            r5.add(r0)     // Catch:{ Exception -> 0x01d0 }
            goto L_0x023d
        L_0x01d0:
            r0 = move-exception
            goto L_0x01f3
        L_0x01d2:
            r14 = r6
            if (r13 != 0) goto L_0x023d
            if (r4 == 0) goto L_0x023d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01d0 }
            r0.<init>()     // Catch:{ Exception -> 0x01d0 }
            r0.append(r14)     // Catch:{ Exception -> 0x01d0 }
            r0.append(r1)     // Catch:{ Exception -> 0x01d0 }
            java.lang.String r6 = r0.toString()     // Catch:{ Exception -> 0x01d0 }
            r11 = 1
            com.google.android.gms.internal.ads.uF r0 = com.google.android.gms.internal.ads.C1770uF.b(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x01d0 }
            r5.add(r0)     // Catch:{ Exception -> 0x01d0 }
            goto L_0x0245
        L_0x01ef:
            r0 = move-exception
            r16 = r4
            goto L_0x0186
        L_0x01f3:
            int r1 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ Exception -> 0x0246 }
            java.lang.String r4 = "MediaCodecUtil"
            r6 = 23
            if (r1 > r6) goto L_0x021b
            boolean r1 = r5.isEmpty()     // Catch:{ Exception -> 0x0246 }
            if (r1 != 0) goto L_0x021b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0246 }
            r0.<init>()     // Catch:{ Exception -> 0x0246 }
            java.lang.String r1 = "Skipping codec "
            r0.append(r1)     // Catch:{ Exception -> 0x0246 }
            r0.append(r14)     // Catch:{ Exception -> 0x0246 }
            java.lang.String r1 = " (failed to query capabilities)"
            r0.append(r1)     // Catch:{ Exception -> 0x0246 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0246 }
            com.google.android.gms.internal.ads.Ih.w(r4, r0)     // Catch:{ Exception -> 0x0246 }
            goto L_0x023d
        L_0x021b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0246 }
            r1.<init>()     // Catch:{ Exception -> 0x0246 }
            java.lang.String r2 = "Failed to query codec "
            r1.append(r2)     // Catch:{ Exception -> 0x0246 }
            r1.append(r14)     // Catch:{ Exception -> 0x0246 }
            java.lang.String r2 = " ("
            r1.append(r2)     // Catch:{ Exception -> 0x0246 }
            r1.append(r8)     // Catch:{ Exception -> 0x0246 }
            java.lang.String r2 = ")"
            r1.append(r2)     // Catch:{ Exception -> 0x0246 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0246 }
            com.google.android.gms.internal.ads.Ih.w(r4, r1)     // Catch:{ Exception -> 0x0246 }
            throw r0     // Catch:{ Exception -> 0x0246 }
        L_0x023d:
            int r15 = r15 + 1
            r1 = r19
            r4 = r16
            goto L_0x0018
        L_0x0245:
            return r5
        L_0x0246:
            r0 = move-exception
            com.google.android.gms.internal.ads.zF r1 = new com.google.android.gms.internal.ads.zF
            java.lang.String r2 = "Failed to query underlying media codecs"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.CF.d(com.google.android.gms.internal.ads.yF, com.google.android.gms.internal.ads.AF):java.util.ArrayList");
    }

    public static boolean e(MediaCodecInfo mediaCodecInfo, String str) {
        if (So.f11890a >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (O5.h(str)) {
            return true;
        }
        String l5 = J7.l(mediaCodecInfo.getName());
        if (l5.startsWith("arc.")) {
            return false;
        }
        if (l5.startsWith("omx.google.") || l5.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((l5.startsWith("omx.sec.") && l5.contains(".sw.")) || l5.equals("omx.qcom.video.decoder.hevcswvdec") || l5.startsWith("c2.android.") || l5.startsWith("c2.google.")) {
            return true;
        }
        if (l5.startsWith("omx.") || l5.startsWith("c2.")) {
            return false;
        }
        return true;
    }
}
