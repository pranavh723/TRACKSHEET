package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.fragment.app.C0564w;
import com.google.firebase.messaging.u;
import io.flutter.Build;
import io.flutter.plugin.platform.PlatformPlugin;
import j$.util.DesugarTimeZone;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.pb  reason: case insensitive filesystem */
public abstract class C1554pb {

    /* renamed from: A  reason: collision with root package name */
    public static final C1781uj f15790A = new C1781uj(29);

    /* renamed from: B  reason: collision with root package name */
    public static final Jq f15791B = new Jq(2);

    /* renamed from: C  reason: collision with root package name */
    public static final Jq f15792C = new Jq(5);

    /* renamed from: D  reason: collision with root package name */
    public static final Jq f15793D = new Jq(8);
    public static final byte[] E = new byte[0];

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f15794b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f15795c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f15796d = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f15797e = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f15798f = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, PlatformPlugin.DEFAULT_SYSTEM_UI, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f15799g = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f15800h = {5, 8, 10, 12};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f15801i = {6, 9, 12, 15};
    public static final int[] j = {2, 4, 6, 8};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f15802k = {9, 11, 13, 16};

    /* renamed from: l  reason: collision with root package name */
    public static final int[] f15803l = {5, 8, 10, 12};

    /* renamed from: m  reason: collision with root package name */
    public static final C1712t1 f15804m = new C1712t1(16);

    /* renamed from: n  reason: collision with root package name */
    public static final J3 f15805n = new J3(4, (Object) "https://csi.gstatic.com/csi", "gads:sdk_csi_server");

    /* renamed from: o  reason: collision with root package name */
    public static final J3 f15806o = new J3(4, (Object) "", "gads:pan:experiment_id");

    /* renamed from: p  reason: collision with root package name */
    public static final P5 f15807p = new P5(10);

    /* renamed from: q  reason: collision with root package name */
    public static final P5 f15808q = new P5(13);

    /* renamed from: r  reason: collision with root package name */
    public static final P5 f15809r = new P5(16);

    /* renamed from: s  reason: collision with root package name */
    public static final P5 f15810s = new P5(26);

    /* renamed from: t  reason: collision with root package name */
    public static final C1781uj f15811t = new C1781uj(0);

    /* renamed from: u  reason: collision with root package name */
    public static final C1781uj f15812u = new C1781uj(6);

    /* renamed from: v  reason: collision with root package name */
    public static final C1781uj f15813v = new C1781uj(10);

    /* renamed from: w  reason: collision with root package name */
    public static final C1781uj f15814w = new C1781uj(13);

    /* renamed from: x  reason: collision with root package name */
    public static final C1781uj f15815x = new C1781uj(15);

    /* renamed from: y  reason: collision with root package name */
    public static final C1781uj f15816y = new C1781uj(18);

