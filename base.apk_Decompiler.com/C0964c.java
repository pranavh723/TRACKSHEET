package com.google.android.gms.internal.ads;

import B2.C0014a0;
import B2.C0065r1;
import M1.C0153n;
import P3.d;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import io.flutter.plugin.platform.PlatformPlugin;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/* renamed from: com.google.android.gms.internal.ads.c  reason: case insensitive filesystem */
public final class C0964c extends C1902xF {

    /* renamed from: A1  reason: collision with root package name */
    public static final int[] f13577A1 = {1920, 1600, 1440, PlatformPlugin.DEFAULT_SYSTEM_UI, 960, 854, 640, 540, 480};

    /* renamed from: B1  reason: collision with root package name */
    public static boolean f13578B1;

    /* renamed from: C1  reason: collision with root package name */
    public static boolean f13579C1;

    /* renamed from: Q0  reason: collision with root package name */
    public final Context f13580Q0;

    /* renamed from: R0  reason: collision with root package name */
    public final boolean f13581R0;

    /* renamed from: S0  reason: collision with root package name */
    public final C0841Vb f13582S0;

    /* renamed from: T0  reason: collision with root package name */
    public final boolean f13583T0;

    /* renamed from: U0  reason: collision with root package name */
    public final C1359l f13584U0;

    /* renamed from: V0  reason: collision with root package name */
    public final C1315k f13585V0;

    /* renamed from: W0  reason: collision with root package name */
    public final long f13586W0;
    public final PriorityQueue X0;

    /* renamed from: Y0  reason: collision with root package name */
    public C0920b f13587Y0;

    /* renamed from: Z0  reason: collision with root package name */
    public boolean f13588Z0;

    /* renamed from: a1  reason: collision with root package name */
    public boolean f13589a1;

    /* renamed from: b1  reason: collision with root package name */
    public C0014a0 f13590b1 = null;

    /* renamed from: c1  reason: collision with root package name */
    public boolean f13591c1;

    /* renamed from: d1  reason: collision with root package name */
    public List f13592d1;

    /* renamed from: e1  reason: collision with root package name */
    public Surface f13593e1;

    /* renamed from: f1  reason: collision with root package name */
    public C1053e f13594f1;

    /* renamed from: g1  reason: collision with root package name */
    public C1610qn f13595g1;

    /* renamed from: h1  reason: collision with root package name */
    public boolean f13596h1;

    /* renamed from: i1  reason: collision with root package name */
    public int f13597i1;

    /* renamed from: j1  reason: collision with root package name */
    public int f13598j1;

    /* renamed from: k1  reason: collision with root package name */
    public long f13599k1;

    /* renamed from: l1  reason: collision with root package name */
    public int f13600l1;
    public int m1;

    /* renamed from: n1  reason: collision with root package name */
    public int f13601n1;
    public long o1;

    /* renamed from: p1  reason: collision with root package name */
    public int f13602p1;

    /* renamed from: q1  reason: collision with root package name */
    public long f13603q1;

    /* renamed from: r1  reason: collision with root package name */
    public C1207he f13604r1;

    /* renamed from: s1  reason: collision with root package name */
    public C1207he f13605s1;

    /* renamed from: t1  reason: collision with root package name */
    public int f13606t1;

    /* renamed from: u1  reason: collision with root package name */
    public int f13607u1;

    /* renamed from: v1  reason: collision with root package name */
    public ND f13608v1;

    /* renamed from: w1  reason: collision with root package name */
    public long f13609w1;

    /* renamed from: x1  reason: collision with root package name */
    public long f13610x1;
    public boolean y1;

    /* renamed from: z1  reason: collision with root package name */
    public boolean f13611z1;

