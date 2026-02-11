package com.google.android.gms.internal.ads;

import A.d;
import P1.y;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.Display;
import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.UnknownHostException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n.C2477s;

public abstract class Ih {

    /* renamed from: A  reason: collision with root package name */
    public static final J3 f10289A = new J3(4, (Object) "", "gads:temporary_experiment_id:15");

    /* renamed from: B  reason: collision with root package name */
    public static final J3 f10290B = new J3(4, (Object) "", "gads:temporary_experiment_id:2");

    /* renamed from: C  reason: collision with root package name */
    public static final J3 f10291C = new J3(4, (Object) "", "gads:temporary_experiment_id:3");

    /* renamed from: D  reason: collision with root package name */
    public static final J3 f10292D = new J3(4, (Object) "", "gads:temporary_experiment_id:4");
    public static final J3 E = new J3(4, (Object) "", "gads:temporary_experiment_id:5");

    /* renamed from: F  reason: collision with root package name */
    public static final J3 f10293F = new J3(4, (Object) "", "gads:temporary_experiment_id:6");

    /* renamed from: G  reason: collision with root package name */
    public static final J3 f10294G = new J3(4, (Object) "", "gads:temporary_experiment_id:7");

    /* renamed from: H  reason: collision with root package name */
    public static final J3 f10295H = new J3(4, (Object) "", "gads:temporary_experiment_id:8");
    public static final J3 I = new J3(4, (Object) "", "gads:temporary_experiment_id:9");

    /* renamed from: J  reason: collision with root package name */
    public static final J3 f10296J = new J3(4, (Object) "", "gads:corewebview:experiment_id");

    /* renamed from: K  reason: collision with root package name */
    public static final P5 f10297K = new P5(4);

    /* renamed from: L  reason: collision with root package name */
    public static final P5 f10298L = new P5(11);

    /* renamed from: M  reason: collision with root package name */
    public static final P5 f10299M = new P5(14);

    /* renamed from: N  reason: collision with root package name */
    public static final P5 f10300N = new P5(24);

    /* renamed from: O  reason: collision with root package name */
    public static final P5 f10301O = new P5(27);

    /* renamed from: P  reason: collision with root package name */
    public static final C1781uj f10302P = new C1781uj(4);

    /* renamed from: Q  reason: collision with root package name */
    public static final C1781uj f10303Q = new C1781uj(8);

    /* renamed from: R  reason: collision with root package name */
    public static final C1781uj f10304R = new C1781uj(11);

    /* renamed from: S  reason: collision with root package name */
    public static final Object f10305S = new Object();

    /* renamed from: T  reason: collision with root package name */
    public static final C1781uj f10306T = new C1781uj(16);
    public static final C1781uj U = new C1781uj(20);

    /* renamed from: V  reason: collision with root package name */
    public static final C1781uj f10307V = new C1781uj(27);

    /* renamed from: W  reason: collision with root package name */
    public static final Jq f10308W = new Jq(0);

    /* renamed from: X  reason: collision with root package name */
    public static final Jq f10309X = new Jq(3);

    /* renamed from: Y  reason: collision with root package name */
    public static final Jq f10310Y = new Jq(6);

    /* renamed from: Z  reason: collision with root package name */
    public static final byte[] f10311Z = {0, 0, 0, 1};

    /* renamed from: a  reason: collision with root package name */
    public static ExecutorService f10312a;

    /* renamed from: a0  reason: collision with root package name */
    public static final float[] f10313a0 = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f10314b = {1, 2, 3, 6};

    /* renamed from: b0  reason: collision with root package name */
    public static final Object f10315b0 = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f10316c = {48000, 44100, 32000};

    /* renamed from: c0  reason: collision with root package name */
    public static int[] f10317c0 = new int[10];

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f10318d = {24000, 22050, 16000};

    /* renamed from: d0  reason: collision with root package name */
    public static final C1268ix f10319d0 = new C1268ix(7);

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f10320e = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e0  reason: collision with root package name */
    public static final Ny f10321e0 = new Ny(Lx.class, Iw.class, new Yw(23));

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f10322f = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f10323g = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f10324h = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f10325i = {44100, 48000, 32000};
    public static final int[] j = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f10326k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: l  reason: collision with root package name */
    public static final int[] f10327l = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: m  reason: collision with root package name */
    public static final int[] f10328m = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f10329n = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* renamed from: o  reason: collision with root package name */
    public static final int[] f10330o = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: p  reason: collision with root package name */
    public static final J3 f10331p = new J3(4, (Object) "", "gads:afs:csa:experiment_id");

    /* renamed from: q  reason: collision with root package name */
    public static final J3 f10332q = new J3(4, (Object) "", "gads:app_index:experiment_id");

    /* renamed from: r  reason: collision with root package name */
    public static final J3 f10333r = new J3(4, (Object) "", "gads:block_autoclicks_experiment_id");

    /* renamed from: s  reason: collision with root package name */
    public static final J3 f10334s = new J3(4, (Object) "", "gads:sdk_core_experiment_id");

    /* renamed from: t  reason: collision with root package name */
    public static final J3 f10335t = new J3(4, (Object) "", "gads:spam_app_context:experiment_id");

    /* renamed from: u  reason: collision with root package name */
    public static final J3 f10336u = new J3(4, (Object) "", "gads:temporary_experiment_id:1");

    /* renamed from: v  reason: collision with root package name */
    public static final J3 f10337v = new J3(4, (Object) "", "gads:temporary_experiment_id:10");

    /* renamed from: w  reason: collision with root package name */
    public static final J3 f10338w = new J3(4, (Object) "", "gads:temporary_experiment_id:11");

    /* renamed from: x  reason: collision with root package name */
    public static final J3 f10339x = new J3(4, (Object) "", "gads:temporary_experiment_id:12");

    /* renamed from: y  reason: collision with root package name */
    public static final J3 f10340y = new J3(4, (Object) "", "gads:temporary_experiment_id:13");

    /* renamed from: z  reason: collision with root package name */
    public static final J3 f10341z = new J3(4, (Object) "", "gads:temporary_experiment_id:14");

    public static void A(C1054e0 e0Var) {
        e0Var.u(3);
        e0Var.u(8);
        boolean w6 = e0Var.w();
        boolean w7 = e0Var.w();
        if (w6) {
            e0Var.u(5);
        }
        if (w7) {
            e0Var.u(6);
        }
    }

    public static void B(String str, String str2, Throwable th) {
        synchronized (f10305S) {
            Log.e(str, f(str2, th));
        }
    }

    public static boolean C(int i6, C1128fn fnVar, boolean z3) {
        if (fnVar.o() < 7) {
            if (z3) {
                return false;
            }
            int o6 = fnVar.o();
            throw X5.a((RuntimeException) null, "too short header: " + o6);
        } else if (fnVar.v() != i6) {
            if (z3) {
                return false;
            }
            throw X5.a((RuntimeException) null, "expected header type ".concat(String.valueOf(Integer.toHexString(i6))));
        } else if (fnVar.v() == 118 && fnVar.v() == 111 && fnVar.v() == 114 && fnVar.v() == 98 && fnVar.v() == 105 && fnVar.v() == 115) {
            return true;
        } else {
            if (z3) {
                return false;
            }
            throw X5.a((RuntimeException) null, "expected characters 'vorbis'");
        }
    }

    public static boolean D(int i6, boolean z3) {
        if ((i6 >>> 8) == 3368816) {
            return true;
        }
        if (i6 == 1751476579) {
            if (z3) {
                return true;
            }
            i6 = 1751476579;
        }
        int[] iArr = f10330o;
        for (int i7 = 0; i7 < 29; i7++) {
            if (iArr[i7] == i6) {
                return true;
            }
        }
        return false;
    }

    public static long E(ByteBuffer byteBuffer) {
        long j5 = (long) byteBuffer.getInt();
        if (j5 < 0) {
            return j5 + 4294967296L;
        }
        return j5;
    }