    /* renamed from: z  reason: collision with root package name */
    public static final C1781uj f15817z = new C1781uj(23);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15818a = 29;

    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0256, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0257, code lost:
        r22 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x025b, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x025d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x025e, code lost:
        r21 = "Id3Decoder";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0261, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0283, code lost:
        if (r8 == 67) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x02be, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x02c1, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x04ed, code lost:
        r2.j(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x04f0, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0136, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:80:0x0105, B:132:0x0207] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:80:0x0105, B:135:0x021e] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:80:0x0105, B:169:0x02a1] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x026c A[ADDED_TO_REGION, Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }] */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x027b A[Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }] */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x04f7  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0136 A[Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }, ExcHandler: all (r0v45 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }]), Splitter:B:80:0x0105] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.M0 A(int r33, com.google.android.gms.internal.ads.C1128fn r34, boolean r35, com.google.android.gms.internal.ads.C1712t1 r36) {
        /*
            r1 = r33
            r2 = r34
            r0 = r35
            int r3 = r2.v()
            int r4 = r2.v()
            int r5 = r2.v()
            r6 = 0
            r7 = 3
            if (r1 < r7) goto L_0x001b
            int r8 = r2.v()
            goto L_0x001c
        L_0x001b:
            r8 = r6
        L_0x001c:
            r9 = 4
            if (r1 != r9) goto L_0x003b
            int r10 = r2.y()
            if (r0 != 0) goto L_0x0046
            r11 = r10 & 255(0xff, float:3.57E-43)
            int r12 = r10 >> 8
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r13 = r10 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r10 = r10 >> 24
            int r12 = r12 << 7
            r11 = r11 | r12
            int r12 = r13 << 14
            r11 = r11 | r12
            int r10 = r10 << 21
            r10 = r10 | r11
            goto L_0x0046
        L_0x003b:
            if (r1 != r7) goto L_0x0042
            int r10 = r2.y()
            goto L_0x0046
        L_0x0042:
            int r10 = r2.x()
        L_0x0046:
            if (r1 < r7) goto L_0x004d
            int r11 = r2.z()
            goto L_0x004e
        L_0x004d:
            r11 = r6
        L_0x004e:
            r12 = 0
            if (r3 != 0) goto L_0x0062
            if (r4 != 0) goto L_0x0062
            if (r5 != 0) goto L_0x0062
            if (r8 != 0) goto L_0x0062
            if (r10 != 0) goto L_0x0062
            if (r11 == 0) goto L_0x005c
            goto L_0x0062
        L_0x005c:
            int r0 = r2.f14191c
            r2.j(r0)
            return r12
        L_0x0062:
            int r13 = r2.p()
            int r13 = r13 + r10
            int r14 = r2.f14191c
            java.lang.String r15 = "Id3Decoder"
            if (r13 <= r14) goto L_0x0078
            java.lang.String r0 = "Frame size exceeds remaining tag data"
            com.google.android.gms.internal.ads.Ih.M(r15, r0)
            int r0 = r2.f14191c
            r2.j(r0)
            return r12
        L_0x0078:
            if (r36 != 0) goto L_0x0524
            r14 = 1
            if (r1 != r7) goto L_0x009c
            r16 = r11 & 64
            r7 = r11 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0085
            r7 = r14
            goto L_0x0086
        L_0x0085:
            r7 = r6
        L_0x0086:
            if (r16 == 0) goto L_0x008b
            r16 = r14
            goto L_0x008d
        L_0x008b:
            r16 = r6
        L_0x008d:
            r11 = r11 & 32
            if (r11 == 0) goto L_0x0093
            r11 = r14
            goto L_0x0094
        L_0x0093:
            r11 = r6
        L_0x0094:
            r19 = r6
            r18 = r16
            r16 = r11
            r11 = r7
            goto L_0x00d0
        L_0x009c:
            if (r1 != r9) goto L_0x00c8
            r7 = r11 & 64
            if (r7 == 0) goto L_0x00a4
            r7 = r14
            goto L_0x00a5
        L_0x00a4:
            r7 = r6
        L_0x00a5:
            r16 = r11 & 8
            if (r16 == 0) goto L_0x00ac
            r16 = r14
            goto L_0x00ae
        L_0x00ac:
            r16 = r6
        L_0x00ae:
            r18 = r11 & 4
            if (r18 == 0) goto L_0x00b5
            r18 = r14
            goto L_0x00b7
        L_0x00b5:
            r18 = r6
        L_0x00b7:
            r19 = r11 & 2
            if (r19 == 0) goto L_0x00be
            r19 = r14
            goto L_0x00c0
        L_0x00be:
            r19 = r6
        L_0x00c0:
            r11 = r11 & r14
            r32 = r16
            r16 = r7
            r7 = r32
            goto L_0x00d0
        L_0x00c8:
            r7 = r6
            r11 = r7
            r16 = r11
            r18 = r16
            r19 = r18
        L_0x00d0:
            if (r7 != 0) goto L_0x00d4
            if (r18 == 0) goto L_0x00d7
        L_0x00d4:
            r3 = r15
            goto L_0x0519
        L_0x00d7:
            if (r16 == 0) goto L_0x00de
            r2.k(r14)
            int r10 = r10 + -1
        L_0x00de:
            if (r11 == 0) goto L_0x00e5
            r2.k(r9)
            int r10 = r10 + -4
        L_0x00e5:
            if (r19 == 0) goto L_0x00eb
            int r10 = q(r10, r2)
        L_0x00eb:
            r7 = 2
            r11 = 84
            r36 = r14
            r14 = 88
            if (r3 != r11) goto L_0x013d
            if (r4 != r14) goto L_0x013d
            if (r5 != r14) goto L_0x013d
            if (r1 == r7) goto L_0x00fc
            if (r8 != r14) goto L_0x013d
        L_0x00fc:
            if (r10 > 0) goto L_0x0105
        L_0x00fe:
            r22 = r3
            r6 = r12
        L_0x0101:
            r21 = r15
            goto L_0x04e7
        L_0x0105:
            int r0 = r2.v()     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = r10 + -1
            byte[] r9 = new byte[r7]     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r2.f(r9, r6, r7)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = l(r9, r6, r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.lang.String r11 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.nio.charset.Charset r14 = y(r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r11.<init>(r9, r6, r7, r14)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r6 = f(r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = r7 + r6
            com.google.android.gms.internal.ads.bv r0 = t(r9, r0, r7)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            com.google.android.gms.internal.ads.R0 r6 = new com.google.android.gms.internal.ads.R0     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.lang.String r7 = "TXXX"
            r6.<init>(r7, r11, r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
        L_0x012d:
            r22 = r3
            goto L_0x0101
        L_0x0130:
            r22 = r3
            r21 = r15
            goto L_0x04f1
        L_0x0136:
            r0 = move-exception
            goto L_0x04ed
        L_0x0139:
            r0 = move-exception
            goto L_0x0130
        L_0x013b:
            r0 = move-exception
            goto L_0x0130
        L_0x013d:
            if (r3 != r11) goto L_0x015e
            java.lang.String r0 = x(r1, r11, r4, r5, r8)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            if (r10 > 0) goto L_0x0146
            goto L_0x00fe
        L_0x0146:
            int r7 = r2.v()     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r9 = r10 + -1
            byte[] r11 = new byte[r9]     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r2.f(r11, r6, r9)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            com.google.android.gms.internal.ads.bv r6 = t(r11, r7, r6)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            com.google.android.gms.internal.ads.R0 r7 = new com.google.android.gms.internal.ads.R0     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r7.<init>(r0, r12, r6)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r22 = r3
            r6 = r7
            goto L_0x0101
        L_0x015e:
            r11 = 87
            if (r3 != r11) goto L_0x019f
            if (r4 != r14) goto L_0x016b
            if (r5 != r14) goto L_0x016b
            if (r1 == r7) goto L_0x016d
            if (r8 != r14) goto L_0x016b
            goto L_0x016d
        L_0x016b:
            r14 = r11
            goto L_0x01a0
        L_0x016d:
            if (r10 > 0) goto L_0x0170
            goto L_0x00fe
        L_0x0170:
            int r0 = r2.v()     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = r10 + -1
            byte[] r9 = new byte[r7]     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r2.f(r9, r6, r7)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = l(r9, r6, r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.lang.String r11 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.nio.charset.Charset r14 = y(r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r11.<init>(r9, r6, r7, r14)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r0 = f(r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = r7 + r0
            int r0 = n(r7, r9)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.lang.String r0 = w(r9, r7, r0, r6)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            com.google.android.gms.internal.ads.S0 r6 = new com.google.android.gms.internal.ads.S0     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.lang.String r7 = "WXXX"
            r6.<init>(r7, r11, r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            goto L_0x012d
        L_0x019f:
            r14 = r3
        L_0x01a0:
            if (r14 != r11) goto L_0x01bd
            java.lang.String r0 = x(r1, r11, r4, r5, r8)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            byte[] r7 = new byte[r10]     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r2.f(r7, r6, r10)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r9 = n(r6, r7)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.lang.String r11 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r11.<init>(r7, r6, r9, r14)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            com.google.android.gms.internal.ads.S0 r6 = new com.google.android.gms.internal.ads.S0     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r6.<init>(r0, r12, r11)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            goto L_0x012d
        L_0x01bd:
            r11 = 73
            r12 = 80
            if (r14 != r12) goto L_0x01f0
            r14 = 82
            if (r4 != r14) goto L_0x01ef
            if (r5 != r11) goto L_0x01ef
            r14 = 86
            if (r8 != r14) goto L_0x01ef
            byte[] r0 = new byte[r10]     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r2.f(r0, r6, r10)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = n(r6, r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.lang.String r9 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            java.nio.charset.Charset r11 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r9.<init>(r0, r6, r7, r11)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            int r7 = r7 + 1
            if (r10 > r7) goto L_0x01e4
            byte[] r0 = com.google.android.gms.internal.ads.So.f11892c     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            goto L_0x01e8
        L_0x01e4:
            byte[] r0 = java.util.Arrays.copyOfRange(r0, r7, r10)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
        L_0x01e8:
            com.google.android.gms.internal.ads.Q0 r6 = new com.google.android.gms.internal.ads.Q0     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            r6.<init>(r9, r0)     // Catch:{ OutOfMemoryError -> 0x013b, Exception -> 0x0139, all -> 0x0136 }
            goto L_0x012d
        L_0x01ef:
            r14 = r12
        L_0x01f0:
            r9 = 79
            r11 = 71
            if (r14 != r11) goto L_0x0204
            r14 = 69
            if (r4 != r14) goto L_0x0263
            if (r5 != r9) goto L_0x0263
            r14 = 66
            if (r8 == r14) goto L_0x0207
            if (r1 != r7) goto L_0x0203
            goto L_0x0207
        L_0x0203:
            r14 = r11
        L_0x0204:
            r21 = r15
            goto L_0x0266
        L_0x0207:
            int r0 = r2.v()     // Catch:{ OutOfMemoryError -> 0x0261, Exception -> 0x025d, all -> 0x0136 }
            java.nio.charset.Charset r7 = y(r0)     // Catch:{ OutOfMemoryError -> 0x0261, Exception -> 0x025d, all -> 0x0136 }
            int r9 = r10 + -1
            byte[] r11 = new byte[r9]     // Catch:{ OutOfMemoryError -> 0x0261, Exception -> 0x025d, all -> 0x0136 }
            r2.f(r11, r6, r9)     // Catch:{ OutOfMemoryError -> 0x0261, Exception -> 0x025d, all -> 0x0136 }
            int r12 = n(r6, r11)     // Catch:{ OutOfMemoryError -> 0x0261, Exception -> 0x025d, all -> 0x0136 }
            java.lang.String r14 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x0261, Exception -> 0x025d, all -> 0x0136 }
            r21 = r15
            java.nio.charset.Charset r15 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            r14.<init>(r11, r6, r12, r15)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            java.lang.String r6 = com.google.android.gms.internal.ads.O5.e(r14)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            int r12 = r12 + 1
            int r14 = l(r11, r12, r0)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            java.lang.String r12 = w(r11, r12, r14, r7)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            int r15 = f(r0)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            int r14 = r14 + r15
            int r15 = l(r11, r14, r0)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            java.lang.String r7 = w(r11, r14, r15, r7)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            int r0 = f(r0)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            int r15 = r15 + r0
            if (r9 > r15) goto L_0x0248
            byte[] r0 = com.google.android.gms.internal.ads.So.f11892c     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            goto L_0x024c
        L_0x0248:
            byte[] r0 = java.util.Arrays.copyOfRange(r11, r15, r9)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
        L_0x024c:
            com.google.android.gms.internal.ads.K0 r9 = new com.google.android.gms.internal.ads.K0     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            r9.<init>(r6, r12, r7, r0)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            r22 = r3
            r6 = r9
            goto L_0x04e7
        L_0x0256:
            r0 = move-exception
        L_0x0257:
            r22 = r3
            goto L_0x04f1
        L_0x025b:
            r0 = move-exception
            goto L_0x0257
        L_0x025d:
            r0 = move-exception
        L_0x025e:
            r21 = r15
            goto L_0x0257
        L_0x0261:
            r0 = move-exception
            goto L_0x025e
        L_0x0263:
            r21 = r15
            r14 = r11
        L_0x0266:
            r11 = 65
            r15 = 67
            if (r1 != r7) goto L_0x027b
            if (r14 != r12) goto L_0x0275
            r9 = 73
            if (r4 != r9) goto L_0x0275
            if (r5 != r15) goto L_0x0275
            goto L_0x0285
        L_0x0275:
            r22 = r3
            r20 = r7
            goto L_0x0310
        L_0x027b:
            r9 = 73
            if (r14 != r11) goto L_0x0275
            if (r4 != r12) goto L_0x0275
            if (r5 != r9) goto L_0x0275
            if (r8 != r15) goto L_0x0275
        L_0x0285:
            int r0 = r2.v()     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            java.nio.charset.Charset r9 = y(r0)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            int r11 = r10 + -1
            byte[] r12 = new byte[r11]     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            r2.f(r12, r6, r11)     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            java.lang.String r14 = "image/"
            if (r1 != r7) goto L_0x02c4
            java.lang.String r15 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            r20 = r7
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x025b, Exception -> 0x0256, all -> 0x0136 }
            r22 = r3
            r3 = 3
            r15.<init>(r12, r6, r3, r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r3 = com.google.android.gms.internal.ads.J7.l(r15)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r3 = r14.concat(r3)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r6 = "image/jpg"
            boolean r6 = r6.equals(r3)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            if (r6 == 0) goto L_0x02ba
            java.lang.String r3 = "image/jpeg"
        L_0x02ba:
            r6 = r3
            r3 = r20
            goto L_0x02e4
        L_0x02be:
            r0 = move-exception
            goto L_0x04f1
        L_0x02c1:
            r0 = move-exception
            goto L_0x04f1
        L_0x02c4:
            r22 = r3
            r20 = r7
            int r3 = n(r6, r12)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r7 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.nio.charset.Charset r15 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r7.<init>(r12, r6, r3, r15)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r6 = com.google.android.gms.internal.ads.J7.l(r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r7 = 47
            int r7 = r6.indexOf(r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r15 = -1
            if (r7 != r15) goto L_0x02e4
            java.lang.String r6 = r14.concat(r6)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
        L_0x02e4:
            int r7 = r3 + 1
            byte r7 = r12[r7]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r3 = r3 + 2
            int r14 = l(r12, r3, r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r15 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r35 = r14
            int r14 = r35 - r3
            r15.<init>(r12, r3, r14, r9)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r0 = f(r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r14 = r35 + r0
            if (r11 > r14) goto L_0x0304
            byte[] r0 = com.google.android.gms.internal.ads.So.f11892c     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            goto L_0x0308
        L_0x0304:
            byte[] r0 = java.util.Arrays.copyOfRange(r12, r14, r11)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
        L_0x0308:
            com.google.android.gms.internal.ads.E0 r3 = new com.google.android.gms.internal.ads.E0     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r3.<init>(r6, r15, r7, r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r6 = r3
            goto L_0x04e7
        L_0x0310:
            r3 = 77
            if (r14 != r15) goto L_0x035d
            r7 = 79
            if (r4 != r7) goto L_0x035d
            if (r5 != r3) goto L_0x035d
            if (r8 == r3) goto L_0x0320
            r7 = r20
            if (r1 != r7) goto L_0x035d
        L_0x0320:
            r0 = 4
            if (r10 >= r0) goto L_0x0326
            r6 = 0
            goto L_0x04e7
        L_0x0326:
            int r0 = r2.v()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.nio.charset.Charset r3 = y(r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r7 = 3
            byte[] r9 = new byte[r7]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r2.f(r9, r6, r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r11 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r11.<init>(r9, r6, r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = r10 + -4
            byte[] r9 = new byte[r7]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r2.f(r9, r6, r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = l(r9, r6, r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r12 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r12.<init>(r9, r6, r7, r3)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r6 = f(r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = r7 + r6
            int r0 = l(r9, r7, r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r0 = w(r9, r7, r0, r3)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            com.google.android.gms.internal.ads.J0 r6 = new com.google.android.gms.internal.ads.J0     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r6.<init>(r11, r12, r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            goto L_0x04e7
        L_0x035d:
            if (r14 != r15) goto L_0x03da
            r7 = 72
            if (r4 != r7) goto L_0x03da
            if (r5 != r11) goto L_0x03da
            if (r8 != r12) goto L_0x03da
            int r3 = r2.p()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            byte[] r7 = r2.l()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = n(r3, r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r9 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            byte[] r11 = r2.l()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r12 = r7 - r3
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r9.<init>(r11, r3, r12, r14)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = r7 + 1
            r2.j(r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r25 = r2.q()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r26 = r2.q()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            long r11 = r2.D()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r7 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            r16 = -1
            if (r7 != 0) goto L_0x039f
            r27 = r16
            goto L_0x03a1
        L_0x039f:
            r27 = r11
        L_0x03a1:
            long r11 = r2.D()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r7 != 0) goto L_0x03ac
            r29 = r16
            goto L_0x03ae
        L_0x03ac:
            r29 = r11
        L_0x03ae:
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r7.<init>()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r3 = r3 + r10
        L_0x03b4:
            int r11 = r2.p()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            if (r11 >= r3) goto L_0x03c5
            r11 = 0
            com.google.android.gms.internal.ads.M0 r12 = A(r1, r2, r0, r11)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            if (r12 == 0) goto L_0x03b4
            r7.add(r12)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            goto L_0x03b4
        L_0x03c5:
            com.google.android.gms.internal.ads.M0[] r0 = new com.google.android.gms.internal.ads.M0[r6]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.Object[] r0 = r7.toArray(r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r31 = r0
            com.google.android.gms.internal.ads.M0[] r31 = (com.google.android.gms.internal.ads.M0[]) r31     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            com.google.android.gms.internal.ads.G0 r23 = new com.google.android.gms.internal.ads.G0     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r24 = r9
            r23.<init>(r24, r25, r26, r27, r29, r31)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
        L_0x03d6:
            r6 = r23
            goto L_0x04e7
        L_0x03da:
            if (r14 != r15) goto L_0x0488
            r7 = 84
            if (r4 != r7) goto L_0x0488
            r7 = 79
            if (r5 != r7) goto L_0x0488
            if (r8 != r15) goto L_0x0488
            int r3 = r2.p()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            byte[] r7 = r2.l()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = n(r3, r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String r9 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            byte[] r11 = r2.l()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r12 = r7 - r3
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r9.<init>(r11, r3, r12, r14)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = r7 + 1
            r2.j(r7)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = r2.v()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r11 = r7 & 2
            if (r11 == 0) goto L_0x040f
            r25 = r36
            goto L_0x0411
        L_0x040f:
            r25 = r6
        L_0x0411:
            r7 = r7 & 1
            int r11 = r2.v()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.String[] r12 = new java.lang.String[r11]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r14 = r6
        L_0x041a:
            if (r14 >= r11) goto L_0x044e
            int r15 = r2.p()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            byte[] r6 = r2.l()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r6 = n(r15, r6)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r16 = r3
            java.lang.String r3 = new java.lang.String     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r19 = r6
            byte[] r6 = r2.l()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r24 = r9
            int r9 = r19 - r15
            r20 = r11
            java.nio.charset.Charset r11 = java.nio.charset.StandardCharsets.ISO_8859_1     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r3.<init>(r6, r15, r9, r11)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r12[r14] = r3     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r6 = r19 + 1
            r2.j(r6)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r14 = r14 + 1
            r3 = r16
            r11 = r20
            r9 = r24
            r6 = 0
            goto L_0x041a
        L_0x044e:
            r16 = r3
            r24 = r9
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r3.<init>()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r6 = r16 + r10
        L_0x0459:
            int r9 = r2.p()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            if (r9 >= r6) goto L_0x046a
            r11 = 0
            com.google.android.gms.internal.ads.M0 r9 = A(r1, r2, r0, r11)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            if (r9 == 0) goto L_0x0459
            r3.add(r9)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            goto L_0x0459
        L_0x046a:
            r0 = 0
            com.google.android.gms.internal.ads.M0[] r6 = new com.google.android.gms.internal.ads.M0[r0]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            java.lang.Object[] r0 = r3.toArray(r6)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r28 = r0
            com.google.android.gms.internal.ads.M0[] r28 = (com.google.android.gms.internal.ads.M0[]) r28     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            com.google.android.gms.internal.ads.H0 r23 = new com.google.android.gms.internal.ads.H0     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r0 = r36
            if (r0 == r7) goto L_0x0480
            r26 = 0
        L_0x047d:
            r27 = r12
            goto L_0x0483
        L_0x0480:
            r26 = r0
            goto L_0x047d
        L_0x0483:
            r23.<init>(r24, r25, r26, r27, r28)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            goto L_0x03d6
        L_0x0488:
            if (r14 != r3) goto L_0x04d8
            r0 = 76
            if (r4 != r0) goto L_0x04d8
            if (r5 != r0) goto L_0x04d8
            r7 = 84
            if (r8 != r7) goto L_0x04d8
            int r24 = r2.z()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r25 = r2.x()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r26 = r2.x()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r0 = r2.v()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r3 = r2.v()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            com.google.android.gms.internal.ads.e0 r6 = new com.google.android.gms.internal.ads.e0     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r6.<init>()     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r6.q(r2)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r7 = r10 + -10
            int r7 = r7 * 8
            int r9 = r0 + r3
            int r7 = r7 / r9
            int[] r9 = new int[r7]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int[] r11 = new int[r7]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r12 = 0
        L_0x04bc:
            if (r12 >= r7) goto L_0x04cd
            int r14 = r6.f(r0)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r15 = r6.f(r3)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r9[r12] = r14     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r11[r12] = r15     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            int r12 = r12 + 1
            goto L_0x04bc
        L_0x04cd:
            com.google.android.gms.internal.ads.P0 r23 = new com.google.android.gms.internal.ads.P0     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r27 = r9
            r28 = r11
            r23.<init>(r24, r25, r26, r27, r28)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            goto L_0x03d6
        L_0x04d8:
            java.lang.String r0 = x(r1, r14, r4, r5, r8)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            byte[] r3 = new byte[r10]     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r6 = 0
            r2.f(r3, r6, r10)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            com.google.android.gms.internal.ads.F0 r6 = new com.google.android.gms.internal.ads.F0     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
            r6.<init>(r0, r3)     // Catch:{ OutOfMemoryError -> 0x02c1, Exception -> 0x02be, all -> 0x0136 }
        L_0x04e7:
            r2.j(r13)
            r12 = r6
            r0 = 0
            goto L_0x04f5
        L_0x04ed:
            r2.j(r13)
            throw r0
        L_0x04f1:
            r2.j(r13)
            r12 = 0
        L_0x04f5:
            if (r12 != 0) goto L_0x0518
            r2 = r22
            java.lang.String r1 = x(r1, r2, r4, r5, r8)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to decode frame: id="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = ", frameSize="
            r2.append(r1)
            r2.append(r10)
            java.lang.String r1 = r2.toString()
            r3 = r21
            com.google.android.gms.internal.ads.Ih.P(r3, r1, r0)
        L_0x0518:
            return r12
        L_0x0519:
            java.lang.String r0 = "Skipping unsupported compressed or encrypted frame"
            com.google.android.gms.internal.ads.Ih.M(r3, r0)
            r2.j(r13)
            r18 = 0
            return r18
        L_0x0524:
            r18 = r12
            r2.j(r13)
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1554pb.A(int, com.google.android.gms.internal.ads.fn, boolean, com.google.android.gms.internal.ads.t1):com.google.android.gms.internal.ads.M0");
    }

    public static float a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long b(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException e4) {
            if ("0".equals(str) || "-1".equals(str)) {
                I3.c("Unable to parse dateStr: %s, falling back to 0", str);
                return 0;
            }
            Log.e("Volley", I3.d("Unable to parse dateStr: %s, falling back to 0", str), e4);
            return 0;
        }
    }

    public static String c(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        String str = null;
        boolean z3 = false;
        while (it.hasNext()) {
            String str2 = ((B1) it.next()).f8931a.f17693g.f12553m;
            if (O5.j(str2)) {
                return "video/mp4";
            }
            if (O5.h(str2)) {
                z3 = true;
            } else if (O5.i(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z3) {
            return "audio/mp4";
        }
        if (str != null) {
            return str;
        }
        return "application/mp4";
    }

    public static HashMap d(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return (HashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str.getBytes(), 0))).readObject();
            }
            return null;
        } catch (IOException | ClassNotFoundException unused) {
            Log.d("pb", "decode object failure");
            return null;
        }
    }

    public static void e(u uVar) {
        Integer num;
        ArrayList arrayList = new ArrayList();
        C1796uy uyVar = C1796uy.f17117b;
        for (List<Ry> it : ((HashMap) uVar.f18908s).values()) {
            for (Ry ry : it) {
                arrayList.add(new C1884wy(ry.f11696d, ry.f11695c));
            }
        }
        Ry ry2 = (Ry) uVar.f18910u;
        if (ry2 != null) {
            num = Integer.valueOf(ry2.f11695c);
        } else {
            num = null;
        }
        if (num != null) {
            try {
                int intValue = num.intValue();
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    C1884wy wyVar = (C1884wy) arrayList.get(i6);
                    int i7 = wyVar.f17447b;
                    if (i7 == intValue) {
                        arrayList.set(i6, new C1884wy(wyVar.f17446a, i7));
                    } else {
                        i6++;
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            } catch (GeneralSecurityException e4) {
                throw new IllegalStateException(e4);
            }
        }
        Collections.unmodifiableList(arrayList);
    }

    public static int f(int i6) {
        if (i6 == 0 || i6 == 3) {
            return 1;
        }
        return 2;
    }

    public static long g(String str) {
        int i6 = So.f11890a;
        String[] split = str.split("\\.", 2);
        long j5 = 0;
        for (String parseLong : split[0].split(":", -1)) {
            j5 = (j5 * 60) + Long.parseLong(parseLong);
        }
        long j6 = j5 * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() == 3) {
                j6 += Long.parseLong(trim);
            } else {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(trim));
            }
        }
        return j6 * 1000;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00b9, code lost:
        if (r11 != 3) goto L_0x00d6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1798v h(com.google.android.gms.internal.ads.C1054e0 r11, boolean r12) {
        /*
            r0 = 5
            int r1 = r11.f(r0)
            r2 = 31
            r3 = 6
            if (r1 != r2) goto L_0x0010
            int r1 = r11.f(r3)
            int r1 = r1 + 32
        L_0x0010:
            int r4 = o(r11)
            r5 = 4
            int r6 = r11.f(r5)
            java.lang.String r7 = "mp4a.40."
            java.lang.String r7 = n.C2477s.c(r1, r7)
            r8 = 22
            if (r1 == r0) goto L_0x0027
            r9 = 29
            if (r1 != r9) goto L_0x003e
        L_0x0027:
            int r4 = o(r11)
            int r0 = r11.f(r0)
            if (r0 != r2) goto L_0x0037
            int r0 = r11.f(r3)
            int r0 = r0 + 32
        L_0x0037:
            r1 = r0
            if (r1 != r8) goto L_0x003e
            int r6 = r11.f(r5)
        L_0x003e:
            if (r12 == 0) goto L_0x00d6
            r12 = 17
            r0 = 1
            r2 = 2
            r9 = 3
            if (r1 == r0) goto L_0x006a
            if (r1 == r2) goto L_0x006a
            if (r1 == r9) goto L_0x006a
            if (r1 == r5) goto L_0x006a
            if (r1 == r3) goto L_0x006a
            r5 = 7
            if (r1 == r5) goto L_0x006a
            if (r1 == r12) goto L_0x006a
            switch(r1) {
                case 19: goto L_0x006a;
                case 20: goto L_0x006a;
                case 21: goto L_0x006a;
                case 22: goto L_0x006a;
                case 23: goto L_0x006a;
                default: goto L_0x0057;
            }
        L_0x0057:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Unsupported audio object type: "
            r11.<init>(r12)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            com.google.android.gms.internal.ads.X5 r11 = com.google.android.gms.internal.ads.X5.b(r11)
            throw r11
        L_0x006a:
            boolean r5 = r11.w()
            if (r5 == 0) goto L_0x0077
            java.lang.String r5 = "AacUtil"
            java.lang.String r10 = "Unexpected frameLengthFlag = 1"
            com.google.android.gms.internal.ads.Ih.M(r5, r10)
        L_0x0077:
            boolean r5 = r11.w()
            if (r5 == 0) goto L_0x0082
            r5 = 14
            r11.u(r5)
        L_0x0082:
            boolean r5 = r11.w()
            if (r6 == 0) goto L_0x00d0
            r10 = 20
            if (r1 == r3) goto L_0x008f
            if (r1 != r10) goto L_0x0092
            r1 = r10
        L_0x008f:
            r11.u(r9)
        L_0x0092:
            if (r5 == 0) goto L_0x00af
            if (r1 != r8) goto L_0x009c
            r3 = 16
            r11.u(r3)
            goto L_0x009d
        L_0x009c:
            r8 = r1
        L_0x009d:
            if (r8 == r12) goto L_0x00a9
            r12 = 19
            if (r8 == r12) goto L_0x00a9
            if (r8 == r10) goto L_0x00a9
            r12 = 23
            if (r8 != r12) goto L_0x00ac
        L_0x00a9:
            r11.u(r9)
        L_0x00ac:
            r11.u(r0)
        L_0x00af:
            switch(r1) {
                case 17: goto L_0x00b3;
                case 18: goto L_0x00b2;
                case 19: goto L_0x00b3;
                case 20: goto L_0x00b3;
                case 21: goto L_0x00b3;
                case 22: goto L_0x00b3;
                case 23: goto L_0x00b3;
                default: goto L_0x00b2;
            }
        L_0x00b2:
            goto L_0x00d6
        L_0x00b3:
            int r11 = r11.f(r2)
            if (r11 == r2) goto L_0x00bc
            if (r11 == r9) goto L_0x00bd
            goto L_0x00d6
        L_0x00bc:
            r9 = r11
        L_0x00bd:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Unsupported epConfig: "
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            com.google.android.gms.internal.ads.X5 r11 = com.google.android.gms.internal.ads.X5.b(r11)
            throw r11
        L_0x00d0:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            r11.<init>()
            throw r11
        L_0x00d6:
            int[] r11 = f15795c
            r11 = r11[r6]
            r12 = -1
            if (r11 == r12) goto L_0x00e3
            com.google.android.gms.internal.ads.v r12 = new com.google.android.gms.internal.ads.v
            r12.<init>(r4, r7, r11)
            return r12
        L_0x00e3:
            r11 = 0
            com.google.android.gms.internal.ads.X5 r11 = com.google.android.gms.internal.ads.X5.a(r11, r11)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1554pb.h(com.google.android.gms.internal.ads.e0, boolean):com.google.android.gms.internal.ads.v");
    }

    public static C1626r3 i(C1978z3 z3Var) {
        long j5;
        long j6;
        long j7;
        long j8;
        boolean z3;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        C1978z3 z3Var2 = z3Var;
        long currentTimeMillis = System.currentTimeMillis();
        Map map = z3Var2.f17936c;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        if (str != null) {
            j5 = b(str);
        } else {
            j5 = 0;
        }
        String str2 = (String) map.get("Cache-Control");
        int i6 = 0;
        if (str2 != null) {
            String[] split = str2.split(",", 0);
            z3 = false;
            j8 = 0;
            j7 = 0;
            while (i6 < split.length) {
                String trim = split[i6].trim();
                if (trim.equals("no-cache") || trim.equals("no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j7 = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.startsWith("stale-while-revalidate=")) {
                    j8 = Long.parseLong(trim.substring(23));
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    z3 = true;
                }
                i6++;
            }
            j6 = 0;
            i6 = 1;
        } else {
            j6 = 0;
            z3 = false;
            j8 = 0;
            j7 = 0;
        }
        String str3 = (String) map.get("Expires");
        if (str3 != null) {
            j9 = b(str3);
        } else {
            j9 = j6;
        }
        String str4 = (String) map.get("Last-Modified");
        if (str4 != null) {
            j10 = currentTimeMillis;
            j11 = b(str4);
        } else {
            j10 = currentTimeMillis;
            j11 = j6;
        }
        String str5 = (String) map.get("ETag");
        if (i6 != 0) {
            long j14 = (j7 * 1000) + j10;
            if (z3) {
                j12 = j14;
            } else {
                j12 = (j8 * 1000) + j14;
            }
            j13 = j14;
        } else {
            if (j5 <= j6 || j9 < j5) {
                j13 = j6;
            } else {
                j13 = (j9 - j5) + j10;
            }
            j12 = j13;
        }
        C1626r3 r3Var = new C1626r3();
        r3Var.f16211a = z3Var2.f17935b;
        r3Var.f16212b = str5;
        r3Var.f16216f = j13;
        r3Var.f16215e = j12;
        r3Var.f16213c = j5;
        r3Var.f16214d = j11;
        r3Var.f16217g = map;
        r3Var.f16218h = z3Var2.f17937d;
        return r3Var;
    }

    public static void k(String str, boolean z3) {
        if (!z3) {
            throw X5.a((RuntimeException) null, str);
        }
    }

    public static int l(byte[] bArr, int i6, int i7) {
        int n6 = n(i6, bArr);
        if (i7 == 0 || i7 == 3) {
            return n6;
        }
        while (true) {
            int length = bArr.length;
            if (n6 >= length - 1) {
                return length;
            }
            int i8 = n6 + 1;
            if ((n6 - i6) % 2 == 0 && bArr[i8] == 0) {
                return n6;
            }
            n6 = n(i8, bArr);
        }
    }

    public static boolean m(E e4) {
        C1128fn fnVar = new C1128fn(8);
        int i6 = C1319k3.a(e4, fnVar).f14788a;
        if (i6 != 1380533830 && i6 != 1380333108) {
            return false;
        }
        e4.B(fnVar.f14189a, 0, 4, false);
        fnVar.j(0);
        int q6 = fnVar.q();
        if (q6 == 1463899717) {
            return true;
        }
        Ih.w("WavHeaderReader", "Unsupported form type: " + q6);
        return false;
    }

    public static int n(int i6, byte[] bArr) {
        while (true) {
            int length = bArr.length;
            if (i6 >= length) {
                return length;
            }
            if (bArr[i6] == 0) {
                return i6;
            }
            i6++;
        }
    }

    public static int o(C1054e0 e0Var) {
        int f6 = e0Var.f(4);
        if (f6 == 15) {
            if (e0Var.a() >= 24) {
                return e0Var.f(24);
            }
            throw X5.a((RuntimeException) null, "AAC header insufficient data");
        } else if (f6 < 13) {
            return f15794b[f6];
        } else {
            throw X5.a((RuntimeException) null, "AAC header wrong Sampling Frequency Index");
        }
    }

    public static C1319k3 p(int i6, E e4, C1128fn fnVar) {
        C1319k3 a6 = C1319k3.a(e4, fnVar);
        while (true) {
            int i7 = a6.f14788a;
            if (i7 == i6) {
                return a6;
            }
            C0564w.o(i7, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j5 = a6.f14789b;
            long j6 = 8 + j5;
            if ((1 & j5) != 0) {
                j6 = 9 + j5;
            }
            if (j6 <= 2147483647L) {
                e4.k((int) j6);
                a6 = C1319k3.a(e4, fnVar);
            } else {
                throw X5.b("Chunk is too large (~2GB+) to skip; id: " + i7);
            }
        }
    }

    public static int q(int i6, C1128fn fnVar) {
        byte[] bArr = fnVar.f14189a;
        int i7 = fnVar.f14190b;
        int i8 = i7;
        while (true) {
            int i9 = i8 + 1;
            if (i9 >= i7 + i6) {
                return i6;
            }
            if ((bArr[i8] & 255) == 255 && bArr[i9] == 0) {
                System.arraycopy(bArr, i8 + 2, bArr, i9, (i6 - (i8 - i7)) - 2);
                i6--;
            }
            i8 = i9;
        }
    }

    public static ArrayList r(byte[] bArr) {
        int i6 = (bArr[11] & 255) << 8;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((((long) (i6 | (bArr[10] & 255))) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000).array());
        return arrayList;
    }

    public static int s(C1054e0 e0Var, int[] iArr) {
        int i6 = 0;
        for (int i7 = 0; i7 < 3 && e0Var.w(); i7++) {
            i6++;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            i8 += 1 << iArr[i9];
        }
        return e0Var.f(iArr[i6]) + i8;
    }

    public static C0960bv t(byte[] bArr, int i6, int i7) {
        if (i7 >= bArr.length) {
            return Mu.r("");
        }
        Ku ku = Mu.f10874s;
        I7.j(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int l5 = l(bArr, i7, i6);
        int i8 = 0;
        while (i7 < l5) {
            String str = new String(bArr, i7, l5 - i7, y(i6));
            int length = objArr.length;
            int i9 = i8 + 1;
            int d6 = Gu.d(length, i9);
            if (d6 > length) {
                objArr = Arrays.copyOf(objArr, d6);
            }
            objArr[i8] = str;
            i7 = f(i6) + l5;
            l5 = l(bArr, i7, i6);
            i8 = i9;
        }
        C0960bv n6 = Mu.n(i8, objArr);
        if (n6.isEmpty()) {
            return Mu.r("");
        }
        return n6;
    }

    public static long u(byte b6, byte b7) {
        byte b8;
        int i6;
        byte b9 = b6 & 255;
        byte b10 = b6 & 3;
        if (b10 != 0) {
            b8 = 2;
            if (!(b10 == 1 || b10 == 2)) {
                b8 = b7 & 63;
            }
        } else {
            b8 = 1;
        }
        int i7 = b9 >> 3;
        int i8 = i7 & 3;
        if (i7 >= 16) {
            i6 = 2500 << i8;
        } else if (i7 >= 12) {
            i6 = 10000 << (i7 & 1);
        } else if (i8 == 3) {
            i6 = 60000;
        } else {
            i6 = 10000 << i8;
        }
        return ((long) b8) * ((long) i6);
    }

    public static C1054e0 v(byte[] bArr) {
        byte b6 = bArr[0];
        if (b6 == Byte.MAX_VALUE || b6 == 100 || b6 == 64 || b6 == 113) {
            return new C1054e0(bArr.length, bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b7 = copyOf[0];
        if (b7 == -2 || b7 == -1 || b7 == 37 || b7 == -14 || b7 == -24) {
            for (int i6 = 0; i6 < copyOf.length - 1; i6 += 2) {
                byte b8 = copyOf[i6];
                int i7 = i6 + 1;
                copyOf[i6] = copyOf[i7];
                copyOf[i7] = b8;
            }
        }
        int length = copyOf.length;
        C1054e0 e0Var = new C1054e0(length, copyOf);
        if (copyOf[0] == 31) {
            C1054e0 e0Var2 = new C1054e0(length, copyOf);
            while (e0Var2.a() >= 16) {
                e0Var2.u(2);
                int f6 = e0Var2.f(14);
                int min = Math.min(8 - e0Var.f13977d, 14);
                int i8 = e0Var.f13977d;
                int i9 = (8 - i8) - min;
                byte[] bArr2 = e0Var.f13975b;
                int i10 = e0Var.f13976c;
                byte b9 = (byte) (((65280 >> i8) | ((1 << i9) - 1)) & bArr2[i10]);
                bArr2[i10] = b9;
                int i11 = 14 - min;
                int i12 = f6 & 16383;
                bArr2[i10] = (byte) (b9 | ((i12 >>> i11) << i9));
                int i13 = i10 + 1;
                while (i11 > 8) {
                    i11 -= 8;
                    e0Var.f13975b[i13] = (byte) (i12 >>> i11);
                    i13++;
                }
                int i14 = 8 - i11;
                byte[] bArr3 = e0Var.f13975b;
                byte b10 = (byte) (bArr3[i13] & ((1 << i14) - 1));
                bArr3[i13] = b10;
                bArr3[i13] = (byte) (((i12 & ((1 << i11) - 1)) << i14) | b10);
                e0Var.u(14);
                e0Var.x();
            }
        }
        int length2 = copyOf.length;
        e0Var.f13975b = copyOf;
        e0Var.f13976c = 0;
        e0Var.f13977d = 0;
        e0Var.f13978e = length2;
        return e0Var;
    }

    public static String w(byte[] bArr, int i6, int i7, Charset charset) {
        if (i7 <= i6 || i7 > bArr.length) {
            return "";
        }
        return new String(bArr, i6, i7 - i6, charset);
    }

    public static String x(int i6, int i7, int i8, int i9, int i10) {
        if (i6 == 2) {
            return String.format(Locale.US, "%c%c%c", new Object[]{Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)});
        }
        return String.format(Locale.US, "%c%c%c%c", new Object[]{Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10)});
    }

    public static Charset y(int i6) {
        if (i6 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i6 == 2) {
            return StandardCharsets.UTF_16BE;
        }
        if (i6 != 3) {
            return StandardCharsets.ISO_8859_1;
        }
        return StandardCharsets.UTF_8;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0046, code lost:
        r4 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean z(com.google.android.gms.internal.ads.C1128fn r21, int r22, int r23, boolean r24) {
        /*
            r1 = r21
            r0 = r22
            int r2 = r1.f14190b
        L_0x0006:
            int r3 = r1.o()     // Catch:{ all -> 0x0020 }
            r4 = 1
            r5 = r23
            if (r3 < r5) goto L_0x00a5
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L_0x0023
            int r7 = r1.q()     // Catch:{ all -> 0x0020 }
            long r8 = r1.D()     // Catch:{ all -> 0x0020 }
            int r10 = r1.z()     // Catch:{ all -> 0x0020 }
            goto L_0x002d
        L_0x0020:
            r0 = move-exception
            goto L_0x00a9
        L_0x0023:
            int r7 = r1.x()     // Catch:{ all -> 0x0020 }
            int r8 = r1.x()     // Catch:{ all -> 0x0020 }
            long r8 = (long) r8     // Catch:{ all -> 0x0020 }
            r10 = r6
        L_0x002d:
            r11 = 0
            if (r7 != 0) goto L_0x0039
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x0039
            if (r10 != 0) goto L_0x0039
            goto L_0x00a5
        L_0x0039:
            r7 = 4
            if (r0 != r7) goto L_0x0069
            if (r24 != 0) goto L_0x0069
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L_0x0049
        L_0x0046:
            r4 = r6
            goto L_0x00a5
        L_0x0049:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            r17 = 16
            long r17 = r8 >> r17
            r19 = 24
            long r8 = r8 >> r19
            long r15 = r15 & r11
            long r11 = r17 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 14
            long r11 = r11 << r15
            long r11 = r11 | r13
            r13 = 21
            long r8 = r8 << r13
            long r8 = r8 | r11
        L_0x0069:
            if (r0 != r7) goto L_0x0079
            r3 = r10 & 64
            if (r3 == 0) goto L_0x0070
            goto L_0x0071
        L_0x0070:
            r4 = r6
        L_0x0071:
            r3 = r10 & 1
            r20 = r4
            r4 = r3
            r3 = r20
            goto L_0x008b
        L_0x0079:
            if (r0 != r3) goto L_0x0089
            r3 = r10 & 32
            if (r3 == 0) goto L_0x0081
            r3 = r4
            goto L_0x0082
        L_0x0081:
            r3 = r6
        L_0x0082:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0087
            goto L_0x008b
        L_0x0087:
            r4 = r6
            goto L_0x008b
        L_0x0089:
            r3 = r6
            r4 = r3
        L_0x008b:
            if (r4 == 0) goto L_0x008f
            int r3 = r3 + 4
        L_0x008f:
            long r3 = (long) r3     // Catch:{ all -> 0x0020 }
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0095
            goto L_0x0046
        L_0x0095:
            int r3 = r1.o()     // Catch:{ all -> 0x0020 }
            long r3 = (long) r3     // Catch:{ all -> 0x0020 }
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto L_0x009f
            goto L_0x0046
        L_0x009f:
            int r3 = (int) r8     // Catch:{ all -> 0x0020 }
            r1.k(r3)     // Catch:{ all -> 0x0020 }
            goto L_0x0006
        L_0x00a5:
            r1.j(r2)
            return r4
        L_0x00a9:
            r1.j(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1554pb.z(com.google.android.gms.internal.ads.fn, int, int, boolean):boolean");
    }

    public abstract HashMap j();

    public String toString() {
        switch (this.f15818a) {
            case Build.API_LEVELS.API_29 /*29*/:
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(j());
                    objectOutputStream.close();
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                } catch (IOException unused) {
                    return null;
                }
            default:
                return super.toString();
        }
    }
}