    public C0964c(C0913at atVar) {
        super(2, (C1702ss) atVar.f13323t, 30.0f);
        boolean z3;
        Context applicationContext = ((Context) atVar.f13321r).getApplicationContext();
        this.f13580Q0 = applicationContext;
        this.f13582S0 = new C0841Vb((Handler) atVar.f13324u, (MD) atVar.f13325v);
        if (this.f13590b1 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f13581R0 = z3;
        this.f13584U0 = new C1359l(applicationContext, this);
        this.f13585V0 = new C1315k(0);
        this.f13583T0 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f13595g1 = C1610qn.f16151c;
        this.f13597i1 = 1;
        this.f13598j1 = 0;
        this.f13604r1 = C1207he.f14409d;
        this.f13607u1 = 0;
        this.f13605s1 = null;
        this.f13606t1 = -1000;
        this.f13609w1 = -9223372036854775807L;
        this.f13610x1 = -9223372036854775807L;
        this.X0 = new PriorityQueue();
        this.f13586W0 = -9223372036854775807L;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x04c2, code lost:
        if (r0.equals("deb") != false) goto L_0x078a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:510:0x079d, code lost:
        if (r13.equals("JSN-L21") == false) goto L_0x07a1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean n0(java.lang.String r17) {
        /*
            java.lang.String r0 = "OMX.google"
            r1 = r17
            boolean r0 = r1.startsWith(r0)
            r1 = 0
            if (r0 == 0) goto L_0x000c
            return r1
        L_0x000c:
            java.lang.Class<com.google.android.gms.internal.ads.c> r2 = com.google.android.gms.internal.ads.C0964c.class
            monitor-enter(r2)
            boolean r0 = f13578B1     // Catch:{ all -> 0x0083 }
            if (r0 != 0) goto L_0x07a5
            int r0 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ all -> 0x0083 }
            r3 = 28
            r4 = -1
            r5 = 3
            r6 = 2
            r7 = 7
            r8 = 4
            r9 = 6
            r10 = 5
            r11 = 1
            if (r0 > r3) goto L_0x0086
            java.lang.String r12 = android.os.Build.DEVICE     // Catch:{ all -> 0x0083 }
            int r13 = r12.hashCode()     // Catch:{ all -> 0x0083 }
            switch(r13) {
                case -1339091551: goto L_0x0071;
                case -1220081023: goto L_0x0067;
                case -1220066608: goto L_0x005d;
                case -1012436106: goto L_0x0053;
                case -760312546: goto L_0x0049;
                case -64886864: goto L_0x003f;
                case 3415681: goto L_0x0035;
                case 825323514: goto L_0x002b;
                default: goto L_0x002a;
            }
        L_0x002a:
            goto L_0x007b
        L_0x002b:
            java.lang.String r13 = "machuca"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r10
            goto L_0x007c
        L_0x0035:
            java.lang.String r13 = "once"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r9
            goto L_0x007c
        L_0x003f:
            java.lang.String r13 = "magnolia"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r8
            goto L_0x007c
        L_0x0049:
            java.lang.String r13 = "aquaman"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r1
            goto L_0x007c
        L_0x0053:
            java.lang.String r13 = "oneday"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r7
            goto L_0x007c
        L_0x005d:
            java.lang.String r13 = "dangalUHD"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r6
            goto L_0x007c
        L_0x0067:
            java.lang.String r13 = "dangalFHD"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r5
            goto L_0x007c
        L_0x0071:
            java.lang.String r13 = "dangal"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x007b
            r12 = r11
            goto L_0x007c
        L_0x007b:
            r12 = r4
        L_0x007c:
            switch(r12) {
                case 0: goto L_0x0080;
                case 1: goto L_0x0080;
                case 2: goto L_0x0080;
                case 3: goto L_0x0080;
                case 4: goto L_0x0080;
                case 5: goto L_0x0080;
                case 6: goto L_0x0080;
                case 7: goto L_0x0080;
                default: goto L_0x007f;
            }
        L_0x007f:
            goto L_0x0086
        L_0x0080:
            r1 = r11
            goto L_0x07a1
        L_0x0083:
            r0 = move-exception
            goto L_0x07a9
        L_0x0086:
            r12 = 27
            if (r0 > r12) goto L_0x0095
            java.lang.String r13 = "HWEML"
            java.lang.String r14 = android.os.Build.DEVICE     // Catch:{ all -> 0x0083 }
            boolean r13 = r13.equals(r14)     // Catch:{ all -> 0x0083 }
            if (r13 == 0) goto L_0x0095
            goto L_0x0080
        L_0x0095:
            java.lang.String r13 = android.os.Build.MODEL     // Catch:{ all -> 0x0083 }
            int r14 = r13.hashCode()     // Catch:{ all -> 0x0083 }
            r15 = 8
            switch(r14) {
                case -349662828: goto L_0x00f2;
                case -321033677: goto L_0x00e8;
                case 2006354: goto L_0x00de;
                case 2006367: goto L_0x00d4;
                case 2006371: goto L_0x00ca;
                case 1785421873: goto L_0x00c0;
                case 1785421876: goto L_0x00b6;
                case 1798172390: goto L_0x00ac;
                case 2119412532: goto L_0x00a2;
                default: goto L_0x00a0;
            }
        L_0x00a0:
            goto L_0x00fc
        L_0x00a2:
            java.lang.String r14 = "AFTEUFF014"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r10
            goto L_0x00fd
        L_0x00ac:
            java.lang.String r14 = "AFTSO001"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r15
            goto L_0x00fd
        L_0x00b6:
            java.lang.String r14 = "AFTEU014"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r8
            goto L_0x00fd
        L_0x00c0:
            java.lang.String r14 = "AFTEU011"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r5
            goto L_0x00fd
        L_0x00ca:
            java.lang.String r14 = "AFTR"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r6
            goto L_0x00fd
        L_0x00d4:
            java.lang.String r14 = "AFTN"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r11
            goto L_0x00fd
        L_0x00de:
            java.lang.String r14 = "AFTA"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r1
            goto L_0x00fd
        L_0x00e8:
            java.lang.String r14 = "AFTKMST12"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r7
            goto L_0x00fd
        L_0x00f2:
            java.lang.String r14 = "AFTJMST12"
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L_0x00fc
            r14 = r9
            goto L_0x00fd
        L_0x00fc:
            r14 = r4
        L_0x00fd:
            switch(r14) {
                case 0: goto L_0x0080;
                case 1: goto L_0x0080;
                case 2: goto L_0x0080;
                case 3: goto L_0x0080;
                case 4: goto L_0x0080;
                case 5: goto L_0x0080;
                case 6: goto L_0x0080;
                case 7: goto L_0x0080;
                case 8: goto L_0x0080;
                default: goto L_0x0100;
            }
        L_0x0100:
            r14 = 26
            if (r0 > r14) goto L_0x07a1
            java.lang.String r0 = android.os.Build.DEVICE     // Catch:{ all -> 0x0083 }
            int r16 = r0.hashCode()     // Catch:{ all -> 0x0083 }
            switch(r16) {
                case -2144781245: goto L_0x077e;
                case -2144781185: goto L_0x0773;
                case -2144781160: goto L_0x0768;
                case -2097309513: goto L_0x075d;
                case -2022874474: goto L_0x0752;
                case -1978993182: goto L_0x0747;
                case -1978990237: goto L_0x073c;
                case -1936688988: goto L_0x0731;
                case -1936688066: goto L_0x0726;
                case -1936688065: goto L_0x071a;
                case -1931988508: goto L_0x070e;
                case -1885099851: goto L_0x0702;
                case -1696512866: goto L_0x06f6;
                case -1680025915: goto L_0x06ea;
                case -1615810839: goto L_0x06de;
                case -1600724499: goto L_0x06d2;
                case -1554255044: goto L_0x06c6;
                case -1481772737: goto L_0x06ba;
                case -1481772730: goto L_0x06ae;
                case -1481772729: goto L_0x06a2;
                case -1320080169: goto L_0x0696;
                case -1217592143: goto L_0x068a;
                case -1180384755: goto L_0x067e;
                case -1139198265: goto L_0x0672;
                case -1052835013: goto L_0x0666;
                case -993250464: goto L_0x065b;
                case -993250458: goto L_0x0650;
                case -965403638: goto L_0x0644;
                case -958336948: goto L_0x0638;
                case -879245230: goto L_0x062c;
                case -842500323: goto L_0x0620;
                case -821392978: goto L_0x0614;
                case -797483286: goto L_0x0608;
                case -794946968: goto L_0x05fc;
                case -788334647: goto L_0x05f0;
                case -782144577: goto L_0x05e4;
                case -575125681: goto L_0x05d8;
                case -521118391: goto L_0x05cc;
                case -430914369: goto L_0x05c0;
                case -290434366: goto L_0x05b4;
                case -282781963: goto L_0x05a8;
                case -277133239: goto L_0x059c;
                case -173639913: goto L_0x0590;
                case -56598463: goto L_0x0584;
                case 2126: goto L_0x0578;
                case 2564: goto L_0x056c;
                case 2715: goto L_0x0560;
                case 2719: goto L_0x0554;
                case 3091: goto L_0x0548;
                case 3483: goto L_0x053c;
                case 73405: goto L_0x0530;
                case 75537: goto L_0x0524;
                case 75739: goto L_0x0518;
                case 76779: goto L_0x050c;
                case 78669: goto L_0x0500;
                case 79305: goto L_0x04f4;
                case 80618: goto L_0x04e8;
                case 88274: goto L_0x04dc;
                case 98846: goto L_0x04d1;
                case 98848: goto L_0x04c6;
                case 99329: goto L_0x04bc;
                case 101481: goto L_0x04b0;
                case 1513190: goto L_0x04a5;
                case 1514184: goto L_0x049a;
                case 1514185: goto L_0x048f;
                case 2133089: goto L_0x0483;
                case 2133091: goto L_0x0477;
                case 2133120: goto L_0x046b;
                case 2133151: goto L_0x045f;
                case 2133182: goto L_0x0453;
                case 2133184: goto L_0x0447;
                case 2436959: goto L_0x043b;
                case 2463773: goto L_0x042f;
                case 2464648: goto L_0x0423;
                case 2689555: goto L_0x0417;
                case 3154429: goto L_0x040b;
                case 3284551: goto L_0x03ff;
                case 3351335: goto L_0x03f3;
                case 3386211: goto L_0x03e7;
                case 41325051: goto L_0x03db;
                case 51349633: goto L_0x03d0;
                case 51350594: goto L_0x03c5;
                case 55178625: goto L_0x03b9;
                case 61542055: goto L_0x03ae;
                case 65355429: goto L_0x03a2;
                case 66214468: goto L_0x0396;
                case 66214470: goto L_0x038a;
                case 66214473: goto L_0x037e;
                case 66215429: goto L_0x0372;
                case 66215431: goto L_0x0366;
                case 66215433: goto L_0x035a;
                case 66216390: goto L_0x034e;
                case 76402249: goto L_0x0342;
                case 76404105: goto L_0x0336;
                case 76404911: goto L_0x032a;
                case 80963634: goto L_0x031e;
                case 82882791: goto L_0x0312;
                case 98715550: goto L_0x0306;
                case 101370885: goto L_0x02fa;
                case 102844228: goto L_0x02ee;
                case 165221241: goto L_0x02e3;
                case 182191441: goto L_0x02d7;
                case 245388979: goto L_0x02cb;
                case 287431619: goto L_0x02bf;
                case 307593612: goto L_0x02b3;
                case 308517133: goto L_0x02a7;
                case 316215098: goto L_0x029b;
                case 316215116: goto L_0x028f;
                case 316246811: goto L_0x0283;
                case 316246818: goto L_0x0277;
                case 407160593: goto L_0x026b;
                case 507412548: goto L_0x025f;
                case 793982701: goto L_0x0253;
                case 794038622: goto L_0x0247;
                case 794040393: goto L_0x023b;
                case 835649806: goto L_0x022f;
                case 917340916: goto L_0x0223;
                case 958008161: goto L_0x0217;
                case 1060579533: goto L_0x020b;
                case 1150207623: goto L_0x01ff;
                case 1176899427: goto L_0x01f3;
                case 1280332038: goto L_0x01e7;
                case 1306947716: goto L_0x01db;
                case 1349174697: goto L_0x01cf;
                case 1522194893: goto L_0x01c3;
                case 1691543273: goto L_0x01b7;
                case 1691544261: goto L_0x01ab;
                case 1709443163: goto L_0x019f;
                case 1865889110: goto L_0x0193;
                case 1906253259: goto L_0x0187;
                case 1977196784: goto L_0x017b;
                case 2006372676: goto L_0x016f;
                case 2019281702: goto L_0x0163;
                case 2029784656: goto L_0x0157;
                case 2030379515: goto L_0x014b;
                case 2033393791: goto L_0x013f;
                case 2047190025: goto L_0x0133;
                case 2047252157: goto L_0x0127;
                case 2048319463: goto L_0x011b;
                case 2048855701: goto L_0x010f;
                default: goto L_0x010d;
            }
        L_0x010d:
            goto L_0x0789
        L_0x010f:
            java.lang.String r3 = "HWWAS-H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 66
            goto L_0x078a
        L_0x011b:
            java.lang.String r3 = "HWVNS-H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 65
            goto L_0x078a
        L_0x0127:
            java.lang.String r3 = "ELUGA_Prim"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 33
            goto L_0x078a
        L_0x0133:
            java.lang.String r3 = "ELUGA_Note"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 32
            goto L_0x078a
        L_0x013f:
            java.lang.String r3 = "ASUS_X00AD_2"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 14
            goto L_0x078a
        L_0x014b:
            java.lang.String r3 = "HWCAM-H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 64
            goto L_0x078a
        L_0x0157:
            java.lang.String r3 = "HWBLN-H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 63
            goto L_0x078a
        L_0x0163:
            java.lang.String r3 = "DM-01K"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 29
            goto L_0x078a
        L_0x016f:
            java.lang.String r3 = "BRAVIA_ATV3_4K"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 19
            goto L_0x078a
        L_0x017b:
            java.lang.String r3 = "Infinix-X572"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 69
            goto L_0x078a
        L_0x0187:
            java.lang.String r3 = "PB2-670M"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 100
            goto L_0x078a
        L_0x0193:
            java.lang.String r3 = "santoni"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 117(0x75, float:1.64E-43)
            goto L_0x078a
        L_0x019f:
            java.lang.String r3 = "iball8735_9806"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 68
            goto L_0x078a
        L_0x01ab:
            java.lang.String r3 = "CPH1715"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 24
            goto L_0x078a
        L_0x01b7:
            java.lang.String r3 = "CPH1609"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 23
            goto L_0x078a
        L_0x01c3:
            java.lang.String r3 = "woods_f"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 133(0x85, float:1.86E-43)
            goto L_0x078a
        L_0x01cf:
            java.lang.String r3 = "htc_e56ml_dtul"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 61
            goto L_0x078a
        L_0x01db:
            java.lang.String r3 = "EverStar_S"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 35
            goto L_0x078a
        L_0x01e7:
            java.lang.String r3 = "hwALE-H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 62
            goto L_0x078a
        L_0x01f3:
            java.lang.String r3 = "itel_S41"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 71
            goto L_0x078a
        L_0x01ff:
            java.lang.String r3 = "LS-5017"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 78
            goto L_0x078a
        L_0x020b:
            java.lang.String r3 = "panell_d"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 96
            goto L_0x078a
        L_0x0217:
            java.lang.String r3 = "j2xlteins"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 72
            goto L_0x078a
        L_0x0223:
            java.lang.String r3 = "A7000plus"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 10
            goto L_0x078a
        L_0x022f:
            java.lang.String r3 = "manning"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 81
            goto L_0x078a
        L_0x023b:
            java.lang.String r3 = "GIONEE_WBL7519"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 59
            goto L_0x078a
        L_0x0247:
            java.lang.String r3 = "GIONEE_WBL7365"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 58
            goto L_0x078a
        L_0x0253:
            java.lang.String r3 = "GIONEE_WBL5708"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 57
            goto L_0x078a
        L_0x025f:
            java.lang.String r3 = "QM16XE_U"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 114(0x72, float:1.6E-43)
            goto L_0x078a
        L_0x026b:
            java.lang.String r3 = "Pixi5-10_4G"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 106(0x6a, float:1.49E-43)
            goto L_0x078a
        L_0x0277:
            java.lang.String r3 = "TB3-850M"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 125(0x7d, float:1.75E-43)
            goto L_0x078a
        L_0x0283:
            java.lang.String r3 = "TB3-850F"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 124(0x7c, float:1.74E-43)
            goto L_0x078a
        L_0x028f:
            java.lang.String r3 = "TB3-730X"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 123(0x7b, float:1.72E-43)
            goto L_0x078a
        L_0x029b:
            java.lang.String r3 = "TB3-730F"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 122(0x7a, float:1.71E-43)
            goto L_0x078a
        L_0x02a7:
            java.lang.String r3 = "A7020a48"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 12
            goto L_0x078a
        L_0x02b3:
            java.lang.String r3 = "A7010a48"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 11
            goto L_0x078a
        L_0x02bf:
            java.lang.String r3 = "griffin"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 60
            goto L_0x078a
        L_0x02cb:
            java.lang.String r3 = "marino_f"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 82
            goto L_0x078a
        L_0x02d7:
            java.lang.String r3 = "CPY83_I00"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 25
            goto L_0x078a
        L_0x02e3:
            java.lang.String r3 = "A2016a40"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r15
            goto L_0x078a
        L_0x02ee:
            java.lang.String r3 = "le_x6"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 77
            goto L_0x078a
        L_0x02fa:
            java.lang.String r3 = "l5460"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 76
            goto L_0x078a
        L_0x0306:
            java.lang.String r3 = "i9031"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 67
            goto L_0x078a
        L_0x0312:
            java.lang.String r3 = "X3_HK"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 135(0x87, float:1.89E-43)
            goto L_0x078a
        L_0x031e:
            java.lang.String r3 = "V23GB"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 128(0x80, float:1.794E-43)
            goto L_0x078a
        L_0x032a:
            java.lang.String r3 = "Q4310"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 112(0x70, float:1.57E-43)
            goto L_0x078a
        L_0x0336:
            java.lang.String r3 = "Q4260"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 110(0x6e, float:1.54E-43)
            goto L_0x078a
        L_0x0342:
            java.lang.String r3 = "PRO7S"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 108(0x6c, float:1.51E-43)
            goto L_0x078a
        L_0x034e:
            java.lang.String r3 = "F3311"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 48
            goto L_0x078a
        L_0x035a:
            java.lang.String r3 = "F3215"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 47
            goto L_0x078a
        L_0x0366:
            java.lang.String r3 = "F3213"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 46
            goto L_0x078a
        L_0x0372:
            java.lang.String r3 = "F3211"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 45
            goto L_0x078a
        L_0x037e:
            java.lang.String r3 = "F3116"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 44
            goto L_0x078a
        L_0x038a:
            java.lang.String r3 = "F3113"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 43
            goto L_0x078a
        L_0x0396:
            java.lang.String r3 = "F3111"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 42
            goto L_0x078a
        L_0x03a2:
            java.lang.String r3 = "E5643"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 30
            goto L_0x078a
        L_0x03ae:
            java.lang.String r3 = "A1601"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r7
            goto L_0x078a
        L_0x03b9:
            java.lang.String r3 = "Aura_Note_2"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 15
            goto L_0x078a
        L_0x03c5:
            java.lang.String r3 = "602LV"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r8
            goto L_0x078a
        L_0x03d0:
            java.lang.String r3 = "601LV"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r5
            goto L_0x078a
        L_0x03db:
            java.lang.String r3 = "MEIZU_M5"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 83
            goto L_0x078a
        L_0x03e7:
            java.lang.String r3 = "p212"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 92
            goto L_0x078a
        L_0x03f3:
            java.lang.String r3 = "mido"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 85
            goto L_0x078a
        L_0x03ff:
            java.lang.String r3 = "kate"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 75
            goto L_0x078a
        L_0x040b:
            java.lang.String r3 = "fugu"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 50
            goto L_0x078a
        L_0x0417:
            java.lang.String r3 = "XE2X"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 136(0x88, float:1.9E-43)
            goto L_0x078a
        L_0x0423:
            java.lang.String r3 = "Q427"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 111(0x6f, float:1.56E-43)
            goto L_0x078a
        L_0x042f:
            java.lang.String r3 = "Q350"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 109(0x6d, float:1.53E-43)
            goto L_0x078a
        L_0x043b:
            java.lang.String r3 = "P681"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 93
            goto L_0x078a
        L_0x0447:
            java.lang.String r3 = "F04J"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 41
            goto L_0x078a
        L_0x0453:
            java.lang.String r3 = "F04H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 40
            goto L_0x078a
        L_0x045f:
            java.lang.String r3 = "F03H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 39
            goto L_0x078a
        L_0x046b:
            java.lang.String r3 = "F02H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 38
            goto L_0x078a
        L_0x0477:
            java.lang.String r3 = "F01J"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 37
            goto L_0x078a
        L_0x0483:
            java.lang.String r3 = "F01H"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 36
            goto L_0x078a
        L_0x048f:
            java.lang.String r3 = "1714"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r6
            goto L_0x078a
        L_0x049a:
            java.lang.String r3 = "1713"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r11
            goto L_0x078a
        L_0x04a5:
            java.lang.String r3 = "1601"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r1
            goto L_0x078a
        L_0x04b0:
            java.lang.String r3 = "flo"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 49
            goto L_0x078a
        L_0x04bc:
            java.lang.String r5 = "deb"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x0789
            goto L_0x078a
        L_0x04c6:
            java.lang.String r3 = "cv3"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r12
            goto L_0x078a
        L_0x04d1:
            java.lang.String r3 = "cv1"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r14
            goto L_0x078a
        L_0x04dc:
            java.lang.String r3 = "Z80"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 139(0x8b, float:1.95E-43)
            goto L_0x078a
        L_0x04e8:
            java.lang.String r3 = "QX1"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 115(0x73, float:1.61E-43)
            goto L_0x078a
        L_0x04f4:
            java.lang.String r3 = "PLE"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 107(0x6b, float:1.5E-43)
            goto L_0x078a
        L_0x0500:
            java.lang.String r3 = "P85"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 94
            goto L_0x078a
        L_0x050c:
            java.lang.String r3 = "MX6"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 86
            goto L_0x078a
        L_0x0518:
            java.lang.String r3 = "M5c"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 80
            goto L_0x078a
        L_0x0524:
            java.lang.String r3 = "M04"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 79
            goto L_0x078a
        L_0x0530:
            java.lang.String r3 = "JGZ"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 73
            goto L_0x078a
        L_0x053c:
            java.lang.String r3 = "mh"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 84
            goto L_0x078a
        L_0x0548:
            java.lang.String r3 = "b5"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 16
            goto L_0x078a
        L_0x0554:
            java.lang.String r3 = "V5"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 129(0x81, float:1.81E-43)
            goto L_0x078a
        L_0x0560:
            java.lang.String r3 = "V1"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 127(0x7f, float:1.78E-43)
            goto L_0x078a
        L_0x056c:
            java.lang.String r3 = "Q5"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 113(0x71, float:1.58E-43)
            goto L_0x078a
        L_0x0578:
            java.lang.String r3 = "C1"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 20
            goto L_0x078a
        L_0x0584:
            java.lang.String r3 = "woods_fn"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 134(0x86, float:1.88E-43)
            goto L_0x078a
        L_0x0590:
            java.lang.String r3 = "ELUGA_A3_Pro"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 31
            goto L_0x078a
        L_0x059c:
            java.lang.String r3 = "Z12_PRO"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 138(0x8a, float:1.93E-43)
            goto L_0x078a
        L_0x05a8:
            java.lang.String r3 = "BLACK-1X"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 17
            goto L_0x078a
        L_0x05b4:
            java.lang.String r3 = "taido_row"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 121(0x79, float:1.7E-43)
            goto L_0x078a
        L_0x05c0:
            java.lang.String r3 = "Pixi4-7_3G"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 105(0x69, float:1.47E-43)
            goto L_0x078a
        L_0x05cc:
            java.lang.String r3 = "GIONEE_GBL7360"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 53
            goto L_0x078a
        L_0x05d8:
            java.lang.String r3 = "GiONEE_CBL7513"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 51
            goto L_0x078a
        L_0x05e4:
            java.lang.String r3 = "OnePlus5T"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 91
            goto L_0x078a
        L_0x05f0:
            java.lang.String r3 = "whyred"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 132(0x84, float:1.85E-43)
            goto L_0x078a
        L_0x05fc:
            java.lang.String r3 = "watson"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 131(0x83, float:1.84E-43)
            goto L_0x078a
        L_0x0608:
            java.lang.String r3 = "SVP-DTV15"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 119(0x77, float:1.67E-43)
            goto L_0x078a
        L_0x0614:
            java.lang.String r3 = "A7000-a"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 9
            goto L_0x078a
        L_0x0620:
            java.lang.String r3 = "nicklaus_f"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 88
            goto L_0x078a
        L_0x062c:
            java.lang.String r3 = "tcl_eu"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 126(0x7e, float:1.77E-43)
            goto L_0x078a
        L_0x0638:
            java.lang.String r3 = "ELUGA_Ray_X"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 34
            goto L_0x078a
        L_0x0644:
            java.lang.String r3 = "s905x018"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 120(0x78, float:1.68E-43)
            goto L_0x078a
        L_0x0650:
            java.lang.String r3 = "A10-70L"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r9
            goto L_0x078a
        L_0x065b:
            java.lang.String r3 = "A10-70F"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = r10
            goto L_0x078a
        L_0x0666:
            java.lang.String r3 = "namath"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 87
            goto L_0x078a
        L_0x0672:
            java.lang.String r3 = "Slate_Pro"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 118(0x76, float:1.65E-43)
            goto L_0x078a
        L_0x067e:
            java.lang.String r3 = "iris60"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 70
            goto L_0x078a
        L_0x068a:
            java.lang.String r3 = "BRAVIA_ATV2"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 18
            goto L_0x078a
        L_0x0696:
            java.lang.String r3 = "GiONEE_GBL7319"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 52
            goto L_0x078a
        L_0x06a2:
            java.lang.String r3 = "panell_dt"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 99
            goto L_0x078a
        L_0x06ae:
            java.lang.String r3 = "panell_ds"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 98
            goto L_0x078a
        L_0x06ba:
            java.lang.String r3 = "panell_dl"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 97
            goto L_0x078a
        L_0x06c6:
            java.lang.String r3 = "vernee_M5"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 130(0x82, float:1.82E-43)
            goto L_0x078a
        L_0x06d2:
            java.lang.String r3 = "pacificrim"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 95
            goto L_0x078a
        L_0x06de:
            java.lang.String r3 = "Phantom6"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 104(0x68, float:1.46E-43)
            goto L_0x078a
        L_0x06ea:
            java.lang.String r3 = "ComioS1"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 21
            goto L_0x078a
        L_0x06f6:
            java.lang.String r3 = "XT1663"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 137(0x89, float:1.92E-43)
            goto L_0x078a
        L_0x0702:
            java.lang.String r3 = "RAIJIN"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 116(0x74, float:1.63E-43)
            goto L_0x078a
        L_0x070e:
            java.lang.String r3 = "AquaPowerM"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 13
            goto L_0x078a
        L_0x071a:
            java.lang.String r3 = "PGN611"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 103(0x67, float:1.44E-43)
            goto L_0x078a
        L_0x0726:
            java.lang.String r3 = "PGN610"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 102(0x66, float:1.43E-43)
            goto L_0x078a
        L_0x0731:
            java.lang.String r3 = "PGN528"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 101(0x65, float:1.42E-43)
            goto L_0x078a
        L_0x073c:
            java.lang.String r3 = "NX573J"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 90
            goto L_0x078a
        L_0x0747:
            java.lang.String r3 = "NX541J"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 89
            goto L_0x078a
        L_0x0752:
            java.lang.String r3 = "CP8676_I02"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 22
            goto L_0x078a
        L_0x075d:
            java.lang.String r3 = "K50a40"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 74
            goto L_0x078a
        L_0x0768:
            java.lang.String r3 = "GIONEE_SWW1631"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 56
            goto L_0x078a
        L_0x0773:
            java.lang.String r3 = "GIONEE_SWW1627"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 55
            goto L_0x078a
        L_0x077e:
            java.lang.String r3 = "GIONEE_SWW1609"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0789
            r3 = 54
            goto L_0x078a
        L_0x0789:
            r3 = r4
        L_0x078a:
            switch(r3) {
                case 0: goto L_0x0080;
                case 1: goto L_0x0080;
                case 2: goto L_0x0080;
                case 3: goto L_0x0080;
                case 4: goto L_0x0080;
                case 5: goto L_0x0080;
                case 6: goto L_0x0080;
                case 7: goto L_0x0080;
                case 8: goto L_0x0080;
                case 9: goto L_0x0080;
                case 10: goto L_0x0080;
                case 11: goto L_0x0080;
                case 12: goto L_0x0080;
                case 13: goto L_0x0080;
                case 14: goto L_0x0080;
                case 15: goto L_0x0080;
                case 16: goto L_0x0080;
                case 17: goto L_0x0080;
                case 18: goto L_0x0080;
                case 19: goto L_0x0080;
                case 20: goto L_0x0080;
                case 21: goto L_0x0080;
                case 22: goto L_0x0080;
                case 23: goto L_0x0080;
                case 24: goto L_0x0080;
                case 25: goto L_0x0080;
                case 26: goto L_0x0080;
                case 27: goto L_0x0080;
                case 28: goto L_0x0080;
                case 29: goto L_0x0080;
                case 30: goto L_0x0080;
                case 31: goto L_0x0080;
                case 32: goto L_0x0080;
                case 33: goto L_0x0080;
                case 34: goto L_0x0080;
                case 35: goto L_0x0080;
                case 36: goto L_0x0080;
                case 37: goto L_0x0080;
                case 38: goto L_0x0080;
                case 39: goto L_0x0080;
                case 40: goto L_0x0080;
                case 41: goto L_0x0080;
                case 42: goto L_0x0080;
                case 43: goto L_0x0080;
                case 44: goto L_0x0080;
                case 45: goto L_0x0080;
                case 46: goto L_0x0080;
                case 47: goto L_0x0080;
                case 48: goto L_0x0080;
                case 49: goto L_0x0080;
                case 50: goto L_0x0080;
                case 51: goto L_0x0080;
                case 52: goto L_0x0080;
                case 53: goto L_0x0080;
                case 54: goto L_0x0080;
                case 55: goto L_0x0080;
                case 56: goto L_0x0080;
                case 57: goto L_0x0080;
                case 58: goto L_0x0080;
                case 59: goto L_0x0080;
                case 60: goto L_0x0080;
                case 61: goto L_0x0080;
                case 62: goto L_0x0080;
                case 63: goto L_0x0080;
                case 64: goto L_0x0080;
                case 65: goto L_0x0080;
                case 66: goto L_0x0080;
                case 67: goto L_0x0080;
                case 68: goto L_0x0080;
                case 69: goto L_0x0080;
                case 70: goto L_0x0080;
                case 71: goto L_0x0080;
                case 72: goto L_0x0080;
                case 73: goto L_0x0080;
                case 74: goto L_0x0080;
                case 75: goto L_0x0080;
                case 76: goto L_0x0080;
                case 77: goto L_0x0080;
                case 78: goto L_0x0080;
                case 79: goto L_0x0080;
                case 80: goto L_0x0080;
                case 81: goto L_0x0080;
                case 82: goto L_0x0080;
                case 83: goto L_0x0080;
                case 84: goto L_0x0080;
                case 85: goto L_0x0080;
                case 86: goto L_0x0080;
                case 87: goto L_0x0080;
                case 88: goto L_0x0080;
                case 89: goto L_0x0080;
                case 90: goto L_0x0080;
                case 91: goto L_0x0080;
                case 92: goto L_0x0080;
                case 93: goto L_0x0080;
                case 94: goto L_0x0080;
                case 95: goto L_0x0080;
                case 96: goto L_0x0080;
                case 97: goto L_0x0080;
                case 98: goto L_0x0080;
                case 99: goto L_0x0080;
                case 100: goto L_0x0080;
                case 101: goto L_0x0080;
                case 102: goto L_0x0080;
                case 103: goto L_0x0080;
                case 104: goto L_0x0080;
                case 105: goto L_0x0080;
                case 106: goto L_0x0080;
                case 107: goto L_0x0080;
                case 108: goto L_0x0080;
                case 109: goto L_0x0080;
                case 110: goto L_0x0080;
                case 111: goto L_0x0080;
                case 112: goto L_0x0080;
                case 113: goto L_0x0080;
                case 114: goto L_0x0080;
                case 115: goto L_0x0080;
                case 116: goto L_0x0080;
                case 117: goto L_0x0080;
                case 118: goto L_0x0080;
                case 119: goto L_0x0080;
                case 120: goto L_0x0080;
                case 121: goto L_0x0080;
                case 122: goto L_0x0080;
                case 123: goto L_0x0080;
                case 124: goto L_0x0080;
                case 125: goto L_0x0080;
                case 126: goto L_0x0080;
                case 127: goto L_0x0080;
                case 128: goto L_0x0080;
                case 129: goto L_0x0080;
                case 130: goto L_0x0080;
                case 131: goto L_0x0080;
                case 132: goto L_0x0080;
                case 133: goto L_0x0080;
                case 134: goto L_0x0080;
                case 135: goto L_0x0080;
                case 136: goto L_0x0080;
                case 137: goto L_0x0080;
                case 138: goto L_0x0080;
                case 139: goto L_0x0080;
                default: goto L_0x078d;
            }
        L_0x078d:
            int r0 = r13.hashCode()     // Catch:{ all -> 0x0083 }
            r3 = -594534941(0xffffffffdc901de3, float:-3.2452206E17)
            if (r0 == r3) goto L_0x0797
            goto L_0x07a1
        L_0x0797:
            java.lang.String r0 = "JSN-L21"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x07a1
            goto L_0x0080
        L_0x07a1:
            f13579C1 = r1     // Catch:{ all -> 0x0083 }
            f13578B1 = r11     // Catch:{ all -> 0x0083 }
        L_0x07a5:
            monitor-exit(r2)     // Catch:{ all -> 0x0083 }
            boolean r0 = f13579C1
            return r0
        L_0x07a9:
            monitor-exit(r2)     // Catch:{ all -> 0x0083 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0964c.n0(java.lang.String):boolean");
    }

    public static List p0(Context context, C1712t1 t1Var, WG wg, boolean z3, boolean z6) {
        List list;
        String str = wg.f12553m;
        if (str == null) {
            return C0960bv.f13573v;
        }
        if (So.f11890a >= 26 && "video/dolby-vision".equals(str) && !Ih.i(context)) {
            String a6 = CF.a(wg);
            if (a6 == null) {
                list = C0960bv.f13573v;
            } else {
                t1Var.getClass();
                list = CF.b(a6, z3, z6);
            }
            if (!list.isEmpty()) {
                return list;
            }
        }
        return CF.c(t1Var, wg, z3, z6);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007e, code lost:
        if (r3.equals("video/av01") != false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d7, code lost:
        return ((r0 * r2) * 3) / r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int r0(com.google.android.gms.internal.ads.C1770uF r11, com.google.android.gms.internal.ads.WG r12) {
        /*
            int r0 = r12.f12560t
            r1 = -1
            if (r0 == r1) goto L_0x00d8
            int r2 = r12.f12561u
            if (r2 != r1) goto L_0x000b
            goto L_0x00d8
        L_0x000b:
            java.lang.String r3 = r12.f12553m
            r3.getClass()
            java.lang.String r4 = "video/dolby-vision"
            boolean r4 = r4.equals(r3)
            java.lang.String r5 = "video/avc"
            java.lang.String r6 = "video/av01"
            r7 = 2
            r8 = 1
            java.lang.String r9 = "video/hevc"
            if (r4 == 0) goto L_0x0042
            java.util.HashMap r3 = com.google.android.gms.internal.ads.CF.f9109a
            android.util.Pair r12 = com.google.android.gms.internal.ads.C1254ii.a(r12)
            if (r12 == 0) goto L_0x0041
            java.lang.Object r12 = r12.first
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r3 = 512(0x200, float:7.175E-43)
            if (r12 == r3) goto L_0x003f
            if (r12 == r8) goto L_0x003f
            if (r12 != r7) goto L_0x0039
            goto L_0x003f
        L_0x0039:
            r3 = 1024(0x400, float:1.435E-42)
            if (r12 != r3) goto L_0x0041
            r3 = r6
            goto L_0x0042
        L_0x003f:
            r3 = r5
            goto L_0x0042
        L_0x0041:
            r3 = r9
        L_0x0042:
            int r12 = r3.hashCode()
            r4 = 3
            r10 = 4
            switch(r12) {
                case -1664118616: goto L_0x0081;
                case -1662735862: goto L_0x007a;
                case -1662541442: goto L_0x0072;
                case 1187890754: goto L_0x0068;
                case 1331836730: goto L_0x0060;
                case 1599127256: goto L_0x0056;
                case 1599127257: goto L_0x004c;
                default: goto L_0x004b;
            }
        L_0x004b:
            goto L_0x008b
        L_0x004c:
            java.lang.String r12 = "video/x-vnd.on2.vp9"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = 6
            goto L_0x008c
        L_0x0056:
            java.lang.String r12 = "video/x-vnd.on2.vp8"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = r4
            goto L_0x008c
        L_0x0060:
            boolean r12 = r3.equals(r5)
            if (r12 == 0) goto L_0x008b
            r7 = 5
            goto L_0x008c
        L_0x0068:
            java.lang.String r12 = "video/mp4v-es"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = r8
            goto L_0x008c
        L_0x0072:
            boolean r12 = r3.equals(r9)
            if (r12 == 0) goto L_0x008b
            r7 = r10
            goto L_0x008c
        L_0x007a:
            boolean r12 = r3.equals(r6)
            if (r12 == 0) goto L_0x008b
            goto L_0x008c
        L_0x0081:
            java.lang.String r12 = "video/3gpp"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x008b
            r7 = 0
            goto L_0x008c
        L_0x008b:
            r7 = r1
        L_0x008c:
            switch(r7) {
                case 0: goto L_0x00d4;
                case 1: goto L_0x00d4;
                case 2: goto L_0x00d4;
                case 3: goto L_0x00d4;
                case 4: goto L_0x00ca;
                case 5: goto L_0x0093;
                case 6: goto L_0x0090;
                default: goto L_0x008f;
            }
        L_0x008f:
            goto L_0x00d8
        L_0x0090:
            r10 = 8
            goto L_0x00d4
        L_0x0093:
            java.lang.String r12 = android.os.Build.MODEL
            java.lang.String r3 = "BRAVIA 4K 2015"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x00d8
            java.lang.String r3 = "Amazon"
            java.lang.String r4 = android.os.Build.MANUFACTURER
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x00bb
            java.lang.String r3 = "KFSOWI"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x00d8
            java.lang.String r3 = "AFTS"
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x00bb
            boolean r11 = r11.f16914f
            if (r11 != 0) goto L_0x00d8
        L_0x00bb:
            int r11 = com.google.android.gms.internal.ads.So.f11890a
            int r0 = r0 + 15
            int r2 = r2 + 15
            int r0 = r0 / 16
            int r2 = r2 / 16
            int r2 = r2 * r0
            int r2 = r2 * 768
            int r2 = r2 / r10
            return r2
        L_0x00ca:
            int r0 = r0 * r2
            int r0 = r0 * r4
            int r0 = r0 / r10
            r11 = 2097152(0x200000, float:2.938736E-39)
            int r11 = java.lang.Math.max(r11, r0)
            return r11
        L_0x00d4:
            int r0 = r0 * r2
            int r0 = r0 * r4
            int r0 = r0 / r10
            return r0
        L_0x00d8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0964c.r0(com.google.android.gms.internal.ads.uF, com.google.android.gms.internal.ads.WG):int");
    }

    public static int s0(C1770uF uFVar, WG wg) {
        if (wg.f12554n == -1) {
            return r0(uFVar, wg);
        }
        List list = wg.f12556p;
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += ((byte[]) list.get(i7)).length;
        }
        return wg.f12554n + i6;
    }

    public final void B(WG wg) {
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            try {
                C1271j.a((C1271j) a0Var.f963e, wg);
                throw null;
            } catch (C1754u e4) {
                throw d0(e4, wg, false, 7000);
            }
        }
    }

    public final boolean C(C1856wD wDVar) {
        boolean z3;
        if (!m() && !wDVar.a(536870912)) {
            long j = this.f13610x1;
            if (j != -9223372036854775807L && j - (wDVar.f17343g - this.f17515K0.f17349c) > 100000 && !wDVar.a(1073741824)) {
                if (wDVar.f17343g < this.f17500C) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((z3 || this.f13611z1) && !wDVar.a(268435456) && wDVar.a(67108864)) {
                    wDVar.d();
                    if (z3) {
                        this.f17513J0.f17486d++;
                        return true;
                    }
                    if (this.f13611z1) {
                        this.X0.add(Long.valueOf(wDVar.f17343g));
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean D(C1770uF uFVar) {
        return w0(uFVar);
    }

    public final int J(C1712t1 t1Var, WG wg) {
        boolean z3;
        boolean z6;
        int i6;
        int i7;
        int i8;
        int i9 = 128;
        if (!O5.j(wg.f12553m)) {
            return 128;
        }
        int i10 = 0;
        if (wg.f12557q != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        Context context = this.f13580Q0;
        List p02 = p0(context, t1Var, wg, z3, false);
        if (z3 && p02.isEmpty()) {
            p02 = p0(context, t1Var, wg, false, false);
        }
        if (p02.isEmpty()) {
            return 129;
        }
        if (wg.f12540J != 0) {
            return 130;
        }
        C1770uF uFVar = (C1770uF) p02.get(0);
        boolean c2 = uFVar.c(wg);
        if (!c2) {
            int i11 = 1;
            while (true) {
                if (i11 >= p02.size()) {
                    break;
                }
                C1770uF uFVar2 = (C1770uF) p02.get(i11);
                if (uFVar2.c(wg)) {
                    c2 = true;
                    z6 = false;
                    uFVar = uFVar2;
                    break;
                }
                i11++;
            }
        }
        z6 = true;
        if (true != c2) {
            i6 = 3;
        } else {
            i6 = 4;
        }
        if (true != uFVar.d(wg)) {
            i7 = 8;
        } else {
            i7 = 16;
        }
        if (true != uFVar.f16915g) {
            i8 = 0;
        } else {
            i8 = 64;
        }
        if (true != z6) {
            i9 = 0;
        }
        if (So.f11890a >= 26 && "video/dolby-vision".equals(wg.f12553m) && !Ih.i(context)) {
            i9 = 256;
        }
        if (c2) {
            List p03 = p0(context, t1Var, wg, z3, true);
            if (!p03.isEmpty()) {
                HashMap hashMap = CF.f9109a;
                ArrayList arrayList = new ArrayList(p03);
                Collections.sort(arrayList, new C0957bs(1, new C1901xE(wg)));
                C1770uF uFVar3 = (C1770uF) arrayList.get(0);
                if (uFVar3.c(wg) && uFVar3.d(wg)) {
                    i10 = 32;
                }
            }
        }
        return i6 | i7 | i10 | i8 | i9;
    }

    public final C1944yD K(C1770uF uFVar, WG wg, WG wg2) {
        int i6;
        int i7;
        C1944yD a6 = uFVar.a(wg, wg2);
        C0920b bVar = this.f13587Y0;
        bVar.getClass();
        int i8 = wg2.f12560t;
        int i9 = bVar.f13333a;
        int i10 = a6.f17719e;
        if (i8 > i9 || wg2.f12561u > bVar.f13334b) {
            i10 |= 256;
        }
        if (s0(uFVar, wg2) > bVar.f13335c) {
            i10 |= 64;
        }
        if (i10 != 0) {
            i7 = 0;
            i6 = i10;
        } else {
            i7 = a6.f17718d;
            i6 = 0;
        }
        return new C1944yD(uFVar.f16909a, wg, wg2, i7, i6);
    }

    public final C1944yD L(Xr xr) {
        C1944yD L6 = super.L(xr);
        WG wg = (WG) xr.f12763r;
        wg.getClass();
        C0841Vb vb = this.f13582S0;
        Handler handler = (Handler) vb.f12405s;
        if (handler != null) {
            handler.post(new C1710t((Object) vb, (Object) wg, (Object) L6, 0));
        }
        return L6;
    }

    public final C0153n O(C1770uF uFVar, WG wg, float f6) {
        SD sd;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        Point point;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i16;
        int i17;
        char c2;
        boolean z6;
        int r02;
        C1770uF uFVar2 = uFVar;
        WG wg2 = wg;
        WG[] wgArr = this.f17496A;
        wgArr.getClass();
        int length = wgArr.length;
        int s02 = s0(uFVar, wg);
        float f7 = wg2.f12562v;
        SD sd2 = wg2.f12533A;
        int i18 = wg2.f12561u;
        int i19 = wg2.f12560t;
        if (length == 1) {
            if (!(s02 == -1 || (r02 = r0(uFVar, wg)) == -1)) {
                s02 = Math.min((int) (((float) s02) * 1.5f), r02);
            }
            sd = sd2;
            i6 = i18;
            i7 = i19;
        } else {
            i6 = i18;
            i7 = i19;
            int i20 = 0;
            boolean z7 = false;
            while (i20 < length) {
                WG wg3 = wgArr[i20];
                WG[] wgArr2 = wgArr;
                if (sd2 != null && wg3.f12533A == null) {
                    C1947yG yGVar = new C1947yG(wg3);
                    yGVar.f17755z = sd2;
                    wg3 = new WG(yGVar);
                }
                if (uFVar2.a(wg2, wg3).f17718d != 0) {
                    int i21 = wg3.f12561u;
                    i17 = length;
                    int i22 = wg3.f12560t;
                    i16 = i20;
                    c2 = 65535;
                    if (i22 == -1 || i21 == -1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 |= z6;
                    i7 = Math.max(i7, i22);
                    i6 = Math.max(i6, i21);
                    s02 = Math.max(s02, s0(uFVar2, wg3));
                } else {
                    i17 = length;
                    i16 = i20;
                    c2 = 65535;
                }
                char c6 = c2;
                length = i17;
                i20 = i16 + 1;
                wgArr = wgArr2;
            }
            if (z7) {
                Ih.M("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i7 + "x" + i6);
                if (i18 > i19) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i9 = i18;
                } else {
                    i9 = i19;
                }
                if (true == z3) {
                    i10 = i19;
                } else {
                    i10 = i18;
                }
                int[] iArr = f13577A1;
                sd = sd2;
                int i23 = 0;
                while (true) {
                    Point point2 = null;
                    if (i23 >= 9) {
                        break;
                    }
                    int i24 = i23;
                    float f8 = (float) i9;
                    int i25 = iArr[i24];
                    float f9 = (float) i10;
                    float f10 = (float) i25;
                    if (i25 <= i9 || (i11 = (int) (f10 * (f9 / f8))) <= i10) {
                        break;
                    }
                    int i26 = i25;
                    if (true != z3) {
                        i12 = i11;
                        i11 = i26;
                    } else {
                        i12 = i11;
                    }
                    if (true == z3) {
                        i13 = i26;
                    } else {
                        i13 = i12;
                    }
                    boolean z8 = z3;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = uFVar2.f16912d;
                    if (!(codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null)) {
                        point2 = C1770uF.f(videoCapabilities, i11, i13);
                    }
                    point = point2;
                    if (point != null) {
                        i14 = i9;
                        i15 = i10;
                        if (uFVar2.e(point.x, point.y, (double) f7)) {
                            break;
                        }
                    } else {
                        i14 = i9;
                        i15 = i10;
                    }
                    i23 = i24 + 1;
                    z3 = z8;
                    i9 = i14;
                    i10 = i15;
                }
                point = null;
                if (point != null) {
                    i7 = Math.max(i7, point.x);
                    i6 = Math.max(i6, point.y);
                    C1947yG yGVar2 = new C1947yG(wg2);
                    yGVar2.f17748s = i7;
                    yGVar2.f17749t = i6;
                    s02 = Math.max(s02, r0(uFVar2, new WG(yGVar2)));
                    Ih.M("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i7 + "x" + i6);
                }
            } else {
                sd = sd2;
            }
        }
        String str = uFVar2.f16911c;
        this.f13587Y0 = new C0920b(i7, i6, s02, false);
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i19);
        mediaFormat.setInteger("height", i18);
        I7.y(mediaFormat, wg2.f12556p);
        if (f7 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f7);
        }
        I7.k(mediaFormat, "rotation-degrees", wg2.f12563w);
        if (sd != null) {
            SD sd3 = sd;
            I7.k(mediaFormat, "color-transfer", sd3.f11786c);
            I7.k(mediaFormat, "color-standard", sd3.f11784a);
            I7.k(mediaFormat, "color-range", sd3.f11785b);
            byte[] bArr = sd3.f11787d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(wg2.f12553m)) {
            HashMap hashMap = CF.f9109a;
            Pair a6 = C1254ii.a(wg2);
            if (a6 != null) {
                I7.k(mediaFormat, "profile", ((Integer) a6.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", i7);
        mediaFormat.setInteger("max-height", i6);
        I7.k(mediaFormat, "max-input-size", s02);
        int i27 = So.f11890a;
        mediaFormat.setInteger("priority", 0);
        if (f6 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f6);
        }
        if (this.f13583T0) {
            mediaFormat.setInteger("no-post-process", 1);
            i8 = 0;
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            i8 = 0;
        }
        if (So.f11890a >= 35) {
            mediaFormat.setInteger("importance", Math.max(i8, -this.f13606t1));
        }
        Surface o02 = o0(uFVar);
        if (this.f13590b1 != null && !So.d(this.f13580Q0)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new C0153n(uFVar2, mediaFormat, wg2, o02, (Object) null, 21);
    }

    public final ArrayList P(C1712t1 t1Var, WG wg) {
        List p02 = p0(this.f13580Q0, t1Var, wg, false, false);
        HashMap hashMap = CF.f9109a;
        ArrayList arrayList = new ArrayList(p02);
        Collections.sort(arrayList, new C0957bs(1, new C1901xE(wg)));
        return arrayList;
    }

    public final void S(C1856wD wDVar) {
        if (this.f13589a1) {
            ByteBuffer byteBuffer = wDVar.f17344h;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b6 = byteBuffer.get();
                short s6 = byteBuffer.getShort();
                short s7 = byteBuffer.getShort();
                byte b7 = byteBuffer.get();
                byte b8 = byteBuffer.get();
                byteBuffer.position(0);
                if (b6 != -75 || s6 != 60 || s7 != 1 || b7 != 4) {
                    return;
                }
                if (b8 == 0 || b8 == 1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    C1682sF sFVar = this.f17532Z;
                    sFVar.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    sFVar.o(bundle);
                }
            }
        }
    }

    public final void T(Exception exc) {
        Ih.B("MediaCodecVideoRenderer", "Video codec error", exc);
        C0841Vb vb = this.f13582S0;
        Handler handler = (Handler) vb.f12405s;
        if (handler != null) {
            handler.post(new r(vb, (Object) exc, 2));
        }
    }

    public final void U(long j, long j5, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C0841Vb vb = this.f13582S0;
        Handler handler = (Handler) vb.f12405s;
        if (handler != null) {
            str2 = str;
            handler.post(new r(vb, str2, j, j5));
        } else {
            str2 = str;
        }
        this.f13588Z0 = n0(str2);
        C1770uF uFVar = this.f17539g0;
        uFVar.getClass();
        boolean z3 = false;
        if (So.f11890a >= 29 && "video/x-vnd.on2.vp9".equals(uFVar.f16910b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = uFVar.f16912d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                } else if (codecProfileLevelArr[i6].profile == 16384) {
                    z3 = true;
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.f13589a1 = z3;
    }

    public final void V(String str) {
        C0841Vb vb = this.f13582S0;
        Handler handler = (Handler) vb.f12405s;
        if (handler != null) {
            handler.post(new r(vb, (Object) str, 4));
        }
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    public final void W(WG wg, MediaFormat mediaFormat) {
        boolean z3;
        int i6;
        int i7;
        C1682sF sFVar = this.f17532Z;
        if (sFVar != null) {
            sFVar.b(this.f13597i1);
        }
        mediaFormat.getClass();
        if (!mediaFormat.containsKey("crop-right") || !mediaFormat.containsKey("crop-left") || !mediaFormat.containsKey("crop-bottom") || !mediaFormat.containsKey("crop-top")) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            i6 = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            i6 = mediaFormat.getInteger("width");
        }
        if (z3) {
            i7 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            i7 = mediaFormat.getInteger("height");
        }
        float f6 = wg.f12564x;
        int i8 = wg.f12563w;
        if (i8 == 90 || i8 == 270) {
            f6 = 1.0f / f6;
            int i9 = i7;
            i7 = i6;
            i6 = i9;
        }
        this.f13604r1 = new C1207he(f6, i6, i7);
        C0014a0 a0Var = this.f13590b1;
        if (a0Var == null || !this.y1) {
            C1491o oVar = this.f13584U0.f14934b;
            oVar.f15477f = wg.f12562v;
            C0982cH cHVar = oVar.f15472a;
            cHVar.f13662a.b();
            cHVar.f13663b.b();
            cHVar.f13664c = false;
            cHVar.f13665d = -9223372036854775807L;
            cHVar.f13666e = 0;
            oVar.c();
            this.y1 = false;
            return;
        }
        C1947yG yGVar = new C1947yG(wg);
        yGVar.f17748s = i6;
        yGVar.f17749t = i7;
        yGVar.f17752w = f6;
        WG wg2 = new WG(yGVar);
        Iterable iterable = this.f13592d1;
        if (iterable == null) {
            iterable = C0960bv.f13573v;
        }
        C7.k0(false);
        ? gu = new Gu(4);
        gu.c(iterable);
        gu.c(((C1271j) a0Var.f963e).f14627e);
        a0Var.f961c = gu.f();
        a0Var.f962d = wg2;
        C1947yG yGVar2 = new C1947yG(wg2);
        SD sd = wg2.f12533A;
        if (sd == null || !sd.d()) {
            sd = SD.f11783h;
        }
        yGVar2.f17755z = sd;
        yGVar2.e();
        C7.I((Object) null);
        throw null;
    }

    public final void X() {
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            a0Var.k();
            this.f13590b1.i(this.f17515K0.f17348b, -this.f13609w1);
        } else {
            this.f13584U0.f(2);
        }
        this.y1 = true;
    }

    public final void Y() {
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            a0Var.k();
        }
    }

    public final boolean Z(long j, long j5, C1682sF sFVar, ByteBuffer byteBuffer, int i6, int i7, int i8, long j6, boolean z3, boolean z6, WG wg) {
        C1682sF sFVar2 = sFVar;
        int i9 = i6;
        sFVar2.getClass();
        long j7 = this.f17515K0.f17349c;
        int i10 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.X0;
            Long l5 = (Long) priorityQueue.peek();
            if (l5 == null || l5.longValue() >= j6) {
                v0(i10, 0);
                C0014a0 a0Var = this.f13590b1;
            } else {
                priorityQueue.poll();
                i10++;
            }
        }
        v0(i10, 0);
        C0014a0 a0Var2 = this.f13590b1;
        if (a0Var2 == null) {
            int a6 = this.f13584U0.a(j6, j, j5, this.f17515K0.f17348b, z6, this.f13585V0);
            if (a6 != 4) {
                if (!z3 || z6) {
                    Surface surface = this.f13593e1;
                    C1315k kVar = this.f13585V0;
                    if (surface == null) {
                        long j8 = kVar.f14764a;
                        if (j8 < 0 || (j8 < 30000 && a6 != 5)) {
                            u0(sFVar2, i9);
                            m0(kVar.f14764a);
                            return true;
                        }
                    } else if (a6 == 0) {
                        this.f17560x.getClass();
                        t0(sFVar2, i9, System.nanoTime());
                        m0(kVar.f14764a);
                        return true;
                    } else if (a6 == 1) {
                        long j9 = kVar.f14765b;
                        long j10 = kVar.f14764a;
                        if (j9 == this.f13603q1) {
                            u0(sFVar2, i9);
                        } else {
                            t0(sFVar2, i9, j9);
                        }
                        m0(j10);
                        this.f13603q1 = j9;
                        return true;
                    } else if (a6 == 2) {
                        Trace.beginSection("dropVideoBuffer");
                        sFVar2.h(i9);
                        Trace.endSection();
                        v0(0, 1);
                        m0(kVar.f14764a);
                        return true;
                    } else if (a6 == 3) {
                        u0(sFVar2, i9);
                        m0(kVar.f14764a);
                        return true;
                    } else if (a6 != 5) {
                        throw new IllegalStateException(String.valueOf(a6));
                    }
                } else {
                    u0(sFVar2, i9);
                    return true;
                }
            }
        } else if (!z3 || z6) {
            C7.k0(false);
            int i11 = ((C1271j) a0Var2.f963e).f14634m;
            if (i11 != -1 && i11 == 0) {
                C7.I((Object) null);
                throw null;
            }
        } else {
            u0(sFVar2, i9);
            return true;
        }
        return false;
    }

    public final void b(int i6, Object obj) {
        if (i6 == 1) {
            q0(obj);
        } else if (i6 == 7) {
            obj.getClass();
            ND nd = (ND) obj;
            this.f13608v1 = nd;
            C0014a0 a0Var = this.f13590b1;
            if (a0Var != null) {
                ((C1271j) a0Var.f963e).f14628f.f4766x = nd;
            }
        } else if (i6 == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.f13607u1 != intValue) {
                this.f13607u1 = intValue;
            }
        } else if (i6 == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.f13597i1 = intValue2;
            C1682sF sFVar = this.f17532Z;
            if (sFVar != null) {
                sFVar.b(intValue2);
            }
        } else if (i6 == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.f13598j1 = intValue3;
            C0014a0 a0Var2 = this.f13590b1;
            if (a0Var2 != null) {
                a0Var2.h(intValue3);
                return;
            }
            C1491o oVar = this.f13584U0.f14934b;
            if (oVar.j != intValue3) {
                oVar.j = intValue3;
                oVar.d(true);
            }
        } else if (i6 == 13) {
            obj.getClass();
            List list = (List) obj;
            this.f13592d1 = list;
            C0014a0 a0Var3 = this.f13590b1;
            if (a0Var3 != null) {
                a0Var3.j(list);
            }
        } else if (i6 == 14) {
            obj.getClass();
            C1610qn qnVar = (C1610qn) obj;
            if (qnVar.f16152a != 0 && qnVar.f16153b != 0) {
                this.f13595g1 = qnVar;
                C0014a0 a0Var4 = this.f13590b1;
                if (a0Var4 != null) {
                    Surface surface = this.f13593e1;
                    C7.I(surface);
                    ((C1271j) a0Var4.f963e).b(surface, qnVar);
                }
            }
        } else if (i6 == 16) {
            obj.getClass();
            this.f13606t1 = ((Integer) obj).intValue();
            C1682sF sFVar2 = this.f17532Z;
            if (sFVar2 != null && So.f11890a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f13606t1));
                sFVar2.o(bundle);
            }
        } else if (i6 == 17) {
            Surface surface2 = this.f13593e1;
            q0((Object) null);
            obj.getClass();
            ((C0964c) obj).b(1, surface2);
        } else if (i6 == 11) {
            QD qd = (QD) obj;
            qd.getClass();
            this.f17528V = qd;
        }
    }

    public final void b0() {
        int i6 = So.f11890a;
    }

    public final void d() {
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null && this.f13581R0) {
            C1271j jVar = (C1271j) a0Var.f963e;
            if (jVar.f14632k != 2) {
                Yn yn = jVar.f14631i;
                if (yn != null) {
                    yn.f12948a.removeCallbacksAndMessages((Object) null);
                }
                jVar.j = null;
                jVar.f14632k = 2;
            }
        }
    }

    public final void e() {
        try {
            M();
            x();
            this.O0 = null;
            this.f13591c1 = false;
            this.f13609w1 = -9223372036854775807L;
            C1053e eVar = this.f13594f1;
            if (eVar != null) {
                eVar.release();
                this.f13594f1 = null;
            }
        } catch (Throwable th) {
            this.f13591c1 = false;
            this.f13609w1 = -9223372036854775807L;
            C1053e eVar2 = this.f13594f1;
            if (eVar2 != null) {
                eVar2.release();
                this.f13594f1 = null;
            }
            throw th;
        }
    }

    public final void f() {
        this.f13600l1 = 0;
        this.f17560x.getClass();
        this.f13599k1 = SystemClock.elapsedRealtime();
        this.o1 = 0;
        this.f13602p1 = 0;
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            ((C1359l) ((C1271j) a0Var.f963e).f14628f.f4761s).b();
        } else {
            this.f13584U0.b();
        }
    }

    public final void g() {
        int i6 = this.f13600l1;
        C0841Vb vb = this.f13582S0;
        if (i6 > 0) {
            this.f17560x.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.f13599k1;
            int i7 = this.f13600l1;
            Handler handler = (Handler) vb.f12405s;
            if (handler != null) {
                handler.post(new C1666s(vb, i7, j, 0));
            }
            this.f13600l1 = 0;
            this.f13599k1 = elapsedRealtime;
        }
        int i8 = this.f13602p1;
        if (i8 != 0) {
            long j5 = this.o1;
            Handler handler2 = (Handler) vb.f12405s;
            if (handler2 != null) {
                handler2.post(new r(vb, j5, i8));
            }
            this.o1 = 0;
            this.f13602p1 = 0;
        }
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            ((C1359l) ((C1271j) a0Var.f963e).f14628f.f4761s).c();
        } else {
            this.f13584U0.c();
        }
    }

    public final void h(WG[] wgArr, long j, long j5, WF wf) {
        super.h(wgArr, j, j5, wf);
        if (this.f13609w1 == -9223372036854775807L) {
            this.f13609w1 = j;
        }
        C1597qa qaVar = this.f17507G;
        if (qaVar.o()) {
            this.f13610x1 = -9223372036854775807L;
        } else {
            this.f13610x1 = qaVar.n(wf.f12527a, new Q9()).f11489d;
        }
    }

    public final void i0() {
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            C1359l lVar = (C1359l) ((C1271j) a0Var.f963e).f14628f.f4761s;
            if (lVar.f14936d == 0) {
                lVar.f14936d = 1;
                return;
            }
            return;
        }
        C1359l lVar2 = this.f13584U0;
        if (lVar2.f14936d == 0) {
            lVar2.f14936d = 1;
        }
    }

    public final void j0() {
        C0841Vb vb = this.f13582S0;
        this.f13605s1 = null;
        this.f13610x1 = -9223372036854775807L;
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            ((C1359l) ((C1271j) a0Var.f963e).f14628f.f4761s).f(0);
        } else {
            this.f13584U0.f(0);
        }
        this.f13596h1 = false;
        try {
            super.j0();
            C1900xD xDVar = this.f17513J0;
            vb.getClass();
            synchronized (xDVar) {
            }
            Handler handler = (Handler) vb.f12405s;
            if (handler != null) {
                handler.post(new C1575pw(2, vb, xDVar));
            }
            vb.x(C1207he.f14409d);
        } catch (Throwable th) {
            C1900xD xDVar2 = this.f17513J0;
            vb.getClass();
            synchronized (xDVar2) {
                Handler handler2 = (Handler) vb.f12405s;
                if (handler2 != null) {
                    handler2.post(new C1575pw(2, vb, xDVar2));
                }
                vb.x(C1207he.f14409d);
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r7v1, types: [java.lang.Object, com.google.android.gms.internal.ads.xD] */
    public final void k0(boolean z3, boolean z6) {
        boolean z7;
        this.f17513J0 = new Object();
        g0();
        C1900xD xDVar = this.f17513J0;
        C0841Vb vb = this.f13582S0;
        Handler handler = (Handler) vb.f12405s;
        if (handler != null) {
            handler.post(new r(vb, (Object) xDVar, 3));
        }
        boolean z8 = this.f13591c1;
        C1359l lVar = this.f13584U0;
        if (!z8) {
            if (this.f13592d1 != null && this.f13590b1 == null) {
                C1141g gVar = new C1141g(this.f13580Q0, lVar);
                An an = this.f17560x;
                an.getClass();
                gVar.f14237h = an;
                C7.k0(!gVar.f14230a);
                if (((C1229i) gVar.f14234e) == null) {
                    if (((C1185h) gVar.f14233d) == null) {
                        gVar.f14233d = new Object();
                    }
                    gVar.f14234e = new C1229i((C1185h) gVar.f14233d);
                }
                C1271j jVar = new C1271j(gVar);
                gVar.f14230a = true;
                jVar.f14634m = 1;
                SparseArray sparseArray = jVar.f14626d;
                if (sparseArray.indexOfKey(0) >= 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                C7.k0(!z7);
                C0014a0 a0Var = new C0014a0(jVar, jVar.f14623a);
                jVar.f14630h.add(a0Var);
                sparseArray.put(0, a0Var);
                this.f13590b1 = a0Var;
            }
            this.f13591c1 = true;
        }
        C0014a0 a0Var2 = this.f13590b1;
        if (a0Var2 != null) {
            ND nd = this.f13608v1;
            if (nd != null) {
                ((C1271j) a0Var2.f963e).f14628f.f4766x = nd;
            }
            if (this.f13593e1 != null && !this.f13595g1.equals(C1610qn.f16151c)) {
                ((C1271j) this.f13590b1.f963e).b(this.f13593e1, this.f13595g1);
            }
            this.f13590b1.h(this.f13598j1);
            ((C1359l) ((C1271j) this.f13590b1.f963e).f14628f.f4761s).d(this.f17530X);
            List list = this.f13592d1;
            if (list != null) {
                this.f13590b1.j(list);
            }
            ((C1359l) ((C1271j) this.f13590b1.f963e).f14628f.f4761s).f14936d = z6;
            return;
        }
        An an2 = this.f17560x;
        an2.getClass();
        lVar.f14942k = an2;
        lVar.f14936d = z6 ? 1 : 0;
    }

    public final void l(float f6, float f7) {
        super.l(f6, f7);
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            ((C1359l) ((C1271j) a0Var.f963e).f14628f.f4761s).d(f6);
        } else {
            this.f13584U0.d(f6);
        }
    }

    public final void l0(long j, boolean z3) {
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            if (!z3) {
                a0Var.f(true);
            }
            this.f13590b1.i(this.f17515K0.f17348b, -this.f13609w1);
            this.y1 = true;
        }
        super.l0(j, z3);
        C0014a0 a0Var2 = this.f13590b1;
        C1359l lVar = this.f13584U0;
        if (a0Var2 == null) {
            C1491o oVar = lVar.f14934b;
            oVar.f15483m = 0;
            oVar.f15486p = -1;
            oVar.f15484n = -1;
            lVar.f14939g = -9223372036854775807L;
            lVar.f14937e = -9223372036854775807L;
            lVar.f(1);
            lVar.f14940h = -9223372036854775807L;
        }
        if (z3) {
            C0014a0 a0Var3 = this.f13590b1;
            if (a0Var3 != null) {
                a0Var3.g(false);
            } else {
                lVar.f14941i = false;
                lVar.f14940h = -9223372036854775807L;
            }
        }
        this.m1 = 0;
    }

    public final void m0(long j) {
        C1900xD xDVar = this.f17513J0;
        xDVar.f17492k += j;
        xDVar.f17493l++;
        this.o1 += j;
        this.f13602p1++;
    }

    public final String n() {
        return "MediaCodecVideoRenderer";
    }

    public final void o(long j, long j5) {
        d dVar;
        C0014a0 a0Var = this.f13590b1;
        if (a0Var != null) {
            try {
                dVar = ((C1271j) a0Var.f963e).f14628f;
                dVar.getClass();
                ((C1535p) dVar.f4763u).a(j, j5);
            } catch (DD e4) {
                throw new C1754u(e4, (WG) dVar.f4765w);
            } catch (C1754u e6) {
                throw d0(e6, e6.f16834r, false, 7001);
            }
        }
        super.o(j, j5);
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [android.os.HandlerThread, java.lang.Thread, android.os.Handler$Callback, java.lang.Object, com.google.android.gms.internal.ads.d] */
    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0068  */
    public final android.view.Surface o0(com.google.android.gms.internal.ads.C1770uF r7) {
        /*
            r6 = this;
            B2.a0 r0 = r6.f13590b1
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L_0x00bd
            android.view.Surface r0 = r6.f13593e1
            if (r0 == 0) goto L_0x000b
            return r0
        L_0x000b:
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            r3 = 35
            if (r0 < r3) goto L_0x0016
            boolean r0 = r7.f16916h
            if (r0 == 0) goto L_0x0016
            return r2
        L_0x0016:
            java.lang.String r0 = r7.f16909a
            boolean r0 = n0(r0)
            r3 = 1
            if (r0 != 0) goto L_0x002b
            boolean r0 = r7.f16914f
            if (r0 == 0) goto L_0x002d
            android.content.Context r0 = r6.f13580Q0
            boolean r0 = com.google.android.gms.internal.ads.C1053e.a(r0)
            if (r0 != 0) goto L_0x002d
        L_0x002b:
            r0 = r1
            goto L_0x002e
        L_0x002d:
            r0 = r3
        L_0x002e:
            com.google.android.gms.internal.ads.C7.k0(r0)
            com.google.android.gms.internal.ads.e r0 = r6.f13594f1
            if (r0 == 0) goto L_0x0042
            boolean r4 = r7.f16914f
            boolean r5 = r0.f13971r
            if (r5 == r4) goto L_0x0042
            if (r0 == 0) goto L_0x0042
            r0.release()
            r6.f13594f1 = r2
        L_0x0042:
            com.google.android.gms.internal.ads.e r0 = r6.f13594f1
            if (r0 != 0) goto L_0x00ba
            android.content.Context r0 = r6.f13580Q0
            boolean r7 = r7.f16914f
            if (r7 == 0) goto L_0x0056
            boolean r0 = com.google.android.gms.internal.ads.C1053e.a(r0)
            if (r0 == 0) goto L_0x0054
        L_0x0052:
            r0 = r3
            goto L_0x0059
        L_0x0054:
            r0 = r1
            goto L_0x0059
        L_0x0056:
            int r0 = com.google.android.gms.internal.ads.C1053e.f13969u
            goto L_0x0052
        L_0x0059:
            com.google.android.gms.internal.ads.C7.k0(r0)
            com.google.android.gms.internal.ads.d r0 = new com.google.android.gms.internal.ads.d
            java.lang.String r2 = "ExoPlayer:PlaceholderSurface"
            r0.<init>(r2)
            if (r7 == 0) goto L_0x0068
            int r7 = com.google.android.gms.internal.ads.C1053e.f13969u
            goto L_0x0069
        L_0x0068:
            r7 = r1
        L_0x0069:
            r0.start()
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r4 = r0.getLooper()
            r2.<init>(r4, r0)
            r0.f13767s = r2
            com.google.android.gms.internal.ads.Si r4 = new com.google.android.gms.internal.ads.Si
            r4.<init>(r2)
            r0.f13766r = r4
            monitor-enter(r0)
            android.os.Handler r2 = r0.f13767s     // Catch:{ all -> 0x0098 }
            android.os.Message r7 = r2.obtainMessage(r3, r7, r1)     // Catch:{ all -> 0x0098 }
            r7.sendToTarget()     // Catch:{ all -> 0x0098 }
        L_0x0088:
            com.google.android.gms.internal.ads.e r7 = r0.f13770v     // Catch:{ all -> 0x0098 }
            if (r7 != 0) goto L_0x009c
            java.lang.RuntimeException r7 = r0.f13769u     // Catch:{ all -> 0x0098 }
            if (r7 != 0) goto L_0x009c
            java.lang.Error r7 = r0.f13768t     // Catch:{ all -> 0x0098 }
            if (r7 != 0) goto L_0x009c
            r0.wait()     // Catch:{ InterruptedException -> 0x009a }
            goto L_0x0088
        L_0x0098:
            r7 = move-exception
            goto L_0x00b8
        L_0x009a:
            r1 = r3
            goto L_0x0088
        L_0x009c:
            monitor-exit(r0)     // Catch:{ all -> 0x0098 }
            if (r1 == 0) goto L_0x00a6
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            r7.interrupt()
        L_0x00a6:
            java.lang.RuntimeException r7 = r0.f13769u
            if (r7 != 0) goto L_0x00b7
            java.lang.Error r7 = r0.f13768t
            if (r7 != 0) goto L_0x00b6
            com.google.android.gms.internal.ads.e r7 = r0.f13770v
            r7.getClass()
            r6.f13594f1 = r7
            goto L_0x00ba
        L_0x00b6:
            throw r7
        L_0x00b7:
            throw r7
        L_0x00b8:
            monitor-exit(r0)     // Catch:{ all -> 0x0098 }
            throw r7
        L_0x00ba:
            com.google.android.gms.internal.ads.e r7 = r6.f13594f1
            return r7
        L_0x00bd:
            com.google.android.gms.internal.ads.C7.k0(r1)
            com.google.android.gms.internal.ads.C7.I(r2)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0964c.o0(com.google.android.gms.internal.ads.uF):android.view.Surface");
    }

    public final boolean p() {
        if (!this.f17510H0 || this.f13590b1 != null) {
            return false;
        }
        return true;
    }

    public final boolean q() {
        boolean q6 = super.q();
        C0014a0 a0Var = this.f13590b1;
        boolean z3 = false;
        if (a0Var != null) {
            return ((C1359l) ((C1271j) a0Var.f963e).f14628f.f4761s).e(false);
        }
        if (q6) {
            z3 = true;
            if (this.f17532Z == null || this.f13593e1 == null) {
                return true;
            }
        }
        return this.f13584U0.e(z3);
    }

    public final void q0(Object obj) {
        Surface surface;
        Handler handler;
        if (obj instanceof Surface) {
            surface = (Surface) obj;
        } else {
            surface = null;
        }
        Surface surface2 = this.f13593e1;
        C0841Vb vb = this.f13582S0;
        if (surface2 != surface) {
            this.f13593e1 = surface;
            C0014a0 a0Var = this.f13590b1;
            C1359l lVar = this.f13584U0;
            if (a0Var == null) {
                C1491o oVar = lVar.f14934b;
                if (oVar.f15476e != surface) {
                    oVar.b();
                    oVar.f15476e = surface;
                    oVar.d(true);
                }
                lVar.f(1);
            }
            this.f13596h1 = false;
            int i6 = this.f17562y;
            C1682sF sFVar = this.f17532Z;
            if (sFVar != null && this.f13590b1 == null) {
                C1770uF uFVar = this.f17539g0;
                uFVar.getClass();
                boolean w02 = w0(uFVar);
                int i7 = So.f11890a;
                if (!w02 || this.f13588Z0) {
                    x();
                    u();
                } else {
                    Surface o02 = o0(uFVar);
                    if (o02 != null) {
                        sFVar.n(o02);
                    } else if (So.f11890a >= 35) {
                        sFVar.d();
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
            if (surface != null) {
                C1207he heVar = this.f13605s1;
                if (heVar != null) {
                    vb.x(heVar);
                }
                if (i6 == 2) {
                    C0014a0 a0Var2 = this.f13590b1;
                    if (a0Var2 != null) {
                        a0Var2.g(true);
                        return;
                    }
                    lVar.f14941i = true;
                    lVar.f14940h = -9223372036854775807L;
                    return;
                }
                return;
            }
            this.f13605s1 = null;
            C0014a0 a0Var3 = this.f13590b1;
            if (a0Var3 != null) {
                C1610qn.f16151c.getClass();
                ((C1271j) a0Var3.f963e).j = null;
            }
        } else if (surface != null) {
            C1207he heVar2 = this.f13605s1;
            if (heVar2 != null) {
                vb.x(heVar2);
            }
            Surface surface3 = this.f13593e1;
            if (surface3 != null && this.f13596h1 && (handler = (Handler) vb.f12405s) != null) {
                handler.post(new C0065r1(vb, (Object) surface3, SystemClock.elapsedRealtime()));
            }
        }
    }

    public final float s(float f6, WG[] wgArr) {
        float f7 = -1.0f;
        for (WG wg : wgArr) {
            float f8 = wg.f12562v;
            if (f8 != -1.0f) {
                f7 = Math.max(f7, f8);
            }
        }
        if (f7 == -1.0f) {
            return -1.0f;
        }
        return f7 * f6;
    }

    public final C1726tF t(IllegalStateException illegalStateException, C1770uF uFVar) {
        Surface surface = this.f13593e1;
        C1726tF tFVar = new C1726tF(illegalStateException, uFVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return tFVar;
    }

    public final void t0(C1682sF sFVar, int i6, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        sFVar.c(j, i6);
        Trace.endSection();
        this.f17513J0.f17487e++;
        this.m1 = 0;
        if (this.f13590b1 == null) {
            C1207he heVar = this.f13604r1;
            boolean equals = heVar.equals(C1207he.f14409d);
            C0841Vb vb = this.f13582S0;
            if (!equals && !heVar.equals(this.f13605s1)) {
                this.f13605s1 = heVar;
                vb.x(heVar);
            }
            C1359l lVar = this.f13584U0;
            int i7 = lVar.f14936d;
            lVar.f14936d = 3;
            lVar.f14942k.getClass();
            lVar.f14938f = So.t(SystemClock.elapsedRealtime());
            if (i7 != 3 && (surface = this.f13593e1) != null) {
                Handler handler = (Handler) vb.f12405s;
                if (handler != null) {
                    handler.post(new C0065r1(vb, (Object) surface, SystemClock.elapsedRealtime()));
                }
                this.f13596h1 = true;
            }
        }
    }

    public final void u0(C1682sF sFVar, int i6) {
        Trace.beginSection("skipVideoBuffer");
        sFVar.h(i6);
        Trace.endSection();
        this.f17513J0.f17488f++;
    }

    public final void v(long j) {
        super.v(j);
        this.f13601n1--;
    }

    public final void v0(int i6, int i7) {
        C1900xD xDVar = this.f17513J0;
        xDVar.f17490h += i6;
        int i8 = i6 + i7;
        xDVar.f17489g += i8;
        this.f13600l1 += i8;
        int i9 = this.m1 + i8;
        this.m1 = i9;
        xDVar.f17491i = Math.max(i9, xDVar.f17491i);
    }

    public final void w() {
        this.f13601n1++;
        int i6 = So.f11890a;
    }

    public final boolean w0(C1770uF uFVar) {
        if (this.f13590b1 != null) {
            return true;
        }
        Surface surface = this.f13593e1;
        if (surface != null && surface.isValid()) {
            return true;
        }
        if (So.f11890a >= 35 && uFVar.f16916h) {
            return true;
        }
        if (n0(uFVar.f16909a)) {
            return false;
        }
        if (!uFVar.f16914f || C1053e.a(this.f13580Q0)) {
            return true;
        }
        return false;
    }

    public final void y() {
        super.y();
        this.X0.clear();
        this.f13611z1 = false;
        this.f13601n1 = 0;
    }
}
