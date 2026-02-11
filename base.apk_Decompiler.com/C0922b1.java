package com.google.android.gms.internal.ads;

import B2.C0044k0;
import K.h;
import android.util.SparseArray;
import androidx.fragment.app.C0564w;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.google.android.gms.internal.ads.b1  reason: case insensitive filesystem */
public final class C0922b1 implements I {

    /* renamed from: f0  reason: collision with root package name */
    public static final byte[] f13340f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: g0  reason: collision with root package name */
    public static final byte[] f13341g0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);

    /* renamed from: h0  reason: collision with root package name */
    public static final byte[] f13342h0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: i0  reason: collision with root package name */
    public static final byte[] f13343i0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* renamed from: j0  reason: collision with root package name */
    public static final UUID f13344j0 = new UUID(72057594037932032L, -9223371306706625679L);
    public static final Map k0;

    /* renamed from: A  reason: collision with root package name */
    public boolean f13345A;

    /* renamed from: B  reason: collision with root package name */
    public long f13346B;

    /* renamed from: C  reason: collision with root package name */
    public long f13347C;

    /* renamed from: D  reason: collision with root package name */
    public long f13348D;
    public h E;

    /* renamed from: F  reason: collision with root package name */
    public h f13349F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f13350G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f13351H;
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public long f13352J;

    /* renamed from: K  reason: collision with root package name */
    public long f13353K;

    /* renamed from: L  reason: collision with root package name */
    public int f13354L;

    /* renamed from: M  reason: collision with root package name */
    public int f13355M;

    /* renamed from: N  reason: collision with root package name */
    public int[] f13356N;

    /* renamed from: O  reason: collision with root package name */
    public int f13357O;

    /* renamed from: P  reason: collision with root package name */
    public int f13358P;

    /* renamed from: Q  reason: collision with root package name */
    public int f13359Q;

    /* renamed from: R  reason: collision with root package name */
    public int f13360R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f13361S;

    /* renamed from: T  reason: collision with root package name */
    public long f13362T;
    public int U;

    /* renamed from: V  reason: collision with root package name */
    public int f13363V;

    /* renamed from: W  reason: collision with root package name */
    public int f13364W;

    /* renamed from: X  reason: collision with root package name */
    public boolean f13365X;

    /* renamed from: Y  reason: collision with root package name */
    public boolean f13366Y;

    /* renamed from: Z  reason: collision with root package name */
    public boolean f13367Z;

    /* renamed from: a  reason: collision with root package name */
    public final C0966c1 f13368a;

    /* renamed from: a0  reason: collision with root package name */
    public int f13369a0;

    /* renamed from: b  reason: collision with root package name */
    public final SparseArray f13370b;

    /* renamed from: b0  reason: collision with root package name */
    public byte f13371b0;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f13372c;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f13373c0;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f13374d;

    /* renamed from: d0  reason: collision with root package name */
    public K f13375d0;

    /* renamed from: e  reason: collision with root package name */
    public final Q1 f13376e;

    /* renamed from: e0  reason: collision with root package name */
    public final Z0 f13377e0;

    /* renamed from: f  reason: collision with root package name */
    public final C1128fn f13378f;

    /* renamed from: g  reason: collision with root package name */
    public final C1128fn f13379g;

    /* renamed from: h  reason: collision with root package name */
    public final C1128fn f13380h;

    /* renamed from: i  reason: collision with root package name */
    public final C1128fn f13381i;
    public final C1128fn j;

    /* renamed from: k  reason: collision with root package name */
    public final C1128fn f13382k;

    /* renamed from: l  reason: collision with root package name */
    public final C1128fn f13383l;

    /* renamed from: m  reason: collision with root package name */
    public final C1128fn f13384m;

    /* renamed from: n  reason: collision with root package name */
    public final C1128fn f13385n;

    /* renamed from: o  reason: collision with root package name */
    public final C1128fn f13386o;

    /* renamed from: p  reason: collision with root package name */
    public ByteBuffer f13387p;

    /* renamed from: q  reason: collision with root package name */
    public long f13388q;

    /* renamed from: r  reason: collision with root package name */
    public long f13389r;

    /* renamed from: s  reason: collision with root package name */
    public long f13390s;

    /* renamed from: t  reason: collision with root package name */
    public long f13391t;

    /* renamed from: u  reason: collision with root package name */
    public long f13392u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f13393v;

    /* renamed from: w  reason: collision with root package name */
    public C0877a1 f13394w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f13395x;

    /* renamed from: y  reason: collision with root package name */
    public int f13396y;

    /* renamed from: z  reason: collision with root package name */
    public long f13397z;

    static {
        int i6 = So.f11890a;
        HashMap hashMap = new HashMap();
        C0564w.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        C0564w.p(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        k0 = Collections.unmodifiableMap(hashMap);
    }

    public C0922b1() {
        this(new Z0(), 2, Q1.f11464e);
    }

    public static byte[] o(long j5, long j6, String str) {
        boolean z3;
        if (j5 != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        Locale locale = Locale.US;
        int i6 = (int) (j5 / 3600000000L);
        Integer valueOf = Integer.valueOf(i6);
        long j7 = j5 - (((long) i6) * 3600000000L);
        int i7 = (int) (j7 / 60000000);
        Integer valueOf2 = Integer.valueOf(i7);
        long j8 = j7 - (((long) i7) * 60000000);
        int i8 = (int) (j8 / 1000000);
        String format = String.format(locale, str, new Object[]{valueOf, valueOf2, Integer.valueOf(i8), Integer.valueOf((int) ((j8 - (((long) i8) * 1000000)) / j6))});
        int i9 = So.f11890a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v40, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v31, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v36, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v56, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v69, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x04ba, code lost:
        r2 = r0;
        r0 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x04bc, code lost:
        r4 = null;
        r5 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x04be, code lost:
        r7 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x04c3, code lost:
        r0 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x04c4, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x04ec, code lost:
        r0 = -1;
        r2 = null;
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0506, code lost:
        r3 = "audio/x-unknown";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x051b, code lost:
        r5 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:341:0x0598, code lost:
        if (r0.C() == r5.getLeastSignificantBits()) goto L_0x059a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:379:0x06c4, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:380:0x06c5, code lost:
        r5 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:397:0x06ea, code lost:
        r0 = -1;
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:443:0x078e, code lost:
        r0 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:448:0x07b4, code lost:
        r4 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:455:0x07de, code lost:
        r2 = r0;
        r0 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:469:0x080a, code lost:
        if (r1.f13146P == null) goto L_0x081d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:470:0x080c, code lost:
        r6 = com.google.android.gms.internal.ads.C1400lx.a(new com.google.android.gms.internal.ads.C1128fn(r1.f13146P));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:471:0x0817, code lost:
        if (r6 == null) goto L_0x081d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:472:0x0819, code lost:
        r4 = r6.f15146b;
        r3 = "video/dolby-vision";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:473:0x081d, code lost:
        r6 = r1.f13153X;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:474:0x0822, code lost:
        if (true == r1.f13152W) goto L_0x0826;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:475:0x0824, code lost:
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:476:0x0826, code lost:
        r8 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:477:0x0827, code lost:
        r6 = r6 | r8;
        r8 = new com.google.android.gms.internal.ads.C1947yG();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:478:0x0831, code lost:
        if (com.google.android.gms.internal.ads.O5.h(r3) == false) goto L_0x0840;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:479:0x0833, code lost:
        r8.f17725B = r1.f13147Q;
        r8.f17726C = r1.f13149S;
        r8.f17727D = r5;
        r7 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:481:0x0844, code lost:
        if (com.google.android.gms.internal.ads.O5.j(r3) == false) goto L_0x09cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:483:0x0848, code lost:
        if (r1.f13174s != 0) goto L_0x085c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:484:0x084a, code lost:
        r5 = r1.f13172q;
        r7 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:485:0x084d, code lost:
        if (r5 != -1) goto L_0x0851;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:486:0x084f, code lost:
        r5 = r1.f13169n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:487:0x0851, code lost:
        r1.f13172q = r5;
        r5 = r1.f13173r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:488:0x0855, code lost:
        if (r5 != -1) goto L_0x0859;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:489:0x0857, code lost:
        r5 = r1.f13170o;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:490:0x0859, code lost:
        r1.f13173r = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:491:0x085c, code lost:
        r7 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:492:0x085d, code lost:
        r5 = r1.f13172q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:493:0x0861, code lost:
        if (r5 == r7) goto L_0x0871;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:494:0x0863, code lost:
        r10 = r1.f13173r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:495:0x0865, code lost:
        if (r10 == r7) goto L_0x0871;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:496:0x0867, code lost:
        r10 = ((float) (r1.f13170o * r5)) / ((float) (r1.f13169n * r10));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:497:0x0871, code lost:
        r10 = -1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:499:0x0874, code lost:
        if (r1.f13181z == false) goto L_0x094d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:501:0x087a, code lost:
        if (r1.f13137F == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:503:0x0880, code lost:
        if (r1.f13138G == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:505:0x0886, code lost:
        if (r1.f13139H == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:507:0x088c, code lost:
        if (r1.I == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:509:0x0892, code lost:
        if (r1.f13140J == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:511:0x0898, code lost:
        if (r1.f13141K == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:513:0x089e, code lost:
        if (r1.f13142L == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:515:0x08a4, code lost:
        if (r1.f13143M == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:517:0x08aa, code lost:
        if (r1.f13144N == -1.0f) goto L_0x08b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:519:0x08b0, code lost:
        if (r1.f13145O != -1.0f) goto L_0x08b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:520:0x08b2, code lost:
        r40 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:521:0x08b6, code lost:
        r5 = new byte[25];
        r9 = java.nio.ByteBuffer.wrap(r5).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        r9.put((byte) 0);
        r9.putShort((short) ((int) ((r1.f13137F * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) ((r1.f13138G * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) ((r1.f13139H * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) ((r1.I * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) ((r1.f13140J * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) ((r1.f13141K * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) ((r1.f13142L * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) ((r1.f13143M * 50000.0f) + 0.5f)));
        r9.putShort((short) ((int) (r1.f13144N + 0.5f)));
        r9.putShort((short) ((int) (r1.f13145O + 0.5f)));
        r9.putShort((short) r1.f13136D);
        r9.putShort((short) r1.E);
        r40 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:522:0x0933, code lost:
        r5 = r1.f13133A;
        r9 = r1.f13135C;
        r11 = r1.f13134B;
        r12 = r1.f13171p;
        r5 = new com.google.android.gms.internal.ads.SD(r5, r9, r11, r12, r12, r40);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:523:0x094d, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:524:0x094e, code lost:
        r9 = r1.f13158b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:525:0x0950, code lost:
        if (r9 == null) goto L_0x0966;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:526:0x0952, code lost:
        r11 = k0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:527:0x0958, code lost:
        if (r11.containsKey(r9) == false) goto L_0x0966;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:528:0x095a, code lost:
        r7 = ((java.lang.Integer) r11.get(r1.f13158b)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:530:0x0968, code lost:
        if (r1.f13175t != 0) goto L_0x09b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:532:0x0971, code lost:
        if (java.lang.Float.compare(r1.f13176u, 0.0f) != 0) goto L_0x09b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:534:0x0979, code lost:
        if (java.lang.Float.compare(r1.f13177v, 0.0f) != 0) goto L_0x09b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:536:0x0981, code lost:
        if (java.lang.Float.compare(r1.f13178w, 0.0f) != 0) goto L_0x0985;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:537:0x0983, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:539:0x098d, code lost:
        if (java.lang.Float.compare(r1.f13178w, 90.0f) != 0) goto L_0x0992;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:540:0x098f, code lost:
        r7 = 90;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:542:0x099a, code lost:
        if (java.lang.Float.compare(r1.f13178w, -180.0f) == 0) goto L_0x09a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:544:0x09a4, code lost:
        if (java.lang.Float.compare(r1.f13178w, 180.0f) != 0) goto L_0x09a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:545:0x09a6, code lost:
        r7 = 180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:547:0x09b1, code lost:
        if (java.lang.Float.compare(r1.f13178w, -90.0f) != 0) goto L_0x09b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:548:0x09b3, code lost:
        r7 = 270;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:549:0x09b5, code lost:
        r8.f17748s = r1.f13169n;
        r8.f17749t = r1.f13170o;
        r8.f17752w = r10;
        r8.f17751v = r7;
        r8.f17753x = r1.f13179x;
        r8.f17754y = r1.f13180y;
        r8.f17755z = r5;
        r7 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:551:0x09d3, code lost:
        if ("application/x-subrip".equals(r3) != false) goto L_0x0a06;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:553:0x09db, code lost:
        if ("text/x-ssa".equals(r3) != false) goto L_0x0a06;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:555:0x09e3, code lost:
        if ("text/vtt".equals(r3) != false) goto L_0x0a06;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:557:0x09eb, code lost:
        if ("application/vobsub".equals(r3) != false) goto L_0x0a06;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:559:0x09f3, code lost:
        if ("application/pgs".equals(r3) != false) goto L_0x0a06;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:561:0x09fb, code lost:
        if ("application/dvbsubs".equals(r3) == false) goto L_0x09fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:563:0x0a05, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "Unexpected MIME type.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:564:0x0a06, code lost:
        r5 = r1.f13158b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:565:0x0a08, code lost:
        if (r5 == null) goto L_0x0a16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:567:0x0a10, code lost:
        if (k0.containsKey(r5) != false) goto L_0x0a16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:568:0x0a12, code lost:
        r8.f17732b = r1.f13158b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:569:0x0a16, code lost:
        r8.c(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:570:0x0a1c, code lost:
        if (true == r1.f13156a) goto L_0x0a21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:571:0x0a1e, code lost:
        r12 = "video/x-matroska";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:572:0x0a21, code lost:
        r12 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:573:0x0a23, code lost:
        r8.a(r12);
        r8.d(r3);
        r8.f17742m = r0;
        r8.f17734d = r1.f13154Y;
        r8.f17735e = r6;
        r8.f17744o = r2;
        r8.f17739i = r4;
        r8.f17745p = r1.f13168m;
        r0 = new com.google.android.gms.internal.ads.WG(r8);
        r2 = r33.r(r1.f13160d, r7);
        r1.f13155Z = r2;
        r2.f(r0);
        r29.put(r1.f13160d, r1);
        r0 = r44;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(int r45) {
        /*
            r44 = this;
            r0 = r44
            r1 = r45
            com.google.android.gms.internal.ads.K r2 = r0.f13375d0
            com.google.android.gms.internal.ads.C7.I(r2)
            android.util.SparseArray r2 = r0.f13370b
            r4 = 160(0xa0, float:2.24E-43)
            r5 = 0
            java.lang.String r10 = "A_OPUS"
            if (r1 == r4) goto L_0x0a61
            r4 = -1
            r11 = 174(0xae, float:2.44E-43)
            java.lang.String r12 = "video/webm"
            java.lang.String r13 = "MatroskaExtractor"
            if (r1 == r11) goto L_0x017b
            r3 = 19899(0x4dbb, float:2.7884E-41)
            r9 = -1
            r11 = 475249515(0x1c53bb6b, float:7.0056276E-22)
            if (r1 == r3) goto L_0x0164
            r3 = 25152(0x6240, float:3.5245E-41)
            if (r1 == r3) goto L_0x0138
            r3 = 28032(0x6d80, float:3.9281E-41)
            if (r1 == r3) goto L_0x0121
            r3 = 357149030(0x1549a966, float:4.072526E-26)
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == r3) goto L_0x0109
            r3 = 374648427(0x1654ae6b, float:1.718026E-25)
            if (r1 == r3) goto L_0x00f5
            if (r1 == r11) goto L_0x0040
            goto L_0x0ae1
        L_0x0040:
            boolean r1 = r0.f13395x
            if (r1 != 0) goto L_0x00ef
            com.google.android.gms.internal.ads.K r1 = r0.f13375d0
            K.h r2 = r0.E
            K.h r3 = r0.f13349F
            long r11 = r0.f13389r
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 == 0) goto L_0x0062
            long r9 = r0.f13392u
            int r9 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r9 == 0) goto L_0x0062
            if (r2 == 0) goto L_0x0062
            int r9 = r2.f2546s
            if (r9 == 0) goto L_0x0062
            if (r3 == 0) goto L_0x0062
            int r10 = r3.f2546s
            if (r10 == r9) goto L_0x0066
        L_0x0062:
            r18 = 1
            goto L_0x00e1
        L_0x0066:
            int[] r5 = new int[r9]
            long[] r6 = new long[r9]
            long[] r10 = new long[r9]
            long[] r11 = new long[r9]
            r12 = 0
        L_0x006f:
            if (r12 >= r9) goto L_0x0084
            long r15 = r2.l(r12)
            r11[r12] = r15
            long r14 = r0.f13389r
            long r18 = r3.l(r12)
            long r18 = r18 + r14
            r6[r12] = r18
            int r12 = r12 + 1
            goto L_0x006f
        L_0x0084:
            r7 = 0
        L_0x0085:
            int r2 = r9 + -1
            if (r7 >= r2) goto L_0x009e
            int r2 = r7 + 1
            r14 = r6[r2]
            r18 = r6[r7]
            long r14 = r14 - r18
            int r3 = (int) r14
            r5[r7] = r3
            r14 = r11[r2]
            r18 = r11[r7]
            long r14 = r14 - r18
            r10[r7] = r14
            r7 = r2
            goto L_0x0085
        L_0x009e:
            r3 = r2
        L_0x009f:
            if (r3 <= 0) goto L_0x00ae
            r14 = r11[r3]
            r18 = 1
            long r8 = r0.f13392u
            int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r4 <= 0) goto L_0x00b0
            int r3 = r3 + -1
            goto L_0x009f
        L_0x00ae:
            r18 = 1
        L_0x00b0:
            long r7 = r0.f13389r
            long r14 = r0.f13388q
            long r7 = r7 + r14
            r14 = r6[r3]
            long r7 = r7 - r14
            int r4 = (int) r7
            r5[r3] = r4
            long r7 = r0.f13392u
            r14 = r11[r3]
            long r7 = r7 - r14
            r10[r3] = r7
            if (r3 >= r2) goto L_0x00db
            java.lang.String r2 = "Discarding trailing cue points with timestamps greater than total duration"
            com.google.android.gms.internal.ads.Ih.M(r13, r2)
            int r3 = r3 + 1
            int[] r5 = java.util.Arrays.copyOf(r5, r3)
            long[] r6 = java.util.Arrays.copyOf(r6, r3)
            long[] r10 = java.util.Arrays.copyOf(r10, r3)
            long[] r11 = java.util.Arrays.copyOf(r11, r3)
        L_0x00db:
            com.google.android.gms.internal.ads.D r2 = new com.google.android.gms.internal.ads.D
            r2.<init>(r5, r6, r10, r11)
            goto L_0x00e8
        L_0x00e1:
            com.google.android.gms.internal.ads.M r2 = new com.google.android.gms.internal.ads.M
            long r3 = r0.f13392u
            r2.<init>(r3, r5)
        L_0x00e8:
            r1.t(r2)
            r1 = r18
            r0.f13395x = r1
        L_0x00ef:
            r1 = 0
            r0.E = r1
            r0.f13349F = r1
            return
        L_0x00f5:
            r1 = 0
            int r2 = r2.size()
            if (r2 == 0) goto L_0x0102
            com.google.android.gms.internal.ads.K r1 = r0.f13375d0
            r1.q()
            return
        L_0x0102:
            java.lang.String r2 = "No valid tracks were found"
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r1, r2)
            throw r1
        L_0x0109:
            long r1 = r0.f13390s
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r1 != 0) goto L_0x0114
            r1 = 1000000(0xf4240, double:4.940656E-318)
            r0.f13390s = r1
        L_0x0114:
            long r1 = r0.f13391t
            int r3 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r3 == 0) goto L_0x0ae1
            long r1 = r0.d(r1)
            r0.f13392u = r1
            return
        L_0x0121:
            r44.j(r45)
            com.google.android.gms.internal.ads.a1 r1 = r0.f13394w
            boolean r2 = r1.f13165i
            if (r2 == 0) goto L_0x0ae1
            byte[] r1 = r1.j
            if (r1 != 0) goto L_0x0130
            goto L_0x0ae1
        L_0x0130:
            java.lang.String r1 = "Combining encryption and compression is not supported"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0138:
            r44.j(r45)
            com.google.android.gms.internal.ads.a1 r1 = r0.f13394w
            boolean r2 = r1.f13165i
            if (r2 == 0) goto L_0x0ae1
            com.google.android.gms.internal.ads.b0 r2 = r1.f13166k
            if (r2 == 0) goto L_0x015c
            com.google.android.gms.internal.ads.lF r3 = new com.google.android.gms.internal.ads.lF
            com.google.android.gms.internal.ads.ZE r4 = new com.google.android.gms.internal.ads.ZE
            java.util.UUID r5 = com.google.android.gms.internal.ads.C1284jC.f14673a
            byte[] r2 = r2.f13337b
            r4.<init>(r5, r12, r2)
            com.google.android.gms.internal.ads.ZE[] r2 = new com.google.android.gms.internal.ads.ZE[]{r4}
            r4 = 1
            r5 = 0
            r3.<init>(r5, r4, r2)
            r1.f13168m = r3
            return
        L_0x015c:
            r5 = 0
            java.lang.String r1 = "Encrypted Track found but ContentEncKeyID was not found"
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r5, r1)
            throw r1
        L_0x0164:
            int r1 = r0.f13396y
            if (r1 == r4) goto L_0x0173
            long r2 = r0.f13397z
            int r4 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r4 == 0) goto L_0x0173
            if (r1 != r11) goto L_0x0ae1
            r0.f13346B = r2
            return
        L_0x0173:
            java.lang.String r1 = "Mandatory element SeekID or SeekPosition not found"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x017b:
            com.google.android.gms.internal.ads.a1 r1 = r0.f13394w
            com.google.android.gms.internal.ads.C7.I(r1)
            java.lang.String r5 = r1.f13159c
            if (r5 == 0) goto L_0x0a59
            int r6 = r5.hashCode()
            java.lang.String r11 = "A_DTS/EXPRESS"
            java.lang.String r15 = "A_PCM/FLOAT/IEEE"
            r45 = 20
            java.lang.String r14 = "A_PCM/INT/BIG"
            java.lang.String r4 = "A_PCM/INT/LIT"
            r20 = 28
            java.lang.String r3 = "S_TEXT/ASS"
            java.lang.String r8 = "V_MPEGH/ISO/HEVC"
            r21 = 29
            java.lang.String r9 = "S_TEXT/WEBVTT"
            r23 = 27
            java.lang.String r7 = "S_TEXT/UTF8"
            r25 = r6
            java.lang.String r6 = "V_MPEG2"
            r26 = r12
            r27 = 17
            java.lang.String r12 = "A_EAC3"
            r28 = 22
            r29 = r2
            java.lang.String r2 = "A_FLAC"
            r30 = 11
            r31 = r13
            switch(r25) {
                case -2095576542: goto L_0x0312;
                case -2095575984: goto L_0x0308;
                case -1985379776: goto L_0x02fd;
                case -1784763192: goto L_0x02f2;
                case -1730367663: goto L_0x02e7;
                case -1482641358: goto L_0x02dc;
                case -1482641357: goto L_0x02d1;
                case -1373388978: goto L_0x02c6;
                case -933872740: goto L_0x02bb;
                case -538363189: goto L_0x02b0;
                case -538363109: goto L_0x02a5;
                case -425012669: goto L_0x0299;
                case -356037306: goto L_0x028d;
                case 62923557: goto L_0x0281;
                case 62923603: goto L_0x0275;
                case 62927045: goto L_0x0269;
                case 82318131: goto L_0x025e;
                case 82338133: goto L_0x0253;
                case 82338134: goto L_0x0248;
                case 99146302: goto L_0x023c;
                case 444813526: goto L_0x0230;
                case 542569478: goto L_0x0226;
                case 635596514: goto L_0x021c;
                case 725948237: goto L_0x0212;
                case 725957860: goto L_0x0208;
                case 738597099: goto L_0x01fe;
                case 855502857: goto L_0x01f4;
                case 1045209816: goto L_0x01ea;
                case 1422270023: goto L_0x01e0;
                case 1809237540: goto L_0x01d7;
                case 1950749482: goto L_0x01cd;
                case 1950789798: goto L_0x01c3;
                case 1951062397: goto L_0x01b9;
                default: goto L_0x01b7;
            }
        L_0x01b7:
            goto L_0x031c
        L_0x01b9:
            boolean r5 = r5.equals(r10)
            if (r5 == 0) goto L_0x031c
            r5 = r30
            goto L_0x031d
        L_0x01c3:
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x031c
            r5 = r28
            goto L_0x031d
        L_0x01cd:
            boolean r5 = r5.equals(r12)
            if (r5 == 0) goto L_0x031c
            r5 = r27
            goto L_0x031d
        L_0x01d7:
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x031c
            r5 = 3
            goto L_0x031d
        L_0x01e0:
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L_0x031c
            r5 = r23
            goto L_0x031d
        L_0x01ea:
            boolean r5 = r5.equals(r9)
            if (r5 == 0) goto L_0x031c
            r5 = r21
            goto L_0x031d
        L_0x01f4:
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L_0x031c
            r5 = 8
            goto L_0x031d
        L_0x01fe:
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L_0x031c
            r5 = r20
            goto L_0x031d
        L_0x0208:
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x031c
            r5 = 24
            goto L_0x031d
        L_0x0212:
            boolean r5 = r5.equals(r14)
            if (r5 == 0) goto L_0x031c
            r5 = 25
            goto L_0x031d
        L_0x021c:
            boolean r5 = r5.equals(r15)
            if (r5 == 0) goto L_0x031c
            r5 = 26
            goto L_0x031d
        L_0x0226:
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x031c
            r5 = r45
            goto L_0x031d
        L_0x0230:
            java.lang.String r13 = "V_THEORA"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 10
            goto L_0x031d
        L_0x023c:
            java.lang.String r13 = "S_HDMV/PGS"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 31
            goto L_0x031d
        L_0x0248:
            java.lang.String r13 = "V_VP9"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 1
            goto L_0x031d
        L_0x0253:
            java.lang.String r13 = "V_VP8"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 0
            goto L_0x031d
        L_0x025e:
            java.lang.String r13 = "V_AV1"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 2
            goto L_0x031d
        L_0x0269:
            java.lang.String r13 = "A_DTS"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 19
            goto L_0x031d
        L_0x0275:
            java.lang.String r13 = "A_AC3"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 16
            goto L_0x031d
        L_0x0281:
            java.lang.String r13 = "A_AAC"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 13
            goto L_0x031d
        L_0x028d:
            java.lang.String r13 = "A_DTS/LOSSLESS"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 21
            goto L_0x031d
        L_0x0299:
            java.lang.String r13 = "S_VOBSUB"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 30
            goto L_0x031d
        L_0x02a5:
            java.lang.String r13 = "V_MPEG4/ISO/AVC"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 7
            goto L_0x031d
        L_0x02b0:
            java.lang.String r13 = "V_MPEG4/ISO/ASP"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 5
            goto L_0x031d
        L_0x02bb:
            java.lang.String r13 = "S_DVBSUB"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 32
            goto L_0x031d
        L_0x02c6:
            java.lang.String r13 = "V_MS/VFW/FOURCC"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 9
            goto L_0x031d
        L_0x02d1:
            java.lang.String r13 = "A_MPEG/L3"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 15
            goto L_0x031d
        L_0x02dc:
            java.lang.String r13 = "A_MPEG/L2"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 14
            goto L_0x031d
        L_0x02e7:
            java.lang.String r13 = "A_VORBIS"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 12
            goto L_0x031d
        L_0x02f2:
            java.lang.String r13 = "A_TRUEHD"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 18
            goto L_0x031d
        L_0x02fd:
            java.lang.String r13 = "A_MS/ACM"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 23
            goto L_0x031d
        L_0x0308:
            java.lang.String r13 = "V_MPEG4/ISO/SP"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 4
            goto L_0x031d
        L_0x0312:
            java.lang.String r13 = "V_MPEG4/ISO/AP"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L_0x031c
            r5 = 6
            goto L_0x031d
        L_0x031c:
            r5 = -1
        L_0x031d:
            switch(r5) {
                case 0: goto L_0x0323;
                case 1: goto L_0x0323;
                case 2: goto L_0x0323;
                case 3: goto L_0x0323;
                case 4: goto L_0x0323;
                case 5: goto L_0x0323;
                case 6: goto L_0x0323;
                case 7: goto L_0x0323;
                case 8: goto L_0x0323;
                case 9: goto L_0x0323;
                case 10: goto L_0x0323;
                case 11: goto L_0x0323;
                case 12: goto L_0x0323;
                case 13: goto L_0x0323;
                case 14: goto L_0x0323;
                case 15: goto L_0x0323;
                case 16: goto L_0x0323;
                case 17: goto L_0x0323;
                case 18: goto L_0x0323;
                case 19: goto L_0x0323;
                case 20: goto L_0x0323;
                case 21: goto L_0x0323;
                case 22: goto L_0x0323;
                case 23: goto L_0x0323;
                case 24: goto L_0x0323;
                case 25: goto L_0x0323;
                case 26: goto L_0x0323;
                case 27: goto L_0x0323;
                case 28: goto L_0x0323;
                case 29: goto L_0x0323;
                case 30: goto L_0x0323;
                case 31: goto L_0x0323;
                case 32: goto L_0x0323;
                default: goto L_0x0320;
            }
        L_0x0320:
            r2 = 0
            goto L_0x0a56
        L_0x0323:
            com.google.android.gms.internal.ads.K r5 = r0.f13375d0
            int r13 = r1.f13160d
            java.lang.String r0 = r1.f13159c
            int r32 = r0.hashCode()
            r33 = r5
            r5 = 4
            switch(r32) {
                case -2095576542: goto L_0x048e;
                case -2095575984: goto L_0x0484;
                case -1985379776: goto L_0x0479;
                case -1784763192: goto L_0x046e;
                case -1730367663: goto L_0x0463;
                case -1482641358: goto L_0x0458;
                case -1482641357: goto L_0x044d;
                case -1373388978: goto L_0x0442;
                case -933872740: goto L_0x0437;
                case -538363189: goto L_0x042c;
                case -538363109: goto L_0x0421;
                case -425012669: goto L_0x0415;
                case -356037306: goto L_0x0409;
                case 62923557: goto L_0x03fd;
                case 62923603: goto L_0x03f1;
                case 62927045: goto L_0x03e5;
                case 82318131: goto L_0x03da;
                case 82338133: goto L_0x03cf;
                case 82338134: goto L_0x03c4;
                case 99146302: goto L_0x03b8;
                case 444813526: goto L_0x03ac;
                case 542569478: goto L_0x03a2;
                case 635596514: goto L_0x0398;
                case 725948237: goto L_0x038e;
                case 725957860: goto L_0x0384;
                case 738597099: goto L_0x037a;
                case 855502857: goto L_0x0370;
                case 1045209816: goto L_0x0366;
                case 1422270023: goto L_0x035c;
                case 1809237540: goto L_0x0353;
                case 1950749482: goto L_0x0349;
                case 1950789798: goto L_0x033f;
                case 1951062397: goto L_0x0335;
                default: goto L_0x0333;
            }
        L_0x0333:
            goto L_0x0498
        L_0x0335:
            boolean r2 = r0.equals(r10)
            if (r2 == 0) goto L_0x0498
            r2 = 12
            goto L_0x0499
        L_0x033f:
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = r28
            goto L_0x0499
        L_0x0349:
            boolean r2 = r0.equals(r12)
            if (r2 == 0) goto L_0x0498
            r2 = r27
            goto L_0x0499
        L_0x0353:
            boolean r2 = r0.equals(r6)
            if (r2 == 0) goto L_0x0498
            r2 = 3
            goto L_0x0499
        L_0x035c:
            boolean r2 = r0.equals(r7)
            if (r2 == 0) goto L_0x0498
            r2 = r23
            goto L_0x0499
        L_0x0366:
            boolean r2 = r0.equals(r9)
            if (r2 == 0) goto L_0x0498
            r2 = r21
            goto L_0x0499
        L_0x0370:
            boolean r2 = r0.equals(r8)
            if (r2 == 0) goto L_0x0498
            r2 = 8
            goto L_0x0499
        L_0x037a:
            boolean r2 = r0.equals(r3)
            if (r2 == 0) goto L_0x0498
            r2 = r20
            goto L_0x0499
        L_0x0384:
            boolean r2 = r0.equals(r4)
            if (r2 == 0) goto L_0x0498
            r2 = 24
            goto L_0x0499
        L_0x038e:
            boolean r2 = r0.equals(r14)
            if (r2 == 0) goto L_0x0498
            r2 = 25
            goto L_0x0499
        L_0x0398:
            boolean r2 = r0.equals(r15)
            if (r2 == 0) goto L_0x0498
            r2 = 26
            goto L_0x0499
        L_0x03a2:
            boolean r2 = r0.equals(r11)
            if (r2 == 0) goto L_0x0498
            r2 = r45
            goto L_0x0499
        L_0x03ac:
            java.lang.String r2 = "V_THEORA"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 10
            goto L_0x0499
        L_0x03b8:
            java.lang.String r2 = "S_HDMV/PGS"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 31
            goto L_0x0499
        L_0x03c4:
            java.lang.String r2 = "V_VP9"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 1
            goto L_0x0499
        L_0x03cf:
            java.lang.String r2 = "V_VP8"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 0
            goto L_0x0499
        L_0x03da:
            java.lang.String r2 = "V_AV1"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 2
            goto L_0x0499
        L_0x03e5:
            java.lang.String r2 = "A_DTS"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 19
            goto L_0x0499
        L_0x03f1:
            java.lang.String r2 = "A_AC3"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 16
            goto L_0x0499
        L_0x03fd:
            java.lang.String r2 = "A_AAC"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 13
            goto L_0x0499
        L_0x0409:
            java.lang.String r2 = "A_DTS/LOSSLESS"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 21
            goto L_0x0499
        L_0x0415:
            java.lang.String r2 = "S_VOBSUB"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 30
            goto L_0x0499
        L_0x0421:
            java.lang.String r2 = "V_MPEG4/ISO/AVC"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 7
            goto L_0x0499
        L_0x042c:
            java.lang.String r2 = "V_MPEG4/ISO/ASP"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 5
            goto L_0x0499
        L_0x0437:
            java.lang.String r2 = "S_DVBSUB"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 32
            goto L_0x0499
        L_0x0442:
            java.lang.String r2 = "V_MS/VFW/FOURCC"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 9
            goto L_0x0499
        L_0x044d:
            java.lang.String r2 = "A_MPEG/L3"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 15
            goto L_0x0499
        L_0x0458:
            java.lang.String r2 = "A_MPEG/L2"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 14
            goto L_0x0499
        L_0x0463:
            java.lang.String r2 = "A_VORBIS"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = r30
            goto L_0x0499
        L_0x046e:
            java.lang.String r2 = "A_TRUEHD"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 18
            goto L_0x0499
        L_0x0479:
            java.lang.String r2 = "A_MS/ACM"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 23
            goto L_0x0499
        L_0x0484:
            java.lang.String r2 = "V_MPEG4/ISO/SP"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = r5
            goto L_0x0499
        L_0x048e:
            java.lang.String r2 = "V_MPEG4/ISO/AP"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0498
            r2 = 6
            goto L_0x0499
        L_0x0498:
            r2 = -1
        L_0x0499:
            java.lang.String r3 = "audio/raw"
            java.lang.String r4 = "audio/x-unknown"
            java.lang.String r6 = ". Setting mimeType to audio/x-unknown"
            switch(r2) {
                case 0: goto L_0x0803;
                case 1: goto L_0x07f5;
                case 2: goto L_0x07e7;
                case 3: goto L_0x07e2;
                case 4: goto L_0x07d1;
                case 5: goto L_0x07d1;
                case 6: goto L_0x07d1;
                case 7: goto L_0x07b6;
                case 8: goto L_0x0798;
                case 9: goto L_0x06ed;
                case 10: goto L_0x06e7;
                case 11: goto L_0x066a;
                case 12: goto L_0x0624;
                case 13: goto L_0x05fc;
                case 14: goto L_0x05f6;
                case 15: goto L_0x05f0;
                case 16: goto L_0x05ec;
                case 17: goto L_0x05e8;
                case 18: goto L_0x05dd;
                case 19: goto L_0x05d9;
                case 20: goto L_0x05d9;
                case 21: goto L_0x05d5;
                case 22: goto L_0x05c9;
                case 23: goto L_0x0561;
                case 24: goto L_0x0540;
                case 25: goto L_0x0508;
                case 26: goto L_0x04e6;
                case 27: goto L_0x04e3;
                case 28: goto L_0x04d4;
                case 29: goto L_0x04d1;
                case 30: goto L_0x04c6;
                case 31: goto L_0x04c1;
                case 32: goto L_0x04aa;
                default: goto L_0x04a2;
            }
        L_0x04a2:
            java.lang.String r0 = "Unrecognized codec identifier."
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x04aa:
            byte[] r2 = new byte[r5]
            byte[] r0 = r1.a(r0)
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r2, r3, r5)
            com.google.android.gms.internal.ads.bv r0 = com.google.android.gms.internal.ads.Mu.r(r2)
            java.lang.String r3 = "application/dvbsubs"
        L_0x04ba:
            r2 = r0
            r0 = -1
        L_0x04bc:
            r4 = 0
            r5 = -1
        L_0x04be:
            r7 = 3
            goto L_0x0808
        L_0x04c1:
            java.lang.String r3 = "application/pgs"
        L_0x04c3:
            r0 = -1
        L_0x04c4:
            r2 = 0
            goto L_0x04bc
        L_0x04c6:
            byte[] r0 = r1.a(r0)
            com.google.android.gms.internal.ads.bv r0 = com.google.android.gms.internal.ads.Mu.r(r0)
            java.lang.String r3 = "application/vobsub"
            goto L_0x04ba
        L_0x04d1:
            java.lang.String r3 = "text/vtt"
            goto L_0x04c3
        L_0x04d4:
            java.lang.String r0 = r1.f13159c
            byte[] r0 = r1.a(r0)
            byte[] r2 = f13341g0
            com.google.android.gms.internal.ads.bv r0 = com.google.android.gms.internal.ads.Mu.s(r2, r0)
            java.lang.String r3 = "text/x-ssa"
            goto L_0x04ba
        L_0x04e3:
            java.lang.String r3 = "application/x-subrip"
            goto L_0x04c3
        L_0x04e6:
            int r0 = r1.f13148R
            r2 = 32
            if (r0 != r2) goto L_0x04f0
        L_0x04ec:
            r0 = -1
            r2 = 0
            r4 = 0
            goto L_0x04be
        L_0x04f0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported floating point PCM bit depth: "
            r2.<init>(r3)
            r2.append(r0)
            r2.append(r6)
            java.lang.String r0 = r2.toString()
            r2 = r31
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
        L_0x0506:
            r3 = r4
            goto L_0x04c3
        L_0x0508:
            r2 = r31
            int r0 = r1.f13148R
            r5 = 8
            if (r0 != r5) goto L_0x0515
            r0 = -1
            r2 = 0
            r4 = 0
            r5 = 3
            goto L_0x04be
        L_0x0515:
            r5 = 16
            if (r0 != r5) goto L_0x051d
            r0 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x051b:
            r5 = r0
            goto L_0x04ec
        L_0x051d:
            r5 = 24
            if (r0 != r5) goto L_0x0524
            r0 = 1342177280(0x50000000, float:8.5899346E9)
            goto L_0x051b
        L_0x0524:
            r5 = 32
            if (r0 != r5) goto L_0x052b
            r0 = 1610612736(0x60000000, float:3.6893488E19)
            goto L_0x051b
        L_0x052b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Unsupported big endian PCM bit depth: "
            r3.<init>(r5)
            r3.append(r0)
            r3.append(r6)
            java.lang.String r0 = r3.toString()
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
            goto L_0x0506
        L_0x0540:
            r2 = r31
            int r0 = r1.f13148R
            int r0 = com.google.android.gms.internal.ads.So.r(r0)
            if (r0 != 0) goto L_0x051b
            int r0 = r1.f13148R
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Unsupported little endian PCM bit depth: "
            r3.<init>(r5)
            r3.append(r0)
            r3.append(r6)
            java.lang.String r0 = r3.toString()
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
            goto L_0x0506
        L_0x0561:
            r2 = r31
            com.google.android.gms.internal.ads.fn r0 = new com.google.android.gms.internal.ads.fn
            java.lang.String r5 = r1.f13159c
            byte[] r5 = r1.a(r5)
            r0.<init>((byte[]) r5)
            int r5 = r0.t()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x05c1 }
            r7 = 1
            if (r5 != r7) goto L_0x0576
            goto L_0x059a
        L_0x0576:
            r7 = 65534(0xfffe, float:9.1833E-41)
            if (r5 != r7) goto L_0x05ba
            r5 = 24
            r0.j(r5)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x05c1 }
            long r7 = r0.C()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x05c1 }
            java.util.UUID r5 = f13344j0     // Catch:{ ArrayIndexOutOfBoundsException -> 0x05c1 }
            long r9 = r5.getMostSignificantBits()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x05c1 }
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x05ba
            long r7 = r0.C()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x05c1 }
            long r9 = r5.getLeastSignificantBits()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x05c1 }
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x05ba
        L_0x059a:
            int r0 = r1.f13148R
            int r0 = com.google.android.gms.internal.ads.So.r(r0)
            if (r0 != 0) goto L_0x051b
            int r0 = r1.f13148R
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Unsupported PCM bit depth: "
            r3.<init>(r5)
            r3.append(r0)
            r3.append(r6)
            java.lang.String r0 = r3.toString()
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
            goto L_0x0506
        L_0x05ba:
            java.lang.String r0 = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
            goto L_0x0506
        L_0x05c1:
            java.lang.String r0 = "Error parsing MS/ACM codec private"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x05c9:
            byte[] r0 = r1.a(r0)
            java.util.List r0 = java.util.Collections.singletonList(r0)
            java.lang.String r3 = "audio/flac"
            goto L_0x04ba
        L_0x05d5:
            java.lang.String r3 = "audio/vnd.dts.hd"
            goto L_0x04c3
        L_0x05d9:
            java.lang.String r3 = "audio/vnd.dts"
            goto L_0x04c3
        L_0x05dd:
            com.google.android.gms.internal.ads.d0 r0 = new com.google.android.gms.internal.ads.d0
            r0.<init>()
            r1.f13151V = r0
            java.lang.String r3 = "audio/true-hd"
            goto L_0x04c3
        L_0x05e8:
            java.lang.String r3 = "audio/eac3"
            goto L_0x04c3
        L_0x05ec:
            java.lang.String r3 = "audio/ac3"
            goto L_0x04c3
        L_0x05f0:
            r0 = 4096(0x1000, float:5.74E-42)
            java.lang.String r3 = "audio/mpeg"
            goto L_0x04c4
        L_0x05f6:
            r0 = 4096(0x1000, float:5.74E-42)
            java.lang.String r3 = "audio/mpeg-L2"
            goto L_0x04c4
        L_0x05fc:
            byte[] r0 = r1.a(r0)
            java.util.List r0 = java.util.Collections.singletonList(r0)
            byte[] r2 = r1.f13167l
            com.google.android.gms.internal.ads.e0 r3 = new com.google.android.gms.internal.ads.e0
            int r4 = r2.length
            r3.<init>(r4, r2)
            r2 = 0
            com.google.android.gms.internal.ads.v r3 = com.google.android.gms.internal.ads.C1554pb.h(r3, r2)
            int r2 = r3.f17120b
            r1.f13149S = r2
            int r2 = r3.f17121c
            r1.f13147Q = r2
            java.lang.String r2 = r3.f17119a
            java.lang.String r3 = "audio/mp4a-latm"
            r4 = r2
            r5 = -1
            r7 = 3
            r2 = r0
            r0 = -1
            goto L_0x0808
        L_0x0624:
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 3
            r0.<init>(r2)
            java.lang.String r2 = r1.f13159c
            byte[] r2 = r1.a(r2)
            r0.add(r2)
            r22 = 8
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r22)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r2 = r2.order(r3)
            long r4 = r1.f13150T
            java.nio.ByteBuffer r2 = r2.putLong(r4)
            byte[] r2 = r2.array()
            r0.add(r2)
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r22)
            java.nio.ByteBuffer r2 = r2.order(r3)
            long r3 = r1.U
            java.nio.ByteBuffer r2 = r2.putLong(r3)
            byte[] r2 = r2.array()
            r0.add(r2)
            r2 = 5760(0x1680, float:8.071E-42)
            java.lang.String r3 = "audio/opus"
            r4 = r2
            r2 = r0
            r0 = r4
            goto L_0x04bc
        L_0x066a:
            byte[] r0 = r1.a(r0)
            java.lang.String r2 = "Error parsing vorbis codec private"
            r24 = 0
            byte r3 = r0[r24]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r4 = 2
            if (r3 != r4) goto L_0x06dc
            r3 = 1
            r4 = 0
        L_0x0679:
            byte r5 = r0[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            int r3 = r3 + 1
            r6 = 255(0xff, float:3.57E-43)
            r5 = r5 & r6
            if (r5 != r6) goto L_0x0685
            int r4 = r4 + 255
            goto L_0x0679
        L_0x0685:
            int r4 = r4 + r5
            r5 = 0
        L_0x0687:
            byte r7 = r0[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            int r3 = r3 + 1
            r7 = r7 & r6
            if (r7 != r6) goto L_0x0691
            int r5 = r5 + 255
            goto L_0x0687
        L_0x0691:
            int r5 = r5 + r7
            byte r6 = r0[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r7 = 1
            if (r6 != r7) goto L_0x06d6
            byte[] r6 = new byte[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r7 = 0
            java.lang.System.arraycopy(r0, r3, r6, r7, r4)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            int r3 = r3 + r4
            byte r4 = r0[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r7 = 3
            if (r4 != r7) goto L_0x06d0
            int r3 = r3 + r5
            byte r4 = r0[r3]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r5 = 5
            if (r4 != r5) goto L_0x06ca
            int r4 = r0.length     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            int r4 = r4 - r3
            byte[] r5 = new byte[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r8 = 0
            java.lang.System.arraycopy(r0, r3, r5, r8, r4)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r4 = 2
            r0.<init>(r4)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r0.add(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r0.add(r5)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06c8 }
            r2 = 8192(0x2000, float:1.14794E-41)
            java.lang.String r3 = "audio/vorbis"
            r4 = r2
            r2 = r0
            r0 = r4
        L_0x06c4:
            r4 = 0
        L_0x06c5:
            r5 = -1
            goto L_0x0808
        L_0x06c8:
            r1 = 0
            goto L_0x06e2
        L_0x06ca:
            r1 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r1, r2)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
            throw r0     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
        L_0x06d0:
            r1 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r1, r2)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
            throw r0     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
        L_0x06d6:
            r1 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r1, r2)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
            throw r0     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
        L_0x06dc:
            r1 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r1, r2)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
            throw r0     // Catch:{ ArrayIndexOutOfBoundsException -> 0x06e2 }
        L_0x06e2:
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r1, r2)
            throw r0
        L_0x06e7:
            r7 = 3
            java.lang.String r3 = "video/x-unknown"
        L_0x06ea:
            r0 = -1
            r2 = 0
            goto L_0x06c4
        L_0x06ed:
            r2 = r31
            r7 = 3
            com.google.android.gms.internal.ads.fn r0 = new com.google.android.gms.internal.ads.fn
            java.lang.String r3 = r1.f13159c
            byte[] r3 = r1.a(r3)
            r0.<init>((byte[]) r3)
            r5 = 16
            r0.k(r5)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            long r3 = r0.B()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            r5 = 1482049860(0x58564944, double:7.322299212E-315)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x0719
            android.util.Pair r0 = new android.util.Pair     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            java.lang.String r2 = "video/divx"
            r5 = 0
            r0.<init>(r2, r5)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0791 }
        L_0x0713:
            r5 = 0
            goto L_0x0780
        L_0x0716:
            r5 = 0
            goto L_0x0791
        L_0x0719:
            r5 = 859189832(0x33363248, double:4.244961792E-315)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x0729
            android.util.Pair r0 = new android.util.Pair     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            java.lang.String r2 = "video/3gpp"
            r5 = 0
            r0.<init>(r2, r5)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0791 }
            goto L_0x0713
        L_0x0729:
            r5 = 826496599(0x31435657, double:4.08343576E-315)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x0773
            int r2 = r0.f14190b     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            int r2 = r2 + 20
            byte[] r0 = r0.f14189a     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
        L_0x0736:
            int r3 = r0.length     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            int r4 = r3 + -4
            if (r2 >= r4) goto L_0x0769
            byte r4 = r0[r2]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            int r5 = r2 + 1
            if (r4 != 0) goto L_0x0765
            byte r4 = r0[r5]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            if (r4 != 0) goto L_0x0765
            int r4 = r2 + 2
            byte r4 = r0[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            r6 = 1
            if (r4 != r6) goto L_0x0765
            int r4 = r2 + 3
            byte r4 = r0[r4]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            r6 = 15
            if (r4 != r6) goto L_0x0767
            byte[] r0 = java.util.Arrays.copyOfRange(r0, r2, r3)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            android.util.Pair r2 = new android.util.Pair     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            java.lang.String r3 = "video/wvc1"
            java.util.List r0 = java.util.Collections.singletonList(r0)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            r2.<init>(r3, r0)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
            r0 = r2
            goto L_0x0713
        L_0x0765:
            r6 = 15
        L_0x0767:
            r2 = r5
            goto L_0x0736
        L_0x0769:
            java.lang.String r0 = "Failed to find FourCC VC1 initialization data"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0771 }
            throw r0     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0716 }
        L_0x0771:
            r5 = r2
            goto L_0x0791
        L_0x0773:
            java.lang.String r0 = "Unknown FourCC. Setting mimeType to video/x-unknown"
            com.google.android.gms.internal.ads.Ih.M(r2, r0)
            android.util.Pair r0 = new android.util.Pair
            java.lang.String r2 = "video/x-unknown"
            r5 = 0
            r0.<init>(r2, r5)
        L_0x0780:
            java.lang.Object r2 = r0.first
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r0 = r0.second
            r17 = r0
            java.util.List r17 = (java.util.List) r17
            r4 = r5
            r2 = r17
        L_0x078e:
            r0 = -1
            goto L_0x06c5
        L_0x0791:
            java.lang.String r0 = "Error parsing FourCC private data"
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r5, r0)
            throw r0
        L_0x0798:
            r5 = 0
            r7 = 3
            com.google.android.gms.internal.ads.fn r0 = new com.google.android.gms.internal.ads.fn
            java.lang.String r2 = r1.f13159c
            byte[] r2 = r1.a(r2)
            r0.<init>((byte[]) r2)
            r2 = 0
            com.google.android.gms.internal.ads.Q r0 = com.google.android.gms.internal.ads.Q.a(r0, r2, r5)
            int r2 = r0.f11451b
            r1.f13157a0 = r2
            java.util.List r2 = r0.f11450a
            java.lang.String r0 = r0.f11460l
            java.lang.String r3 = "video/hevc"
        L_0x07b4:
            r4 = r0
            goto L_0x078e
        L_0x07b6:
            r7 = 3
            com.google.android.gms.internal.ads.fn r0 = new com.google.android.gms.internal.ads.fn
            java.lang.String r2 = r1.f13159c
            byte[] r2 = r1.a(r2)
            r0.<init>((byte[]) r2)
            com.google.android.gms.internal.ads.x r0 = com.google.android.gms.internal.ads.C1886x.a(r0)
            int r2 = r0.f17449b
            r1.f13157a0 = r2
            java.util.ArrayList r2 = r0.f17448a
            java.lang.String r0 = r0.f17458l
            java.lang.String r3 = "video/avc"
            goto L_0x07b4
        L_0x07d1:
            r7 = 3
            byte[] r0 = r1.f13167l
            if (r0 != 0) goto L_0x07d8
            r0 = 0
            goto L_0x07dc
        L_0x07d8:
            java.util.List r0 = java.util.Collections.singletonList(r0)
        L_0x07dc:
            java.lang.String r3 = "video/mp4v-es"
        L_0x07de:
            r2 = r0
            r0 = -1
            goto L_0x06c4
        L_0x07e2:
            r7 = 3
            java.lang.String r3 = "video/mpeg2"
            goto L_0x06ea
        L_0x07e7:
            r7 = 3
            byte[] r0 = r1.f13167l
            if (r0 != 0) goto L_0x07ee
            r0 = 0
            goto L_0x07f2
        L_0x07ee:
            com.google.android.gms.internal.ads.bv r0 = com.google.android.gms.internal.ads.Mu.r(r0)
        L_0x07f2:
            java.lang.String r3 = "video/av01"
            goto L_0x07de
        L_0x07f5:
            r7 = 3
            byte[] r0 = r1.f13167l
            if (r0 != 0) goto L_0x07fc
            r0 = 0
            goto L_0x0800
        L_0x07fc:
            com.google.android.gms.internal.ads.bv r0 = com.google.android.gms.internal.ads.Mu.r(r0)
        L_0x0800:
            java.lang.String r3 = "video/x-vnd.on2.vp9"
            goto L_0x07de
        L_0x0803:
            r7 = 3
            java.lang.String r3 = "video/x-vnd.on2.vp8"
            goto L_0x06ea
        L_0x0808:
            byte[] r6 = r1.f13146P
            if (r6 == 0) goto L_0x081d
            com.google.android.gms.internal.ads.fn r6 = new com.google.android.gms.internal.ads.fn
            byte[] r8 = r1.f13146P
            r6.<init>((byte[]) r8)
            com.google.android.gms.internal.ads.lx r6 = com.google.android.gms.internal.ads.C1400lx.a(r6)
            if (r6 == 0) goto L_0x081d
            java.lang.String r4 = r6.f15146b
            java.lang.String r3 = "video/dolby-vision"
        L_0x081d:
            boolean r6 = r1.f13153X
            boolean r8 = r1.f13152W
            r9 = 1
            if (r9 == r8) goto L_0x0826
            r8 = 0
            goto L_0x0827
        L_0x0826:
            r8 = 2
        L_0x0827:
            r6 = r6 | r8
            com.google.android.gms.internal.ads.yG r8 = new com.google.android.gms.internal.ads.yG
            r8.<init>()
            boolean r9 = com.google.android.gms.internal.ads.O5.h(r3)
            if (r9 == 0) goto L_0x0840
            int r7 = r1.f13147Q
            r8.f17725B = r7
            int r7 = r1.f13149S
            r8.f17726C = r7
            r8.f17727D = r5
            r7 = 1
            goto L_0x0a06
        L_0x0840:
            boolean r5 = com.google.android.gms.internal.ads.O5.j(r3)
            if (r5 == 0) goto L_0x09cd
            int r5 = r1.f13174s
            if (r5 != 0) goto L_0x085c
            int r5 = r1.f13172q
            r7 = -1
            if (r5 != r7) goto L_0x0851
            int r5 = r1.f13169n
        L_0x0851:
            r1.f13172q = r5
            int r5 = r1.f13173r
            if (r5 != r7) goto L_0x0859
            int r5 = r1.f13170o
        L_0x0859:
            r1.f13173r = r5
            goto L_0x085d
        L_0x085c:
            r7 = -1
        L_0x085d:
            int r5 = r1.f13172q
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r5 == r7) goto L_0x0871
            int r10 = r1.f13173r
            if (r10 == r7) goto L_0x0871
            int r11 = r1.f13170o
            int r11 = r11 * r5
            int r5 = r1.f13169n
            int r5 = r5 * r10
            float r10 = (float) r11
            float r5 = (float) r5
            float r10 = r10 / r5
            goto L_0x0872
        L_0x0871:
            r10 = r9
        L_0x0872:
            boolean r5 = r1.f13181z
            if (r5 == 0) goto L_0x094d
            float r5 = r1.f13137F
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13138G
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13139H
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.I
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13140J
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13141K
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13142L
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13143M
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13144N
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x08b2
            float r5 = r1.f13145O
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x08b6
        L_0x08b2:
            r40 = 0
            goto L_0x0933
        L_0x08b6:
            r5 = 25
            byte[] r5 = new byte[r5]
            java.nio.ByteBuffer r9 = java.nio.ByteBuffer.wrap(r5)
            java.nio.ByteOrder r11 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r9 = r9.order(r11)
            r11 = 0
            r9.put(r11)
            float r11 = r1.f13137F
            r12 = 1195593728(0x47435000, float:50000.0)
            float r11 = r11 * r12
            r14 = 1056964608(0x3f000000, float:0.5)
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13138G
            float r11 = r11 * r12
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13139H
            float r11 = r11 * r12
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.I
            float r11 = r11 * r12
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13140J
            float r11 = r11 * r12
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13141K
            float r11 = r11 * r12
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13142L
            float r11 = r11 * r12
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13143M
            float r11 = r11 * r12
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13144N
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            float r11 = r1.f13145O
            float r11 = r11 + r14
            int r11 = (int) r11
            short r11 = (short) r11
            r9.putShort(r11)
            int r11 = r1.f13136D
            short r11 = (short) r11
            r9.putShort(r11)
            int r11 = r1.E
            short r11 = (short) r11
            r9.putShort(r11)
            r40 = r5
        L_0x0933:
            int r5 = r1.f13133A
            int r9 = r1.f13135C
            int r11 = r1.f13134B
            int r12 = r1.f13171p
            com.google.android.gms.internal.ads.SD r34 = new com.google.android.gms.internal.ads.SD
            r39 = r12
            r35 = r5
            r36 = r9
            r37 = r11
            r38 = r12
            r34.<init>(r35, r36, r37, r38, r39, r40)
            r5 = r34
            goto L_0x094e
        L_0x094d:
            r5 = 0
        L_0x094e:
            java.lang.String r9 = r1.f13158b
            if (r9 == 0) goto L_0x0966
            java.util.Map r11 = k0
            boolean r9 = r11.containsKey(r9)
            if (r9 == 0) goto L_0x0966
            java.lang.String r7 = r1.f13158b
            java.lang.Object r7 = r11.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
        L_0x0966:
            int r9 = r1.f13175t
            if (r9 != 0) goto L_0x09b5
            float r9 = r1.f13176u
            r11 = 0
            int r9 = java.lang.Float.compare(r9, r11)
            if (r9 != 0) goto L_0x09b5
            float r9 = r1.f13177v
            int r9 = java.lang.Float.compare(r9, r11)
            if (r9 != 0) goto L_0x09b5
            float r9 = r1.f13178w
            int r9 = java.lang.Float.compare(r9, r11)
            if (r9 != 0) goto L_0x0985
            r7 = 0
            goto L_0x09b5
        L_0x0985:
            float r9 = r1.f13178w
            r11 = 1119092736(0x42b40000, float:90.0)
            int r9 = java.lang.Float.compare(r9, r11)
            if (r9 != 0) goto L_0x0992
            r7 = 90
            goto L_0x09b5
        L_0x0992:
            float r9 = r1.f13178w
            r11 = -1020002304(0xffffffffc3340000, float:-180.0)
            int r9 = java.lang.Float.compare(r9, r11)
            if (r9 == 0) goto L_0x09a6
            float r9 = r1.f13178w
            r11 = 1127481344(0x43340000, float:180.0)
            int r9 = java.lang.Float.compare(r9, r11)
            if (r9 != 0) goto L_0x09a9
        L_0x09a6:
            r7 = 180(0xb4, float:2.52E-43)
            goto L_0x09b5
        L_0x09a9:
            float r9 = r1.f13178w
            r11 = -1028390912(0xffffffffc2b40000, float:-90.0)
            int r9 = java.lang.Float.compare(r9, r11)
            if (r9 != 0) goto L_0x09b5
            r7 = 270(0x10e, float:3.78E-43)
        L_0x09b5:
            int r9 = r1.f13169n
            r8.f17748s = r9
            int r9 = r1.f13170o
            r8.f17749t = r9
            r8.f17752w = r10
            r8.f17751v = r7
            byte[] r7 = r1.f13179x
            r8.f17753x = r7
            int r7 = r1.f13180y
            r8.f17754y = r7
            r8.f17755z = r5
            r7 = 2
            goto L_0x0a06
        L_0x09cd:
            java.lang.String r5 = "application/x-subrip"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x0a06
            java.lang.String r5 = "text/x-ssa"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x0a06
            java.lang.String r5 = "text/vtt"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x0a06
            java.lang.String r5 = "application/vobsub"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x0a06
            java.lang.String r5 = "application/pgs"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x0a06
            java.lang.String r5 = "application/dvbsubs"
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L_0x09fe
            goto L_0x0a06
        L_0x09fe:
            java.lang.String r0 = "Unexpected MIME type."
            r2 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r2, r0)
            throw r0
        L_0x0a06:
            java.lang.String r5 = r1.f13158b
            if (r5 == 0) goto L_0x0a16
            java.util.Map r9 = k0
            boolean r5 = r9.containsKey(r5)
            if (r5 != 0) goto L_0x0a16
            java.lang.String r5 = r1.f13158b
            r8.f17732b = r5
        L_0x0a16:
            r8.c(r13)
            boolean r5 = r1.f13156a
            r9 = 1
            if (r9 == r5) goto L_0x0a21
            java.lang.String r12 = "video/x-matroska"
            goto L_0x0a23
        L_0x0a21:
            r12 = r26
        L_0x0a23:
            r8.a(r12)
            r8.d(r3)
            r8.f17742m = r0
            java.lang.String r0 = r1.f13154Y
            r8.f17734d = r0
            r8.f17735e = r6
            r8.f17744o = r2
            r8.f17739i = r4
            com.google.android.gms.internal.ads.lF r0 = r1.f13168m
            r8.f17745p = r0
            com.google.android.gms.internal.ads.WG r0 = new com.google.android.gms.internal.ads.WG
            r0.<init>(r8)
            int r2 = r1.f13160d
            r3 = r33
            com.google.android.gms.internal.ads.c0 r2 = r3.r(r2, r7)
            r1.f13155Z = r2
            r2.f(r0)
            int r0 = r1.f13160d
            r2 = r29
            r2.put(r0, r1)
            r0 = r44
            goto L_0x0320
        L_0x0a56:
            r0.f13394w = r2
            return
        L_0x0a59:
            r2 = 0
            java.lang.String r1 = "CodecId is missing in TrackEntry element"
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0a61:
            int r1 = r0.I
            r4 = 2
            if (r1 != r4) goto L_0x0ae1
            int r1 = r0.f13357O
            java.lang.Object r1 = r2.get(r1)
            com.google.android.gms.internal.ads.a1 r1 = (com.google.android.gms.internal.ads.C0877a1) r1
            com.google.android.gms.internal.ads.c0 r2 = r1.f13155Z
            r2.getClass()
            long r2 = r0.f13362T
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x0a9d
            java.lang.String r2 = r1.f13159c
            boolean r2 = r10.equals(r2)
            if (r2 == 0) goto L_0x0a9d
            r22 = 8
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r22)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r2 = r2.order(r3)
            long r3 = r0.f13362T
            java.nio.ByteBuffer r2 = r2.putLong(r3)
            byte[] r2 = r2.array()
            int r3 = r2.length
            com.google.android.gms.internal.ads.fn r4 = r0.f13386o
            r4.h(r3, r2)
        L_0x0a9d:
            r2 = 0
            r3 = 0
        L_0x0a9f:
            int r4 = r0.f13355M
            if (r3 >= r4) goto L_0x0aab
            int[] r4 = r0.f13356N
            r4 = r4[r3]
            int r2 = r2 + r4
            int r3 = r3 + 1
            goto L_0x0a9f
        L_0x0aab:
            r3 = 0
        L_0x0aac:
            int r4 = r0.f13355M
            if (r3 >= r4) goto L_0x0ade
            long r4 = r0.f13352J
            int r6 = r1.f13162f
            int r6 = r6 * r3
            int r6 = r6 / 1000
            long r6 = (long) r6
            long r4 = r4 + r6
            int r6 = r0.f13359Q
            if (r3 != 0) goto L_0x0ac5
            boolean r3 = r0.f13361S
            if (r3 != 0) goto L_0x0ac3
            r6 = r6 | 1
        L_0x0ac3:
            r7 = 0
            goto L_0x0ac6
        L_0x0ac5:
            r7 = r3
        L_0x0ac6:
            int[] r3 = r0.f13356N
            r3 = r3[r7]
            int r2 = r2 - r3
            r41 = r6
            r6 = r2
            r42 = r4
            r5 = r3
            r2 = r42
            r4 = r41
            r0.k(r1, r2, r4, r5, r6)
            r18 = 1
            int r3 = r7 + 1
            r2 = r6
            goto L_0x0aac
        L_0x0ade:
            r2 = 0
            r0.I = r2
        L_0x0ae1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0922b1.a(int):void");
    }

    public final int b(E e4, C0877a1 a1Var, int i6, boolean z3) {
        int i7;
        int i8;
        int i9;
        E e6 = e4;
        C0877a1 a1Var2 = a1Var;
        int i10 = i6;
        if ("S_TEXT/UTF8".equals(a1Var2.f13159c)) {
            n(e6, f13340f0, i10);
            int i11 = this.f13363V;
            m();
            return i11;
        } else if ("S_TEXT/ASS".equals(a1Var2.f13159c)) {
            n(e6, f13342h0, i10);
            int i12 = this.f13363V;
            m();
            return i12;
        } else if ("S_TEXT/WEBVTT".equals(a1Var2.f13159c)) {
            n(e6, f13343i0, i10);
            int i13 = this.f13363V;
            m();
            return i13;
        } else {
            C0965c0 c0Var = a1Var2.f13155Z;
            boolean z6 = this.f13365X;
            boolean z7 = true;
            C1128fn fnVar = this.f13382k;
            if (!z6) {
                boolean z8 = a1Var2.f13165i;
                C1128fn fnVar2 = this.f13380h;
                if (z8) {
                    this.f13359Q &= -1073741825;
                    int i14 = 128;
                    if (!this.f13366Y) {
                        e6.A(fnVar2.f14189a, 0, 1, false);
                        this.U++;
                        byte b6 = fnVar2.f14189a[0];
                        if ((b6 & 128) != 128) {
                            this.f13371b0 = b6;
                            this.f13366Y = true;
                        } else {
                            throw X5.a((RuntimeException) null, "Extension bit is set in signal byte");
                        }
                    }
                    byte b7 = this.f13371b0;
                    if ((b7 & 1) == 1) {
                        byte b8 = b7 & 2;
                        this.f13359Q |= 1073741824;
                        if (!this.f13373c0) {
                            C1128fn fnVar3 = this.f13384m;
                            e6.A(fnVar3.f14189a, 0, 8, false);
                            this.U += 8;
                            this.f13373c0 = true;
                            if (b8 != 2) {
                                i14 = 0;
                            }
                            fnVar2.f14189a[0] = (byte) (i14 | 8);
                            fnVar2.j(0);
                            c0Var.b(fnVar2, 1, 1);
                            this.f13363V++;
                            fnVar3.j(0);
                            c0Var.b(fnVar3, 8, 1);
                            this.f13363V += 8;
                        }
                        if (b8 == 2) {
                            if (!this.f13367Z) {
                                e6.A(fnVar2.f14189a, 0, 1, false);
                                this.U++;
                                fnVar2.j(0);
                                this.f13369a0 = fnVar2.v();
                                this.f13367Z = true;
                            }
                            int i15 = this.f13369a0 * 4;
                            fnVar2.g(i15);
                            e6.A(fnVar2.f14189a, 0, i15, false);
                            this.U += i15;
                            int i16 = (this.f13369a0 >> 1) + 1;
                            int i17 = (i16 * 6) + 2;
                            ByteBuffer byteBuffer = this.f13387p;
                            if (byteBuffer == null || byteBuffer.capacity() < i17) {
                                this.f13387p = ByteBuffer.allocate(i17);
                            }
                            this.f13387p.position(0);
                            this.f13387p.putShort((short) i16);
                            int i18 = 0;
                            int i19 = 0;
                            while (true) {
                                i9 = this.f13369a0;
                                if (i18 >= i9) {
                                    break;
                                }
                                int y2 = fnVar2.y();
                                int i20 = y2 - i19;
                                if (i18 % 2 == 0) {
                                    this.f13387p.putShort((short) i20);
                                } else {
                                    this.f13387p.putInt(i20);
                                }
                                i18++;
                                i19 = y2;
                            }
                            int i21 = (i10 - this.U) - i19;
                            if ((i9 & 1) == 1) {
                                this.f13387p.putInt(i21);
                            } else {
                                this.f13387p.putShort((short) i21);
                                this.f13387p.putInt(0);
                            }
                            byte[] array = this.f13387p.array();
                            C1128fn fnVar4 = this.f13385n;
                            fnVar4.h(i17, array);
                            c0Var.b(fnVar4, i17, 1);
                            this.f13363V += i17;
                        }
                    }
                } else {
                    byte[] bArr = a1Var2.j;
                    if (bArr != null) {
                        fnVar.h(bArr.length, bArr);
                    }
                }
                if (!"A_OPUS".equals(a1Var2.f13159c) ? a1Var2.f13163g > 0 : z3) {
                    this.f13359Q |= 268435456;
                    this.f13386o.g(0);
                    int i22 = (fnVar.f14191c + i10) - this.U;
                    fnVar2.g(4);
                    byte[] bArr2 = fnVar2.f14189a;
                    bArr2[0] = (byte) ((i22 >> 24) & 255);
                    bArr2[1] = (byte) ((i22 >> 16) & 255);
                    bArr2[2] = (byte) ((i22 >> 8) & 255);
                    bArr2[3] = (byte) (i22 & 255);
                    c0Var.b(fnVar2, 4, 2);
                    this.f13363V += 4;
                }
                this.f13365X = true;
            }
            int i23 = i10 + fnVar.f14191c;
            if (!"V_MPEG4/ISO/AVC".equals(a1Var2.f13159c) && !"V_MPEGH/ISO/HEVC".equals(a1Var2.f13159c)) {
                if (a1Var2.f13151V != null) {
                    if (fnVar.f14191c != 0) {
                        z7 = false;
                    }
                    C7.k0(z7);
                    a1Var2.f13151V.c(e6);
                }
                while (true) {
                    int i24 = this.U;
                    if (i24 >= i23) {
                        break;
                    }
                    int i25 = i23 - i24;
                    int o6 = fnVar.o();
                    if (o6 > 0) {
                        i8 = Math.min(i25, o6);
                        c0Var.d(i8, fnVar);
                    } else {
                        i8 = c0Var.c(e6, i25, false);
                    }
                    this.U += i8;
                    this.f13363V += i8;
                }
            } else {
                C1128fn fnVar5 = this.f13379g;
                byte[] bArr3 = fnVar5.f14189a;
                bArr3[0] = 0;
                bArr3[1] = 0;
                bArr3[2] = 0;
                int i26 = a1Var2.f13157a0;
                int i27 = 4 - i26;
                while (this.U < i23) {
                    int i28 = this.f13364W;
                    if (i28 == 0) {
                        int min = Math.min(i26, fnVar.o());
                        e6.A(bArr3, i27 + min, i26 - min, false);
                        if (min > 0) {
                            fnVar.f(bArr3, i27, min);
                        }
                        this.U += i26;
                        fnVar5.j(0);
                        this.f13364W = fnVar5.y();
                        C1128fn fnVar6 = this.f13378f;
                        fnVar6.j(0);
                        c0Var.d(4, fnVar6);
                        this.f13363V += 4;
                    } else {
                        int o7 = fnVar.o();
                        if (o7 > 0) {
                            i7 = Math.min(i28, o7);
                            c0Var.d(i7, fnVar);
                        } else {
                            i7 = c0Var.c(e6, i28, false);
                        }
                        this.U += i7;
                        this.f13363V += i7;
                        this.f13364W -= i7;
                    }
                }
            }
            if ("A_VORBIS".equals(a1Var2.f13159c)) {
                C1128fn fnVar7 = this.f13381i;
                fnVar7.j(0);
                c0Var.d(4, fnVar7);
                this.f13363V += 4;
            }
            int i29 = this.f13363V;
            m();
            return i29;
        }
    }

    public final boolean c(J j5) {
        long m6;
        int i6;
        h hVar = new h(4, 0);
        E e4 = (E) j5;
        long j6 = e4.f9408t;
        int i7 = (j6 > -1 ? 1 : (j6 == -1 ? 0 : -1));
        long j7 = 1024;
        if (i7 != 0 && j6 <= 1024) {
            j7 = j6;
        }
        C1128fn fnVar = (C1128fn) hVar.f2547t;
        E e6 = (E) j5;
        e6.B(fnVar.f14189a, 0, 4, false);
        long D5 = fnVar.D();
        hVar.f2546s = 4;
        while (true) {
            if (D5 != 440786851) {
                int i8 = (int) j7;
                int i9 = hVar.f2546s + 1;
                hVar.f2546s = i9;
                if (i9 == i8) {
                    break;
                }
                e6.B(fnVar.f14189a, 0, 1, false);
                D5 = ((D5 << 8) & -256) | ((long) (fnVar.f14189a[0] & 255));
            } else {
                long m7 = hVar.m(e4);
                long j8 = (long) hVar.f2546s;
                if (m7 != Long.MIN_VALUE) {
                    long j9 = j8 + m7;
                    if (i7 == 0 || j9 < j6) {
                        while (true) {
                            int i10 = (((long) hVar.f2546s) > j9 ? 1 : (((long) hVar.f2546s) == j9 ? 0 : -1));
                            if (i10 < 0) {
                                if (hVar.m(e4) == Long.MIN_VALUE || m6 < 0) {
                                    break;
                                } else if (i6 != 0) {
                                    int m8 = (int) (m6 = hVar.m(e4));
                                    e6.g(m8, false);
                                    hVar.f2546s += m8;
                                }
                            } else if (i10 == 0) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final long d(long j5) {
        long j6 = this.f13390s;
        if (j6 != -9223372036854775807L) {
            return So.v(j5, j6, 1000, RoundingMode.DOWN);
        }
        throw X5.a((RuntimeException) null, "Can't scale timecode prior to timecodeScale being set.");
    }

    public final void e(long j5, long j6) {
        this.f13348D = -9223372036854775807L;
        this.I = 0;
        Z0 z02 = this.f13377e0;
        z02.f12993e = 0;
        z02.f12990b.clear();
        C0966c1 c1Var = z02.f12991c;
        c1Var.f13615r = 0;
        c1Var.f13616s = 0;
        C0966c1 c1Var2 = this.f13368a;
        c1Var2.f13615r = 0;
        c1Var2.f13616s = 0;
        m();
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f13370b;
            if (i6 < sparseArray.size()) {
                C1010d0 d0Var = ((C0877a1) sparseArray.valueAt(i6)).f13151V;
                if (d0Var != null) {
                    d0Var.f13772b = false;
                    d0Var.f13773c = 0;
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final void f(K k5) {
        if (this.f13374d) {
            k5 = new C0044k0(k5, this.f13376e);
        }
        this.f13375d0 = k5;
    }

    public final void g(int i6) {
        if (this.E == null || this.f13349F == null) {
            throw X5.a((RuntimeException) null, "Element " + i6 + " must be in a Cues");
        }
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v11, resolved type: int[]} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [int, boolean, byte] */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: type inference failed for: r5v9, types: [com.google.android.gms.internal.ads.a1, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x0470, code lost:
        throw com.google.android.gms.internal.ads.X5.a((java.lang.RuntimeException) null, "EBML lacing sample size out of range.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d2, code lost:
        if (r5 == 1) goto L_0x00d4;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x04a5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r37, Q3.z r38) {
        /*
            r36 = this;
            r0 = r36
            r1 = r38
            r2 = 0
            r0.f13351H = r2
        L_0x0007:
            boolean r3 = r0.f13351H
            if (r3 != 0) goto L_0x09ed
            com.google.android.gms.internal.ads.Z0 r3 = r0.f13377e0
            com.google.android.gms.internal.ads.tt r4 = r3.f12992d
            com.google.android.gms.internal.ads.C7.I(r4)
        L_0x0012:
            java.util.ArrayDeque r4 = r3.f12990b
            java.lang.Object r5 = r4.peek()
            com.google.android.gms.internal.ads.Y0 r5 = (com.google.android.gms.internal.ads.Y0) r5
            r6 = -1
            r7 = 1
            if (r5 == 0) goto L_0x003f
            r10 = r37
            com.google.android.gms.internal.ads.E r10 = (com.google.android.gms.internal.ads.E) r10
            long r10 = r10.f9409u
            long r12 = r5.f12785b
            int r5 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r5 >= 0) goto L_0x002b
            goto L_0x003f
        L_0x002b:
            com.google.android.gms.internal.ads.tt r3 = r3.f12992d
            java.lang.Object r4 = r4.pop()
            com.google.android.gms.internal.ads.Y0 r4 = (com.google.android.gms.internal.ads.Y0) r4
            int r4 = r4.f12784a
            java.lang.Object r3 = r3.f16815s
            com.google.android.gms.internal.ads.b1 r3 = (com.google.android.gms.internal.ads.C0922b1) r3
            r3.a(r4)
            r2 = r7
            goto L_0x0971
        L_0x003f:
            int r5 = r3.f12993e
            r12 = 8
            r13 = 4
            r14 = 475249515(0x1c53bb6b, float:7.0056276E-22)
            r15 = 524531317(0x1f43b675, float:4.144378E-20)
            r16 = -1
            com.google.android.gms.internal.ads.c1 r8 = r3.f12991c
            if (r5 != 0) goto L_0x00cd
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            long r18 = r8.g(r5, r7, r2, r13)
            r20 = -2
            int r20 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r20 != 0) goto L_0x00ba
            r5.f9411w = r2
        L_0x0060:
            byte[] r5 = r3.f12989a
            r20 = 0
            r10 = r37
            com.google.android.gms.internal.ads.E r10 = (com.google.android.gms.internal.ads.E) r10
            r10.B(r5, r2, r13, r2)
            byte r11 = r5[r2]
            r9 = r2
        L_0x006e:
            if (r9 >= r12) goto L_0x0088
            int r18 = r9 + 1
            long[] r19 = com.google.android.gms.internal.ads.C0966c1.f13612u
            r23 = r19[r9]
            r25 = r8
            long r7 = (long) r11
            long r7 = r23 & r7
            int r7 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r7 == 0) goto L_0x0082
            r7 = r18
            goto L_0x008b
        L_0x0082:
            r9 = r18
            r8 = r25
            r7 = 1
            goto L_0x006e
        L_0x0088:
            r25 = r8
            r7 = r6
        L_0x008b:
            if (r7 == r6) goto L_0x00a8
            if (r7 > r13) goto L_0x00a8
            long r12 = com.google.android.gms.internal.ads.C0966c1.d(r7, r2, r5)
            int r5 = (int) r12
            com.google.android.gms.internal.ads.tt r12 = r3.f12992d
            java.lang.Object r12 = r12.f16815s
            r12 = 357149030(0x1549a966, float:4.072526E-26)
            if (r5 == r12) goto L_0x00aa
            if (r5 == r15) goto L_0x00aa
            if (r5 == r14) goto L_0x00aa
            r12 = 374648427(0x1654ae6b, float:1.718026E-25)
            if (r5 != r12) goto L_0x00a8
            r5 = r12
            goto L_0x00aa
        L_0x00a8:
            r9 = 1
            goto L_0x00b0
        L_0x00aa:
            r10.k(r7)
            long r12 = (long) r5
            r9 = 1
            goto L_0x00c1
        L_0x00b0:
            r10.k(r9)
            r7 = r9
            r8 = r25
            r12 = 8
            r13 = 4
            goto L_0x0060
        L_0x00ba:
            r9 = r7
            r25 = r8
            r20 = 0
            r12 = r18
        L_0x00c1:
            int r5 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r5 != 0) goto L_0x00c7
            goto L_0x0971
        L_0x00c7:
            int r5 = (int) r12
            r3.f12994f = r5
            r3.f12993e = r9
            goto L_0x00d4
        L_0x00cd:
            r9 = r7
            r25 = r8
            r20 = 0
            if (r5 != r9) goto L_0x00e5
        L_0x00d4:
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r7 = r25
            r8 = 8
            long r12 = r7.g(r5, r2, r9, r8)
            r3.f12995g = r12
            r5 = 2
            r3.f12993e = r5
        L_0x00e5:
            com.google.android.gms.internal.ads.tt r5 = r3.f12992d
            int r7 = r3.f12994f
            java.lang.Object r5 = r5.f16815s
            com.google.android.gms.internal.ads.b1 r5 = (com.google.android.gms.internal.ads.C0922b1) r5
            java.lang.String r10 = " not supported"
            r18 = 2147483647(0x7fffffff, double:1.060997895E-314)
            r23 = 1
            r25 = 8
            r8 = 0
            switch(r7) {
                case 131: goto L_0x06ed;
                case 134: goto L_0x0651;
                case 136: goto L_0x06ed;
                case 155: goto L_0x06ed;
                case 159: goto L_0x06ed;
                case 160: goto L_0x052b;
                case 161: goto L_0x01da;
                case 163: goto L_0x01da;
                case 165: goto L_0x01da;
                case 166: goto L_0x052b;
                case 174: goto L_0x052b;
                case 176: goto L_0x06ed;
                case 179: goto L_0x06ed;
                case 181: goto L_0x0108;
                case 183: goto L_0x052b;
                case 186: goto L_0x06ed;
                case 187: goto L_0x052b;
                case 215: goto L_0x06ed;
                case 224: goto L_0x052b;
                case 225: goto L_0x052b;
                case 231: goto L_0x06ed;
                case 238: goto L_0x06ed;
                case 241: goto L_0x06ed;
                case 251: goto L_0x06ed;
                case 16868: goto L_0x052b;
                case 16871: goto L_0x06ed;
                case 16877: goto L_0x01da;
                case 16980: goto L_0x06ed;
                case 16981: goto L_0x01da;
                case 17026: goto L_0x0651;
                case 17029: goto L_0x06ed;
                case 17143: goto L_0x06ed;
                case 17545: goto L_0x0108;
                case 18401: goto L_0x06ed;
                case 18402: goto L_0x01da;
                case 18407: goto L_0x052b;
                case 18408: goto L_0x06ed;
                case 19899: goto L_0x052b;
                case 20529: goto L_0x06ed;
                case 20530: goto L_0x06ed;
                case 20532: goto L_0x052b;
                case 20533: goto L_0x052b;
                case 21358: goto L_0x0651;
                case 21419: goto L_0x01da;
                case 21420: goto L_0x06ed;
                case 21432: goto L_0x06ed;
                case 21680: goto L_0x06ed;
                case 21682: goto L_0x06ed;
                case 21690: goto L_0x06ed;
                case 21930: goto L_0x06ed;
                case 21936: goto L_0x052b;
                case 21938: goto L_0x06ed;
                case 21945: goto L_0x06ed;
                case 21946: goto L_0x06ed;
                case 21947: goto L_0x06ed;
                case 21948: goto L_0x06ed;
                case 21949: goto L_0x06ed;
                case 21968: goto L_0x052b;
                case 21969: goto L_0x0108;
                case 21970: goto L_0x0108;
                case 21971: goto L_0x0108;
                case 21972: goto L_0x0108;
                case 21973: goto L_0x0108;
                case 21974: goto L_0x0108;
                case 21975: goto L_0x0108;
                case 21976: goto L_0x0108;
                case 21977: goto L_0x0108;
                case 21978: goto L_0x0108;
                case 21998: goto L_0x06ed;
                case 22186: goto L_0x06ed;
                case 22203: goto L_0x06ed;
                case 25152: goto L_0x052b;
                case 25188: goto L_0x06ed;
                case 25506: goto L_0x01da;
                case 28032: goto L_0x052b;
                case 30113: goto L_0x052b;
                case 30114: goto L_0x06ed;
                case 30320: goto L_0x052b;
                case 30321: goto L_0x06ed;
                case 30322: goto L_0x01da;
                case 30323: goto L_0x0108;
                case 30324: goto L_0x0108;
                case 30325: goto L_0x0108;
                case 2274716: goto L_0x0651;
                case 2352003: goto L_0x06ed;
                case 2807729: goto L_0x06ed;
                case 290298740: goto L_0x052b;
                case 357149030: goto L_0x052b;
                case 374648427: goto L_0x052b;
                case 408125543: goto L_0x052b;
                case 440786851: goto L_0x052b;
                case 475249515: goto L_0x052b;
                case 524531317: goto L_0x052b;
                default: goto L_0x00fa;
            }
        L_0x00fa:
            long r4 = r3.f12995g
            int r4 = (int) r4
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.k(r4)
            r3.f12993e = r2
            goto L_0x0012
        L_0x0108:
            long r12 = r3.f12995g
            r14 = 4
            int r4 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r4 == 0) goto L_0x0128
            int r4 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r4 != 0) goto L_0x0115
            goto L_0x0128
        L_0x0115:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid float size: "
            r1.<init>(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r8, r1)
            throw r1
        L_0x0128:
            int r4 = (int) r12
            r8 = r37
            com.google.android.gms.internal.ads.E r8 = (com.google.android.gms.internal.ads.E) r8
            long r12 = r3.a(r8, r4)
            r11 = 4
            if (r4 != r11) goto L_0x013b
            int r4 = (int) r12
            float r4 = java.lang.Float.intBitsToFloat(r4)
            double r10 = (double) r4
            goto L_0x013f
        L_0x013b:
            double r10 = java.lang.Double.longBitsToDouble(r12)
        L_0x013f:
            r4 = 181(0xb5, float:2.54E-43)
            if (r7 == r4) goto L_0x01cd
            r4 = 17545(0x4489, float:2.4586E-41)
            if (r7 == r4) goto L_0x01c9
            switch(r7) {
                case 21969: goto L_0x01c0;
                case 21970: goto L_0x01b7;
                case 21971: goto L_0x01ae;
                case 21972: goto L_0x01a5;
                case 21973: goto L_0x019c;
                case 21974: goto L_0x0193;
                case 21975: goto L_0x018a;
                case 21976: goto L_0x0181;
                case 21977: goto L_0x0178;
                case 21978: goto L_0x016f;
                default: goto L_0x014a;
            }
        L_0x014a:
            switch(r7) {
                case 30323: goto L_0x0166;
                case 30324: goto L_0x015c;
                case 30325: goto L_0x0152;
                default: goto L_0x014d;
            }
        L_0x014d:
            r5.getClass()
            goto L_0x01d5
        L_0x0152:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13178w = r4
            goto L_0x01d5
        L_0x015c:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13177v = r4
            goto L_0x01d5
        L_0x0166:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13176u = r4
            goto L_0x01d5
        L_0x016f:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13145O = r4
            goto L_0x01d5
        L_0x0178:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13144N = r4
            goto L_0x01d5
        L_0x0181:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13143M = r4
            goto L_0x01d5
        L_0x018a:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13142L = r4
            goto L_0x01d5
        L_0x0193:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13141K = r4
            goto L_0x01d5
        L_0x019c:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13140J = r4
            goto L_0x01d5
        L_0x01a5:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.I = r4
            goto L_0x01d5
        L_0x01ae:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13139H = r4
            goto L_0x01d5
        L_0x01b7:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13138G = r4
            goto L_0x01d5
        L_0x01c0:
            float r4 = (float) r10
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13137F = r4
            goto L_0x01d5
        L_0x01c9:
            long r7 = (long) r10
            r5.f13391t = r7
            goto L_0x01d5
        L_0x01cd:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            int r5 = (int) r10
            r4.f13149S = r5
        L_0x01d5:
            r3.f12993e = r2
        L_0x01d7:
            r2 = 1
            goto L_0x0971
        L_0x01da:
            long r14 = r3.f12995g
            int r4 = (int) r14
            android.util.SparseArray r10 = r5.f13370b
            r14 = 161(0xa1, float:2.26E-43)
            r15 = 163(0xa3, float:2.28E-43)
            if (r7 == r14) goto L_0x02e1
            if (r7 == r15) goto L_0x02e1
            r12 = 165(0xa5, float:2.31E-43)
            if (r7 == r12) goto L_0x02a8
            r10 = 16877(0x41ed, float:2.365E-41)
            if (r7 == r10) goto L_0x0280
            r10 = 16981(0x4255, float:2.3795E-41)
            if (r7 == r10) goto L_0x026f
            r10 = 18402(0x47e2, float:2.5787E-41)
            if (r7 == r10) goto L_0x0258
            r10 = 21419(0x53ab, float:3.0014E-41)
            if (r7 == r10) goto L_0x023b
            r10 = 25506(0x63a2, float:3.5742E-41)
            if (r7 == r10) goto L_0x022a
            r10 = 30322(0x7672, float:4.249E-41)
            if (r7 != r10) goto L_0x0217
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            byte[] r7 = new byte[r4]
            r5.f13179x = r7
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.A(r7, r2, r4, r2)
        L_0x0213:
            r30 = r6
            goto L_0x0527
        L_0x0217:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected id: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r8, r1)
            throw r1
        L_0x022a:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            byte[] r7 = new byte[r4]
            r5.f13167l = r7
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.A(r7, r2, r4, r2)
            goto L_0x0213
        L_0x023b:
            com.google.android.gms.internal.ads.fn r7 = r5.j
            byte[] r8 = r7.f14189a
            java.util.Arrays.fill(r8, r2)
            int r8 = 4 - r4
            byte[] r10 = r7.f14189a
            r11 = r37
            com.google.android.gms.internal.ads.E r11 = (com.google.android.gms.internal.ads.E) r11
            r11.A(r10, r8, r4, r2)
            r7.j(r2)
            long r7 = r7.D()
            int r4 = (int) r7
            r5.f13396y = r4
            goto L_0x0213
        L_0x0258:
            byte[] r8 = new byte[r4]
            r10 = r37
            com.google.android.gms.internal.ads.E r10 = (com.google.android.gms.internal.ads.E) r10
            r10.A(r8, r2, r4, r2)
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            com.google.android.gms.internal.ads.b0 r5 = new com.google.android.gms.internal.ads.b0
            r9 = 1
            r5.<init>(r9, r2, r2, r8)
            r4.f13166k = r5
            goto L_0x0213
        L_0x026f:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            byte[] r7 = new byte[r4]
            r5.j = r7
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.A(r7, r2, r4, r2)
            goto L_0x0213
        L_0x0280:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            int r7 = r5.f13164h
            r8 = 1685485123(0x64767643, float:1.8185683E22)
            if (r7 == r8) goto L_0x029b
            r8 = 1685480259(0x64766343, float:1.8180206E22)
            if (r7 != r8) goto L_0x0292
            goto L_0x029b
        L_0x0292:
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.k(r4)
            goto L_0x0213
        L_0x029b:
            byte[] r7 = new byte[r4]
            r5.f13146P = r7
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.A(r7, r2, r4, r2)
            goto L_0x0213
        L_0x02a8:
            int r7 = r5.I
            r8 = 2
            if (r7 == r8) goto L_0x02b1
            r30 = r6
            goto L_0x0526
        L_0x02b1:
            int r7 = r5.f13357O
            java.lang.Object r7 = r10.get(r7)
            com.google.android.gms.internal.ads.a1 r7 = (com.google.android.gms.internal.ads.C0877a1) r7
            int r8 = r5.f13360R
            r11 = 4
            if (r8 != r11) goto L_0x02d8
            java.lang.String r7 = r7.f13159c
            java.lang.String r8 = "V_VP9"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L_0x02d8
            com.google.android.gms.internal.ads.fn r5 = r5.f13386o
            r5.g(r4)
            byte[] r5 = r5.f14189a
            r7 = r37
            com.google.android.gms.internal.ads.E r7 = (com.google.android.gms.internal.ads.E) r7
            r7.A(r5, r2, r4, r2)
            goto L_0x0213
        L_0x02d8:
            r5 = r37
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.k(r4)
            goto L_0x0213
        L_0x02e1:
            int r14 = r5.I
            com.google.android.gms.internal.ads.fn r9 = r5.f13380h
            if (r14 != 0) goto L_0x030a
            r14 = r37
            com.google.android.gms.internal.ads.E r14 = (com.google.android.gms.internal.ads.E) r14
            com.google.android.gms.internal.ads.c1 r11 = r5.f13368a
            r30 = r6
            r6 = 1
            r12 = 8
            long r13 = r11.g(r14, r2, r6, r12)
            int r13 = (int) r13
            r5.f13357O = r13
            int r11 = r11.f13616s
            r5.f13358P = r11
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f13353K = r13
            r5.I = r6
            r9.g(r2)
            goto L_0x030c
        L_0x030a:
            r30 = r6
        L_0x030c:
            int r11 = r5.f13357O
            java.lang.Object r10 = r10.get(r11)
            com.google.android.gms.internal.ads.a1 r10 = (com.google.android.gms.internal.ads.C0877a1) r10
            if (r10 != 0) goto L_0x0324
            int r7 = r5.f13358P
            int r4 = r4 - r7
            r7 = r37
            com.google.android.gms.internal.ads.E r7 = (com.google.android.gms.internal.ads.E) r7
            r7.k(r4)
            r5.I = r2
            goto L_0x0527
        L_0x0324:
            com.google.android.gms.internal.ads.c0 r11 = r10.f13155Z
            r11.getClass()
            int r11 = r5.I
            r6 = 1
            if (r11 != r6) goto L_0x04d0
            r11 = r37
            com.google.android.gms.internal.ads.E r11 = (com.google.android.gms.internal.ads.E) r11
            r13 = 3
            r5.l(r11, r13)
            byte[] r13 = r9.f14189a
            r22 = 2
            byte r13 = r13[r22]
            r13 = r13 & 6
            int r13 = r13 >> r6
            r14 = 255(0xff, float:3.57E-43)
            if (r13 != 0) goto L_0x0364
            r5.f13355M = r6
            int[] r8 = r5.f13356N
            if (r8 != 0) goto L_0x034c
            int[] r8 = new int[r6]
            goto L_0x0357
        L_0x034c:
            int r11 = r8.length
            if (r11 < r6) goto L_0x0350
            goto L_0x0357
        L_0x0350:
            int r11 = r11 + r11
            int r8 = java.lang.Math.max(r11, r6)
            int[] r8 = new int[r8]
        L_0x0357:
            r5.f13356N = r8
            int r11 = r5.f13358P
            int r4 = r4 - r11
            int r4 = r4 + -3
            r8[r2] = r4
        L_0x0360:
            r31 = r2
            goto L_0x0487
        L_0x0364:
            r6 = 4
            r5.l(r11, r6)
            byte[] r6 = r9.f14189a
            r27 = 3
            byte r6 = r6[r27]
            r6 = r6 & r14
            r25 = 1
            int r6 = r6 + 1
            r5.f13355M = r6
            int[] r12 = r5.f13356N
            if (r12 != 0) goto L_0x037c
            int[] r12 = new int[r6]
            goto L_0x0387
        L_0x037c:
            int r15 = r12.length
            if (r15 < r6) goto L_0x0380
            goto L_0x0387
        L_0x0380:
            int r15 = r15 + r15
            int r6 = java.lang.Math.max(r15, r6)
            int[] r12 = new int[r6]
        L_0x0387:
            r5.f13356N = r12
            r6 = 2
            if (r13 != r6) goto L_0x0398
            int r6 = r5.f13358P
            int r4 = r4 - r6
            int r4 = r4 + -4
            int r6 = r5.f13355M
            int r4 = r4 / r6
            java.util.Arrays.fill(r12, r2, r6, r4)
            goto L_0x0360
        L_0x0398:
            r6 = 1
            if (r13 != r6) goto L_0x03ce
            r8 = r2
            r12 = r8
            r13 = 4
        L_0x039e:
            int r15 = r5.f13355M
            int r15 = r15 + -1
            if (r8 >= r15) goto L_0x03c4
            int[] r15 = r5.f13356N
            r15[r8] = r2
        L_0x03a8:
            int r15 = r13 + 1
            r5.l(r11, r15)
            byte[] r6 = r9.f14189a
            byte r6 = r6[r13]
            r6 = r6 & r14
            int[] r13 = r5.f13356N
            r18 = r13[r8]
            int r18 = r18 + r6
            r13[r8] = r18
            if (r6 == r14) goto L_0x03c2
            int r12 = r12 + r18
            int r8 = r8 + 1
            r13 = r15
            goto L_0x039e
        L_0x03c2:
            r13 = r15
            goto L_0x03a8
        L_0x03c4:
            int[] r6 = r5.f13356N
            int r8 = r5.f13358P
            int r4 = r4 - r8
            int r4 = r4 - r13
            int r4 = r4 - r12
            r6[r15] = r4
            goto L_0x0360
        L_0x03ce:
            r6 = 3
            if (r13 != r6) goto L_0x04c8
            r6 = r2
            r12 = r6
            r13 = 4
        L_0x03d4:
            int r15 = r5.f13355M
            int r15 = r15 + -1
            if (r6 >= r15) goto L_0x0479
            int[] r15 = r5.f13356N
            r15[r6] = r2
            int r15 = r13 + 1
            r5.l(r11, r15)
            r31 = r2
            byte[] r2 = r9.f14189a
            byte r2 = r2[r13]
            if (r2 == 0) goto L_0x0471
            r2 = r31
        L_0x03ed:
            r8 = 8
            if (r2 >= r8) goto L_0x0440
            int r26 = 7 - r2
            r25 = 1
            int r8 = r25 << r26
            byte[] r14 = r9.f14189a
            byte r14 = r14[r13]
            r14 = r14 & r8
            if (r14 == 0) goto L_0x0436
            int r14 = r15 + r2
            r5.l(r11, r14)
            r32 = r2
            byte[] r2 = r9.f14189a
            byte r2 = r2[r13]
            r13 = 255(0xff, float:3.57E-43)
            r2 = r2 & r13
            int r8 = ~r8
            r2 = r2 & r8
            r8 = r11
            r33 = r12
            long r11 = (long) r2
        L_0x0412:
            if (r15 >= r14) goto L_0x0428
            r27 = 8
            long r11 = r11 << r27
            int r2 = r15 + 1
            byte[] r13 = r9.f14189a
            byte r13 = r13[r15]
            r15 = 255(0xff, float:3.57E-43)
            r13 = r13 & r15
            r34 = r11
            long r11 = (long) r13
            long r11 = r34 | r11
            r15 = r2
            goto L_0x0412
        L_0x0428:
            if (r6 <= 0) goto L_0x0434
            int r2 = r32 * 7
            int r2 = r2 + 6
            long r34 = r23 << r2
            long r34 = r34 + r16
            long r11 = r11 - r34
        L_0x0434:
            r13 = r14
            goto L_0x0446
        L_0x0436:
            r32 = r2
            r8 = r11
            r33 = r12
            int r2 = r32 + 1
            r14 = 255(0xff, float:3.57E-43)
            goto L_0x03ed
        L_0x0440:
            r8 = r11
            r33 = r12
            r13 = r15
            r11 = r20
        L_0x0446:
            r14 = -2147483648(0xffffffff80000000, double:NaN)
            int r2 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r2 < 0) goto L_0x0469
            int r2 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r2 > 0) goto L_0x0469
            int[] r2 = r5.f13356N
            int r11 = (int) r11
            if (r6 == 0) goto L_0x045b
            int r12 = r6 + -1
            r12 = r2[r12]
            int r11 = r11 + r12
        L_0x045b:
            r2[r6] = r11
            int r12 = r33 + r11
            int r6 = r6 + 1
            r11 = r8
            r2 = r31
            r8 = 0
            r14 = 255(0xff, float:3.57E-43)
            goto L_0x03d4
        L_0x0469:
            java.lang.String r1 = "EBML lacing sample size out of range."
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0471:
            r2 = r8
            java.lang.String r1 = "No valid varint length mask found"
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0479:
            r31 = r2
            r33 = r12
            int[] r2 = r5.f13356N
            int r6 = r5.f13358P
            int r4 = r4 - r6
            int r4 = r4 - r13
            int r4 = r4 - r33
            r2[r15] = r4
        L_0x0487:
            byte[] r2 = r9.f14189a
            byte r4 = r2[r31]
            r8 = 8
            int r4 = r4 << r8
            r25 = 1
            byte r2 = r2[r25]
            r13 = 255(0xff, float:3.57E-43)
            r2 = r2 & r13
            long r11 = r5.f13348D
            r2 = r2 | r4
            long r13 = (long) r2
            long r13 = r5.d(r13)
            long r13 = r13 + r11
            r5.f13352J = r13
            int r2 = r10.f13161e
            r8 = 2
            if (r2 == r8) goto L_0x04b4
            r2 = 163(0xa3, float:2.28E-43)
            if (r7 != r2) goto L_0x04bb
            byte[] r2 = r9.f14189a
            byte r2 = r2[r8]
            r4 = 128(0x80, float:1.794E-43)
            r2 = r2 & r4
            if (r2 != r4) goto L_0x04b6
            r7 = 163(0xa3, float:2.28E-43)
        L_0x04b4:
            r9 = 1
            goto L_0x04bd
        L_0x04b6:
            r9 = r31
            r7 = 163(0xa3, float:2.28E-43)
            goto L_0x04bd
        L_0x04bb:
            r9 = r31
        L_0x04bd:
            r5.f13359Q = r9
            r5.I = r8
            r2 = r31
            r5.f13354L = r2
            r2 = 163(0xa3, float:2.28E-43)
            goto L_0x04d1
        L_0x04c8:
            java.lang.String r1 = "Unexpected lacing value: 2"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x04d0:
            r2 = r15
        L_0x04d1:
            if (r7 != r2) goto L_0x050b
        L_0x04d3:
            int r2 = r5.f13354L
            int r4 = r5.f13355M
            if (r2 >= r4) goto L_0x0507
            int[] r4 = r5.f13356N
            r2 = r4[r2]
            r4 = r37
            com.google.android.gms.internal.ads.E r4 = (com.google.android.gms.internal.ads.E) r4
            r7 = 0
            int r28 = r5.b(r4, r10, r2, r7)
            long r7 = r5.f13352J
            int r2 = r5.f13354L
            int r4 = r10.f13162f
            int r2 = r2 * r4
            r4 = 1000(0x3e8, float:1.401E-42)
            int r2 = r2 / r4
            long r11 = (long) r2
            long r25 = r7 + r11
            int r2 = r5.f13359Q
            r29 = 0
            r27 = r2
            r23 = r5
            r24 = r10
            r23.k(r24, r25, r27, r28, r29)
            int r2 = r5.f13354L
            r9 = 1
            int r2 = r2 + r9
            r5.f13354L = r2
            goto L_0x04d3
        L_0x0507:
            r2 = 0
            r5.I = r2
            goto L_0x0527
        L_0x050b:
            int r2 = r5.f13354L
            int r4 = r5.f13355M
            if (r2 >= r4) goto L_0x0526
            int[] r4 = r5.f13356N
            r6 = r4[r2]
            r7 = r37
            com.google.android.gms.internal.ads.E r7 = (com.google.android.gms.internal.ads.E) r7
            r9 = 1
            int r6 = r5.b(r7, r10, r6, r9)
            r4[r2] = r6
            int r2 = r5.f13354L
            int r2 = r2 + r9
            r5.f13354L = r2
            goto L_0x050b
        L_0x0526:
            r2 = 0
        L_0x0527:
            r3.f12993e = r2
            goto L_0x01d7
        L_0x052b:
            r30 = r6
            r2 = r37
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r5 = r2.f9409u
            long r10 = r3.f12995g
            long r10 = r10 + r5
            com.google.android.gms.internal.ads.Y0 r2 = new com.google.android.gms.internal.ads.Y0
            r2.<init>(r10, r7)
            r4.push(r2)
            com.google.android.gms.internal.ads.tt r2 = r3.f12992d
            int r4 = r3.f12994f
            long r7 = r3.f12995g
            java.lang.Object r2 = r2.f16815s
            com.google.android.gms.internal.ads.b1 r2 = (com.google.android.gms.internal.ads.C0922b1) r2
            com.google.android.gms.internal.ads.K r10 = r2.f13375d0
            com.google.android.gms.internal.ads.C7.I(r10)
            r10 = 160(0xa0, float:2.24E-43)
            if (r4 == r10) goto L_0x0646
            r10 = 174(0xae, float:2.44E-43)
            if (r4 == r10) goto L_0x05e0
            r10 = 187(0xbb, float:2.62E-43)
            if (r4 == r10) goto L_0x05da
            r10 = 19899(0x4dbb, float:2.7884E-41)
            if (r4 == r10) goto L_0x05d1
            r10 = 20533(0x5035, float:2.8773E-41)
            if (r4 == r10) goto L_0x05c8
            r10 = 21968(0x55d0, float:3.0784E-41)
            if (r4 == r10) goto L_0x05bf
            r10 = 408125543(0x18538067, float:2.7335937E-24)
            if (r4 == r10) goto L_0x05a7
            if (r4 == r14) goto L_0x0595
            if (r4 == r15) goto L_0x056f
            goto L_0x0580
        L_0x056f:
            boolean r4 = r2.f13395x
            if (r4 != 0) goto L_0x0580
            boolean r4 = r2.f13372c
            if (r4 == 0) goto L_0x0583
            long r4 = r2.f13346B
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto L_0x0583
            r9 = 1
            r2.f13345A = r9
        L_0x0580:
            r7 = 0
            goto L_0x064d
        L_0x0583:
            r9 = 1
            com.google.android.gms.internal.ads.K r4 = r2.f13375d0
            com.google.android.gms.internal.ads.M r5 = new com.google.android.gms.internal.ads.M
            long r6 = r2.f13392u
            r10 = r20
            r5.<init>(r6, r10)
            r4.t(r5)
            r2.f13395x = r9
            goto L_0x0580
        L_0x0595:
            K.h r4 = new K.h
            r5 = 32
            r6 = 6
            r4.<init>((int) r5, (int) r6)
            r2.E = r4
            K.h r4 = new K.h
            r4.<init>((int) r5, (int) r6)
            r2.f13349F = r4
            goto L_0x0580
        L_0x05a7:
            long r10 = r2.f13389r
            int r4 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r4 == 0) goto L_0x05ba
            int r4 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x05b2
            goto L_0x05ba
        L_0x05b2:
            java.lang.String r1 = "Multiple Segment elements not supported"
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x05ba:
            r2.f13389r = r5
            r2.f13388q = r7
            goto L_0x0580
        L_0x05bf:
            r2.j(r4)
            com.google.android.gms.internal.ads.a1 r2 = r2.f13394w
            r9 = 1
            r2.f13181z = r9
            goto L_0x0580
        L_0x05c8:
            r9 = 1
            r2.j(r4)
            com.google.android.gms.internal.ads.a1 r2 = r2.f13394w
            r2.f13165i = r9
            goto L_0x0580
        L_0x05d1:
            r4 = r30
            r2.f13396y = r4
            r5 = r16
            r2.f13397z = r5
            goto L_0x0580
        L_0x05da:
            r4 = r30
            r7 = 0
            r2.f13350G = r7
            goto L_0x064d
        L_0x05e0:
            r4 = r30
            r7 = 0
            com.google.android.gms.internal.ads.a1 r5 = new com.google.android.gms.internal.ads.a1
            r5.<init>()
            r5.f13169n = r4
            r5.f13170o = r4
            r5.f13171p = r4
            r5.f13172q = r4
            r5.f13173r = r4
            r5.f13174s = r7
            r5.f13175t = r4
            r6 = 0
            r5.f13176u = r6
            r5.f13177v = r6
            r5.f13178w = r6
            r6 = 0
            r5.f13179x = r6
            r5.f13180y = r4
            r5.f13181z = r7
            r5.f13133A = r4
            r5.f13134B = r4
            r5.f13135C = r4
            r4 = 1000(0x3e8, float:1.401E-42)
            r5.f13136D = r4
            r4 = 200(0xc8, float:2.8E-43)
            r5.E = r4
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5.f13137F = r4
            r5.f13138G = r4
            r5.f13139H = r4
            r5.I = r4
            r5.f13140J = r4
            r5.f13141K = r4
            r5.f13142L = r4
            r5.f13143M = r4
            r5.f13144N = r4
            r5.f13145O = r4
            r9 = 1
            r5.f13147Q = r9
            r4 = -1
            r5.f13148R = r4
            r4 = 8000(0x1f40, float:1.121E-41)
            r5.f13149S = r4
            r10 = 0
            r5.f13150T = r10
            r5.U = r10
            r5.f13153X = r9
            java.lang.String r4 = "eng"
            r5.f13154Y = r4
            r2.f13394w = r5
            boolean r2 = r2.f13393v
            r5.f13156a = r2
            goto L_0x0580
        L_0x0646:
            r10 = r20
            r7 = 0
            r2.f13361S = r7
            r2.f13362T = r10
        L_0x064d:
            r3.f12993e = r7
            goto L_0x01d7
        L_0x0651:
            long r11 = r3.f12995g
            int r2 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r2 > 0) goto L_0x06d9
            int r2 = (int) r11
            if (r2 != 0) goto L_0x065d
            java.lang.String r2 = ""
            goto L_0x0678
        L_0x065d:
            byte[] r4 = new byte[r2]
            r6 = r37
            com.google.android.gms.internal.ads.E r6 = (com.google.android.gms.internal.ads.E) r6
            r8 = 0
            r6.A(r4, r8, r2, r8)
        L_0x0667:
            if (r2 <= 0) goto L_0x0671
            int r6 = r2 + -1
            byte r8 = r4[r6]
            if (r8 != 0) goto L_0x0671
            r2 = r6
            goto L_0x0667
        L_0x0671:
            java.lang.String r6 = new java.lang.String
            r8 = 0
            r6.<init>(r4, r8, r2)
            r2 = r6
        L_0x0678:
            r5.getClass()
            r4 = 134(0x86, float:1.88E-43)
            if (r7 == r4) goto L_0x06cd
            r4 = 17026(0x4282, float:2.3859E-41)
            if (r7 == r4) goto L_0x069e
            r4 = 21358(0x536e, float:2.9929E-41)
            if (r7 == r4) goto L_0x0696
            r4 = 2274716(0x22b59c, float:3.187556E-39)
            if (r7 == r4) goto L_0x068e
        L_0x068c:
            r2 = 0
            goto L_0x06d5
        L_0x068e:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13154Y = r2
            goto L_0x068c
        L_0x0696:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13158b = r2
            goto L_0x068c
        L_0x069e:
            java.lang.String r4 = "webm"
            boolean r6 = r4.equals(r2)
            if (r6 != 0) goto L_0x06c6
            java.lang.String r6 = "matroska"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x06af
            goto L_0x06c6
        L_0x06af:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "DocType "
            r1.<init>(r3)
            r1.append(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x06c6:
            boolean r2 = r2.equals(r4)
            r5.f13393v = r2
            goto L_0x068c
        L_0x06cd:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13159c = r2
            goto L_0x068c
        L_0x06d5:
            r3.f12993e = r2
            goto L_0x01d7
        L_0x06d9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "String element size: "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x06ed:
            long r11 = r3.f12995g
            int r2 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
            if (r2 > 0) goto L_0x09d9
            int r2 = (int) r11
            r4 = r37
            com.google.android.gms.internal.ads.E r4 = (com.google.android.gms.internal.ads.E) r4
            long r11 = r3.a(r4, r2)
            r5.getClass()
            r2 = 20529(0x5031, float:2.8767E-41)
            if (r7 == r2) goto L_0x0965
            r2 = 20530(0x5032, float:2.8769E-41)
            if (r7 == r2) goto L_0x0949
            switch(r7) {
                case 131: goto L_0x093f;
                case 136: goto L_0x092f;
                case 155: goto L_0x0927;
                case 159: goto L_0x091d;
                case 176: goto L_0x0913;
                case 179: goto L_0x0905;
                case 186: goto L_0x08fb;
                case 215: goto L_0x08f1;
                case 231: goto L_0x08e9;
                case 238: goto L_0x08e4;
                case 241: goto L_0x08d3;
                case 251: goto L_0x08ce;
                case 16871: goto L_0x08c4;
                case 16980: goto L_0x08a5;
                case 17029: goto L_0x0882;
                case 17143: goto L_0x0865;
                case 18401: goto L_0x0846;
                case 18408: goto L_0x0829;
                case 21420: goto L_0x0822;
                case 21432: goto L_0x07f6;
                case 21680: goto L_0x07ec;
                case 21682: goto L_0x07e2;
                case 21690: goto L_0x07d8;
                case 21930: goto L_0x07c8;
                case 21938: goto L_0x07bb;
                case 21998: goto L_0x07b1;
                case 22186: goto L_0x07a8;
                case 22203: goto L_0x079f;
                case 25188: goto L_0x0795;
                case 30114: goto L_0x0792;
                case 30321: goto L_0x076b;
                case 2352003: goto L_0x0762;
                case 2807729: goto L_0x075f;
                default: goto L_0x070a;
            }
        L_0x070a:
            switch(r7) {
                case 21945: goto L_0x0748;
                case 21946: goto L_0x0738;
                case 21947: goto L_0x0723;
                case 21948: goto L_0x071a;
                case 21949: goto L_0x070f;
                default: goto L_0x070d;
            }
        L_0x070d:
            goto L_0x096b
        L_0x070f:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.E = r2
        L_0x0717:
            r7 = 0
            goto L_0x096d
        L_0x071a:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13136D = r2
            goto L_0x0717
        L_0x0723:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r9 = 1
            r4.f13181z = r9
            int r2 = com.google.android.gms.internal.ads.SD.a(r2)
            r4 = -1
            if (r2 == r4) goto L_0x0717
            com.google.android.gms.internal.ads.a1 r5 = r5.f13394w
            r5.f13133A = r2
            goto L_0x0717
        L_0x0738:
            r4 = -1
            int r2 = (int) r11
            r5.j(r7)
            int r2 = com.google.android.gms.internal.ads.SD.b(r2)
            if (r2 == r4) goto L_0x0717
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13134B = r2
            goto L_0x0717
        L_0x0748:
            int r2 = (int) r11
            r5.j(r7)
            r9 = 1
            if (r2 == r9) goto L_0x0759
            r8 = 2
            if (r2 == r8) goto L_0x0754
            goto L_0x096b
        L_0x0754:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13135C = r9
            goto L_0x0717
        L_0x0759:
            r8 = 2
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13135C = r8
            goto L_0x0717
        L_0x075f:
            r5.f13390s = r11
            goto L_0x0717
        L_0x0762:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13162f = r2
            goto L_0x0717
        L_0x076b:
            int r2 = (int) r11
            r5.j(r7)
            if (r2 == 0) goto L_0x078b
            r9 = 1
            if (r2 == r9) goto L_0x0786
            r8 = 2
            if (r2 == r8) goto L_0x0781
            r13 = 3
            if (r2 == r13) goto L_0x077c
            goto L_0x096b
        L_0x077c:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13175t = r13
            goto L_0x0717
        L_0x0781:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13175t = r8
            goto L_0x0717
        L_0x0786:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13175t = r9
            goto L_0x0717
        L_0x078b:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r7 = 0
            r2.f13175t = r7
            goto L_0x096d
        L_0x0792:
            r5.f13362T = r11
            goto L_0x0717
        L_0x0795:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13148R = r2
            goto L_0x0717
        L_0x079f:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.U = r11
            goto L_0x0717
        L_0x07a8:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13150T = r11
            goto L_0x0717
        L_0x07b1:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13163g = r2
            goto L_0x0717
        L_0x07bb:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r9 = 1
            r4.f13181z = r9
            r4.f13171p = r2
            goto L_0x0717
        L_0x07c8:
            int r2 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            if (r2 != 0) goto L_0x07ce
            r2 = 1
            goto L_0x07cf
        L_0x07ce:
            r2 = 0
        L_0x07cf:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13152W = r2
            goto L_0x0717
        L_0x07d8:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13173r = r2
            goto L_0x0717
        L_0x07e2:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13174s = r2
            goto L_0x0717
        L_0x07ec:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13172q = r2
            goto L_0x0717
        L_0x07f6:
            int r2 = (int) r11
            r5.j(r7)
            if (r2 == 0) goto L_0x081b
            r9 = 1
            if (r2 == r9) goto L_0x0814
            r13 = 3
            if (r2 == r13) goto L_0x080e
            r4 = 15
            if (r2 == r4) goto L_0x0808
            goto L_0x096b
        L_0x0808:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13180y = r13
            goto L_0x0717
        L_0x080e:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r2.f13180y = r9
            goto L_0x0717
        L_0x0814:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r8 = 2
            r2.f13180y = r8
            goto L_0x0717
        L_0x081b:
            com.google.android.gms.internal.ads.a1 r2 = r5.f13394w
            r7 = 0
            r2.f13180y = r7
            goto L_0x096d
        L_0x0822:
            long r6 = r5.f13389r
            long r11 = r11 + r6
            r5.f13397z = r11
            goto L_0x0717
        L_0x0829:
            int r2 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            if (r2 != 0) goto L_0x082f
            goto L_0x096b
        L_0x082f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AESSettingsCipherMode "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0846:
            r4 = 5
            int r2 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x084e
            goto L_0x096b
        L_0x084e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ContentEncAlgo "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0865:
            r2 = 0
            int r4 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            if (r4 != 0) goto L_0x086c
            goto L_0x096b
        L_0x086c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "EBMLReadVersion "
            r1.<init>(r3)
            r1.append(r11)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0882:
            int r2 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            if (r2 < 0) goto L_0x088e
            r4 = 2
            int r2 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x088e
            goto L_0x096b
        L_0x088e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DocTypeReadVersion "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x08a5:
            r4 = 3
            int r2 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x08ad
            goto L_0x096b
        L_0x08ad:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ContentCompAlgo "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x08c4:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13164h = r2
            goto L_0x0717
        L_0x08ce:
            r9 = 1
            r5.f13361S = r9
            goto L_0x0717
        L_0x08d3:
            r9 = 1
            boolean r2 = r5.f13350G
            if (r2 != 0) goto L_0x0717
            r5.g(r7)
            K.h r2 = r5.f13349F
            r2.n(r11)
            r5.f13350G = r9
            goto L_0x0717
        L_0x08e4:
            int r2 = (int) r11
            r5.f13360R = r2
            goto L_0x0717
        L_0x08e9:
            long r6 = r5.d(r11)
            r5.f13348D = r6
            goto L_0x0717
        L_0x08f1:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13160d = r2
            goto L_0x0717
        L_0x08fb:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13170o = r2
            goto L_0x0717
        L_0x0905:
            r5.g(r7)
            K.h r2 = r5.E
            long r4 = r5.d(r11)
            r2.n(r4)
            goto L_0x0717
        L_0x0913:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13169n = r2
            goto L_0x0717
        L_0x091d:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13147Q = r2
            goto L_0x0717
        L_0x0927:
            long r6 = r5.d(r11)
            r5.f13353K = r6
            goto L_0x0717
        L_0x092f:
            int r2 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            if (r2 != 0) goto L_0x0935
            r2 = 1
            goto L_0x0936
        L_0x0935:
            r2 = 0
        L_0x0936:
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13153X = r2
            goto L_0x0717
        L_0x093f:
            int r2 = (int) r11
            r5.j(r7)
            com.google.android.gms.internal.ads.a1 r4 = r5.f13394w
            r4.f13161e = r2
            goto L_0x0717
        L_0x0949:
            int r2 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            if (r2 != 0) goto L_0x094e
            goto L_0x096b
        L_0x094e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ContentEncodingScope "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x0965:
            r20 = 0
            int r2 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r2 != 0) goto L_0x09c2
        L_0x096b:
            goto L_0x0717
        L_0x096d:
            r3.f12993e = r7
            goto L_0x01d7
        L_0x0971:
            if (r2 == 0) goto L_0x099d
            r2 = r37
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            long r2 = r2.f9409u
            boolean r4 = r0.f13345A
            if (r4 == 0) goto L_0x0988
            r0.f13347C = r2
            long r2 = r0.f13346B
            r1.f5280a = r2
            r7 = 0
            r0.f13345A = r7
            r9 = 1
            return r9
        L_0x0988:
            r9 = 1
            boolean r2 = r0.f13395x
            if (r2 == 0) goto L_0x099a
            long r2 = r0.f13347C
            r5 = -1
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 == 0) goto L_0x099a
            r1.f5280a = r2
            r0.f13347C = r5
            return r9
        L_0x099a:
            r2 = 0
            goto L_0x0007
        L_0x099d:
            r2 = 0
        L_0x099e:
            android.util.SparseArray r1 = r0.f13370b
            int r3 = r1.size()
            if (r2 >= r3) goto L_0x09bf
            java.lang.Object r1 = r1.valueAt(r2)
            com.google.android.gms.internal.ads.a1 r1 = (com.google.android.gms.internal.ads.C0877a1) r1
            com.google.android.gms.internal.ads.c0 r3 = r1.f13155Z
            r3.getClass()
            com.google.android.gms.internal.ads.d0 r3 = r1.f13151V
            if (r3 == 0) goto L_0x09bc
            com.google.android.gms.internal.ads.c0 r4 = r1.f13155Z
            com.google.android.gms.internal.ads.b0 r1 = r1.f13166k
            r3.a(r4, r1)
        L_0x09bc:
            int r2 = r2 + 1
            goto L_0x099e
        L_0x09bf:
            r30 = -1
            return r30
        L_0x09c2:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ContentEncodingOrder "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x09d9:
            r2 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid integer size: "
            r1.<init>(r3)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        L_0x09ed:
            r31 = r2
            return r31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0922b1.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }

    public final void j(int i6) {
        if (this.f13394w == null) {
            throw X5.a((RuntimeException) null, "Element " + i6 + " must be in a TrackEntry");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d0 A[EDGE_INSN: B:58:0x00d0->B:48:0x00d0 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(com.google.android.gms.internal.ads.C0877a1 r18, long r19, int r21, int r22, int r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            com.google.android.gms.internal.ads.d0 r2 = r1.f13151V
            r9 = 1
            if (r2 == 0) goto L_0x001c
            r3 = r2
            com.google.android.gms.internal.ads.c0 r2 = r1.f13155Z
            com.google.android.gms.internal.ads.b0 r8 = r1.f13166k
            r5 = r21
            r6 = r22
            r7 = r23
            r1 = r3
            r3 = r19
            r1.b(r2, r3, r5, r6, r7, r8)
            goto L_0x0103
        L_0x001c:
            java.lang.String r2 = r1.f13159c
            java.lang.String r3 = "S_TEXT/UTF8"
            boolean r2 = r3.equals(r2)
            java.lang.String r4 = "S_TEXT/WEBVTT"
            java.lang.String r5 = "S_TEXT/ASS"
            r6 = 2
            r7 = 0
            if (r2 != 0) goto L_0x003c
            java.lang.String r2 = r1.f13159c
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x003c
            java.lang.String r2 = r1.f13159c
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x0058
        L_0x003c:
            int r2 = r0.f13355M
            java.lang.String r8 = "MatroskaExtractor"
            if (r2 <= r9) goto L_0x0048
            java.lang.String r2 = "Skipping subtitle sample in laced block."
            com.google.android.gms.internal.ads.Ih.M(r8, r2)
            goto L_0x0058
        L_0x0048:
            long r10 = r0.f13353K
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 != 0) goto L_0x005c
            java.lang.String r2 = "Skipping subtitle sample with no duration."
            com.google.android.gms.internal.ads.Ih.M(r8, r2)
        L_0x0058:
            r2 = r22
            goto L_0x00db
        L_0x005c:
            java.lang.String r2 = r1.f13159c
            com.google.android.gms.internal.ads.fn r8 = r0.f13383l
            byte[] r12 = r8.f14189a
            int r13 = r2.hashCode()
            r14 = 738597099(0x2c0618eb, float:1.9056378E-12)
            if (r13 == r14) goto L_0x0086
            r5 = 1045209816(0x3e4ca2d8, float:0.19983995)
            if (r13 == r5) goto L_0x007e
            r4 = 1422270023(0x54c61e47, float:6.807292E12)
            if (r13 == r4) goto L_0x0076
            goto L_0x008e
        L_0x0076:
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x008e
            r2 = r7
            goto L_0x008f
        L_0x007e:
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x008e
            r2 = r6
            goto L_0x008f
        L_0x0086:
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x008e
            r2 = r9
            goto L_0x008f
        L_0x008e:
            r2 = -1
        L_0x008f:
            r3 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto L_0x00b1
            if (r2 == r9) goto L_0x00a6
            if (r2 != r6) goto L_0x00a0
            java.lang.String r2 = "%02d:%02d:%02d.%03d"
            byte[] r2 = o(r10, r3, r2)
            r3 = 25
            goto L_0x00b9
        L_0x00a0:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L_0x00a6:
            java.lang.String r2 = "%01d:%02d:%02d:%02d"
            r3 = 10000(0x2710, double:4.9407E-320)
            byte[] r2 = o(r10, r3, r2)
            r3 = 21
            goto L_0x00b9
        L_0x00b1:
            java.lang.String r2 = "%02d:%02d:%02d,%03d"
            byte[] r2 = o(r10, r3, r2)
            r3 = 19
        L_0x00b9:
            int r4 = r2.length
            java.lang.System.arraycopy(r2, r7, r12, r3, r4)
            int r2 = r8.f14190b
        L_0x00bf:
            int r3 = r8.f14191c
            if (r2 >= r3) goto L_0x00d0
            byte[] r3 = r8.f14189a
            byte r3 = r3[r2]
            if (r3 != 0) goto L_0x00cd
            r8.i(r2)
            goto L_0x00d0
        L_0x00cd:
            int r2 = r2 + 1
            goto L_0x00bf
        L_0x00d0:
            com.google.android.gms.internal.ads.c0 r2 = r1.f13155Z
            int r3 = r8.f14191c
            r2.d(r3, r8)
            int r2 = r8.f14191c
            int r2 = r22 + r2
        L_0x00db:
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r21 & r3
            if (r3 == 0) goto L_0x00f3
            int r3 = r0.f13355M
            com.google.android.gms.internal.ads.fn r4 = r0.f13386o
            if (r3 <= r9) goto L_0x00eb
            r4.g(r7)
            goto L_0x00f3
        L_0x00eb:
            int r3 = r4.f14191c
            com.google.android.gms.internal.ads.c0 r5 = r1.f13155Z
            r5.b(r4, r3, r6)
            int r2 = r2 + r3
        L_0x00f3:
            r14 = r2
            com.google.android.gms.internal.ads.c0 r10 = r1.f13155Z
            com.google.android.gms.internal.ads.b0 r1 = r1.f13166k
            r11 = r19
            r13 = r21
            r15 = r23
            r16 = r1
            r10.e(r11, r13, r14, r15, r16)
        L_0x0103:
            r0.f13351H = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0922b1.k(com.google.android.gms.internal.ads.a1, long, int, int, int):void");
    }

    public final void l(E e4, int i6) {
        C1128fn fnVar = this.f13380h;
        if (fnVar.f14191c < i6) {
            byte[] bArr = fnVar.f14189a;
            if (bArr.length < i6) {
                int length = bArr.length;
                fnVar.e(Math.max(length + length, i6));
            }
            byte[] bArr2 = fnVar.f14189a;
            int i7 = fnVar.f14191c;
            e4.A(bArr2, i7, i6 - i7, false);
            fnVar.i(i6);
        }
    }

    public final void m() {
        this.U = 0;
        this.f13363V = 0;
        this.f13364W = 0;
        this.f13365X = false;
        this.f13366Y = false;
        this.f13367Z = false;
        this.f13369a0 = 0;
        this.f13371b0 = 0;
        this.f13373c0 = false;
        this.f13382k.g(0);
    }

    public final void n(E e4, byte[] bArr, int i6) {
        int length = bArr.length;
        int i7 = length + i6;
        C1128fn fnVar = this.f13383l;
        byte[] bArr2 = fnVar.f14189a;
        if (bArr2.length < i7) {
            byte[] copyOf = Arrays.copyOf(bArr, i7 + i6);
            fnVar.h(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        e4.A(fnVar.f14189a, length, i6, false);
        fnVar.j(0);
        fnVar.i(i7);
    }

    public C0922b1(Z0 z02, int i6, Q1 q12) {
        this.f13389r = -1;
        this.f13390s = -9223372036854775807L;
        this.f13391t = -9223372036854775807L;
        this.f13392u = -9223372036854775807L;
        this.f13346B = -1;
        this.f13347C = -1;
        this.f13348D = -9223372036854775807L;
        this.f13377e0 = z02;
        z02.f12992d = new C1747tt(1, this);
        this.f13376e = q12;
        this.f13372c = true;
        this.f13374d = (i6 & 2) == 0;
        this.f13368a = new C0966c1(0);
        this.f13370b = new SparseArray();
        this.f13380h = new C1128fn(4);
        this.f13381i = new C1128fn(ByteBuffer.allocate(4).putInt(-1).array());
        this.j = new C1128fn(4);
        this.f13378f = new C1128fn(Ih.f10311Z);
        this.f13379g = new C1128fn(4);
        this.f13382k = new C1128fn();
        this.f13383l = new C1128fn();
        this.f13384m = new C1128fn(8);
        this.f13385n = new C1128fn();
        this.f13386o = new C1128fn();
        this.f13356N = new int[1];
    }
}