    /* JADX WARNING: type inference failed for: r9v26, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x010f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C0986cd F(byte[] r41, int r42, int r43) {
        /*
            com.google.android.gms.internal.ads.e0 r0 = new com.google.android.gms.internal.ads.e0
            r1 = r41
            r2 = r42
            r3 = r43
            r0.<init>(r1, r2, r3)
            X(r0)
            r1 = 4
            r0.k(r1)
            boolean r2 = r0.n()
            boolean r3 = r0.n()
            r4 = 6
            int r5 = r0.b(r4)
            int r6 = r5 + 1
            r7 = 3
            int r8 = r0.b(r7)
            r9 = 17
            r0.k(r9)
            r9 = 1
            r10 = 0
            com.google.android.gms.internal.ads.aq r11 = Y(r0, r9, r8, r10)
            boolean r12 = r0.n()
            r13 = 0
            if (r9 == r12) goto L_0x003a
            r12 = r8
            goto L_0x003b
        L_0x003a:
            r12 = r13
        L_0x003b:
            if (r12 > r8) goto L_0x0049
            r0.o()
            r0.o()
            r0.o()
            int r12 = r12 + 1
            goto L_0x003b
        L_0x0049:
            int r12 = r0.b(r4)
            int r14 = r0.o()
            int r14 = r14 + r9
            com.google.android.gms.internal.ads.bv r15 = com.google.android.gms.internal.ads.Mu.r(r11)
            r41 = r4
            com.google.android.gms.internal.ads.Xi r4 = new com.google.android.gms.internal.ads.Xi
            int[] r7 = new int[r9]
            r4.<init>((com.google.android.gms.internal.ads.C0960bv) r15, (int[]) r7)
            r7 = 2
            if (r6 < r7) goto L_0x0066
            if (r14 < r7) goto L_0x0066
            r15 = r9
            goto L_0x0067
        L_0x0066:
            r15 = r13
        L_0x0067:
            if (r2 == 0) goto L_0x006d
            if (r3 == 0) goto L_0x006d
            r2 = r9
            goto L_0x006e
        L_0x006d:
            r2 = r13
        L_0x006e:
            int r3 = r12 + 1
            if (r15 == 0) goto L_0x0076
            if (r2 == 0) goto L_0x0076
            if (r3 >= r6) goto L_0x0079
        L_0x0076:
            r1 = r10
            goto L_0x0878
        L_0x0079:
            int[] r2 = new int[r7]
            r2[r9] = r3
            r2[r13] = r14
            java.lang.Class r15 = java.lang.Integer.TYPE
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r15, r2)
            int[][] r2 = (int[][]) r2
            r43 = r9
            int[] r9 = new int[r14]
            int[] r7 = new int[r14]
            r17 = r2[r13]
            r17[r13] = r13
            r9[r13] = r43
            r7[r13] = r13
            r13 = r43
        L_0x0097:
            if (r13 >= r14) goto L_0x00b7
            r10 = 0
            r19 = 0
        L_0x009c:
            if (r10 > r12) goto L_0x00b3
            boolean r20 = r0.n()
            if (r20 == 0) goto L_0x00ae
            r20 = r2[r13]
            int r21 = r19 + 1
            r20[r19] = r10
            r7[r13] = r10
            r19 = r21
        L_0x00ae:
            r9[r13] = r19
            int r10 = r10 + 1
            goto L_0x009c
        L_0x00b3:
            int r13 = r13 + 1
            r10 = 0
            goto L_0x0097
        L_0x00b7:
            boolean r10 = r0.n()
            if (r10 == 0) goto L_0x016c
            r10 = 64
            r0.k(r10)
            boolean r10 = r0.n()
            if (r10 == 0) goto L_0x00cb
            r0.o()
        L_0x00cb:
            int r10 = r0.o()
            r1 = 0
        L_0x00d0:
            if (r1 >= r10) goto L_0x016c
            r0.o()
            if (r1 == 0) goto L_0x00e5
            boolean r20 = r0.n()
            if (r20 == 0) goto L_0x00de
            goto L_0x00e5
        L_0x00de:
            r20 = 0
            r21 = 0
        L_0x00e2:
            r22 = 0
            goto L_0x010c
        L_0x00e5:
            boolean r20 = r0.n()
            boolean r21 = r0.n()
            if (r20 != 0) goto L_0x00f1
            if (r21 == 0) goto L_0x00e2
        L_0x00f1:
            boolean r22 = r0.n()
            if (r22 == 0) goto L_0x00fc
            r13 = 19
            r0.k(r13)
        L_0x00fc:
            r13 = 8
            r0.k(r13)
            if (r22 == 0) goto L_0x0107
            r13 = 4
            r0.k(r13)
        L_0x0107:
            r13 = 15
            r0.k(r13)
        L_0x010c:
            r13 = 0
        L_0x010d:
            if (r13 > r8) goto L_0x0162
            boolean r24 = r0.n()
            if (r24 != 0) goto L_0x0128
            boolean r24 = r0.n()
            if (r24 == 0) goto L_0x011c
            goto L_0x0128
        L_0x011c:
            boolean r24 = r0.n()
            if (r24 == 0) goto L_0x012b
            r25 = r1
            r1 = 0
        L_0x0125:
            r24 = r2
            goto L_0x0134
        L_0x0128:
            r0.o()
        L_0x012b:
            int r24 = r0.o()
            r25 = r1
            r1 = r24
            goto L_0x0125
        L_0x0134:
            int r2 = r20 + r21
            r26 = r7
            r7 = 0
        L_0x0139:
            if (r7 >= r2) goto L_0x0159
            r27 = r2
            r2 = 0
        L_0x013e:
            if (r2 > r1) goto L_0x0154
            r0.o()
            r0.o()
            if (r22 == 0) goto L_0x014e
            r0.o()
            r0.o()
        L_0x014e:
            r0.i()
            int r2 = r2 + 1
            goto L_0x013e
        L_0x0154:
            int r7 = r7 + 1
            r2 = r27
            goto L_0x0139
        L_0x0159:
            int r13 = r13 + 1
            r2 = r24
            r1 = r25
            r7 = r26
            goto L_0x010d
        L_0x0162:
            r25 = r1
            r24 = r2
            r26 = r7
            int r1 = r25 + 1
            goto L_0x00d0
        L_0x016c:
            r24 = r2
            r26 = r7
            boolean r1 = r0.n()
            if (r1 != 0) goto L_0x017d
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r1 = 0
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x017d:
            int r1 = r0.f13978e
            if (r1 <= 0) goto L_0x0188
            r23 = 8
            int r13 = 8 - r1
            r0.k(r13)
        L_0x0188:
            r1 = 0
            com.google.android.gms.internal.ads.aq r2 = Y(r0, r1, r8, r11)
            boolean r1 = r0.n()
            r7 = 16
            boolean[] r10 = new boolean[r7]
            r20 = r1
            r1 = 0
            r13 = 0
        L_0x0199:
            if (r13 >= r7) goto L_0x01a8
            boolean r21 = r0.n()
            r10[r13] = r21
            if (r21 == 0) goto L_0x01a5
            int r1 = r1 + 1
        L_0x01a5:
            int r13 = r13 + 1
            goto L_0x0199
        L_0x01a8:
            if (r1 == 0) goto L_0x01ae
            boolean r13 = r10[r43]
            if (r13 != 0) goto L_0x01b1
        L_0x01ae:
            r1 = 0
            goto L_0x0872
        L_0x01b1:
            int r13 = r1 + 1
            int[] r7 = new int[r1]
            r22 = r7
            r25 = r9
            r7 = 0
        L_0x01ba:
            int r9 = r1 - r20
            if (r7 >= r9) goto L_0x01c8
            r9 = 3
            int r27 = r0.b(r9)
            r22[r7] = r27
            int r7 = r7 + 1
            goto L_0x01ba
        L_0x01c8:
            int[] r7 = new int[r13]
            if (r20 == 0) goto L_0x01e5
            r9 = r43
        L_0x01ce:
            if (r9 >= r1) goto L_0x01e3
            r13 = 0
        L_0x01d1:
            if (r13 >= r9) goto L_0x01e0
            r27 = r7[r9]
            r28 = r22[r13]
            int r28 = r28 + 1
            int r28 = r28 + r27
            r7[r9] = r28
            int r13 = r13 + 1
            goto L_0x01d1
        L_0x01e0:
            int r9 = r9 + 1
            goto L_0x01ce
        L_0x01e3:
            r7[r1] = r41
        L_0x01e5:
            r9 = 2
            int[] r13 = new int[r9]
            r13[r43] = r1
            r17 = 0
            r13[r17] = r6
            java.lang.Object r9 = java.lang.reflect.Array.newInstance(r15, r13)
            int[][] r9 = (int[][]) r9
            int[] r13 = new int[r6]
            r13[r17] = r17
            boolean r15 = r0.n()
            r27 = r7
            r28 = r9
            r7 = r43
        L_0x0202:
            if (r7 >= r6) goto L_0x0253
            if (r15 == 0) goto L_0x0211
            r29 = -1
            r9 = r41
            int r30 = r0.b(r9)
            r13[r7] = r30
            goto L_0x0217
        L_0x0211:
            r29 = -1
            r9 = r41
            r13[r7] = r7
        L_0x0217:
            if (r20 != 0) goto L_0x0232
            r9 = 0
        L_0x021a:
            if (r9 >= r1) goto L_0x022f
            r29 = r28[r7]
            r30 = r22[r9]
            r31 = r7
            int r7 = r30 + 1
            int r7 = r0.b(r7)
            r29[r9] = r7
            int r9 = r9 + 1
            r7 = r31
            goto L_0x021a
        L_0x022f:
            r31 = r7
            goto L_0x024e
        L_0x0232:
            r31 = r7
            r7 = 0
        L_0x0235:
            if (r7 >= r1) goto L_0x024e
            r9 = r28[r31]
            r30 = r13[r31]
            int r32 = r7 + 1
            r33 = r27[r32]
            int r33 = r43 << r33
            int r33 = r33 + -1
            r30 = r30 & r33
            r33 = r27[r7]
            int r30 = r30 >> r33
            r9[r7] = r30
            r7 = r32
            goto L_0x0235
        L_0x024e:
            int r7 = r31 + 1
            r41 = 6
            goto L_0x0202
        L_0x0253:
            r29 = -1
            int[] r1 = new int[r3]
            r7 = r43
            r9 = 0
        L_0x025a:
            if (r9 >= r6) goto L_0x02a1
            r15 = r13[r9]
            r1[r15] = r29
            r22 = r1
            r15 = 0
            r20 = 0
        L_0x0265:
            r1 = 16
            if (r15 >= r1) goto L_0x0283
            boolean r1 = r10[r15]
            if (r1 == 0) goto L_0x027d
            r1 = r43
            if (r15 != r1) goto L_0x027a
            r15 = r13[r9]
            r27 = r28[r9]
            r27 = r27[r20]
            r22[r15] = r27
            r15 = r1
        L_0x027a:
            int r20 = r20 + 1
            goto L_0x027f
        L_0x027d:
            r1 = r43
        L_0x027f:
            int r15 = r15 + r1
            r43 = r1
            goto L_0x0265
        L_0x0283:
            if (r9 <= 0) goto L_0x029a
            r1 = 0
        L_0x0286:
            if (r1 >= r9) goto L_0x0298
            r15 = r13[r9]
            r15 = r22[r15]
            r20 = r13[r1]
            r27 = r1
            r1 = r22[r20]
            if (r15 != r1) goto L_0x0295
            goto L_0x029a
        L_0x0295:
            int r1 = r27 + 1
            goto L_0x0286
        L_0x0298:
            int r7 = r7 + 1
        L_0x029a:
            int r9 = r9 + 1
            r1 = r22
            r43 = 1
            goto L_0x025a
        L_0x02a1:
            r22 = r1
            r1 = 4
            int r9 = r0.b(r1)
            r1 = 2
            if (r7 < r1) goto L_0x086b
            if (r9 != 0) goto L_0x02af
            goto L_0x086b
        L_0x02af:
            int[] r1 = new int[r7]
            r10 = 0
        L_0x02b2:
            if (r10 >= r7) goto L_0x02bd
            int r15 = r0.b(r9)
            r1[r10] = r15
            int r10 = r10 + 1
            goto L_0x02b2
        L_0x02bd:
            int[] r9 = new int[r3]
            r10 = 0
        L_0x02c0:
            if (r10 >= r6) goto L_0x02cd
            r15 = r13[r10]
            int r15 = java.lang.Math.min(r15, r12)
            r9[r15] = r10
            int r10 = r10 + 1
            goto L_0x02c0
        L_0x02cd:
            java.lang.String r10 = "initialCapacity"
            r15 = 4
            com.google.android.gms.internal.ads.I7.j(r15, r10)
            r20 = r1
            java.lang.Object[] r1 = new java.lang.Object[r15]
            r41 = r7
            r7 = 0
            r15 = 0
        L_0x02db:
            if (r15 > r12) goto L_0x0315
            r27 = r9
            r9 = r22[r15]
            r28 = r13
            int r13 = r41 + -1
            int r9 = java.lang.Math.min(r9, r13)
            if (r9 < 0) goto L_0x02ee
            r9 = r20[r9]
            goto L_0x02f0
        L_0x02ee:
            r9 = r29
        L_0x02f0:
            com.google.android.gms.internal.ads.Kp r13 = new com.google.android.gms.internal.ads.Kp
            r30 = r15
            r15 = r27[r30]
            r13.<init>(r15, r9)
            int r9 = r1.length
            int r15 = r7 + 1
            r31 = r13
            int r13 = com.google.android.gms.internal.ads.Gu.d(r9, r15)
            if (r13 > r9) goto L_0x0305
            goto L_0x0309
        L_0x0305:
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r13)
        L_0x0309:
            r1[r7] = r31
            int r7 = r30 + 1
            r9 = r15
            r15 = r7
            r7 = r9
            r9 = r27
            r13 = r28
            goto L_0x02db
        L_0x0315:
            r28 = r13
            com.google.android.gms.internal.ads.bv r1 = com.google.android.gms.internal.ads.Mu.n(r7, r1)
            r7 = 0
            java.lang.Object r9 = r1.get(r7)
            com.google.android.gms.internal.ads.Kp r9 = (com.google.android.gms.internal.ads.Kp) r9
            int r7 = r9.f10593b
            r9 = r29
            if (r7 != r9) goto L_0x032f
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r1 = 0
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x032f:
            r7 = 1
        L_0x0330:
            if (r7 > r12) goto L_0x0340
            java.lang.Object r13 = r1.get(r7)
            com.google.android.gms.internal.ads.Kp r13 = (com.google.android.gms.internal.ads.Kp) r13
            int r13 = r13.f10593b
            if (r13 == r9) goto L_0x033d
            goto L_0x0341
        L_0x033d:
            int r7 = r7 + 1
            goto L_0x0330
        L_0x0340:
            r7 = r9
        L_0x0341:
            if (r7 != r9) goto L_0x034a
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r1 = 0
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x034a:
            r9 = 2
            int[] r12 = new int[r9]
            r13 = 1
            r12[r13] = r6
            r17 = 0
            r12[r17] = r6
            java.lang.Class r15 = java.lang.Boolean.TYPE
            java.lang.Object r12 = java.lang.reflect.Array.newInstance(r15, r12)
            boolean[][] r12 = (boolean[][]) r12
            r43 = r13
            int[] r13 = new int[r9]
            r13[r43] = r6
            r13[r17] = r6
            java.lang.Object r9 = java.lang.reflect.Array.newInstance(r15, r13)
            boolean[][] r9 = (boolean[][]) r9
            r13 = 1
        L_0x036b:
            if (r13 >= r6) goto L_0x0386
            r41 = r9
            r9 = 0
        L_0x0370:
            if (r9 >= r13) goto L_0x0381
            r20 = r12[r13]
            r22 = r41[r13]
            boolean r27 = r0.n()
            r22[r9] = r27
            r20[r9] = r27
            int r9 = r9 + 1
            goto L_0x0370
        L_0x0381:
            int r13 = r13 + 1
            r9 = r41
            goto L_0x036b
        L_0x0386:
            r41 = r9
            r9 = 1
        L_0x0389:
            if (r9 >= r6) goto L_0x03b1
            r13 = 0
        L_0x038c:
            if (r13 >= r5) goto L_0x03ac
            r20 = r12
            r12 = 0
        L_0x0391:
            if (r12 >= r9) goto L_0x03a7
            r22 = r41[r9]
            boolean r27 = r22[r12]
            if (r27 == 0) goto L_0x03a4
            r27 = r41[r12]
            boolean r27 = r27[r13]
            if (r27 == 0) goto L_0x03a4
            r27 = 1
            r22[r13] = r27
            goto L_0x03a7
        L_0x03a4:
            int r12 = r12 + 1
            goto L_0x0391
        L_0x03a7:
            int r13 = r13 + 1
            r12 = r20
            goto L_0x038c
        L_0x03ac:
            r20 = r12
            int r9 = r9 + 1
            goto L_0x0389
        L_0x03b1:
            r20 = r12
            int[] r9 = new int[r3]
            r12 = 0
        L_0x03b6:
            if (r12 >= r6) goto L_0x03cd
            r13 = 0
            r22 = 0
        L_0x03bb:
            if (r13 >= r12) goto L_0x03c6
            r27 = r20[r12]
            boolean r27 = r27[r13]
            int r22 = r22 + r27
            int r13 = r13 + 1
            goto L_0x03bb
        L_0x03c6:
            r13 = r28[r12]
            r9[r13] = r22
            int r12 = r12 + 1
            goto L_0x03b6
        L_0x03cd:
            r12 = 0
            r13 = 0
        L_0x03cf:
            if (r12 >= r6) goto L_0x03dc
            r22 = r28[r12]
            r22 = r9[r22]
            if (r22 != 0) goto L_0x03d9
            int r13 = r13 + 1
        L_0x03d9:
            int r12 = r12 + 1
            goto L_0x03cf
        L_0x03dc:
            r12 = 1
            if (r13 <= r12) goto L_0x03e6
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r1 = 0
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x03e6:
            int[] r12 = new int[r6]
            int[] r13 = new int[r14]
            boolean r22 = r0.n()
            if (r22 == 0) goto L_0x0403
            r22 = r9
            r9 = 0
        L_0x03f3:
            if (r9 >= r6) goto L_0x0401
            r27 = r9
            r9 = 3
            int r29 = r0.b(r9)
            r12[r27] = r29
            int r9 = r27 + 1
            goto L_0x03f3
        L_0x0401:
            r9 = 0
            goto L_0x040a
        L_0x0403:
            r22 = r9
            r9 = 0
            java.util.Arrays.fill(r12, r9, r6, r8)
            goto L_0x0401
        L_0x040a:
            if (r9 >= r14) goto L_0x0438
            r27 = r9
            r29 = r12
            r30 = r13
            r9 = 0
            r12 = 0
        L_0x0414:
            r13 = r25[r27]
            if (r9 >= r13) goto L_0x042d
            r13 = r24[r27]
            r13 = r13[r9]
            java.lang.Object r13 = r1.get(r13)
            com.google.android.gms.internal.ads.Kp r13 = (com.google.android.gms.internal.ads.Kp) r13
            int r13 = r13.f10592a
            r13 = r29[r13]
            int r12 = java.lang.Math.max(r12, r13)
            int r9 = r9 + 1
            goto L_0x0414
        L_0x042d:
            int r12 = r12 + 1
            r30[r27] = r12
            int r9 = r27 + 1
            r12 = r29
            r13 = r30
            goto L_0x040a
        L_0x0438:
            r30 = r13
            boolean r9 = r0.n()
            if (r9 == 0) goto L_0x045e
            r9 = 0
        L_0x0441:
            if (r9 >= r5) goto L_0x045e
            int r12 = r9 + 1
            r13 = r12
        L_0x0446:
            if (r13 >= r6) goto L_0x045c
            r27 = r20[r13]
            boolean r27 = r27[r9]
            if (r27 == 0) goto L_0x0455
            r27 = r5
            r5 = 3
            r0.k(r5)
            goto L_0x0457
        L_0x0455:
            r27 = r5
        L_0x0457:
            int r13 = r13 + 1
            r5 = r27
            goto L_0x0446
        L_0x045c:
            r9 = r12
            goto L_0x0441
        L_0x045e:
            r0.i()
            int r5 = r0.o()
            r13 = 1
            int r5 = r5 + r13
            com.google.android.gms.internal.ads.Ju r9 = new com.google.android.gms.internal.ads.Ju
            r12 = 4
            r9.<init>(r12)
            r9.a(r11)
            if (r5 <= r13) goto L_0x0486
            r9.a(r2)
            r11 = 2
        L_0x0476:
            if (r11 >= r5) goto L_0x0486
            boolean r12 = r0.n()
            com.google.android.gms.internal.ads.aq r2 = Y(r0, r12, r8, r2)
            r9.a(r2)
            int r11 = r11 + 1
            goto L_0x0476
        L_0x0486:
            com.google.android.gms.internal.ads.bv r2 = r9.f()
            int r8 = r0.o()
            int r8 = r8 + r14
            if (r8 <= r14) goto L_0x0498
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r1 = 0
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x0498:
            r9 = 2
            int r11 = r0.b(r9)
            int[] r12 = new int[r9]
            r13 = 1
            r12[r13] = r3
            r9 = 0
            r12[r9] = r8
            java.lang.Object r12 = java.lang.reflect.Array.newInstance(r15, r12)
            boolean[][] r12 = (boolean[][]) r12
            int[] r13 = new int[r8]
            r17 = r9
            int[] r9 = new int[r8]
            r27 = r9
            r9 = r17
        L_0x04b5:
            if (r9 >= r14) goto L_0x050b
            r13[r9] = r17
            r29 = r9
            r9 = r26[r29]
            r27[r29] = r9
            if (r11 != 0) goto L_0x04d8
            r9 = r12[r29]
            r31 = r12
            r12 = r25[r29]
            r33 = r2
            r32 = r13
            r2 = r17
            r13 = 1
            java.util.Arrays.fill(r9, r2, r12, r13)
            r2 = r25[r29]
            r32[r29] = r2
        L_0x04d5:
            r17 = 0
            goto L_0x0502
        L_0x04d8:
            r33 = r2
            r31 = r12
            r32 = r13
            r13 = 1
            if (r11 != r13) goto L_0x04fa
            r2 = 0
        L_0x04e2:
            r12 = r25[r29]
            if (r2 >= r12) goto L_0x04f6
            r12 = r31[r29]
            r13 = r24[r29]
            r13 = r13[r2]
            if (r13 != r9) goto L_0x04f0
            r13 = 1
            goto L_0x04f1
        L_0x04f0:
            r13 = 0
        L_0x04f1:
            r12[r2] = r13
            int r2 = r2 + 1
            goto L_0x04e2
        L_0x04f6:
            r13 = 1
            r32[r29] = r13
            goto L_0x04d5
        L_0x04fa:
            r17 = 0
            r2 = r31[r17]
            r2[r17] = r13
            r32[r17] = r13
        L_0x0502:
            int r9 = r29 + 1
            r12 = r31
            r13 = r32
            r2 = r33
            goto L_0x04b5
        L_0x050b:
            r33 = r2
            r31 = r12
            r32 = r13
            r13 = 1
            int[] r2 = new int[r3]
            r9 = 2
            int[] r12 = new int[r9]
            r12[r13] = r3
            r12[r17] = r8
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r15, r12)
            boolean[][] r3 = (boolean[][]) r3
            r12 = 1
            r13 = 0
        L_0x0523:
            if (r12 >= r8) goto L_0x0608
            if (r11 != r9) goto L_0x0549
            r9 = 0
        L_0x0528:
            r15 = r25[r12]
            if (r9 >= r15) goto L_0x0549
            r15 = r31[r12]
            boolean r26 = r0.n()
            r15[r9] = r26
            r15 = r32[r12]
            r26 = r31[r12]
            boolean r26 = r26[r9]
            int r15 = r15 + r26
            r32[r12] = r15
            if (r26 == 0) goto L_0x0546
            r15 = r24[r12]
            r15 = r15[r9]
            r27[r12] = r15
        L_0x0546:
            int r9 = r9 + 1
            goto L_0x0528
        L_0x0549:
            if (r13 != 0) goto L_0x0573
            r9 = r24[r12]
            r17 = 0
            r9 = r9[r17]
            if (r9 != 0) goto L_0x0570
            r9 = r31[r12]
            boolean r9 = r9[r17]
            if (r9 == 0) goto L_0x0570
            r13 = r17
            r9 = 1
        L_0x055c:
            r15 = r25[r12]
            if (r9 >= r15) goto L_0x0575
            r15 = r24[r12]
            r15 = r15[r9]
            if (r15 != r7) goto L_0x056d
            r15 = r31[r12]
            boolean r15 = r15[r7]
            if (r15 == 0) goto L_0x056d
            r13 = r12
        L_0x056d:
            int r9 = r9 + 1
            goto L_0x055c
        L_0x0570:
            r13 = r17
            goto L_0x0575
        L_0x0573:
            r17 = 0
        L_0x0575:
            r9 = r17
        L_0x0577:
            r15 = r25[r12]
            if (r9 >= r15) goto L_0x05eb
            r15 = 1
            if (r5 <= r15) goto L_0x05de
            r15 = r3[r12]
            r26 = r31[r12]
            boolean r26 = r26[r9]
            r15[r9] = r26
            r15 = r2
            r26 = r3
            double r2 = (double) r5
            java.math.RoundingMode r29 = java.math.RoundingMode.CEILING
            int r2 = com.google.android.gms.internal.ads.C2013zv.a(r2)
            r3 = r26[r12]
            boolean r3 = r3[r9]
            if (r3 != 0) goto L_0x05c7
            r3 = r24[r12]
            r3 = r3[r9]
            java.lang.Object r3 = r1.get(r3)
            com.google.android.gms.internal.ads.Kp r3 = (com.google.android.gms.internal.ads.Kp) r3
            r29 = r5
            r5 = r17
        L_0x05a4:
            if (r5 >= r9) goto L_0x05c9
            r34 = r24[r12]
            r35 = r5
            r5 = r34[r35]
            java.lang.Object r5 = r1.get(r5)
            com.google.android.gms.internal.ads.Kp r5 = (com.google.android.gms.internal.ads.Kp) r5
            int r5 = r5.f10592a
            r34 = r5
            int r5 = r3.f10592a
            r5 = r41[r5]
            boolean r5 = r5[r34]
            if (r5 == 0) goto L_0x05c4
            r3 = r26[r12]
            r5 = 1
            r3[r9] = r5
            goto L_0x05c9
        L_0x05c4:
            int r5 = r35 + 1
            goto L_0x05a4
        L_0x05c7:
            r29 = r5
        L_0x05c9:
            r3 = r26[r12]
            boolean r3 = r3[r9]
            if (r3 == 0) goto L_0x05e3
            if (r13 <= 0) goto L_0x05da
            if (r12 != r13) goto L_0x05da
            int r2 = r0.b(r2)
            r15[r9] = r2
            goto L_0x05e3
        L_0x05da:
            r0.k(r2)
            goto L_0x05e3
        L_0x05de:
            r15 = r2
            r26 = r3
            r29 = r5
        L_0x05e3:
            int r9 = r9 + 1
            r2 = r15
            r3 = r26
            r5 = r29
            goto L_0x0577
        L_0x05eb:
            r15 = r2
            r26 = r3
            r29 = r5
            r2 = r32[r12]
            r5 = 1
            if (r2 != r5) goto L_0x05fe
            r2 = r27[r12]
            r2 = r22[r2]
            if (r2 <= 0) goto L_0x05fe
            r0.i()
        L_0x05fe:
            int r12 = r12 + 1
            r2 = r15
            r3 = r26
            r5 = r29
            r9 = 2
            goto L_0x0523
        L_0x0608:
            r15 = r2
            r26 = r3
            r17 = 0
            if (r13 != 0) goto L_0x0616
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r1 = 0
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x0616:
            int r2 = r0.o()
            int r3 = r2 + 1
            java.lang.String r4 = "expectedSize"
            com.google.android.gms.internal.ads.I7.j(r3, r4)
            com.google.android.gms.internal.ads.I7.j(r3, r10)
            java.lang.Object[] r5 = new java.lang.Object[r3]
            int[] r7 = new int[r6]
            r12 = r5
            r5 = r17
            r9 = r5
            r11 = r9
        L_0x062d:
            if (r5 >= r3) goto L_0x06c6
            r13 = 16
            int r21 = r0.b(r13)
            int r24 = r0.b(r13)
            boolean r27 = r0.n()
            if (r27 == 0) goto L_0x065a
            r29 = r5
            r13 = 2
            int r5 = r0.b(r13)
            r13 = 3
            if (r5 != r13) goto L_0x064c
            r0.i()
        L_0x064c:
            r13 = 4
            int r31 = r0.b(r13)
            int r32 = r0.b(r13)
            r36 = r31
            r37 = r32
            goto L_0x0662
        L_0x065a:
            r29 = r5
            r5 = r17
            r36 = r5
            r37 = r36
        L_0x0662:
            boolean r13 = r0.n()
            if (r13 == 0) goto L_0x0699
            int r13 = r0.o()
            int r31 = r0.o()
            int r32 = r0.o()
            int r34 = r0.o()
            r41 = r11
            r11 = 1
            if (r5 == r11) goto L_0x0680
            r11 = 2
            if (r5 != r11) goto L_0x0682
        L_0x0680:
            r11 = 2
            goto L_0x0683
        L_0x0682:
            r11 = 1
        L_0x0683:
            int r13 = r13 + r31
            int r13 = r13 * r11
            int r21 = r21 - r13
            r13 = 1
            if (r5 != r13) goto L_0x068d
            r11 = 2
            goto L_0x068e
        L_0x068d:
            r11 = 1
        L_0x068e:
            int r32 = r32 + r34
            int r32 = r32 * r11
            int r24 = r24 - r32
        L_0x0694:
            r38 = r21
            r39 = r24
            goto L_0x069c
        L_0x0699:
            r41 = r11
            goto L_0x0694
        L_0x069c:
            com.google.android.gms.internal.ads.pq r34 = new com.google.android.gms.internal.ads.pq
            r35 = r5
            r34.<init>(r35, r36, r37, r38, r39)
            int r5 = r12.length
            int r11 = r9 + 1
            int r11 = com.google.android.gms.internal.ads.Gu.d(r5, r11)
            if (r11 > r5) goto L_0x06b2
            if (r41 == 0) goto L_0x06af
            goto L_0x06b2
        L_0x06af:
            r11 = r41
            goto L_0x06b9
        L_0x06b2:
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r12, r11)
            r12 = r5
            r11 = r17
        L_0x06b9:
            int r5 = r9 + 1
            r12[r9] = r34
            int r9 = r29 + 1
            r40 = r9
            r9 = r5
            r5 = r40
            goto L_0x062d
        L_0x06c6:
            r13 = 1
            if (r3 <= r13) goto L_0x06e2
            boolean r5 = r0.n()
            if (r5 == 0) goto L_0x06e2
            double r2 = (double) r3
            java.math.RoundingMode r5 = java.math.RoundingMode.CEILING
            int r2 = com.google.android.gms.internal.ads.C2013zv.a(r2)
            r3 = 1
        L_0x06d7:
            if (r3 >= r6) goto L_0x06ee
            int r5 = r0.b(r2)
            r7[r3] = r5
            int r3 = r3 + 1
            goto L_0x06d7
        L_0x06e2:
            r3 = 1
        L_0x06e3:
            if (r3 >= r6) goto L_0x06ee
            int r5 = java.lang.Math.min(r3, r2)
            r7[r3] = r5
            int r3 = r3 + 1
            goto L_0x06e3
        L_0x06ee:
            com.google.android.gms.internal.ads.Cq r2 = new com.google.android.gms.internal.ads.Cq
            com.google.android.gms.internal.ads.bv r3 = com.google.android.gms.internal.ads.Mu.n(r9, r12)
            r5 = 0
            r2.<init>(r3, r7, r5)
            r9 = 2
            r0.k(r9)
            r3 = 1
        L_0x06fd:
            if (r3 >= r6) goto L_0x070b
            r5 = r28[r3]
            r5 = r22[r5]
            if (r5 != 0) goto L_0x0708
            r0.i()
        L_0x0708:
            int r3 = r3 + 1
            goto L_0x06fd
        L_0x070b:
            r3 = 1
        L_0x070c:
            if (r3 >= r8) goto L_0x0747
            boolean r5 = r0.n()
            r7 = r17
        L_0x0714:
            r9 = r30[r3]
            if (r7 >= r9) goto L_0x0744
            if (r7 <= 0) goto L_0x0721
            if (r5 == 0) goto L_0x0721
            boolean r9 = r0.n()
            goto L_0x0727
        L_0x0721:
            if (r7 != 0) goto L_0x0725
            r9 = 1
            goto L_0x0727
        L_0x0725:
            r9 = r17
        L_0x0727:
            if (r9 == 0) goto L_0x0741
            r9 = r17
        L_0x072b:
            r11 = r25[r3]
            if (r9 >= r11) goto L_0x073b
            r11 = r26[r3]
            boolean r11 = r11[r9]
            if (r11 == 0) goto L_0x0738
            r0.o()
        L_0x0738:
            int r9 = r9 + 1
            goto L_0x072b
        L_0x073b:
            r0.o()
            r0.o()
        L_0x0741:
            int r7 = r7 + 1
            goto L_0x0714
        L_0x0744:
            int r3 = r3 + 1
            goto L_0x070c
        L_0x0747:
            int r3 = r0.o()
            r16 = 2
            int r3 = r3 + 2
            boolean r5 = r0.n()
            if (r5 == 0) goto L_0x0759
            r0.k(r3)
            goto L_0x076f
        L_0x0759:
            r5 = 1
        L_0x075a:
            if (r5 >= r6) goto L_0x076f
            r7 = r17
        L_0x075e:
            if (r7 >= r5) goto L_0x076c
            r8 = r20[r5]
            boolean r8 = r8[r7]
            if (r8 == 0) goto L_0x0769
            r0.k(r3)
        L_0x0769:
            int r7 = r7 + 1
            goto L_0x075e
        L_0x076c:
            int r5 = r5 + 1
            goto L_0x075a
        L_0x076f:
            int r3 = r0.o()
            r5 = 1
        L_0x0774:
            if (r5 > r3) goto L_0x077e
            r13 = 8
            r0.k(r13)
            int r5 = r5 + 1
            goto L_0x0774
        L_0x077e:
            r13 = 8
            boolean r3 = r0.n()
            if (r3 == 0) goto L_0x085d
            int r3 = r0.f13978e
            if (r3 <= 0) goto L_0x078f
            int r3 = 8 - r3
            r0.k(r3)
        L_0x078f:
            boolean r3 = r0.n()
            if (r3 != 0) goto L_0x079b
            boolean r3 = r0.n()
            if (r3 == 0) goto L_0x079e
        L_0x079b:
            r0.i()
        L_0x079e:
            boolean r3 = r0.n()
            boolean r5 = r0.n()
            if (r3 != 0) goto L_0x07aa
            if (r5 == 0) goto L_0x07da
        L_0x07aa:
            r7 = r17
        L_0x07ac:
            if (r7 >= r14) goto L_0x07da
            r8 = r17
        L_0x07b0:
            r9 = r30[r7]
            if (r8 >= r9) goto L_0x07d7
            if (r3 == 0) goto L_0x07bb
            boolean r9 = r0.n()
            goto L_0x07bd
        L_0x07bb:
            r9 = r17
        L_0x07bd:
            if (r5 == 0) goto L_0x07c4
            boolean r11 = r0.n()
            goto L_0x07c6
        L_0x07c4:
            r11 = r17
        L_0x07c6:
            if (r9 == 0) goto L_0x07cd
            r9 = 32
            r0.k(r9)
        L_0x07cd:
            if (r11 == 0) goto L_0x07d4
            r9 = 18
            r0.k(r9)
        L_0x07d4:
            int r8 = r8 + 1
            goto L_0x07b0
        L_0x07d7:
            int r7 = r7 + 1
            goto L_0x07ac
        L_0x07da:
            boolean r3 = r0.n()
            if (r3 == 0) goto L_0x07e8
            r13 = 4
            int r5 = r0.b(r13)
            r13 = 1
            int r5 = r5 + r13
            goto L_0x07e9
        L_0x07e8:
            r5 = r6
        L_0x07e9:
            com.google.android.gms.internal.ads.I7.j(r5, r4)
            com.google.android.gms.internal.ads.I7.j(r5, r10)
            java.lang.Object[] r4 = new java.lang.Object[r5]
            int[] r7 = new int[r6]
            r10 = r4
            r4 = r17
            r8 = r4
            r9 = r8
        L_0x07f8:
            if (r4 >= r5) goto L_0x083e
            r13 = 3
            r0.k(r13)
            boolean r11 = r0.n()
            r12 = 1
            if (r12 == r11) goto L_0x080a
            r11 = r16
        L_0x0807:
            r12 = 8
            goto L_0x080c
        L_0x080a:
            r11 = 1
            goto L_0x0807
        L_0x080c:
            int r14 = r0.b(r12)
            int r14 = com.google.android.gms.internal.ads.SD.a(r14)
            int r18 = r0.b(r12)
            int r13 = com.google.android.gms.internal.ads.SD.b(r18)
            r0.k(r12)
            com.google.android.gms.internal.ads.gr r12 = new com.google.android.gms.internal.ads.gr
            r12.<init>(r14, r11, r13)
            int r11 = r10.length
            int r13 = r8 + 1
            int r13 = com.google.android.gms.internal.ads.Gu.d(r11, r13)
            if (r13 > r11) goto L_0x082f
            if (r9 == 0) goto L_0x0836
        L_0x082f:
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r10, r13)
            r10 = r9
            r9 = r17
        L_0x0836:
            int r11 = r8 + 1
            r10[r8] = r12
            int r4 = r4 + 1
            r8 = r11
            goto L_0x07f8
        L_0x083e:
            if (r3 == 0) goto L_0x0851
            r13 = 1
            if (r5 <= r13) goto L_0x0851
            r13 = r17
        L_0x0845:
            if (r13 >= r6) goto L_0x0851
            r12 = 4
            int r3 = r0.b(r12)
            r7[r13] = r3
            int r13 = r13 + 1
            goto L_0x0845
        L_0x0851:
            com.google.android.gms.internal.ads.Cq r0 = new com.google.android.gms.internal.ads.Cq
            com.google.android.gms.internal.ads.bv r3 = com.google.android.gms.internal.ads.Mu.n(r8, r10)
            r4 = 1
            r0.<init>(r3, r7, r4)
            r10 = r0
            goto L_0x085e
        L_0x085d:
            r10 = 0
        L_0x085e:
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            com.google.android.gms.internal.ads.Xi r3 = new com.google.android.gms.internal.ads.Xi
            r4 = r33
            r3.<init>((com.google.android.gms.internal.ads.C0960bv) r4, (int[]) r15)
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r3, (com.google.android.gms.internal.ads.Cq) r2, (com.google.android.gms.internal.ads.Cq) r10)
            return r0
        L_0x086b:
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r1 = 0
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x0872:
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        L_0x0878:
            com.google.android.gms.internal.ads.cd r0 = new com.google.android.gms.internal.ads.cd
            r0.<init>((com.google.android.gms.internal.ads.C0960bv) r1, (com.google.android.gms.internal.ads.Xi) r4, (com.google.android.gms.internal.ads.Cq) r1, (com.google.android.gms.internal.ads.Cq) r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ih.F(byte[], int, int):com.google.android.gms.internal.ads.cd");
    }

    public static ByteBuffer G(int i6, ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int position = byteBuffer.position();
        int i7 = i6 + position;
        if (i7 < position || i7 > limit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i7);
        try {
            ByteBuffer slice = byteBuffer.slice();
            slice.order(byteBuffer.order());
            byteBuffer.position(i7);
            return slice;
        } finally {
            byteBuffer.limit(limit);
        }
    }

    public static void H(C1054e0 e0Var) {
        int i6;
        int i7;
        int f6 = e0Var.f(2);
        int i8 = 6;
        if (f6 == 0) {
            e0Var.u(6);
            return;
        }
        int i9 = 5;
        int t4 = t(e0Var, 5, 8, 16) + 1;
        if (f6 == 1) {
            e0Var.u(t4 * 7);
        } else if (f6 == 2) {
            boolean w6 = e0Var.w();
            if (true != w6) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            if (true == w6) {
                i9 = 7;
            }
            if (true == w6) {
                i8 = 8;
            }
            int i10 = 0;
            while (i10 < t4) {
                if (e0Var.w()) {
                    e0Var.u(7);
                    i7 = 0;
                } else {
                    if (e0Var.f(2) == 3 && e0Var.f(i9) * i6 != 0) {
                        e0Var.t();
                    }
                    i7 = e0Var.f(i8) * i6;
                    if (!(i7 == 0 || i7 == 180)) {
                        e0Var.t();
                    }
                    e0Var.t();
                }
                if (!(i7 == 0 || i7 == 180 || !e0Var.w())) {
                    i10++;
                }
                i10++;
            }
        }
    }

    public static void I(String str, String str2) {
        synchronized (f10305S) {
            Log.i(str, f(str2, (Throwable) null));
        }
    }

    public static int J(int i6, int i7) {
        int i8;
        if (i6 < 0 || i6 >= 3 || i7 < 0 || (i8 = i7 >> 1) >= 19) {
            return -1;
        }
        int i9 = f10316c[i6];
        if (i9 == 44100) {
            int i10 = f10323g[i8] + (i7 & 1);
            return i10 + i10;
        }
        int i11 = f10322f[i8];
        if (i9 == 32000) {
            return i11 * 6;
        }
        return i11 * 4;
    }

    public static long K(ByteBuffer byteBuffer) {
        long E6 = E(byteBuffer) << 32;
        if (E6 >= 0) {
            return E(byteBuffer) + E6;
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    public static ByteBuffer L(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() >= 4) {
            int i6 = byteBuffer.getInt();
            if (i6 < 0) {
                throw new IllegalArgumentException("Negative length");
            } else if (i6 <= byteBuffer.remaining()) {
                return G(i6, byteBuffer);
            } else {
                throw new IOException(d.g(i6, byteBuffer.remaining(), "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: "));
            }
        } else {
            throw new IOException(C2477s.c(byteBuffer.remaining(), "Remaining buffer too short to contain length of length-prefixed field. Remaining: "));
        }
    }

    public static void M(String str, String str2) {
        synchronized (f10305S) {
            Log.w(str, f(str2, (Throwable) null));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0211  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0161  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.Pr N(byte[] r24, int r25, int r26) {
        /*
            com.google.android.gms.internal.ads.e0 r0 = new com.google.android.gms.internal.ads.e0
            r1 = r24
            r2 = r25
            r3 = r26
            r0.<init>(r1, r2, r3)
            r1 = 8
            int r2 = r0.b(r1)
            int r5 = r0.b(r1)
            int r6 = r0.b(r1)
            int r7 = r0.o()
            r4 = 1
            r8 = 86
            r9 = 44
            r10 = 122(0x7a, float:1.71E-43)
            r11 = 110(0x6e, float:1.54E-43)
            r12 = 100
            r13 = 244(0xf4, float:3.42E-43)
            r14 = 3
            if (r2 == r12) goto L_0x0051
            if (r2 == r11) goto L_0x0051
            if (r2 == r10) goto L_0x0051
            if (r2 == r13) goto L_0x0051
            if (r2 == r9) goto L_0x0051
            r15 = 83
            if (r2 == r15) goto L_0x0051
            if (r2 == r8) goto L_0x0051
            r15 = 118(0x76, float:1.65E-43)
            if (r2 == r15) goto L_0x0051
            r15 = 128(0x80, float:1.794E-43)
            if (r2 == r15) goto L_0x0051
            r15 = 138(0x8a, float:1.93E-43)
            if (r2 != r15) goto L_0x0049
            r2 = r15
            goto L_0x0051
        L_0x0049:
            r15 = r4
            r25 = 16
            r11 = 0
            r17 = 0
            goto L_0x00b1
        L_0x0051:
            int r15 = r0.o()
            if (r15 != r14) goto L_0x005e
            r0.n()
            r3 = r14
        L_0x005b:
            r25 = 16
            goto L_0x0060
        L_0x005e:
            r3 = r15
            goto L_0x005b
        L_0x0060:
            int r16 = r0.o()
            int r17 = r0.o()
            r0.i()
            boolean r18 = r0.n()
            if (r18 == 0) goto L_0x00af
            if (r3 == r14) goto L_0x0075
            r3 = r1
            goto L_0x0077
        L_0x0075:
            r3 = 12
        L_0x0077:
            r1 = 0
        L_0x0078:
            if (r1 >= r3) goto L_0x00af
            boolean r18 = r0.n()
            if (r18 == 0) goto L_0x00a6
            r13 = 6
            if (r1 >= r13) goto L_0x0086
            r13 = r25
            goto L_0x0088
        L_0x0086:
            r13 = 64
        L_0x0088:
            r10 = 0
            r19 = 8
            r20 = 8
        L_0x008d:
            if (r10 >= r13) goto L_0x00a6
            if (r19 == 0) goto L_0x009d
            int r19 = r0.c()
            int r11 = r19 + r20
            int r11 = r11 + 256
            int r11 = r11 % 256
            r19 = r11
        L_0x009d:
            if (r19 == 0) goto L_0x00a1
            r20 = r19
        L_0x00a1:
            int r10 = r10 + 1
            r11 = 110(0x6e, float:1.54E-43)
            goto L_0x008d
        L_0x00a6:
            int r1 = r1 + 1
            r10 = 122(0x7a, float:1.71E-43)
            r11 = 110(0x6e, float:1.54E-43)
            r13 = 244(0xf4, float:3.42E-43)
            goto L_0x0078
        L_0x00af:
            r11 = r16
        L_0x00b1:
            r0.o()
            int r1 = r0.o()
            if (r1 != 0) goto L_0x00be
            r0.o()
            goto L_0x00da
        L_0x00be:
            if (r1 != r4) goto L_0x00da
            r0.n()
            r0.c()
            r0.c()
            int r1 = r0.o()
            long r12 = (long) r1
            r1 = 0
        L_0x00cf:
            long r8 = (long) r1
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 >= 0) goto L_0x00da
            r0.o()
            int r1 = r1 + 1
            goto L_0x00cf
        L_0x00da:
            r0.o()
            r0.i()
            int r1 = r0.o()
            int r1 = r1 + r4
            int r8 = r0.o()
            int r8 = r8 + r4
            boolean r9 = r0.n()
            int r12 = 2 - r9
            if (r9 != 0) goto L_0x00f5
            r0.i()
        L_0x00f5:
            int r8 = r8 * r12
            r0.i()
            int r1 = r1 * 16
            int r8 = r8 * 16
            boolean r9 = r0.n()
            r13 = 2
            if (r9 == 0) goto L_0x0131
            int r9 = r0.o()
            int r19 = r0.o()
            int r20 = r0.o()
            int r21 = r0.o()
            if (r15 != 0) goto L_0x0119
            r22 = r4
            goto L_0x0126
        L_0x0119:
            if (r15 != r14) goto L_0x011e
            r22 = r4
            goto L_0x0120
        L_0x011e:
            r22 = r13
        L_0x0120:
            if (r15 != r4) goto L_0x0124
            r15 = r13
            goto L_0x0125
        L_0x0124:
            r15 = r4
        L_0x0125:
            int r12 = r12 * r15
        L_0x0126:
            int r9 = r9 + r19
            int r9 = r9 * r22
            int r1 = r1 - r9
            int r20 = r20 + r21
            int r20 = r20 * r12
            int r8 = r8 - r20
        L_0x0131:
            r9 = r8
            r8 = r1
            r1 = 44
            if (r2 == r1) goto L_0x014f
            r10 = 86
            if (r2 == r10) goto L_0x014f
            r3 = 100
            if (r2 == r3) goto L_0x014f
            r1 = 110(0x6e, float:1.54E-43)
            if (r2 == r1) goto L_0x014f
            r1 = 122(0x7a, float:1.71E-43)
            if (r2 == r1) goto L_0x014f
            r1 = 244(0xf4, float:3.42E-43)
            if (r2 != r1) goto L_0x014c
            goto L_0x0150
        L_0x014c:
            r15 = r25
            goto L_0x015a
        L_0x014f:
            r1 = r2
        L_0x0150:
            r2 = r5 & 16
            if (r2 == 0) goto L_0x0157
            r2 = r1
            r15 = 0
            goto L_0x015a
        L_0x0157:
            r15 = r25
            r2 = r1
        L_0x015a:
            boolean r1 = r0.n()
            r10 = -1
            if (r1 == 0) goto L_0x022e
            boolean r1 = r0.n()
            if (r1 == 0) goto L_0x0183
            r1 = 8
            int r12 = r0.b(r1)
            r1 = 255(0xff, float:3.57E-43)
            if (r12 != r1) goto L_0x0186
            r1 = r25
            int r12 = r0.b(r1)
            int r1 = r0.b(r1)
            if (r12 == 0) goto L_0x0183
            if (r1 == 0) goto L_0x0183
            float r3 = (float) r12
            float r1 = (float) r1
            float r3 = r3 / r1
            goto L_0x0197
        L_0x0183:
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0197
        L_0x0186:
            r1 = 17
            if (r12 >= r1) goto L_0x018f
            float[] r1 = f10313a0
            r3 = r1[r12]
            goto L_0x0197
        L_0x018f:
            java.lang.String r1 = "Unexpected aspect_ratio_idc value: "
            java.lang.String r3 = "NalUnitUtil"
            androidx.fragment.app.C0564w.o(r12, r1, r3)
            goto L_0x0183
        L_0x0197:
            boolean r1 = r0.n()
            if (r1 == 0) goto L_0x01a0
            r0.i()
        L_0x01a0:
            boolean r1 = r0.n()
            if (r1 == 0) goto L_0x01d6
            r0.k(r14)
            boolean r1 = r0.n()
            if (r4 == r1) goto L_0x01b0
            r4 = r13
        L_0x01b0:
            boolean r1 = r0.n()
            if (r1 == 0) goto L_0x01d2
            r1 = 8
            int r10 = r0.b(r1)
            int r12 = r0.b(r1)
            r0.k(r1)
            int r10 = com.google.android.gms.internal.ads.SD.a(r10)
            int r1 = com.google.android.gms.internal.ads.SD.b(r12)
            r23 = r4
            r4 = r1
            r1 = r10
            r10 = r23
            goto L_0x01d8
        L_0x01d2:
            r1 = r10
            r10 = r4
        L_0x01d4:
            r4 = r1
            goto L_0x01d8
        L_0x01d6:
            r1 = r10
            goto L_0x01d4
        L_0x01d8:
            boolean r12 = r0.n()
            if (r12 == 0) goto L_0x01e4
            r0.o()
            r0.o()
        L_0x01e4:
            boolean r12 = r0.n()
            if (r12 == 0) goto L_0x01ef
            r12 = 65
            r0.k(r12)
        L_0x01ef:
            boolean r12 = r0.n()
            if (r12 == 0) goto L_0x01f8
            Z(r0)
        L_0x01f8:
            boolean r13 = r0.n()
            if (r13 == 0) goto L_0x0201
            Z(r0)
        L_0x0201:
            if (r12 != 0) goto L_0x0205
            if (r13 == 0) goto L_0x0208
        L_0x0205:
            r0.i()
        L_0x0208:
            r0.i()
            boolean r12 = r0.n()
            if (r12 == 0) goto L_0x0227
            r0.i()
            r0.o()
            r0.o()
            r0.o()
            r0.o()
            int r15 = r0.o()
            r0.o()
        L_0x0227:
            r13 = r1
            r14 = r10
            r16 = r15
            r10 = r3
            r15 = r4
            goto L_0x0235
        L_0x022e:
            r13 = r10
            r14 = r13
            r16 = r15
            r15 = r14
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x0235:
            com.google.android.gms.internal.ads.Pr r3 = new com.google.android.gms.internal.ads.Pr
            r4 = r2
            r12 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ih.N(byte[], int, int):com.google.android.gms.internal.ads.Pr");
    }

    public static void O(int i6, byte[] bArr) {
        bArr[1] = (byte) (i6 & 255);
        bArr[2] = (byte) ((i6 >>> 8) & 255);
        bArr[3] = (byte) ((i6 >>> 16) & 255);
        bArr[4] = (byte) (i6 >> 24);
    }

    public static void P(String str, String str2, Throwable th) {
        synchronized (f10305S) {
            Log.w(str, f(str2, th));
        }
    }

    public static String Q(List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            byte[] bArr = (byte[]) list.get(i6);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                Ku ku = Mu.f10874s;
                I7.j(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i7 >= length2) {
                        break;
                    }
                    int e4 = e(bArr, i7, length2, zArr);
                    if (e4 != length2) {
                        Integer valueOf = Integer.valueOf(e4);
                        int length3 = objArr.length;
                        int i9 = i8 + 1;
                        int d6 = Gu.d(length3, i9);
                        if (d6 > length3) {
                            objArr = Arrays.copyOf(objArr, d6);
                        }
                        objArr[i8] = valueOf;
                        i8 = i9;
                    }
                    i7 = e4 + 3;
                }
                C0960bv n6 = Mu.n(i8, objArr);
                for (int i10 = 0; i10 < n6.f13575u; i10++) {
                    if (((Integer) n6.get(i10)).intValue() + 3 < length) {
                        C1054e0 e0Var = new C1054e0(bArr, ((Integer) n6.get(i10)).intValue() + 3, length);
                        C0920b X5 = X(e0Var);
                        if (X5.f13333a == 33 && X5.f13334b == 0) {
                            e0Var.k(4);
                            int b6 = e0Var.b(3);
                            e0Var.i();
                            C0910aq Y5 = Y(e0Var, true, b6, (C0910aq) null);
                            return C1254ii.c(Y5.f13311a, Y5.f13312b, Y5.f13313c, Y5.f13314d, Y5.f13315e, Y5.f13316f);
                        }
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static void R(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static byte[] S(ByteBuffer byteBuffer) {
        int i6 = byteBuffer.getInt();
        if (i6 < 0) {
            throw new IOException("Negative length");
        } else if (i6 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i6];
            byteBuffer.get(bArr);
            return bArr;
        } else {
            throw new IOException(d.g(i6, byteBuffer.remaining(), "Underflow while reading length-prefixed value. Length: ", ", available: "));
        }
    }

    public static boolean T(byte[] bArr, int i6, WG wg) {
        byte b6;
        if (Objects.equals(wg.f12553m, "video/avc")) {
            byte b7 = bArr[4];
            if (((b7 & 96) >> 5) == 0 && ((b6 = b7 & 31) == 1 || b6 == 9 || b6 == 14)) {
                return false;
            }
        } else if (Objects.equals(wg.f12553m, "video/hevc")) {
            C0920b X5 = X(new C1054e0(bArr, 4, i6 + 4));
            int i7 = X5.f13333a;
            if (i7 == 35) {
                return false;
            }
            if (i7 <= 14 && i7 % 2 == 0 && X5.f13335c == wg.f12534B - 1) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static X509Certificate[] U(ByteBuffer byteBuffer, HashMap hashMap, CertificateFactory certificateFactory) {
        String str;
        Pair pair;
        ByteBuffer L6 = L(byteBuffer);
        ByteBuffer L7 = L(byteBuffer);
        byte[] S5 = S(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        byte[] bArr2 = null;
        int i6 = -1;
        int i7 = 0;
        while (L7.hasRemaining()) {
            i7++;
            try {
                ByteBuffer L8 = L(L7);
                if (L8.remaining() >= 8) {
                    int i8 = L8.getInt();
                    arrayList.add(Integer.valueOf(i8));
                    if (!(i8 == 513 || i8 == 514 || i8 == 769)) {
                        switch (i8) {
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    if (i6 != -1) {
                        int r6 = r(i8);
                        int r7 = r(i6);
                        if (r6 != 1) {
                            if (r7 != 1) {
                            }
                        }
                    }
                    bArr2 = S(L8);
                    i6 = i8;
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e4) {
                e = e4;
                throw new SecurityException(C2477s.c(i7, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e6) {
                e = e6;
                throw new SecurityException(C2477s.c(i7, "Failed to parse signature record #"), e);
            }
        }
        if (i6 != -1) {
            if (i6 == 513 || i6 == 514) {
                str = "EC";
            } else if (i6 != 769) {
                switch (i6) {
                    case 257:
                    case 258:
                    case 259:
                    case 260:
                        str = "RSA";
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString((long) i6))));
                }
            } else {
                str = "DSA";
            }
            if (i6 == 513) {
                pair = Pair.create("SHA256withECDSA", (Object) null);
            } else if (i6 == 514) {
                pair = Pair.create("SHA512withECDSA", (Object) null);
            } else if (i6 != 769) {
                switch (i6) {
                    case 257:
                        pair = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                        break;
                    case 258:
                        pair = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                        break;
                    case 259:
                        pair = Pair.create("SHA256withRSA", (Object) null);
                        break;
                    case 260:
                        pair = Pair.create("SHA512withRSA", (Object) null);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString((long) i6))));
                }
            } else {
                pair = Pair.create("SHA256withDSA", (Object) null);
            }
            String str2 = (String) pair.first;
            AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pair.second;
            try {
                PublicKey generatePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(S5));
                Signature instance = Signature.getInstance(str2);
                instance.initVerify(generatePublic);
                if (algorithmParameterSpec != null) {
                    instance.setParameter(algorithmParameterSpec);
                }
                instance.update(L6);
                if (instance.verify(bArr2)) {
                    L6.clear();
                    ByteBuffer L9 = L(L6);
                    ArrayList arrayList2 = new ArrayList();
                    int i9 = 0;
                    while (L9.hasRemaining()) {
                        i9++;
                        try {
                            ByteBuffer L10 = L(L9);
                            if (L10.remaining() >= 8) {
                                int i10 = L10.getInt();
                                arrayList2.add(Integer.valueOf(i10));
                                if (i10 == i6) {
                                    bArr = S(L10);
                                }
                            } else {
                                throw new IOException("Record too short");
                            }
                        } catch (IOException e7) {
                            e = e7;
                            throw new IOException(C2477s.c(i9, "Failed to parse digest record #"), e);
                        } catch (BufferUnderflowException e8) {
                            e = e8;
                            throw new IOException(C2477s.c(i9, "Failed to parse digest record #"), e);
                        }
                    }
                    if (arrayList.equals(arrayList2)) {
                        int r8 = r(i6);
                        byte[] bArr3 = (byte[]) hashMap.put(Integer.valueOf(r8), bArr);
                        if (bArr3 == null || MessageDigest.isEqual(bArr3, bArr)) {
                            ByteBuffer L11 = L(L6);
                            ArrayList arrayList3 = new ArrayList();
                            int i11 = 0;
                            while (L11.hasRemaining()) {
                                i11++;
                                byte[] S6 = S(L11);
                                try {
                                    arrayList3.add(new C1539p3((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(S6)), S6));
                                } catch (CertificateException e9) {
                                    throw new SecurityException(C2477s.c(i11, "Failed to decode certificate #"), e9);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                throw new SecurityException("No certificates listed");
                            } else if (Arrays.equals(S5, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                            } else {
                                throw new SecurityException("Public key mismatch between certificate and signature record");
                            }
                        } else {
                            throw new SecurityException(z(r8).concat(" contents digest does not match the digest specified by a preceding signer"));
                        }
                    } else {
                        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                    }
                } else {
                    throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
                }
            } catch (NoSuchAlgorithmException e10) {
                e = e10;
                throw new SecurityException(d.k("Failed to verify ", str2, " signature"), e);
            } catch (InvalidKeySpecException e11) {
                e = e11;
                throw new SecurityException(d.k("Failed to verify ", str2, " signature"), e);
            } catch (InvalidKeyException e12) {
                e = e12;
                throw new SecurityException(d.k("Failed to verify ", str2, " signature"), e);
            } catch (InvalidAlgorithmParameterException e13) {
                e = e13;
                throw new SecurityException(d.k("Failed to verify ", str2, " signature"), e);
            } catch (SignatureException e14) {
                e = e14;
                throw new SecurityException(d.k("Failed to verify ", str2, " signature"), e);
            }
        } else if (i7 == 0) {
            throw new SecurityException("No signatures found");
        } else {
            throw new SecurityException("No supported signatures found");
        }
    }

    public static byte[][] V(int[] iArr, C1407m3[] m3VarArr) {
        long j5;
        int i6;
        int length;
        char c2;
        int[] iArr2 = iArr;
        int i7 = 0;
        long j6 = 0;
        while (true) {
            j5 = 1048576;
            if (i7 >= 3) {
                break;
            }
            j6 += (m3VarArr[i7].a() + 1048575) / 1048576;
            i7++;
        }
        if (j6 < 2097151) {
            byte[][] bArr = new byte[iArr2.length][];
            int i8 = 0;
            while (true) {
                length = iArr2.length;
                c2 = 5;
                if (i8 >= length) {
                    break;
                }
                int i9 = (int) j6;
                byte[] bArr2 = new byte[((q(iArr2[i8]) * i9) + 5)];
                bArr2[0] = 90;
                O(i9, bArr2);
                bArr[i8] = bArr2;
                i8++;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = -91;
            MessageDigest[] messageDigestArr = new MessageDigest[length];
            int i10 = 0;
            while (i10 < iArr2.length) {
                String z3 = z(iArr2[i10]);
                try {
                    messageDigestArr[i10] = MessageDigest.getInstance(z3);
                    i10++;
                } catch (NoSuchAlgorithmException e4) {
                    throw new RuntimeException(z3.concat(" digest not supported"), e4);
                }
            }
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (i6 = 3; i11 < i6; i6 = 3) {
                C1407m3 m3Var = m3VarArr[i11];
                int i14 = i11;
                long a6 = m3Var.a();
                long j7 = 0;
                while (a6 > 0) {
                    char c6 = c2;
                    int i15 = i12;
                    int min = (int) Math.min(a6, j5);
                    O(min, bArr3);
                    for (int i16 = 0; i16 < length; i16++) {
                        messageDigestArr[i16].update(bArr3);
                    }
                    try {
                        m3Var.h(messageDigestArr, j7, min);
                        int i17 = 0;
                        while (i17 < iArr2.length) {
                            int i18 = iArr2[i17];
                            byte[] bArr4 = bArr[i17];
                            int q6 = q(i18);
                            C1407m3 m3Var2 = m3Var;
                            MessageDigest messageDigest = messageDigestArr[i17];
                            long j8 = a6;
                            int digest = messageDigest.digest(bArr4, (i15 * q6) + 5, q6);
                            if (digest == q6) {
                                i17++;
                                m3Var = m3Var2;
                                a6 = j8;
                            } else {
                                throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + digest);
                            }
                        }
                        C1407m3 m3Var3 = m3Var;
                        long j9 = (long) min;
                        j7 += j9;
                        a6 -= j9;
                        i12 = i15 + 1;
                        c2 = c6;
                        m3Var = m3Var3;
                        j5 = 1048576;
                    } catch (IOException e6) {
                        throw new DigestException(d.g(i15, i13, "Failed to digest chunk #", " of section #"), e6);
                    }
                }
                char c7 = c2;
                i13++;
                i11 = i14 + 1;
                j5 = 1048576;
            }
            byte[][] bArr5 = new byte[iArr2.length][];
            int i19 = 0;
            while (i19 < iArr2.length) {
                int i20 = iArr2[i19];
                byte[] bArr6 = bArr[i19];
                String z6 = z(i20);
                try {
                    bArr5[i19] = MessageDigest.getInstance(z6).digest(bArr6);
                    i19++;
                } catch (NoSuchAlgorithmException e7) {
                    throw new RuntimeException(z6.concat(" digest not supported"), e7);
                }
            }
            return bArr5;
        }
        throw new DigestException(d.i("Too many chunks: ", j6));
    }

    public static X509Certificate[][] W(FileChannel fileChannel, C1451n3 n3Var) {
        C1451n3 n3Var2 = n3Var;
        int i6 = 0;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer L6 = L((ByteBuffer) n3Var2.f15332d);
                int i7 = 0;
                while (L6.hasRemaining()) {
                    i7++;
                    try {
                        arrayList.add(U(L(L6), hashMap, instance));
                    } catch (IOException | SecurityException | BufferUnderflowException e4) {
                        throw new SecurityException(d.h(i7, "Failed to parse/verify signer #", " block"), e4);
                    }
                }
                if (i7 <= 0) {
                    throw new SecurityException("No signers found");
                } else if (hashMap.isEmpty()) {
                    throw new SecurityException("No content digests found");
                } else if (!hashMap.isEmpty()) {
                    long j5 = n3Var2.f15329a;
                    y yVar = new y(fileChannel, 0, j5);
                    long j6 = n3Var2.f15331c;
                    long j7 = n3Var2.f15330b;
                    y yVar2 = new y(fileChannel, j7, j6 - j7);
                    ByteBuffer duplicate = ((ByteBuffer) n3Var2.f15333e).duplicate();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    C1766uB.x(duplicate);
                    int position = duplicate.position() + 16;
                    if (j5 < 0 || j5 > KeyboardMap.kValueMask) {
                        throw new IllegalArgumentException(d.i("uint32 value of out range: ", j5));
                    }
                    duplicate.putInt(duplicate.position() + position, (int) j5);
                    C1747tt ttVar = new C1747tt(duplicate);
                    int size = hashMap.size();
                    int[] iArr = new int[size];
                    int i8 = 0;
                    for (Integer intValue : hashMap.keySet()) {
                        iArr[i8] = intValue.intValue();
                        i8++;
                    }
                    try {
                        byte[][] V6 = V(iArr, new C1407m3[]{yVar, yVar2, ttVar});
                        while (i6 < size) {
                            int i9 = iArr[i6];
                            if (MessageDigest.isEqual((byte[]) hashMap.get(Integer.valueOf(i9)), V6[i6])) {
                                i6++;
                            } else {
                                throw new SecurityException(z(i9).concat(" digest of contents did not verify"));
                            }
                        }
                        return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                    } catch (DigestException e6) {
                        throw new SecurityException("Failed to compute digest(s) of contents", e6);
                    }
                } else {
                    throw new SecurityException("No digests provided");
                }
            } catch (IOException e7) {
                throw new SecurityException("Failed to read list of signers", e7);
            }
        } catch (CertificateException e8) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e8);
        }
    }

    public static C0920b X(C1054e0 e0Var) {
        e0Var.i();
        return new C0920b(e0Var.b(6), e0Var.b(6), e0Var.b(3) - 1, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C0910aq Y(com.google.android.gms.internal.ads.C1054e0 r18, boolean r19, int r20, com.google.android.gms.internal.ads.C0910aq r21) {
        /*
            r0 = r18
            r1 = r20
            r2 = r21
            r3 = 6
            int[] r4 = new int[r3]
            r5 = 8
            r6 = 0
            if (r19 == 0) goto L_0x0041
            r2 = 2
            int r2 = r0.b(r2)
            boolean r7 = r0.n()
            r8 = 5
            int r8 = r0.b(r8)
            r9 = r6
            r10 = r9
        L_0x001e:
            r11 = 32
            if (r9 >= r11) goto L_0x002e
            boolean r11 = r0.n()
            if (r11 == 0) goto L_0x002b
            r11 = 1
            int r11 = r11 << r9
            r10 = r10 | r11
        L_0x002b:
            int r9 = r9 + 1
            goto L_0x001e
        L_0x002e:
            r9 = r6
        L_0x002f:
            if (r9 >= r3) goto L_0x003a
            int r11 = r0.b(r5)
            r4[r9] = r11
            int r9 = r9 + 1
            goto L_0x002f
        L_0x003a:
            r12 = r2
        L_0x003b:
            r16 = r4
            r13 = r7
            r14 = r8
            r15 = r10
            goto L_0x0055
        L_0x0041:
            if (r2 == 0) goto L_0x004f
            int r3 = r2.f13311a
            boolean r7 = r2.f13312b
            int r8 = r2.f13313c
            int r10 = r2.f13314d
            int[] r4 = r2.f13315e
            r12 = r3
            goto L_0x003b
        L_0x004f:
            r16 = r4
            r12 = r6
            r13 = r12
            r14 = r13
            r15 = r14
        L_0x0055:
            int r17 = r0.b(r5)
            r2 = r6
        L_0x005a:
            if (r6 >= r1) goto L_0x006f
            boolean r3 = r0.n()
            if (r3 == 0) goto L_0x0064
            int r2 = r2 + 88
        L_0x0064:
            boolean r3 = r0.n()
            if (r3 == 0) goto L_0x006c
            int r2 = r2 + 8
        L_0x006c:
            int r6 = r6 + 1
            goto L_0x005a
        L_0x006f:
            r0.k(r2)
            if (r1 <= 0) goto L_0x0079
            int r5 = r5 - r1
            int r5 = r5 + r5
            r0.k(r5)
        L_0x0079:
            com.google.android.gms.internal.ads.aq r11 = new com.google.android.gms.internal.ads.aq
            r11.<init>(r12, r13, r14, r15, r16, r17)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ih.Y(com.google.android.gms.internal.ads.e0, boolean, int, com.google.android.gms.internal.ads.aq):com.google.android.gms.internal.ads.aq");
    }

    public static void Z(C1054e0 e0Var) {
        int o6 = e0Var.o() + 1;
        e0Var.k(8);
        for (int i6 = 0; i6 < o6; i6++) {
            e0Var.o();
            e0Var.o();
            e0Var.i();
        }
        e0Var.k(20);
    }

    public static double a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & -16777216) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 1.073741824E9d;
    }

    public static int b(int i6) {
        int i7 = 0;
        while (i6 > 0) {
            i6 >>>= 1;
            i7++;
        }
        return i7;
    }

    public static int c(int i6, C1128fn fnVar) {
        switch (i6) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i6 - 2);
            case 6:
                return fnVar.v() + 1;
            case 7:
                return fnVar.z() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i6 - 8);
            default:
                return -1;
        }
    }

    public static int d(String str) {
        byte[] bArr;
        int i6;
        try {
            bArr = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bArr = str.getBytes();
        }
        int length = bArr.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i6 = length & -4;
            if (i8 >= i6) {
                break;
            }
            int i10 = ((bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16) | (bArr[i8 + 3] << 24)) * -862048943;
            int i11 = i9 ^ (((i10 >>> 17) | (i10 << 15)) * 461845907);
            i9 = (((i11 >>> 19) | (i11 << 13)) * 5) - 430675100;
            i8 += 4;
        }
        int i12 = length & 3;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    i7 = (bArr[i6 + 2] & 255) << 16;
                }
                int i13 = i9 ^ length;
                int i14 = (i13 ^ (i13 >>> 16)) * -2048144789;
                int i15 = (i14 ^ (i14 >>> 13)) * -1028477387;
                return i15 ^ (i15 >>> 16);
            }
            i7 |= (bArr[i6 + 1] & 255) << 8;
        }
        int i16 = ((bArr[i6] & 255) | i7) * -862048943;
        i9 ^= ((i16 >>> 17) | (i16 << 15)) * 461845907;
        int i132 = i9 ^ length;
        int i142 = (i132 ^ (i132 >>> 16)) * -2048144789;
        int i152 = (i142 ^ (i142 >>> 13)) * -1028477387;
        return i152 ^ (i152 >>> 16);
    }

    public static int e(byte[] bArr, int i6, int i7, boolean[] zArr) {
        boolean z3;
        boolean z6;
        boolean z7;
        int i8 = i7 - i6;
        boolean z8 = false;
        if (i8 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        if (i8 == 0) {
            return i7;
        }
        if (zArr[0]) {
            R(zArr);
            return i6 - 3;
        } else if (i8 > 1 && zArr[1] && bArr[i6] == 1) {
            R(zArr);
            return i6 - 2;
        } else if (i8 <= 2 || !zArr[2] || bArr[i6] != 0 || bArr[i6 + 1] != 1) {
            int i9 = i7 - 1;
            int i10 = i6 + 2;
            while (i10 < i9) {
                byte b6 = bArr[i10];
                if ((b6 & 254) == 0) {
                    int i11 = i10 - 2;
                    if (bArr[i11] == 0 && bArr[i10 - 1] == 0 && b6 == 1) {
                        R(zArr);
                        return i11;
                    }
                    i10 = i11;
                }
                i10 += 3;
            }
            if (i8 <= 2 ? i8 != 2 ? !zArr[1] || bArr[i9] != 1 : !(zArr[2] && bArr[i7 - 2] == 0 && bArr[i9] == 1) : !(bArr[i7 - 3] == 0 && bArr[i7 - 2] == 0 && bArr[i9] == 1)) {
                z6 = false;
            } else {
                z6 = true;
            }
            zArr[0] = z6;
            if (i8 <= 1 ? !zArr[2] || bArr[i9] != 0 : !(bArr[i7 - 2] == 0 && bArr[i9] == 0)) {
                z7 = false;
            } else {
                z7 = true;
            }
            zArr[1] = z7;
            if (bArr[i9] == 0) {
                z8 = true;
            }
            zArr[2] = z8;
            return i7;
        } else {
            R(zArr);
            return i6 - 1;
        }
    }

    public static String f(String str, Throwable th) {
        String str2;
        if (th != null) {
            synchronized (f10305S) {
                Throwable th2 = th;
                while (true) {
                    if (th2 == null) {
                        str2 = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (th2 instanceof UnknownHostException) {
                            str2 = "UnknownHostException (no network)";
                            break;
                        }
                        th2 = th2.getCause();
                    } catch (Throwable th3) {
                        while (true) {
                            throw th3;
                        }
                    }
                }
            }
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String replace = str2.replace("\n", "\n  ");
        return str + "\n  " + replace + "\n";
    }

    public static synchronized Executor g() {
        ExecutorService executorService;
        synchronized (Ih.class) {
            try {
                if (f10312a == null) {
                    int i6 = So.f11890a;
                    f10312a = Executors.newSingleThreadExecutor(new C1074ed("ExoPlayer:BackgroundExecutor"));
                }
                executorService = f10312a;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return executorService;
    }

    public static void h(O1 o1, S1 s12) {
        for (int i6 = 0; i6 < o1.a(); i6++) {
            long A2 = o1.A(i6);
            ArrayList f6 = o1.f(A2);
            if (!f6.isEmpty()) {
                if (i6 != o1.a() - 1) {
                    long A6 = o1.A(i6 + 1) - o1.A(i6);
                    if (A6 > 0) {
                        s12.k(new N1(f6, A2, A6));
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    public static boolean i(Context context) {
        Display display;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager != null) {
            display = displayManager.getDisplay(0);
        } else {
            display = null;
        }
        if (display != null && display.isHdr()) {
            for (int i6 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i6 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static X509Certificate[][] j(String str) {
        Pair pair;
        ByteBuffer byteBuffer;
        int limit;
        int position;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            if (randomAccessFile.length() < 22) {
                pair = null;
            } else {
                pair = C1766uB.v(randomAccessFile, 0);
                if (pair == null) {
                    pair = C1766uB.v(randomAccessFile, 65535);
                }
            }
            if (pair != null) {
                ByteBuffer byteBuffer2 = (ByteBuffer) pair.first;
                long longValue = ((Long) pair.second).longValue();
                long j5 = longValue - 20;
                if (j5 >= 0) {
                    randomAccessFile.seek(j5);
                    if (randomAccessFile.readInt() == 1347094023) {
                        throw new Exception("ZIP64 APK not supported");
                    }
                }
                C1766uB.x(byteBuffer2);
                long j6 = ((long) byteBuffer2.getInt(byteBuffer2.position() + 16)) & KeyboardMap.kValueMask;
                if (j6 < longValue) {
                    C1766uB.x(byteBuffer2);
                    if ((((long) byteBuffer2.getInt(byteBuffer2.position() + 12)) & KeyboardMap.kValueMask) + j6 != longValue) {
                        throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
                    } else if (j6 >= 32) {
                        ByteBuffer allocate = ByteBuffer.allocate(24);
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        allocate.order(byteOrder);
                        randomAccessFile.seek(j6 - ((long) allocate.capacity()));
                        randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
                        if (allocate.getLong(8) == 2334950737559900225L && allocate.getLong(16) == 3617552046287187010L) {
                            long j7 = allocate.getLong(0);
                            long j8 = j6;
                            if (j7 < ((long) allocate.capacity()) || j7 > 2147483639) {
                                throw new Exception("APK Signing Block size out of range: " + j7);
                            }
                            int i6 = (int) (8 + j7);
                            long j9 = j8 - ((long) i6);
                            if (j9 >= 0) {
                                ByteBuffer allocate2 = ByteBuffer.allocate(i6);
                                allocate2.order(byteOrder);
                                randomAccessFile.seek(j9);
                                randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                                long j10 = allocate2.getLong(0);
                                if (j10 == j7) {
                                    Pair create = Pair.create(allocate2, Long.valueOf(j9));
                                    byteBuffer = (ByteBuffer) create.first;
                                    long longValue2 = ((Long) create.second).longValue();
                                    if (byteBuffer.order() == byteOrder) {
                                        int capacity = byteBuffer.capacity() - 24;
                                        if (capacity >= 8) {
                                            int capacity2 = byteBuffer.capacity();
                                            if (capacity <= byteBuffer.capacity()) {
                                                limit = byteBuffer.limit();
                                                position = byteBuffer.position();
                                                byteBuffer.position(0);
                                                byteBuffer.limit(capacity);
                                                byteBuffer.position(8);
                                                ByteBuffer slice = byteBuffer.slice();
                                                slice.order(byteBuffer.order());
                                                byteBuffer.position(0);
                                                byteBuffer.limit(limit);
                                                byteBuffer.position(position);
                                                int i7 = 0;
                                                while (slice.hasRemaining()) {
                                                    i7++;
                                                    if (slice.remaining() >= 8) {
                                                        long j11 = slice.getLong();
                                                        if (j11 < 4 || j11 > 2147483647L) {
                                                            throw new Exception("APK Signing Block entry #" + i7 + " size out of range: " + j11);
                                                        }
                                                        int i8 = (int) j11;
                                                        int position2 = slice.position() + i8;
                                                        if (i8 > slice.remaining()) {
                                                            throw new Exception("APK Signing Block entry #" + i7 + " size out of range: " + i8 + ", available: " + slice.remaining());
                                                        } else if (slice.getInt() == 1896449818) {
                                                            X509Certificate[][] W6 = W(randomAccessFile.getChannel(), new C1451n3(G(i8 - 4, slice), longValue2, j8, longValue, byteBuffer2));
                                                            randomAccessFile.close();
                                                            try {
                                                                randomAccessFile.close();
                                                            } catch (IOException unused) {
                                                            }
                                                            return W6;
                                                        } else {
                                                            long j12 = longValue2;
                                                            long j13 = longValue;
                                                            long j14 = j8;
                                                            ByteBuffer byteBuffer3 = byteBuffer2;
                                                            slice.position(position2);
                                                            longValue = j13;
                                                            byteBuffer2 = byteBuffer3;
                                                            j8 = j14;
                                                            longValue2 = j12;
                                                        }
                                                    } else {
                                                        throw new Exception("Insufficient data to read size of APK Signing Block entry #" + i7);
                                                    }
                                                }
                                                throw new Exception("No APK Signature Scheme v2 block in APK Signing Block");
                                            }
                                            throw new IllegalArgumentException("end > capacity: " + capacity + " > " + capacity2);
                                        }
                                        throw new IllegalArgumentException("end < start: " + capacity + " < 8");
                                    }
                                    throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                                }
                                throw new Exception("APK Signing Block sizes in header and footer do not match: " + j10 + " vs " + j7);
                            }
                            throw new Exception("APK Signing Block offset out of range: " + j9);
                        }
                        throw new Exception("No APK Signing Block before ZIP Central Directory");
                    } else {
                        throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: " + j6);
                    }
                } else {
                    throw new Exception("ZIP Central Directory offset out of range: " + j6 + ". ZIP End of Central Directory offset: " + longValue);
                }
            } else {
                throw new Exception("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    public static double k(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & -16777216) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 65536.0d;
    }

    public static int l(int i6) {
        boolean z3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        if ((i6 & -2097152) == -2097152) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 || (i7 = (i6 >>> 19) & 3) == 1 || (i8 = (i6 >>> 17) & 3) == 0 || (i9 = (i6 >>> 12) & 15) == 0 || i9 == 15 || (i10 = (i6 >>> 10) & 3) == 3) {
            return -1;
        }
        int i13 = i9 - 1;
        int i14 = f10325i[i10];
        if (i7 == 2) {
            i14 /= 2;
        } else if (i7 == 0) {
            i14 /= 4;
        }
        int i15 = (i6 >>> 9) & 1;
        if (i8 == 3) {
            if (i7 == 3) {
                i12 = j[i13];
            } else {
                i12 = f10326k[i13];
            }
            return (((i12 * 12) / i14) + i15) * 4;
        }
        if (i7 != 3) {
            i11 = f10329n[i13];
        } else if (i8 == 2) {
            i11 = f10327l[i13];
        } else {
            i11 = f10328m[i13];
        }
        int i16 = 144;
        if (i7 == 3) {
            return d.q(i11, 144, i14, i15);
        }
        if (i8 == 1) {
            i16 = 72;
        }
        return d.q(i16, i11, i14, i15);
    }

    public static int m(WG wg) {
        if (Objects.equals(wg.f12553m, "video/avc")) {
            return 1;
        }
        if (Objects.equals(wg.f12553m, "video/hevc") || O5.g(wg.j, "video/hevc")) {
            return 2;
        }
        return 0;
    }

    public static C0881a5 n(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            String str = (String) list.get(i6);
            int i7 = So.f11890a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                M("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C0.b(new C1128fn(Base64.decode(split[1], 0))));
                } catch (RuntimeException e4) {
                    P("VorbisUtil", "Failed to parse vorbis picture", e4);
                }
            } else {
                arrayList.add(new X0(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C0881a5((List) arrayList);
    }

    public static void o(String str, String str2) {
        synchronized (f10305S) {
            Log.d(str, f(str2, (Throwable) null));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00ee, code lost:
        if (true != r4) goto L_0x00f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0100, code lost:
        if (true != r4) goto L_0x00f0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] p(java.lang.String r11, boolean r12) {
        /*
            if (r11 != 0) goto L_0x0004
            r11 = 0
            return r11
        L_0x0004:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            char[] r1 = r11.toCharArray()
            r2 = 0
            r3 = r2
            r4 = r3
            r5 = r4
        L_0x0011:
            int r6 = r11.length()
            if (r3 >= r6) goto L_0x0106
            int r6 = java.lang.Character.codePointAt(r1, r3)
            int r7 = java.lang.Character.charCount(r6)
            boolean r8 = java.lang.Character.isLetter(r6)
            if (r8 == 0) goto L_0x00c5
            java.lang.Character$UnicodeBlock r8 = java.lang.Character.UnicodeBlock.of(r6)
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.BOPOMOFO
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.BOPOMOFO_EXTENDED
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.CJK_COMPATIBILITY
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.HANGUL_JAMO
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.HANGUL_SYLLABLES
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.HIRAGANA
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.KATAKANA
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00af
            java.lang.Character$UnicodeBlock r9 = java.lang.Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x009a
            goto L_0x00af
        L_0x009a:
            r8 = 65382(0xff66, float:9.162E-41)
            if (r6 < r8) goto L_0x00a4
            r8 = 65437(0xff9d, float:9.1697E-41)
            if (r6 <= r8) goto L_0x00af
        L_0x00a4:
            r8 = 65441(0xffa1, float:9.1702E-41)
            if (r6 < r8) goto L_0x00c5
            r8 = 65500(0xffdc, float:9.1785E-41)
            if (r6 <= r8) goto L_0x00af
            goto L_0x00c5
        L_0x00af:
            if (r4 == 0) goto L_0x00bb
            int r4 = r3 - r5
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r5, r4)
            r0.add(r6)
        L_0x00bb:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r1, r3, r7)
            r0.add(r4)
        L_0x00c3:
            r4 = r2
            goto L_0x0103
        L_0x00c5:
            boolean r8 = java.lang.Character.isLetterOrDigit(r6)
            r9 = 1
            if (r8 != 0) goto L_0x0100
            int r8 = java.lang.Character.getType(r6)
            r10 = 6
            if (r8 == r10) goto L_0x0100
            int r8 = java.lang.Character.getType(r6)
            r10 = 8
            if (r8 != r10) goto L_0x00dc
            goto L_0x0100
        L_0x00dc:
            if (r12 == 0) goto L_0x00f3
            int r8 = java.lang.Character.charCount(r6)
            if (r8 != r9) goto L_0x00f3
            char[] r6 = java.lang.Character.toChars(r6)
            char r6 = r6[r2]
            r8 = 39
            if (r6 != r8) goto L_0x00f3
            if (r9 == r4) goto L_0x00f1
        L_0x00f0:
            r5 = r3
        L_0x00f1:
            r4 = r9
            goto L_0x0103
        L_0x00f3:
            if (r4 == 0) goto L_0x00c3
            int r4 = r3 - r5
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r5, r4)
            r0.add(r6)
            goto L_0x00c3
        L_0x0100:
            if (r9 == r4) goto L_0x00f1
            goto L_0x00f0
        L_0x0103:
            int r3 = r3 + r7
            goto L_0x0011
        L_0x0106:
            if (r4 == 0) goto L_0x0111
            int r3 = r3 - r5
            java.lang.String r11 = new java.lang.String
            r11.<init>(r1, r5, r3)
            r0.add(r11)
        L_0x0111:
            int r11 = r0.size()
            java.lang.String[] r11 = new java.lang.String[r11]
            java.lang.Object[] r11 = r0.toArray(r11)
            java.lang.String[] r11 = (java.lang.String[]) r11
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ih.p(java.lang.String, boolean):java.lang.String[]");
    }

    public static int q(int i6) {
        if (i6 == 1) {
            return 32;
        }
        if (i6 == 2) {
            return 64;
        }
        throw new IllegalArgumentException(C2477s.c(i6, "Unknown content digest algorthm: "));
    }

    public static int r(int i6) {
        if (i6 == 513) {
            return 1;
        }
        if (i6 == 514) {
            return 2;
        }
        if (i6 == 769) {
            return 1;
        }
        switch (i6) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString((long) i6))));
        }
    }

    public static int s(int i6, byte[] bArr) {
        int i7;
        synchronized (f10315b0) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < i6) {
                while (true) {
                    if (i8 >= i6 - 2) {
                        i8 = i6;
                        break;
                    }
                    int i10 = i8 + 1;
                    if (bArr[i8] == 0 && bArr[i10] == 0 && bArr[i8 + 2] == 3) {
                        break;
                    }
                    i8 = i10;
                }
                if (i8 < i6) {
                    int[] iArr = f10317c0;
                    int length = iArr.length;
                    if (length <= i9) {
                        f10317c0 = Arrays.copyOf(iArr, length + length);
                    }
                    f10317c0[i9] = i8;
                    i8 += 3;
                    i9++;
                }
            }
            i7 = i6 - i9;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i11 < i9) {
                try {
                    int i14 = f10317c0[i11] - i12;
                    System.arraycopy(bArr, i12, bArr, i13, i14);
                    int i15 = i13 + i14;
                    int i16 = i15 + 1;
                    bArr[i15] = 0;
                    i13 = i15 + 2;
                    bArr[i16] = 0;
                    i12 += i14 + 3;
                    i11++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            System.arraycopy(bArr, i12, bArr, i13, i7 - i13);
        }
        return i7;
    }

    public static int t(C1054e0 e0Var, int i6, int i7, int i8) {
        boolean z3;
        if (Math.max(Math.max(i6, i7), i8) <= 31) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        int i9 = (1 << i6) - 1;
        int i10 = (1 << i7) - 1;
        J7.a(J7.a(i9, i10), 1 << i8);
        if (e0Var.a() >= i6) {
            int f6 = e0Var.f(i6);
            if (f6 == i9) {
                if (e0Var.a() >= i7) {
                    int f7 = e0Var.f(i7);
                    f6 += f7;
                    if (f7 == i10) {
                        if (e0Var.a() >= i8) {
                            return e0Var.f(i8) + f6;
                        }
                    }
                }
            }
            return f6;
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0031, code lost:
        r17 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C0876a0 u(com.google.android.gms.internal.ads.J r25, boolean r26, boolean r27) {
        /*
            r0 = r25
            r1 = r27
            long r2 = r0.h()
            r4 = -1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r7 = 4096(0x1000, double:2.0237E-320)
            if (r6 == 0) goto L_0x0016
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r7 = r2
        L_0x0016:
            com.google.android.gms.internal.ads.fn r9 = new com.google.android.gms.internal.ads.fn
            r10 = 64
            r9.<init>((int) r10)
            int r7 = (int) r7
            r8 = 0
            r10 = r8
            r11 = r10
        L_0x0021:
            if (r10 >= r7) goto L_0x012e
            r13 = 8
            r9.g(r13)
            byte[] r14 = r9.f14189a
            r15 = 1
            boolean r14 = r0.B(r14, r8, r13, r15)
            if (r14 != 0) goto L_0x0035
        L_0x0031:
            r17 = 0
            goto L_0x0131
        L_0x0035:
            long r16 = r9.D()
            int r14 = r9.q()
            r18 = 1
            int r18 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r18 != 0) goto L_0x0059
            r18 = r4
            byte[] r4 = r9.f14189a
            r0.z(r4, r13, r13)
            r4 = 16
            r9.i(r4)
            long r16 = r9.C()
            r5 = r9
        L_0x0054:
            r8 = r16
            r17 = 0
            goto L_0x0076
        L_0x0059:
            r18 = r4
            r4 = 0
            int r4 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x0073
            long r4 = r0.h()
            int r20 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r20 == 0) goto L_0x0073
            long r16 = r0.b()
            long r4 = r4 - r16
            r16 = 8
            long r16 = r4 + r16
        L_0x0073:
            r5 = r9
            r4 = r13
            goto L_0x0054
        L_0x0076:
            long r12 = (long) r4
            int r21 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r21 >= 0) goto L_0x0083
            com.google.android.gms.internal.ads.t1 r0 = new com.google.android.gms.internal.ads.t1
            r1 = 17
            r0.<init>((int) r1)
            return r0
        L_0x0083:
            int r10 = r10 + r4
            r4 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r14 != r4) goto L_0x0098
            int r4 = (int) r8
            int r7 = r7 + r4
            if (r6 == 0) goto L_0x0093
            long r8 = (long) r7
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0093
            int r7 = (int) r2
        L_0x0093:
            r9 = r5
            r4 = r18
            r8 = 0
            goto L_0x0021
        L_0x0098:
            r4 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r14 == r4) goto L_0x00a2
            r4 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r14 != r4) goto L_0x00a5
        L_0x00a2:
            r8 = r15
            goto L_0x0131
        L_0x00a5:
            r4 = 1835295092(0x6d646174, float:4.4175247E27)
            if (r14 != r4) goto L_0x00ac
            r4 = 0
            goto L_0x00ad
        L_0x00ac:
            r4 = r15
        L_0x00ad:
            r4 = r4 ^ r15
            r11 = r11 | r4
            r21 = r2
            long r2 = (long) r10
            long r2 = r2 + r8
            r23 = r2
            long r2 = (long) r7
            long r23 = r23 - r12
            int r2 = (r23 > r2 ? 1 : (r23 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x00bf
            r8 = 0
            goto L_0x0131
        L_0x00bf:
            long r8 = r8 - r12
            int r2 = (int) r8
            int r10 = r10 + r2
            r3 = 1718909296(0x66747970, float:2.8862439E23)
            if (r14 != r3) goto L_0x0120
            r3 = 8
            if (r2 >= r3) goto L_0x00d3
            com.google.android.gms.internal.ads.t1 r0 = new com.google.android.gms.internal.ads.t1
            r1 = 17
            r0.<init>((int) r1)
            return r0
        L_0x00d3:
            r5.g(r2)
            byte[] r3 = r5.f14189a
            r4 = 0
            r0.z(r3, r4, r2)
            int r2 = r5.q()
            boolean r2 = D(r2, r1)
            r2 = r2 | r11
            r3 = 4
            r5.k(r3)
            int r8 = r5.o()
            int r8 = r8 / r3
            if (r2 != 0) goto L_0x0109
            if (r8 <= 0) goto L_0x0109
            int[] r12 = new int[r8]
            r3 = r4
        L_0x00f5:
            if (r3 >= r8) goto L_0x0107
            int r9 = r5.q()
            r12[r3] = r9
            boolean r9 = D(r9, r1)
            if (r9 == 0) goto L_0x0104
            goto L_0x010c
        L_0x0104:
            int r3 = r3 + 1
            goto L_0x00f5
        L_0x0107:
            r15 = r2
            goto L_0x010c
        L_0x0109:
            r15 = r2
            r12 = r17
        L_0x010c:
            if (r15 == 0) goto L_0x0110
            r11 = r15
            goto L_0x0126
        L_0x0110:
            com.google.android.gms.internal.ads.t1 r0 = new com.google.android.gms.internal.ads.t1
            r1 = 18
            r0.<init>((int) r1)
            if (r12 == 0) goto L_0x011f
            int r1 = r12.length
            int[] r1 = java.util.Arrays.copyOf(r12, r1)
            int r1 = r1.length
        L_0x011f:
            return r0
        L_0x0120:
            r4 = 0
            if (r2 == 0) goto L_0x0126
            r0.w(r2)
        L_0x0126:
            r8 = r4
            r9 = r5
            r4 = r18
            r2 = r21
            goto L_0x0021
        L_0x012e:
            r4 = r8
            goto L_0x0031
        L_0x0131:
            if (r11 != 0) goto L_0x0136
            com.google.android.gms.internal.ads.t1 r0 = com.google.android.gms.internal.ads.C1712t1.f16684u
            return r0
        L_0x0136:
            r0 = r26
            if (r0 == r8) goto L_0x0142
            if (r8 == 0) goto L_0x013f
            com.google.android.gms.internal.ads.t1 r0 = com.google.android.gms.internal.ads.C1712t1.f16682s
            return r0
        L_0x013f:
            com.google.android.gms.internal.ads.t1 r0 = com.google.android.gms.internal.ads.C1712t1.f16683t
            return r0
        L_0x0142:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ih.u(com.google.android.gms.internal.ads.J, boolean, boolean):com.google.android.gms.internal.ads.a0");
    }

    public static Sn v(C1128fn fnVar, boolean z3, boolean z6) {
        if (z3) {
            C(3, fnVar, false);
        }
        fnVar.b((int) fnVar.B(), StandardCharsets.UTF_8);
        long B6 = fnVar.B();
        String[] strArr = new String[((int) B6)];
        for (int i6 = 0; ((long) i6) < B6; i6++) {
            strArr[i6] = fnVar.b((int) fnVar.B(), StandardCharsets.UTF_8);
        }
        if (!z6 || (fnVar.v() & 1) != 0) {
            return new Sn(1, strArr);
        }
        throw X5.a((RuntimeException) null, "framing bit expected to be set");
    }

    public static void w(String str, String str2) {
        synchronized (f10305S) {
            Log.e(str, f(str2, (Throwable) null));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0087, code lost:
        if (r3 != r1.f10902f) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0094, code lost:
        if ((r0.v() * 1000) == r1) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a2, code lost:
        if (r5 == r1) goto L_0x00a4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean x(com.google.android.gms.internal.ads.C1128fn r24, com.google.android.gms.internal.ads.N r25, int r26, Q3.z r27) {
        /*
            r0 = r24
            r1 = r25
            r2 = 10
            r3 = 1
            int r4 = r0.f14190b
            long r5 = r0.D()
            r7 = 16
            long r7 = r5 >>> r7
            r9 = r26
            long r9 = (long) r9
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L_0x001b
            goto L_0x00c3
        L_0x001b:
            r11 = 1
            long r7 = r7 & r11
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x0024
            r7 = r3
            goto L_0x0025
        L_0x0024:
            r7 = r10
        L_0x0025:
            r8 = 12
            long r13 = r5 >> r8
            r9 = 8
            long r15 = r5 >> r9
            r9 = 4
            long r17 = r5 >> r9
            long r19 = r5 >> r3
            long r5 = r5 & r11
            r21 = 15
            r9 = r3
            r23 = r4
            long r3 = r17 & r21
            int r3 = (int) r3
            r4 = 7
            r26 = r9
            r9 = -1
            if (r3 > r4) goto L_0x0047
            int r4 = r1.f10903g
            int r4 = r4 + r9
            if (r3 != r4) goto L_0x00c3
            goto L_0x004e
        L_0x0047:
            if (r3 > r2) goto L_0x00c3
            int r3 = r1.f10903g
            r4 = 2
            if (r3 != r4) goto L_0x00c3
        L_0x004e:
            r3 = 7
            long r3 = r19 & r3
            int r3 = (int) r3
            if (r3 != 0) goto L_0x0056
            goto L_0x005a
        L_0x0056:
            int r4 = r1.f10905i
            if (r3 != r4) goto L_0x00c3
        L_0x005a:
            int r3 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r3 == 0) goto L_0x00c3
            long r3 = r0.F()     // Catch:{ NumberFormatException -> 0x00c3 }
            if (r7 == 0) goto L_0x0067
        L_0x0064:
            r5 = r27
            goto L_0x006c
        L_0x0067:
            int r5 = r1.f10898b
            long r5 = (long) r5
            long r3 = r3 * r5
            goto L_0x0064
        L_0x006c:
            r5.f5280a = r3
            long r3 = r13 & r21
            int r3 = (int) r3
            int r3 = c(r3, r0)
            if (r3 == r9) goto L_0x00c3
            int r4 = r1.f10898b
            if (r3 > r4) goto L_0x00c3
            long r3 = r15 & r21
            int r3 = (int) r3
            if (r3 != 0) goto L_0x0081
            goto L_0x00a4
        L_0x0081:
            r4 = 11
            if (r3 > r4) goto L_0x008a
            int r1 = r1.f10902f
            if (r3 == r1) goto L_0x00a4
            goto L_0x00c3
        L_0x008a:
            int r1 = r1.f10901e
            if (r3 != r8) goto L_0x0097
            int r2 = r0.v()
            int r2 = r2 * 1000
            if (r2 != r1) goto L_0x00c3
            goto L_0x00a4
        L_0x0097:
            r4 = 14
            if (r3 > r4) goto L_0x00c3
            int r5 = r0.z()
            if (r3 != r4) goto L_0x00a2
            int r5 = r5 * r2
        L_0x00a2:
            if (r5 != r1) goto L_0x00c3
        L_0x00a4:
            int r1 = r0.v()
            int r2 = r0.f14190b
            byte[] r0 = r0.f14189a
            int r2 = r2 + r9
            int r3 = com.google.android.gms.internal.ads.So.f11890a
            r3 = r10
            r4 = r23
        L_0x00b2:
            if (r4 >= r2) goto L_0x00c0
            byte r5 = r0[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r3 = r3 ^ r5
            int[] r5 = com.google.android.gms.internal.ads.So.j
            r3 = r5[r3]
            int r4 = r4 + 1
            goto L_0x00b2
        L_0x00c0:
            if (r1 != r3) goto L_0x00c3
            return r26
        L_0x00c3:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ih.x(com.google.android.gms.internal.ads.fn, com.google.android.gms.internal.ads.N, int, Q3.z):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x02ff  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.Yq y(byte[] r31, int r32, int r33, com.google.android.gms.internal.ads.C0986cd r34) {
        /*
            r0 = r31
            r1 = r32
            r2 = r33
            r3 = r34
            com.google.android.gms.internal.ads.e0 r4 = new com.google.android.gms.internal.ads.e0
            r4.<init>(r0, r1, r2)
            com.google.android.gms.internal.ads.b r4 = X(r4)
            com.google.android.gms.internal.ads.e0 r5 = new com.google.android.gms.internal.ads.e0
            r6 = 2
            int r1 = r1 + r6
            r5.<init>(r0, r1, r2)
            r0 = 4
            r5.k(r0)
            r1 = 3
            int r2 = r5.b(r1)
            r7 = 1
            int r4 = r4.f13334b
            if (r4 == 0) goto L_0x002c
            r9 = 7
            if (r2 != r9) goto L_0x002c
            r2 = r7
            r11 = r9
            goto L_0x002e
        L_0x002c:
            r11 = r2
            r2 = 0
        L_0x002e:
            r9 = -1
            if (r3 == 0) goto L_0x004d
            java.lang.Object r10 = r3.f13671s
            com.google.android.gms.internal.ads.Mu r10 = (com.google.android.gms.internal.ads.Mu) r10
            boolean r12 = r10.isEmpty()
            if (r12 != 0) goto L_0x004d
            int r12 = r10.size()
            int r12 = r12 + r9
            int r4 = java.lang.Math.min(r4, r12)
            java.lang.Object r4 = r10.get(r4)
            com.google.android.gms.internal.ads.Kp r4 = (com.google.android.gms.internal.ads.Kp) r4
            int r4 = r4.f10592a
            goto L_0x004e
        L_0x004d:
            r4 = 0
        L_0x004e:
            r10 = 0
            if (r2 != 0) goto L_0x005a
            r5.i()
            com.google.android.gms.internal.ads.aq r10 = Y(r5, r7, r11, r10)
        L_0x0058:
            r12 = r10
            goto L_0x0077
        L_0x005a:
            if (r3 == 0) goto L_0x0058
            java.lang.Object r12 = r3.f13672t
            com.google.android.gms.internal.ads.Xi r12 = (com.google.android.gms.internal.ads.Xi) r12
            java.lang.Object r13 = r12.f12734t
            int[] r13 = (int[]) r13
            r13 = r13[r4]
            java.lang.Object r12 = r12.f12733s
            com.google.android.gms.internal.ads.Mu r12 = (com.google.android.gms.internal.ads.Mu) r12
            int r14 = r12.size()
            if (r14 <= r13) goto L_0x0058
            java.lang.Object r10 = r12.get(r13)
            com.google.android.gms.internal.ads.aq r10 = (com.google.android.gms.internal.ads.C0910aq) r10
            goto L_0x0058
        L_0x0077:
            r5.o()
            r10 = 8
            if (r2 == 0) goto L_0x00bf
            boolean r13 = r5.n()
            if (r13 == 0) goto L_0x0089
            int r13 = r5.b(r10)
            goto L_0x008a
        L_0x0089:
            r13 = r9
        L_0x008a:
            if (r3 == 0) goto L_0x00ba
            java.lang.Object r14 = r3.f13673u
            com.google.android.gms.internal.ads.Cq r14 = (com.google.android.gms.internal.ads.Cq) r14
            if (r14 == 0) goto L_0x00ba
            if (r13 != r9) goto L_0x0098
            int[] r13 = r14.f9233b
            r13 = r13[r4]
        L_0x0098:
            if (r13 == r9) goto L_0x00ba
            com.google.android.gms.internal.ads.Mu r14 = r14.f9232a
            int r15 = r14.size()
            if (r15 <= r13) goto L_0x00ba
            java.lang.Object r13 = r14.get(r13)
            com.google.android.gms.internal.ads.pq r13 = (com.google.android.gms.internal.ads.C1569pq) r13
            int r14 = r13.f15981a
            int r14 = r13.f15984d
            int r15 = r13.f15985e
            int r9 = r13.f15982b
            int r13 = r13.f15983c
        L_0x00b2:
            r30 = r13
            r13 = r9
            r9 = r15
            r15 = r14
            r14 = r30
            goto L_0x010b
        L_0x00ba:
            r9 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            goto L_0x010b
        L_0x00bf:
            int r9 = r5.o()
            if (r9 != r1) goto L_0x00c9
            r5.i()
            r9 = r1
        L_0x00c9:
            int r13 = r5.o()
            int r14 = r5.o()
            boolean r15 = r5.n()
            if (r15 == 0) goto L_0x0100
            int r15 = r5.o()
            int r16 = r5.o()
            int r17 = r5.o()
            int r18 = r5.o()
            if (r9 == r7) goto L_0x00eb
            if (r9 != r6) goto L_0x00ee
        L_0x00eb:
            r19 = r6
            goto L_0x00f0
        L_0x00ee:
            r19 = r7
        L_0x00f0:
            int r15 = r15 + r16
            int r15 = r15 * r19
            int r13 = r13 - r15
            if (r9 != r7) goto L_0x00f9
            r9 = r6
            goto L_0x00fa
        L_0x00f9:
            r9 = r7
        L_0x00fa:
            int r17 = r17 + r18
            int r17 = r17 * r9
            int r14 = r14 - r17
        L_0x0100:
            r15 = r14
            r14 = r13
            int r9 = r5.o()
            int r13 = r5.o()
            goto L_0x00b2
        L_0x010b:
            int r16 = r5.o()
            if (r2 != 0) goto L_0x0132
            boolean r8 = r5.n()
            if (r7 == r8) goto L_0x0119
            r8 = r11
            goto L_0x011a
        L_0x0119:
            r8 = 0
        L_0x011a:
            r10 = -1
        L_0x011b:
            if (r8 > r11) goto L_0x012f
            r5.o()
            int r6 = r5.o()
            int r10 = java.lang.Math.max(r6, r10)
            r5.o()
            int r8 = r8 + 1
            r6 = 2
            goto L_0x011b
        L_0x012f:
            r18 = r10
            goto L_0x0134
        L_0x0132:
            r18 = -1
        L_0x0134:
            r5.o()
            r5.o()
            r5.o()
            r5.o()
            r5.o()
            r5.o()
            boolean r6 = r5.n()
            if (r6 == 0) goto L_0x0158
            r6 = 6
            if (r2 == 0) goto L_0x015a
            boolean r2 = r5.n()
            if (r2 == 0) goto L_0x015a
            r5.k(r6)
        L_0x0158:
            r0 = 2
            goto L_0x0195
        L_0x015a:
            boolean r2 = r5.n()
            if (r2 == 0) goto L_0x0158
            r2 = 0
        L_0x0161:
            if (r2 >= r0) goto L_0x0158
            r8 = 0
        L_0x0164:
            if (r8 >= r6) goto L_0x0191
            boolean r10 = r5.n()
            if (r10 != 0) goto L_0x0170
            r5.o()
            goto L_0x0189
        L_0x0170:
            int r10 = r2 + r2
            int r10 = r10 + r0
            int r10 = r7 << r10
            r0 = 64
            int r0 = java.lang.Math.min(r0, r10)
            if (r2 <= r7) goto L_0x0180
            r5.c()
        L_0x0180:
            r10 = 0
        L_0x0181:
            if (r10 >= r0) goto L_0x0189
            r5.c()
            int r10 = r10 + 1
            goto L_0x0181
        L_0x0189:
            if (r2 != r1) goto L_0x018d
            r0 = r1
            goto L_0x018e
        L_0x018d:
            r0 = r7
        L_0x018e:
            int r8 = r8 + r0
            r0 = 4
            goto L_0x0164
        L_0x0191:
            int r2 = r2 + 1
            r0 = 4
            goto L_0x0161
        L_0x0195:
            r5.k(r0)
            boolean r0 = r5.n()
            if (r0 == 0) goto L_0x01ac
            r0 = 8
            r5.k(r0)
            r5.o()
            r5.o()
            r5.i()
        L_0x01ac:
            int r0 = r5.o()
            r2 = 0
            int[] r6 = new int[r2]
            int[] r8 = new int[r2]
            r10 = r2
            r19 = r7
            r2 = -1
            r7 = -1
        L_0x01ba:
            if (r10 >= r0) goto L_0x02dc
            if (r10 == 0) goto L_0x028b
            boolean r20 = r5.n()
            if (r20 == 0) goto L_0x028b
            int r1 = r2 + r7
            boolean r21 = r5.n()
            int r22 = r5.o()
            int r22 = r22 + 1
            int r21 = r21 + r21
            int r21 = 1 - r21
            r23 = r0
            int r0 = r1 + 1
            r24 = r4
            boolean[] r4 = new boolean[r0]
            r25 = r4
            r4 = 0
        L_0x01df:
            if (r4 > r1) goto L_0x01f3
            boolean r26 = r5.n()
            if (r26 != 0) goto L_0x01ee
            boolean r26 = r5.n()
            r25[r4] = r26
            goto L_0x01f0
        L_0x01ee:
            r25[r4] = r19
        L_0x01f0:
            int r4 = r4 + 1
            goto L_0x01df
        L_0x01f3:
            int r4 = r7 + -1
            r26 = r1
            int[] r1 = new int[r0]
            int[] r0 = new int[r0]
            r27 = 0
        L_0x01fd:
            int r28 = r21 * r22
            if (r4 < 0) goto L_0x0216
            r29 = r8[r4]
            int r29 = r29 + r28
            if (r29 >= 0) goto L_0x0213
            int r28 = r2 + r4
            boolean r28 = r25[r28]
            if (r28 == 0) goto L_0x0213
            int r28 = r27 + 1
            r1[r27] = r29
            r27 = r28
        L_0x0213:
            int r4 = r4 + -1
            goto L_0x01fd
        L_0x0216:
            if (r28 >= 0) goto L_0x0222
            boolean r4 = r25[r26]
            if (r4 == 0) goto L_0x0222
            int r4 = r27 + 1
            r1[r27] = r28
            r27 = r4
        L_0x0222:
            r21 = r6
            r4 = r27
            r6 = 0
        L_0x0227:
            if (r6 >= r2) goto L_0x023c
            r22 = r21[r6]
            int r22 = r22 + r28
            if (r22 >= 0) goto L_0x0239
            boolean r27 = r25[r6]
            if (r27 == 0) goto L_0x0239
            int r27 = r4 + 1
            r1[r4] = r22
            r4 = r27
        L_0x0239:
            int r6 = r6 + 1
            goto L_0x0227
        L_0x023c:
            int[] r1 = java.util.Arrays.copyOf(r1, r4)
            int r6 = r2 + -1
            r22 = 0
        L_0x0244:
            if (r6 < 0) goto L_0x0259
            r27 = r21[r6]
            int r27 = r27 + r28
            if (r27 <= 0) goto L_0x0256
            boolean r29 = r25[r6]
            if (r29 == 0) goto L_0x0256
            int r29 = r22 + 1
            r0[r22] = r27
            r22 = r29
        L_0x0256:
            int r6 = r6 + -1
            goto L_0x0244
        L_0x0259:
            if (r28 <= 0) goto L_0x0265
            boolean r6 = r25[r26]
            if (r6 == 0) goto L_0x0265
            int r6 = r22 + 1
            r0[r22] = r28
            r22 = r6
        L_0x0265:
            r21 = r1
            r6 = r22
            r1 = 0
        L_0x026a:
            if (r1 >= r7) goto L_0x0281
            r22 = r8[r1]
            int r22 = r22 + r28
            if (r22 <= 0) goto L_0x027e
            int r26 = r2 + r1
            boolean r26 = r25[r26]
            if (r26 == 0) goto L_0x027e
            int r26 = r6 + 1
            r0[r6] = r22
            r6 = r26
        L_0x027e:
            int r1 = r1 + 1
            goto L_0x026a
        L_0x0281:
            int[] r0 = java.util.Arrays.copyOf(r0, r6)
            r8 = r0
            r2 = r4
            r7 = r6
            r6 = r21
            goto L_0x02d3
        L_0x028b:
            r23 = r0
            r24 = r4
            int r0 = r5.o()
            int r1 = r5.o()
            int[] r2 = new int[r0]
            r4 = 0
        L_0x029a:
            if (r4 >= r0) goto L_0x02b3
            if (r4 <= 0) goto L_0x02a3
            int r6 = r4 + -1
            r6 = r2[r6]
            goto L_0x02a4
        L_0x02a3:
            r6 = 0
        L_0x02a4:
            int r7 = r5.o()
            int r7 = r7 + 1
            int r6 = r6 - r7
            r2[r4] = r6
            r5.i()
            int r4 = r4 + 1
            goto L_0x029a
        L_0x02b3:
            int[] r4 = new int[r1]
            r6 = 0
        L_0x02b6:
            if (r6 >= r1) goto L_0x02cf
            if (r6 <= 0) goto L_0x02bf
            int r7 = r6 + -1
            r7 = r4[r7]
            goto L_0x02c0
        L_0x02bf:
            r7 = 0
        L_0x02c0:
            int r8 = r5.o()
            int r8 = r8 + 1
            int r8 = r8 + r7
            r4[r6] = r8
            r5.i()
            int r6 = r6 + 1
            goto L_0x02b6
        L_0x02cf:
            r7 = r1
            r6 = r2
            r8 = r4
            r2 = r0
        L_0x02d3:
            int r10 = r10 + 1
            r0 = r23
            r4 = r24
            r1 = 3
            goto L_0x01ba
        L_0x02dc:
            r24 = r4
            boolean r0 = r5.n()
            if (r0 == 0) goto L_0x02f3
            int r0 = r5.o()
            r8 = 0
        L_0x02e9:
            if (r8 >= r0) goto L_0x02f3
            int r1 = r16 + 5
            r5.k(r1)
            int r8 = r8 + 1
            goto L_0x02e9
        L_0x02f3:
            r0 = 2
            r5.k(r0)
            boolean r1 = r5.n()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L_0x03b7
            boolean r1 = r5.n()
            if (r1 == 0) goto L_0x0331
            r1 = 8
            int r4 = r5.b(r1)
            r1 = 255(0xff, float:3.57E-43)
            if (r4 != r1) goto L_0x0321
            r1 = 16
            int r4 = r5.b(r1)
            int r1 = r5.b(r1)
            if (r4 == 0) goto L_0x0331
            if (r1 == 0) goto L_0x0331
            float r2 = (float) r4
            float r1 = (float) r1
            float r2 = r2 / r1
            goto L_0x0331
        L_0x0321:
            r1 = 17
            if (r4 >= r1) goto L_0x032a
            float[] r1 = f10313a0
            r2 = r1[r4]
            goto L_0x0331
        L_0x032a:
            java.lang.String r1 = "Unexpected aspect_ratio_idc value: "
            java.lang.String r6 = "NalUnitUtil"
            androidx.fragment.app.C0564w.o(r4, r1, r6)
        L_0x0331:
            boolean r1 = r5.n()
            if (r1 == 0) goto L_0x033a
            r5.i()
        L_0x033a:
            boolean r1 = r5.n()
            if (r1 == 0) goto L_0x036e
            r1 = 3
            r5.k(r1)
            boolean r1 = r5.n()
            r3 = r19
            if (r3 == r1) goto L_0x034e
            r6 = r0
            goto L_0x034f
        L_0x034e:
            r6 = r3
        L_0x034f:
            boolean r0 = r5.n()
            if (r0 == 0) goto L_0x036b
            r0 = 8
            int r1 = r5.b(r0)
            int r3 = r5.b(r0)
            r5.k(r0)
            int r0 = com.google.android.gms.internal.ads.SD.a(r1)
            int r1 = com.google.android.gms.internal.ads.SD.b(r3)
            goto L_0x0396
        L_0x036b:
            r0 = -1
            r1 = -1
            goto L_0x0396
        L_0x036e:
            if (r3 == 0) goto L_0x0393
            java.lang.Object r0 = r3.f13674v
            com.google.android.gms.internal.ads.Cq r0 = (com.google.android.gms.internal.ads.Cq) r0
            if (r0 == 0) goto L_0x0393
            int[] r1 = r0.f9233b
            r1 = r1[r24]
            com.google.android.gms.internal.ads.Mu r0 = r0.f9232a
            int r3 = r0.size()
            if (r3 <= r1) goto L_0x0393
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.ads.gr r0 = (com.google.android.gms.internal.ads.C1176gr) r0
            int r1 = r0.f14321a
            int r3 = r0.f14322b
            int r0 = r0.f14323c
            r6 = r1
            r1 = r0
            r0 = r6
            r6 = r3
            goto L_0x0396
        L_0x0393:
            r0 = -1
            r1 = -1
            r6 = -1
        L_0x0396:
            boolean r3 = r5.n()
            if (r3 == 0) goto L_0x03a2
            r5.o()
            r5.o()
        L_0x03a2:
            r5.i()
            boolean r3 = r5.n()
            if (r3 == 0) goto L_0x03ac
            int r9 = r9 + r9
        L_0x03ac:
            r19 = r0
            r21 = r1
            r17 = r2
            r20 = r6
            r16 = r9
            goto L_0x03c1
        L_0x03b7:
            r17 = r2
            r16 = r9
            r19 = -1
            r20 = -1
            r21 = -1
        L_0x03c1:
            com.google.android.gms.internal.ads.Yq r10 = new com.google.android.gms.internal.ads.Yq
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ih.y(byte[], int, int, com.google.android.gms.internal.ads.cd):com.google.android.gms.internal.ads.Yq");
    }

    public static String z(int i6) {
        if (i6 == 1) {
            return "SHA-256";
        }
        if (i6 == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException(C2477s.c(i6, "Unknown content digest algorthm: "));
    }
}
