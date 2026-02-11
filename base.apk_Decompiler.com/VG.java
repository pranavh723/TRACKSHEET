package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public final class VG implements C1810vB {
    public static final C0960bv E = Mu.t(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* renamed from: F  reason: collision with root package name */
    public static final C0960bv f12382F = Mu.t(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* renamed from: G  reason: collision with root package name */
    public static final C0960bv f12383G = Mu.t(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* renamed from: H  reason: collision with root package name */
    public static final C0960bv f12384H = Mu.t(2500000L, 1700000L, 1200000L, 970000L, 680000L);
    public static final C0960bv I = Mu.t(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* renamed from: J  reason: collision with root package name */
    public static final C0960bv f12385J = Mu.t(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* renamed from: K  reason: collision with root package name */
    public static VG f12386K;

    /* renamed from: A  reason: collision with root package name */
    public long f12387A;

    /* renamed from: B  reason: collision with root package name */
    public long f12388B;

    /* renamed from: C  reason: collision with root package name */
    public int f12389C;

    /* renamed from: D  reason: collision with root package name */
    public String f12390D;

    /* renamed from: r  reason: collision with root package name */
    public final Context f12391r;

    /* renamed from: s  reason: collision with root package name */
    public final C1180gv f12392s;

    /* renamed from: t  reason: collision with root package name */
    public final C1701sr f12393t;

    /* renamed from: u  reason: collision with root package name */
    public final C0893aH f12394u;

    /* renamed from: v  reason: collision with root package name */
    public int f12395v;

    /* renamed from: w  reason: collision with root package name */
    public long f12396w;

    /* renamed from: x  reason: collision with root package name */
    public long f12397x;

    /* renamed from: y  reason: collision with root package name */
    public long f12398y;

    /* renamed from: z  reason: collision with root package name */
    public long f12399z;

    public VG(Context context, HashMap hashMap) {
        Context context2;
        boolean z3;
        if (context == null) {
            context2 = null;
        } else {
            context2 = context.getApplicationContext();
        }
        this.f12391r = context2;
        this.f12392s = C1180gv.a(hashMap);
        this.f12393t = new C1701sr();
        this.f12394u = new C0893aH();
        if (context != null) {
            Jm b6 = Jm.b(context);
            int a6 = b6.a();
            this.f12389C = a6;
            this.f12387A = b(a6);
            UG ug = new UG(this);
            Executor g6 = Ih.g();
            CopyOnWriteArrayList copyOnWriteArrayList = b6.f10448b;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1040dm dmVar = (C1040dm) it.next();
                if (dmVar.f13923a.get() == null) {
                    copyOnWriteArrayList.remove(dmVar);
                }
            }
            C1040dm dmVar2 = new C1040dm(b6, ug, g6);
            synchronized (b6.f10449c) {
                b6.f10448b.add(dmVar2);
                z3 = b6.f10451e;
            }
            if (z3) {
                dmVar2.f13924b.execute(new Tl(0, (Object) dmVar2));
                return;
            }
            return;
        }
        this.f12389C = 0;
        this.f12387A = 1000000;
    }

    public static synchronized VG a(Context context) {
        VG vg;
        Context context2;
        synchronized (VG.class) {
            try {
                if (f12386K == null) {
                    if (context == null) {
                        context2 = null;
                    } else {
                        context2 = context.getApplicationContext();
                    }
                    HashMap hashMap = new HashMap(8);
                    hashMap.put(0, 1000000L);
                    hashMap.put(2, -9223372036854775807L);
                    hashMap.put(3, -9223372036854775807L);
                    hashMap.put(4, -9223372036854775807L);
                    hashMap.put(5, -9223372036854775807L);
                    hashMap.put(10, -9223372036854775807L);
                    hashMap.put(9, -9223372036854775807L);
                    hashMap.put(7, -9223372036854775807L);
                    f12386K = new VG(context2, hashMap);
                }
                vg = f12386K;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return vg;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:108:0x016e, code lost:
        if (r3.equals("GM") != false) goto L_0x0478;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0178, code lost:
        if (r3.equals("GL") != false) goto L_0x07ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0182, code lost:
        if (r3.equals("GI") != false) goto L_0x098f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x01d2, code lost:
        if (r3.equals("FK") != false) goto L_0x06a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0214, code lost:
        if (r3.equals("ER") != false) goto L_0x064a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x023a, code lost:
        if (r3.equals("CX") != false) goto L_0x0c15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0244, code lost:
        if (r3.equals("CW") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x025c, code lost:
        if (r3.equals("CU") != false) goto L_0x08d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0282, code lost:
        if (r3.equals("CM") != false) goto L_0x0740;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x028c, code lost:
        if (r3.equals("CL") != false) goto L_0x040a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x0296, code lost:
        if (r3.equals("CK") != false) goto L_0x0bdd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x02a0, code lost:
        if (r3.equals("ZW") != false) goto L_0x051c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x02c6, code lost:
        if (r3.equals("YT") != false) goto L_0x06bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x02d0, code lost:
        if (r3.equals("YE") != false) goto L_0x0afd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x02e8, code lost:
        if (r3.equals("WS") != false) goto L_0x06d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x02f2, code lost:
        if (r3.equals("WF") != false) goto L_0x07a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x02fc, code lost:
        if (r3.equals("VU") != false) goto L_0x08ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0330, code lost:
        if (r3.equals("VE") != false) goto L_0x0afd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x033a, code lost:
        if (r3.equals("VC") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0344, code lost:
        if (r3.equals("VA") != false) goto L_0x0c15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0386, code lost:
        if (r3.equals("UA") != false) goto L_0x0ad3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x03ac, code lost:
        if (r3.equals("TV") != false) goto L_0x07a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x03c4, code lost:
        if (r3.equals("TR") != false) goto L_0x0c07;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x03ea, code lost:
        if (r3.equals("TM") != false) goto L_0x07a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x03f4, code lost:
        if (r3.equals("TL") != false) goto L_0x08d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x03fe, code lost:
        if (r3.equals("TJ") != false) goto L_0x0a83;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x0408, code lost:
        if (r3.equals("TH") != false) goto L_0x040a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x040f, code lost:
        return new int[]{0, 1, 2, 2, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x0424, code lost:
        if (r3.equals("TD") != false) goto L_0x0b27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x043c, code lost:
        if (r3.equals("SZ") != false) goto L_0x0bb8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x0446, code lost:
        if (r3.equals("SY") != false) goto L_0x0b27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0450, code lost:
        if (r3.equals("SX") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x0476, code lost:
        if (r3.equals("SS") != false) goto L_0x0478;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x047d, code lost:
        return new int[]{4, 3, 2, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:320:0x04ae, code lost:
        if (r3.equals("SM") != false) goto L_0x0c15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x04b8, code lost:
        if (r3.equals("SL") != false) goto L_0x0b9c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:328:0x04d0, code lost:
        if (r3.equals("SJ") != false) goto L_0x06a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:330:0x04da, code lost:
        if (r3.equals("SI") != false) goto L_0x0b19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:332:0x04e4, code lost:
        if (r3.equals("SH") != false) goto L_0x064a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:338:0x04fc, code lost:
        if (r3.equals("SE") != false) goto L_0x0a67;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:340:0x0506, code lost:
        if (r3.equals("SD") != false) goto L_0x0b27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:0x0510, code lost:
        if (r3.equals("SC") != false) goto L_0x064a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:344:0x051a, code lost:
        if (r3.equals("SB") != false) goto L_0x051c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:346:0x0521, code lost:
        return new int[]{4, 2, 4, 3, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:376:0x058a, code lost:
        if (r3.equals("PY") != false) goto L_0x075c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:382:0x05a2, code lost:
        if (r3.equals("PT") != false) goto L_0x0b19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0064, code lost:
        if (r3.equals("CI") != false) goto L_0x0baa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:392:0x05c8, code lost:
        if (r3.equals("PM") != false) goto L_0x0c15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:406:0x05fc, code lost:
        if (r3.equals("PG") != false) goto L_0x0836;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:416:0x0622, code lost:
        if (r3.equals("PA") != false) goto L_0x0c31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:426:0x0648, code lost:
        if (r3.equals("NU") != false) goto L_0x064a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:428:0x064f, code lost:
        return new int[]{4, 2, 2, 2, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:430:0x0656, code lost:
        if (r3.equals("NR") != false) goto L_0x08d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:444:0x068a, code lost:
        if (r3.equals("NI") != false) goto L_0x0ab7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x007c, code lost:
        if (r3.equals("CG") != false) goto L_0x0a59;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:450:0x06a2, code lost:
        if (r3.equals("NF") != false) goto L_0x06a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:452:0x06a9, code lost:
        return new int[]{3, 2, 2, 2, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:454:0x06b0, code lost:
        if (r3.equals("NE") != false) goto L_0x0afd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:456:0x06ba, code lost:
        if (r3.equals("NC") != false) goto L_0x06bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:458:0x06c1, code lost:
        return new int[]{2, 3, 3, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:464:0x06d6, code lost:
        if (r3.equals("MZ") != false) goto L_0x06d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:466:0x06dd, code lost:
        return new int[]{3, 1, 2, 2, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:488:0x072a, code lost:
        if (r3.equals("MT") != false) goto L_0x0a67;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:490:0x0734, code lost:
        if (r3.equals("MS") != false) goto L_0x0c15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:492:0x073e, code lost:
        if (r3.equals("MR") != false) goto L_0x0740;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:494:0x0745, code lost:
        return new int[]{4, 3, 3, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:500:0x075a, code lost:
        if (r3.equals("MP") != false) goto L_0x075c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:502:0x0761, code lost:
        return new int[]{1, 2, 2, 2, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:512:0x0784, code lost:
        if (r3.equals("MM") != false) goto L_0x084e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:514:0x078e, code lost:
        if (r3.equals("ML") != false) goto L_0x0ac5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:520:0x07a6, code lost:
        if (r3.equals("MH") != false) goto L_0x07a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:522:0x07ad, code lost:
        return new int[]{4, 2, 2, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:524:0x07b4, code lost:
        if (r3.equals("MG") != false) goto L_0x0a59;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:538:0x07e8, code lost:
        if (r3.equals("MC") != false) goto L_0x07ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:540:0x07ef, code lost:
        return new int[]{1, 2, 2, 0, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:546:0x0804, code lost:
        if (r3.equals("LY") != false) goto L_0x0b9c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:548:0x080e, code lost:
        if (r3.equals("LV") != false) goto L_0x0a67;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:558:0x0834, code lost:
        if (r3.equals("LS") != false) goto L_0x0836;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:560:0x083b, code lost:
        return new int[]{4, 3, 3, 3, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:562:0x0842, code lost:
        if (r3.equals("LR") != false) goto L_0x0a91;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:564:0x084c, code lost:
        if (r3.equals("LK") != false) goto L_0x084e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:566:0x0853, code lost:
        return new int[]{3, 2, 3, 3, 4, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:568:0x085a, code lost:
        if (r3.equals("LI") != false) goto L_0x0c15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:586:0x089c, code lost:
        if (r3.equals("KY") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:588:0x08a6, code lost:
        if (r3.equals("KW") != false) goto L_0x09db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:594:0x08be, code lost:
        if (r3.equals("KN") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:596:0x08c8, code lost:
        if (r3.equals("KM") != false) goto L_0x08ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:598:0x08cf, code lost:
        return new int[]{4, 3, 3, 2, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:600:0x08d6, code lost:
        if (r3.equals("KI") != false) goto L_0x08d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:602:0x08dd, code lost:
        return new int[]{4, 2, 4, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:620:0x091c, code lost:
        if (r3.equals("JO") != false) goto L_0x0c07;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:626:0x0934, code lost:
        if (r3.equals("JE") != false) goto L_0x098f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00be, code lost:
        if (r3.equals("BQ") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:632:0x094b, code lost:
        if (r3.equals("IS") != false) goto L_0x0a67;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:650:0x098d, code lost:
        if (r3.equals("IM") != false) goto L_0x098f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:652:0x0994, code lost:
        return new int[]{0, 2, 0, 1, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:666:0x09c5, code lost:
        if (r3.equals("HU") != false) goto L_0x0a67;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:668:0x09cf, code lost:
        if (r3.equals("HT") != false) goto L_0x0afd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:670:0x09d9, code lost:
        if (r3.equals("HR") != false) goto L_0x09db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:672:0x09e0, code lost:
        return new int[]{1, 0, 0, 0, 0, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:706:0x0a57, code lost:
        if (r3.equals("EG") != false) goto L_0x0a59;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:708:0x0a5e, code lost:
        return new int[]{3, 4, 3, 3, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:710:0x0a65, code lost:
        if (r3.equals("EE") != false) goto L_0x0a67;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:712:0x0a6c, code lost:
        return new int[]{0, 0, 0, 0, 0, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:718:0x0a81, code lost:
        if (r3.equals("DZ") != false) goto L_0x0a83;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:720:0x0a88, code lost:
        return new int[]{3, 3, 4, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:722:0x0a8f, code lost:
        if (r3.equals("DO") != false) goto L_0x0a91;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:724:0x0a96, code lost:
        return new int[]{3, 4, 4, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:726:0x0a9d, code lost:
        if (r3.equals("DM") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:732:0x0ab5, code lost:
        if (r3.equals("CR") != false) goto L_0x0ab7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:734:0x0abc, code lost:
        return new int[]{2, 4, 4, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:736:0x0ac3, code lost:
        if (r3.equals("CD") != false) goto L_0x0ac5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:738:0x0aca, code lost:
        return new int[]{3, 3, 2, 2, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:740:0x0ad1, code lost:
        if (r3.equals("CA") != false) goto L_0x0ad3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:742:0x0ad8, code lost:
        return new int[]{0, 2, 1, 2, 3, 3};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:752:0x0afb, code lost:
        if (r3.equals("BI") != false) goto L_0x0afd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:754:0x0b02, code lost:
        return new int[]{4, 4, 4, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:760:0x0b17, code lost:
        if (r3.equals("BG") != false) goto L_0x0b19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:762:0x0b1e, code lost:
        return new int[]{0, 0, 0, 0, 1, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:764:0x0b25, code lost:
        if (r3.equals("BF") != false) goto L_0x0b27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:766:0x0b2c, code lost:
        return new int[]{4, 3, 4, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00f2, code lost:
        if (r3.equals("BL") != false) goto L_0x075c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:776:0x0b4f, code lost:
        if (r3.equals("AZ") != false) goto L_0x0b9c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:782:0x0b66, code lost:
        if (r3.equals("AI") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:796:0x0b9a, code lost:
        if (r3.equals("DJ") != false) goto L_0x0b9c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:800:0x0ba8, code lost:
        if (r3.equals("AG") != false) goto L_0x0baa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:802:0x0baf, code lost:
        return new int[]{2, 4, 3, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:804:0x0bb6, code lost:
        if (r3.equals("AF") != false) goto L_0x0bb8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:806:0x0bbd, code lost:
        return new int[]{4, 4, 3, 4, 2, 2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:812:0x0bd2, code lost:
        if (r3.equals("AD") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:814:0x0bdb, code lost:
        if (r3.equals("BZ") != false) goto L_0x0bdd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:822:0x0bf7, code lost:
        if (r3.equals("BB") != false) goto L_0x0bf9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:826:0x0c05, code lost:
        if (r3.equals("BA") != false) goto L_0x0c07;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x010a, code lost:
        if (r3.equals("AT") != false) goto L_0x0a67;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:830:0x0c13, code lost:
        if (r3.equals("AX") != false) goto L_0x0c15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:838:0x0c2f, code lost:
        if (r3.equals("AM") != false) goto L_0x0c31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0130, code lost:
        if (r3.equals("AQ") != false) goto L_0x064a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0148, code lost:
        if (r3.equals("GQ") != false) goto L_0x0afd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int[] d(java.lang.String r3) {
        /*
            r0 = 6
            int r1 = r3.hashCode()
            r2 = 2091(0x82b, float:2.93E-42)
            if (r1 == r2) goto L_0x0c37
            r2 = 2092(0x82c, float:2.932E-42)
            if (r1 == r2) goto L_0x0c29
            r2 = 2102(0x836, float:2.946E-42)
            if (r1 == r2) goto L_0x0c1b
            r2 = 2103(0x837, float:2.947E-42)
            if (r1 == r2) goto L_0x0c0d
            r2 = 2111(0x83f, float:2.958E-42)
            if (r1 == r2) goto L_0x0bff
            r2 = 2112(0x840, float:2.96E-42)
            if (r1 == r2) goto L_0x0bf1
            r2 = 2135(0x857, float:2.992E-42)
            if (r1 == r2) goto L_0x0be3
            r2 = 2136(0x858, float:2.993E-42)
            if (r1 == r2) goto L_0x0bd5
            switch(r1) {
                case 2083: goto L_0x0bcc;
                case 2084: goto L_0x0bbe;
                case 2085: goto L_0x0bb0;
                case 2086: goto L_0x0ba2;
                default: goto L_0x0028;
            }
        L_0x0028:
            r2 = 2182(0x886, float:3.058E-42)
            if (r1 == r2) goto L_0x0b94
            r2 = 2183(0x887, float:3.059E-42)
            if (r1 == r2) goto L_0x0b86
            r2 = 2266(0x8da, float:3.175E-42)
            if (r1 == r2) goto L_0x0b78
            r2 = 2267(0x8db, float:3.177E-42)
            if (r1 == r2) goto L_0x0b6a
            switch(r1) {
                case 2088: goto L_0x0b60;
                case 2094: goto L_0x0b52;
                case 2105: goto L_0x0b49;
                case 2114: goto L_0x0b3b;
                case 2115: goto L_0x0b2d;
                case 2116: goto L_0x0b1f;
                case 2117: goto L_0x0b11;
                case 2118: goto L_0x0b03;
                case 2119: goto L_0x0af5;
                case 2120: goto L_0x0ae7;
                case 2133: goto L_0x0ad9;
                case 2142: goto L_0x0acb;
                case 2145: goto L_0x0abd;
                case 2159: goto L_0x0aaf;
                case 2177: goto L_0x0aa1;
                case 2185: goto L_0x0a97;
                case 2187: goto L_0x0a89;
                case 2198: goto L_0x0a7b;
                case 2206: goto L_0x0a6d;
                case 2208: goto L_0x0a5f;
                case 2210: goto L_0x0a51;
                case 2247: goto L_0x0a43;
                case 2249: goto L_0x0a35;
                case 2252: goto L_0x0a27;
                case 2285: goto L_0x0a19;
                case 2286: goto L_0x0a0b;
                case 2288: goto L_0x09fd;
                case 2290: goto L_0x09ef;
                case 2307: goto L_0x09e1;
                case 2314: goto L_0x09d3;
                case 2316: goto L_0x09c9;
                case 2317: goto L_0x09bf;
                case 2331: goto L_0x09b1;
                case 2332: goto L_0x09a3;
                case 2339: goto L_0x0995;
                case 2340: goto L_0x0987;
                case 2341: goto L_0x0979;
                case 2342: goto L_0x096b;
                case 2344: goto L_0x095d;
                case 2345: goto L_0x094f;
                case 2346: goto L_0x0945;
                case 2347: goto L_0x0937;
                case 2363: goto L_0x092e;
                case 2371: goto L_0x0920;
                case 2373: goto L_0x0916;
                case 2374: goto L_0x0908;
                case 2394: goto L_0x08fa;
                case 2396: goto L_0x08ec;
                case 2397: goto L_0x08de;
                case 2398: goto L_0x08d0;
                case 2402: goto L_0x08c2;
                case 2403: goto L_0x08b8;
                case 2407: goto L_0x08aa;
                case 2412: goto L_0x08a0;
                case 2414: goto L_0x0896;
                case 2415: goto L_0x0888;
                case 2421: goto L_0x087a;
                case 2422: goto L_0x086c;
                case 2423: goto L_0x085e;
                case 2429: goto L_0x0854;
                case 2431: goto L_0x0846;
                case 2438: goto L_0x083c;
                case 2439: goto L_0x082e;
                case 2440: goto L_0x0820;
                case 2441: goto L_0x0812;
                case 2442: goto L_0x0808;
                case 2445: goto L_0x07fe;
                case 2452: goto L_0x07f0;
                case 2454: goto L_0x07e2;
                case 2455: goto L_0x07d4;
                case 2456: goto L_0x07c6;
                case 2457: goto L_0x07b8;
                case 2458: goto L_0x07ae;
                case 2459: goto L_0x07a0;
                case 2462: goto L_0x0792;
                case 2463: goto L_0x0788;
                case 2464: goto L_0x077e;
                case 2465: goto L_0x0770;
                case 2466: goto L_0x0762;
                case 2467: goto L_0x0754;
                case 2468: goto L_0x0746;
                case 2469: goto L_0x0738;
                case 2470: goto L_0x072e;
                case 2471: goto L_0x0724;
                case 2472: goto L_0x0716;
                case 2473: goto L_0x0708;
                case 2474: goto L_0x06fa;
                case 2475: goto L_0x06ec;
                case 2476: goto L_0x06de;
                case 2477: goto L_0x06d0;
                case 2483: goto L_0x06c2;
                case 2485: goto L_0x06b4;
                case 2487: goto L_0x06aa;
                case 2488: goto L_0x069c;
                case 2489: goto L_0x068e;
                case 2491: goto L_0x0684;
                case 2494: goto L_0x0676;
                case 2497: goto L_0x0668;
                case 2498: goto L_0x065a;
                case 2500: goto L_0x0650;
                case 2503: goto L_0x0642;
                case 2508: goto L_0x0634;
                case 2526: goto L_0x0626;
                case 2545: goto L_0x061c;
                case 2549: goto L_0x060e;
                case 2550: goto L_0x0600;
                case 2551: goto L_0x05f6;
                case 2552: goto L_0x05e8;
                case 2555: goto L_0x05da;
                case 2556: goto L_0x05cc;
                case 2557: goto L_0x05c2;
                case 2562: goto L_0x05b4;
                case 2563: goto L_0x05a6;
                case 2564: goto L_0x059c;
                case 2567: goto L_0x058e;
                case 2569: goto L_0x0584;
                case 2576: goto L_0x0576;
                case 2611: goto L_0x0568;
                case 2621: goto L_0x055a;
                case 2625: goto L_0x054c;
                case 2627: goto L_0x053e;
                case 2629: goto L_0x0530;
                case 2638: goto L_0x0522;
                case 2639: goto L_0x0514;
                case 2640: goto L_0x050a;
                case 2641: goto L_0x0500;
                case 2642: goto L_0x04f6;
                case 2644: goto L_0x04e8;
                case 2645: goto L_0x04de;
                case 2646: goto L_0x04d4;
                case 2647: goto L_0x04ca;
                case 2648: goto L_0x04bc;
                case 2649: goto L_0x04b2;
                case 2650: goto L_0x04a8;
                case 2651: goto L_0x049a;
                case 2652: goto L_0x048c;
                case 2655: goto L_0x047e;
                case 2656: goto L_0x0470;
                case 2657: goto L_0x0462;
                case 2659: goto L_0x0454;
                case 2661: goto L_0x044a;
                case 2662: goto L_0x0440;
                case 2663: goto L_0x0436;
                case 2671: goto L_0x0428;
                case 2672: goto L_0x041e;
                case 2675: goto L_0x0410;
                case 2676: goto L_0x0402;
                case 2678: goto L_0x03f8;
                case 2680: goto L_0x03ee;
                case 2681: goto L_0x03e4;
                case 2682: goto L_0x03d6;
                case 2683: goto L_0x03c8;
                case 2686: goto L_0x03be;
                case 2688: goto L_0x03b0;
                case 2690: goto L_0x03a6;
                case 2691: goto L_0x0398;
                case 2694: goto L_0x038a;
                case 2700: goto L_0x0380;
                case 2706: goto L_0x0372;
                case 2718: goto L_0x0364;
                case 2724: goto L_0x0356;
                case 2725: goto L_0x0348;
                case 2731: goto L_0x033e;
                case 2733: goto L_0x0334;
                case 2735: goto L_0x032a;
                case 2737: goto L_0x031c;
                case 2739: goto L_0x030e;
                case 2744: goto L_0x0300;
                case 2751: goto L_0x02f6;
                case 2767: goto L_0x02ec;
                case 2780: goto L_0x02e2;
                case 2803: goto L_0x02d4;
                case 2828: goto L_0x02ca;
                case 2843: goto L_0x02c0;
                case 2855: goto L_0x02b2;
                case 2867: goto L_0x02a4;
                case 2877: goto L_0x029a;
                default: goto L_0x003b;
            }
        L_0x003b:
            switch(r1) {
                case 2152: goto L_0x0290;
                case 2153: goto L_0x0286;
                case 2154: goto L_0x027c;
                case 2155: goto L_0x026e;
                case 2156: goto L_0x0260;
                default: goto L_0x003e;
            }
        L_0x003e:
            switch(r1) {
                case 2162: goto L_0x0256;
                case 2163: goto L_0x0248;
                case 2164: goto L_0x023e;
                case 2165: goto L_0x0234;
                case 2166: goto L_0x0226;
                case 2167: goto L_0x0218;
                default: goto L_0x0041;
            }
        L_0x0041:
            switch(r1) {
                case 2221: goto L_0x020e;
                case 2222: goto L_0x0200;
                case 2223: goto L_0x01f2;
                default: goto L_0x0044;
            }
        L_0x0044:
            switch(r1) {
                case 2243: goto L_0x01e4;
                case 2244: goto L_0x01d6;
                case 2245: goto L_0x01cc;
                default: goto L_0x0047;
            }
        L_0x0047:
            switch(r1) {
                case 2269: goto L_0x01be;
                case 2270: goto L_0x01b0;
                case 2271: goto L_0x01a2;
                case 2272: goto L_0x0194;
                case 2273: goto L_0x0186;
                case 2274: goto L_0x017c;
                default: goto L_0x004a;
            }
        L_0x004a:
            switch(r1) {
                case 2277: goto L_0x0172;
                case 2278: goto L_0x0168;
                case 2279: goto L_0x015a;
                default: goto L_0x004d;
            }
        L_0x004d:
            switch(r1) {
                case 2281: goto L_0x014c;
                case 2282: goto L_0x0142;
                case 2283: goto L_0x0134;
                default: goto L_0x0050;
            }
        L_0x0050:
            switch(r1) {
                case 2096: goto L_0x012a;
                case 2097: goto L_0x011c;
                case 2098: goto L_0x010e;
                case 2099: goto L_0x0104;
                case 2100: goto L_0x00f6;
                default: goto L_0x0053;
            }
        L_0x0053:
            switch(r1) {
                case 2122: goto L_0x00ec;
                case 2123: goto L_0x00de;
                case 2124: goto L_0x00d0;
                case 2125: goto L_0x00c2;
                default: goto L_0x0056;
            }
        L_0x0056:
            switch(r1) {
                case 2127: goto L_0x00b8;
                case 2128: goto L_0x00aa;
                case 2129: goto L_0x009c;
                case 2130: goto L_0x008e;
                default: goto L_0x0059;
            }
        L_0x0059:
            switch(r1) {
                case 2147: goto L_0x0080;
                case 2148: goto L_0x0076;
                case 2149: goto L_0x0068;
                case 2150: goto L_0x005e;
                default: goto L_0x005c;
            }
        L_0x005c:
            goto L_0x0c45
        L_0x005e:
            java.lang.String r1 = "CI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0baa
        L_0x0068:
            java.lang.String r1 = "CH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 1, 0, 0, 0, 2} // fill-array
            return r3
        L_0x0076:
            java.lang.String r1 = "CG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a59
        L_0x0080:
            java.lang.String r1 = "CF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 2, 4, 2, 2, 2} // fill-array
            return r3
        L_0x008e:
            java.lang.String r1 = "BT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 1, 2, 2, 3, 2} // fill-array
            return r3
        L_0x009c:
            java.lang.String r1 = "BS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 1, 1, 2, 2} // fill-array
            return r3
        L_0x00aa:
            java.lang.String r1 = "BR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 1, 1, 1, 2, 4} // fill-array
            return r3
        L_0x00b8:
            java.lang.String r1 = "BQ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x00c2:
            java.lang.String r1 = "BO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 4, 4, 2, 2} // fill-array
            return r3
        L_0x00d0:
            java.lang.String r1 = "BN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 0, 0, 2, 2} // fill-array
            return r3
        L_0x00de:
            java.lang.String r1 = "BM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 2, 0, 0, 2, 2} // fill-array
            return r3
        L_0x00ec:
            java.lang.String r1 = "BL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x075c
        L_0x00f6:
            java.lang.String r1 = "AU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 3, 1, 1, 3, 0} // fill-array
            return r3
        L_0x0104:
            java.lang.String r1 = "AT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a67
        L_0x010e:
            java.lang.String r1 = "AS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 3, 3, 2, 2} // fill-array
            return r3
        L_0x011c:
            java.lang.String r1 = "AR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 2, 2, 1, 2} // fill-array
            return r3
        L_0x012a:
            java.lang.String r1 = "AQ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x064a
        L_0x0134:
            java.lang.String r1 = "GR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 0, 0, 1, 2} // fill-array
            return r3
        L_0x0142:
            java.lang.String r1 = "GQ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0afd
        L_0x014c:
            java.lang.String r1 = "GP"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 1, 3, 2, 2} // fill-array
            return r3
        L_0x015a:
            java.lang.String r1 = "GN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 4, 2, 2, 2} // fill-array
            return r3
        L_0x0168:
            java.lang.String r1 = "GM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0478
        L_0x0172:
            java.lang.String r1 = "GL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x07ea
        L_0x017c:
            java.lang.String r1 = "GI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x098f
        L_0x0186:
            java.lang.String r1 = "GH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 3, 3, 2, 2, 2} // fill-array
            return r3
        L_0x0194:
            java.lang.String r1 = "GG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 2, 1, 1, 2, 2} // fill-array
            return r3
        L_0x01a2:
            java.lang.String r1 = "GF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 3, 3, 2, 2} // fill-array
            return r3
        L_0x01b0:
            java.lang.String r1 = "GE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 1, 0, 2, 2, 2} // fill-array
            return r3
        L_0x01be:
            java.lang.String r1 = "GD"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 0, 0, 2, 2} // fill-array
            return r3
        L_0x01cc:
            java.lang.String r1 = "FK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x06a4
        L_0x01d6:
            java.lang.String r1 = "FJ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 2, 3, 2, 2} // fill-array
            return r3
        L_0x01e4:
            java.lang.String r1 = "FI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 0, 1, 0, 2} // fill-array
            return r3
        L_0x01f2:
            java.lang.String r1 = "ET"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 3, 4, 4, 4, 2} // fill-array
            return r3
        L_0x0200:
            java.lang.String r1 = "ES"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 0, 0, 1, 0} // fill-array
            return r3
        L_0x020e:
            java.lang.String r1 = "ER"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x064a
        L_0x0218:
            java.lang.String r1 = "CZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 2, 0, 1, 2} // fill-array
            return r3
        L_0x0226:
            java.lang.String r1 = "CY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 1, 0, 0, 2} // fill-array
            return r3
        L_0x0234:
            java.lang.String r1 = "CX"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c15
        L_0x023e:
            java.lang.String r1 = "CW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x0248:
            java.lang.String r1 = "CV"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 3, 0, 1, 2, 2} // fill-array
            return r3
        L_0x0256:
            java.lang.String r1 = "CU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x08d8
        L_0x0260:
            java.lang.String r1 = "CO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 3, 3, 2, 2, 2} // fill-array
            return r3
        L_0x026e:
            java.lang.String r1 = "CN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 0, 1, 1, 3, 1} // fill-array
            return r3
        L_0x027c:
            java.lang.String r1 = "CM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0740
        L_0x0286:
            java.lang.String r1 = "CL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x040a
        L_0x0290:
            java.lang.String r1 = "CK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bdd
        L_0x029a:
            java.lang.String r1 = "ZW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x051c
        L_0x02a4:
            java.lang.String r1 = "ZM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 4, 4, 3, 2, 2} // fill-array
            return r3
        L_0x02b2:
            java.lang.String r1 = "ZA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 4, 2, 1, 1, 2} // fill-array
            return r3
        L_0x02c0:
            java.lang.String r1 = "YT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x06bc
        L_0x02ca:
            java.lang.String r1 = "YE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0afd
        L_0x02d4:
            java.lang.String r1 = "XK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 1, 1, 2, 2} // fill-array
            return r3
        L_0x02e2:
            java.lang.String r1 = "WS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x06d8
        L_0x02ec:
            java.lang.String r1 = "WF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x07a8
        L_0x02f6:
            java.lang.String r1 = "VU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x08ca
        L_0x0300:
            java.lang.String r1 = "VN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 1, 2, 2, 2} // fill-array
            return r3
        L_0x030e:
            java.lang.String r1 = "VI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 2, 1, 2, 2, 2} // fill-array
            return r3
        L_0x031c:
            java.lang.String r1 = "VG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 1, 1, 2, 4} // fill-array
            return r3
        L_0x032a:
            java.lang.String r1 = "VE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0afd
        L_0x0334:
            java.lang.String r1 = "VC"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x033e:
            java.lang.String r1 = "VA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c15
        L_0x0348:
            java.lang.String r1 = "UZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 3, 4, 3, 2} // fill-array
            return r3
        L_0x0356:
            java.lang.String r1 = "UY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 1, 2, 1, 2} // fill-array
            return r3
        L_0x0364:
            java.lang.String r1 = "US"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 4, 1, 3, 1} // fill-array
            return r3
        L_0x0372:
            java.lang.String r1 = "UG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 3, 2, 3, 4, 2} // fill-array
            return r3
        L_0x0380:
            java.lang.String r1 = "UA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0ad3
        L_0x038a:
            java.lang.String r1 = "TZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 2, 1, 3, 2} // fill-array
            return r3
        L_0x0398:
            java.lang.String r1 = "TW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 0, 0, 0, 0} // fill-array
            return r3
        L_0x03a6:
            java.lang.String r1 = "TV"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x07a8
        L_0x03b0:
            java.lang.String r1 = "TT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 4, 1, 0, 2, 2} // fill-array
            return r3
        L_0x03be:
            java.lang.String r1 = "TR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c07
        L_0x03c8:
            java.lang.String r1 = "TO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 4, 3, 2, 2} // fill-array
            return r3
        L_0x03d6:
            java.lang.String r1 = "TN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 1, 1, 1, 2, 2} // fill-array
            return r3
        L_0x03e4:
            java.lang.String r1 = "TM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x07a8
        L_0x03ee:
            java.lang.String r1 = "TL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x08d8
        L_0x03f8:
            java.lang.String r1 = "TJ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a83
        L_0x0402:
            java.lang.String r1 = "TH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x040a:
            int[] r3 = new int[r0]
            r3 = {0, 1, 2, 2, 2, 2} // fill-array
            return r3
        L_0x0410:
            java.lang.String r1 = "TG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 1, 0, 2, 2} // fill-array
            return r3
        L_0x041e:
            java.lang.String r1 = "TD"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b27
        L_0x0428:
            java.lang.String r1 = "TC"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 1, 2, 2, 2} // fill-array
            return r3
        L_0x0436:
            java.lang.String r1 = "SZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bb8
        L_0x0440:
            java.lang.String r1 = "SY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b27
        L_0x044a:
            java.lang.String r1 = "SX"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x0454:
            java.lang.String r1 = "SV"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 3, 2, 1, 2, 2} // fill-array
            return r3
        L_0x0462:
            java.lang.String r1 = "ST"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 1, 2, 2, 2} // fill-array
            return r3
        L_0x0470:
            java.lang.String r1 = "SS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0478:
            int[] r3 = new int[r0]
            r3 = {4, 3, 2, 4, 2, 2} // fill-array
            return r3
        L_0x047e:
            java.lang.String r1 = "SR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 4, 4, 1, 2, 2} // fill-array
            return r3
        L_0x048c:
            java.lang.String r1 = "SO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 3, 4, 4, 2} // fill-array
            return r3
        L_0x049a:
            java.lang.String r1 = "SN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 4, 3, 2, 2, 2} // fill-array
            return r3
        L_0x04a8:
            java.lang.String r1 = "SM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c15
        L_0x04b2:
            java.lang.String r1 = "SL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b9c
        L_0x04bc:
            java.lang.String r1 = "SK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 1, 1, 1, 2, 2} // fill-array
            return r3
        L_0x04ca:
            java.lang.String r1 = "SJ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x06a4
        L_0x04d4:
            java.lang.String r1 = "SI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b19
        L_0x04de:
            java.lang.String r1 = "SH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x064a
        L_0x04e8:
            java.lang.String r1 = "SG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 3, 3, 3, 1, 1} // fill-array
            return r3
        L_0x04f6:
            java.lang.String r1 = "SE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a67
        L_0x0500:
            java.lang.String r1 = "SD"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b27
        L_0x050a:
            java.lang.String r1 = "SC"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x064a
        L_0x0514:
            java.lang.String r1 = "SB"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x051c:
            int[] r3 = new int[r0]
            r3 = {4, 2, 4, 3, 2, 2} // fill-array
            return r3
        L_0x0522:
            java.lang.String r1 = "SA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 1, 1, 2, 2, 0} // fill-array
            return r3
        L_0x0530:
            java.lang.String r1 = "RW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 3, 2, 0, 2, 2} // fill-array
            return r3
        L_0x053e:
            java.lang.String r1 = "RU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 0, 1, 3, 3} // fill-array
            return r3
        L_0x054c:
            java.lang.String r1 = "RS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 0, 1, 2, 2} // fill-array
            return r3
        L_0x055a:
            java.lang.String r1 = "RO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 1, 1, 3, 2} // fill-array
            return r3
        L_0x0568:
            java.lang.String r1 = "RE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 3, 2, 3, 1, 2} // fill-array
            return r3
        L_0x0576:
            java.lang.String r1 = "QA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 4, 4, 4, 4, 2} // fill-array
            return r3
        L_0x0584:
            java.lang.String r1 = "PY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x075c
        L_0x058e:
            java.lang.String r1 = "PW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 4, 1, 2, 2} // fill-array
            return r3
        L_0x059c:
            java.lang.String r1 = "PT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b19
        L_0x05a6:
            java.lang.String r1 = "PS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 1, 3, 2, 2} // fill-array
            return r3
        L_0x05b4:
            java.lang.String r1 = "PR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 0, 2, 1, 2, 0} // fill-array
            return r3
        L_0x05c2:
            java.lang.String r1 = "PM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c15
        L_0x05cc:
            java.lang.String r1 = "PL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 2, 2, 4, 4} // fill-array
            return r3
        L_0x05da:
            java.lang.String r1 = "PK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 3, 3, 3, 2, 2} // fill-array
            return r3
        L_0x05e8:
            java.lang.String r1 = "PH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 2, 3, 2, 1} // fill-array
            return r3
        L_0x05f6:
            java.lang.String r1 = "PG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0836
        L_0x0600:
            java.lang.String r1 = "PF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 3, 1, 2, 2} // fill-array
            return r3
        L_0x060e:
            java.lang.String r1 = "PE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 4, 4, 3, 2} // fill-array
            return r3
        L_0x061c:
            java.lang.String r1 = "PA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c31
        L_0x0626:
            java.lang.String r1 = "OM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 3, 1, 2, 4, 2} // fill-array
            return r3
        L_0x0634:
            java.lang.String r1 = "NZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 1, 2, 4, 2} // fill-array
            return r3
        L_0x0642:
            java.lang.String r1 = "NU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x064a:
            int[] r3 = new int[r0]
            r3 = {4, 2, 2, 2, 2, 2} // fill-array
            return r3
        L_0x0650:
            java.lang.String r1 = "NR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x08d8
        L_0x065a:
            java.lang.String r1 = "NP"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 4, 3, 2, 2} // fill-array
            return r3
        L_0x0668:
            java.lang.String r1 = "NO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 3, 0, 0, 2} // fill-array
            return r3
        L_0x0676:
            java.lang.String r1 = "NL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 4, 3, 0, 4} // fill-array
            return r3
        L_0x0684:
            java.lang.String r1 = "NI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0ab7
        L_0x068e:
            java.lang.String r1 = "NG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 2, 1, 2, 2} // fill-array
            return r3
        L_0x069c:
            java.lang.String r1 = "NF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x06a4:
            int[] r3 = new int[r0]
            r3 = {3, 2, 2, 2, 2, 2} // fill-array
            return r3
        L_0x06aa:
            java.lang.String r1 = "NE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0afd
        L_0x06b4:
            java.lang.String r1 = "NC"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x06bc:
            int[] r3 = new int[r0]
            r3 = {2, 3, 3, 4, 2, 2} // fill-array
            return r3
        L_0x06c2:
            java.lang.String r1 = "NA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 3, 2, 2, 2} // fill-array
            return r3
        L_0x06d0:
            java.lang.String r1 = "MZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x06d8:
            int[] r3 = new int[r0]
            r3 = {3, 1, 2, 2, 2, 2} // fill-array
            return r3
        L_0x06de:
            java.lang.String r1 = "MY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 4, 1, 1, 0} // fill-array
            return r3
        L_0x06ec:
            java.lang.String r1 = "MX"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 4, 4, 4, 3, 2} // fill-array
            return r3
        L_0x06fa:
            java.lang.String r1 = "MW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 2, 1, 2, 2} // fill-array
            return r3
        L_0x0708:
            java.lang.String r1 = "MV"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 1, 3, 4, 2} // fill-array
            return r3
        L_0x0716:
            java.lang.String r1 = "MU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 1, 0, 2, 2, 2} // fill-array
            return r3
        L_0x0724:
            java.lang.String r1 = "MT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a67
        L_0x072e:
            java.lang.String r1 = "MS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c15
        L_0x0738:
            java.lang.String r1 = "MR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0740:
            int[] r3 = new int[r0]
            r3 = {4, 3, 3, 4, 2, 2} // fill-array
            return r3
        L_0x0746:
            java.lang.String r1 = "MQ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 2, 3, 2, 2} // fill-array
            return r3
        L_0x0754:
            java.lang.String r1 = "MP"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x075c:
            int[] r3 = new int[r0]
            r3 = {1, 2, 2, 2, 2, 2} // fill-array
            return r3
        L_0x0762:
            java.lang.String r1 = "MO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 2, 4, 4, 3, 1} // fill-array
            return r3
        L_0x0770:
            java.lang.String r1 = "MN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 0, 2, 2, 2, 2} // fill-array
            return r3
        L_0x077e:
            java.lang.String r1 = "MM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x084e
        L_0x0788:
            java.lang.String r1 = "ML"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0ac5
        L_0x0792:
            java.lang.String r1 = "MK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 0, 1, 3, 2} // fill-array
            return r3
        L_0x07a0:
            java.lang.String r1 = "MH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x07a8:
            int[] r3 = new int[r0]
            r3 = {4, 2, 2, 4, 2, 2} // fill-array
            return r3
        L_0x07ae:
            java.lang.String r1 = "MG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a59
        L_0x07b8:
            java.lang.String r1 = "MF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 2, 3, 2, 2} // fill-array
            return r3
        L_0x07c6:
            java.lang.String r1 = "ME"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 0, 0, 1, 3, 2} // fill-array
            return r3
        L_0x07d4:
            java.lang.String r1 = "MD"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 0, 0, 2, 2} // fill-array
            return r3
        L_0x07e2:
            java.lang.String r1 = "MC"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x07ea:
            int[] r3 = new int[r0]
            r3 = {1, 2, 2, 0, 2, 2} // fill-array
            return r3
        L_0x07f0:
            java.lang.String r1 = "MA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 3, 1, 1, 2, 2} // fill-array
            return r3
        L_0x07fe:
            java.lang.String r1 = "LY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b9c
        L_0x0808:
            java.lang.String r1 = "LV"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a67
        L_0x0812:
            java.lang.String r1 = "LU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 0, 3, 2, 1, 3} // fill-array
            return r3
        L_0x0820:
            java.lang.String r1 = "LT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 1, 0, 1, 0, 2} // fill-array
            return r3
        L_0x082e:
            java.lang.String r1 = "LS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0836:
            int[] r3 = new int[r0]
            r3 = {4, 3, 3, 3, 2, 2} // fill-array
            return r3
        L_0x083c:
            java.lang.String r1 = "LR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a91
        L_0x0846:
            java.lang.String r1 = "LK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x084e:
            int[] r3 = new int[r0]
            r3 = {3, 2, 3, 3, 4, 2} // fill-array
            return r3
        L_0x0854:
            java.lang.String r1 = "LI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c15
        L_0x085e:
            java.lang.String r1 = "LC"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 1, 1, 2, 2} // fill-array
            return r3
        L_0x086c:
            java.lang.String r1 = "LB"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 1, 1, 2, 2, 2} // fill-array
            return r3
        L_0x087a:
            java.lang.String r1 = "LA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 1, 3, 2, 2} // fill-array
            return r3
        L_0x0888:
            java.lang.String r1 = "KZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 2, 2, 3, 2} // fill-array
            return r3
        L_0x0896:
            java.lang.String r1 = "KY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x08a0:
            java.lang.String r1 = "KW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x09db
        L_0x08aa:
            java.lang.String r1 = "KR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 2, 2, 4, 4, 4} // fill-array
            return r3
        L_0x08b8:
            java.lang.String r1 = "KN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x08c2:
            java.lang.String r1 = "KM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x08ca:
            int[] r3 = new int[r0]
            r3 = {4, 3, 3, 2, 2, 2} // fill-array
            return r3
        L_0x08d0:
            java.lang.String r1 = "KI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x08d8:
            int[] r3 = new int[r0]
            r3 = {4, 2, 4, 4, 2, 2} // fill-array
            return r3
        L_0x08de:
            java.lang.String r1 = "KH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 0, 4, 2, 2, 2} // fill-array
            return r3
        L_0x08ec:
            java.lang.String r1 = "KG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 1, 2, 2, 2} // fill-array
            return r3
        L_0x08fa:
            java.lang.String r1 = "KE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 1, 1, 1, 2} // fill-array
            return r3
        L_0x0908:
            java.lang.String r1 = "JP"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 3, 2, 3, 4, 2} // fill-array
            return r3
        L_0x0916:
            java.lang.String r1 = "JO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0c07
        L_0x0920:
            java.lang.String r1 = "JM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 4, 3, 1, 2, 2} // fill-array
            return r3
        L_0x092e:
            java.lang.String r1 = "JE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x098f
        L_0x0937:
            java.lang.String r1 = "IT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 1, 1, 2, 1, 2} // fill-array
            return r3
        L_0x0945:
            java.lang.String r1 = "IS"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a67
        L_0x094f:
            java.lang.String r1 = "IR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 2, 3, 3, 4, 3} // fill-array
            return r3
        L_0x095d:
            java.lang.String r1 = "IQ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 3, 2, 2, 2} // fill-array
            return r3
        L_0x096b:
            java.lang.String r1 = "IO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 2, 0, 2, 2} // fill-array
            return r3
        L_0x0979:
            java.lang.String r1 = "IN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 1, 3, 2, 2, 3} // fill-array
            return r3
        L_0x0987:
            java.lang.String r1 = "IM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x098f:
            int[] r3 = new int[r0]
            r3 = {0, 2, 0, 1, 2, 2} // fill-array
            return r3
        L_0x0995:
            java.lang.String r1 = "IL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 2, 3, 4, 2} // fill-array
            return r3
        L_0x09a3:
            java.lang.String r1 = "IE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 1, 1, 1, 1, 2} // fill-array
            return r3
        L_0x09b1:
            java.lang.String r1 = "ID"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 1, 3, 3, 2, 4} // fill-array
            return r3
        L_0x09bf:
            java.lang.String r1 = "HU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0a67
        L_0x09c9:
            java.lang.String r1 = "HT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0afd
        L_0x09d3:
            java.lang.String r1 = "HR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x09db:
            int[] r3 = new int[r0]
            r3 = {1, 0, 0, 0, 0, 2} // fill-array
            return r3
        L_0x09e1:
            java.lang.String r1 = "HK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 1, 0, 1, 1, 0} // fill-array
            return r3
        L_0x09ef:
            java.lang.String r1 = "GY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 1, 1, 3, 2, 2} // fill-array
            return r3
        L_0x09fd:
            java.lang.String r1 = "GW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 4, 1, 2, 2, 2} // fill-array
            return r3
        L_0x0a0b:
            java.lang.String r1 = "GU"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 4, 3, 3, 2} // fill-array
            return r3
        L_0x0a19:
            java.lang.String r1 = "GT"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 2, 1, 2, 2} // fill-array
            return r3
        L_0x0a27:
            java.lang.String r1 = "FR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 1, 1, 1, 0, 2} // fill-array
            return r3
        L_0x0a35:
            java.lang.String r1 = "FO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 2, 2, 0, 2, 2} // fill-array
            return r3
        L_0x0a43:
            java.lang.String r1 = "FM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 2, 4, 0, 2, 2} // fill-array
            return r3
        L_0x0a51:
            java.lang.String r1 = "EG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0a59:
            int[] r3 = new int[r0]
            r3 = {3, 4, 3, 3, 2, 2} // fill-array
            return r3
        L_0x0a5f:
            java.lang.String r1 = "EE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0a67:
            int[] r3 = new int[r0]
            r3 = {0, 0, 0, 0, 0, 2} // fill-array
            return r3
        L_0x0a6d:
            java.lang.String r1 = "EC"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 3, 2, 1, 2, 2} // fill-array
            return r3
        L_0x0a7b:
            java.lang.String r1 = "DZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0a83:
            int[] r3 = new int[r0]
            r3 = {3, 3, 4, 4, 2, 2} // fill-array
            return r3
        L_0x0a89:
            java.lang.String r1 = "DO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0a91:
            int[] r3 = new int[r0]
            r3 = {3, 4, 4, 4, 2, 2} // fill-array
            return r3
        L_0x0a97:
            java.lang.String r1 = "DM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x0aa1:
            java.lang.String r1 = "DE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 1, 4, 2, 2, 1} // fill-array
            return r3
        L_0x0aaf:
            java.lang.String r1 = "CR"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0ab7:
            int[] r3 = new int[r0]
            r3 = {2, 4, 4, 4, 2, 2} // fill-array
            return r3
        L_0x0abd:
            java.lang.String r1 = "CD"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0ac5:
            int[] r3 = new int[r0]
            r3 = {3, 3, 2, 2, 2, 2} // fill-array
            return r3
        L_0x0acb:
            java.lang.String r1 = "CA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0ad3:
            int[] r3 = new int[r0]
            r3 = {0, 2, 1, 2, 3, 3} // fill-array
            return r3
        L_0x0ad9:
            java.lang.String r1 = "BW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 2, 1, 0, 2, 2} // fill-array
            return r3
        L_0x0ae7:
            java.lang.String r1 = "BJ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {4, 4, 2, 3, 2, 2} // fill-array
            return r3
        L_0x0af5:
            java.lang.String r1 = "BI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0afd:
            int[] r3 = new int[r0]
            r3 = {4, 4, 4, 4, 2, 2} // fill-array
            return r3
        L_0x0b03:
            java.lang.String r1 = "BH"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 3, 1, 3, 4, 2} // fill-array
            return r3
        L_0x0b11:
            java.lang.String r1 = "BG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0b19:
            int[] r3 = new int[r0]
            r3 = {0, 0, 0, 0, 1, 2} // fill-array
            return r3
        L_0x0b1f:
            java.lang.String r1 = "BF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0b27:
            int[] r3 = new int[r0]
            r3 = {4, 3, 4, 4, 2, 2} // fill-array
            return r3
        L_0x0b2d:
            java.lang.String r1 = "BE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 1, 0, 1, 2} // fill-array
            return r3
        L_0x0b3b:
            java.lang.String r1 = "BD"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 1, 3, 2, 4, 2} // fill-array
            return r3
        L_0x0b49:
            java.lang.String r1 = "AZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0b9c
        L_0x0b52:
            java.lang.String r1 = "AO"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 4, 3, 2, 2} // fill-array
            return r3
        L_0x0b60:
            java.lang.String r1 = "AI"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x0b6a:
            java.lang.String r1 = "GB"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 1, 3, 2, 2, 2} // fill-array
            return r3
        L_0x0b78:
            java.lang.String r1 = "GA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {3, 4, 0, 0, 2, 2} // fill-array
            return r3
        L_0x0b86:
            java.lang.String r1 = "DK"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {0, 0, 2, 0, 0, 2} // fill-array
            return r3
        L_0x0b94:
            java.lang.String r1 = "DJ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0b9c:
            int[] r3 = new int[r0]
            r3 = {4, 2, 3, 3, 2, 2} // fill-array
            return r3
        L_0x0ba2:
            java.lang.String r1 = "AG"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0baa:
            int[] r3 = new int[r0]
            r3 = {2, 4, 3, 4, 2, 2} // fill-array
            return r3
        L_0x0bb0:
            java.lang.String r1 = "AF"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0bb8:
            int[] r3 = new int[r0]
            r3 = {4, 4, 3, 4, 2, 2} // fill-array
            return r3
        L_0x0bbe:
            java.lang.String r1 = "AE"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 4, 2, 3, 4, 1} // fill-array
            return r3
        L_0x0bcc:
            java.lang.String r1 = "AD"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            goto L_0x0bf9
        L_0x0bd5:
            java.lang.String r1 = "BZ"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0bdd:
            int[] r3 = new int[r0]
            r3 = {2, 2, 2, 1, 2, 2} // fill-array
            return r3
        L_0x0be3:
            java.lang.String r1 = "BY"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 2, 3, 3, 2, 2} // fill-array
            return r3
        L_0x0bf1:
            java.lang.String r1 = "BB"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0bf9:
            int[] r3 = new int[r0]
            r3 = {1, 2, 0, 0, 2, 2} // fill-array
            return r3
        L_0x0bff:
            java.lang.String r1 = "BA"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0c07:
            int[] r3 = new int[r0]
            r3 = {1, 1, 1, 1, 2, 2} // fill-array
            return r3
        L_0x0c0d:
            java.lang.String r1 = "AX"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0c15:
            int[] r3 = new int[r0]
            r3 = {0, 2, 2, 2, 2, 2} // fill-array
            return r3
        L_0x0c1b:
            java.lang.String r1 = "AW"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {2, 2, 3, 4, 2, 2} // fill-array
            return r3
        L_0x0c29:
            java.lang.String r1 = "AM"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
        L_0x0c31:
            int[] r3 = new int[r0]
            r3 = {2, 3, 2, 3, 2, 2} // fill-array
            return r3
        L_0x0c37:
            java.lang.String r1 = "AL"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0c45
            int[] r3 = new int[r0]
            r3 = {1, 1, 1, 2, 2, 2} // fill-array
            return r3
        L_0x0c45:
            int[] r3 = new int[r0]
            r3 = {2, 2, 2, 2, 2, 2} // fill-array
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.VG.d(java.lang.String):int[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v26, resolved type: java.lang.Long} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long b(int r10) {
        /*
            r9 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            com.google.android.gms.internal.ads.gv r1 = r9.f12392s
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            r2 = 1000000(0xf4240, double:4.940656E-318)
            r4 = 0
            if (r0 != 0) goto L_0x001f
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            java.lang.Object r10 = r1.get(r10)
            r0 = r10
            java.lang.Long r0 = (java.lang.Long) r0
            goto L_0x00ad
        L_0x001f:
            long r5 = r0.longValue()
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x00ad
            java.lang.String r0 = r9.f12390D
            if (r0 != 0) goto L_0x0032
            java.lang.String r0 = ""
        L_0x0032:
            int[] r0 = d(r0)
            r1 = 2
            if (r10 == r1) goto L_0x009b
            r5 = 3
            if (r10 == r5) goto L_0x008b
            r6 = 4
            if (r10 == r6) goto L_0x007c
            r1 = 5
            if (r10 == r1) goto L_0x006d
            r5 = 7
            if (r10 == r5) goto L_0x009b
            r4 = 9
            if (r10 == r4) goto L_0x005e
            r1 = 10
            if (r10 == r1) goto L_0x004f
            r0 = r2
            goto L_0x00a9
        L_0x004f:
            com.google.android.gms.internal.ads.bv r10 = I
            r0 = r0[r6]
            java.lang.Object r10 = r10.get(r0)
            java.lang.Long r10 = (java.lang.Long) r10
            long r0 = r10.longValue()
            goto L_0x00a9
        L_0x005e:
            com.google.android.gms.internal.ads.bv r10 = f12385J
            r0 = r0[r1]
            java.lang.Object r10 = r10.get(r0)
            java.lang.Long r10 = (java.lang.Long) r10
            long r0 = r10.longValue()
            goto L_0x00a9
        L_0x006d:
            com.google.android.gms.internal.ads.bv r10 = f12384H
            r0 = r0[r5]
            java.lang.Object r10 = r10.get(r0)
            java.lang.Long r10 = (java.lang.Long) r10
            long r0 = r10.longValue()
            goto L_0x00a9
        L_0x007c:
            com.google.android.gms.internal.ads.bv r10 = f12383G
            r0 = r0[r1]
            java.lang.Object r10 = r10.get(r0)
            java.lang.Long r10 = (java.lang.Long) r10
            long r0 = r10.longValue()
            goto L_0x00a9
        L_0x008b:
            r10 = 1
            r10 = r0[r10]
            com.google.android.gms.internal.ads.bv r0 = f12382F
            java.lang.Object r10 = r0.get(r10)
            java.lang.Long r10 = (java.lang.Long) r10
            long r0 = r10.longValue()
            goto L_0x00a9
        L_0x009b:
            com.google.android.gms.internal.ads.bv r10 = E
            r0 = r0[r4]
            java.lang.Object r10 = r10.get(r0)
            java.lang.Long r10 = (java.lang.Long) r10
            long r0 = r10.longValue()
        L_0x00a9:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L_0x00ad:
            if (r0 != 0) goto L_0x00b3
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
        L_0x00b3:
            long r0 = r0.longValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.VG.b(int):long");
    }

    public final void c(int i6, long j, long j5) {
        long j6;
        int i7;
        if (i6 == 0) {
            if (j != 0) {
                j6 = j;
            } else if (j5 != this.f12388B) {
                j6 = 0;
            } else {
                return;
            }
            i7 = 0;
        } else {
            i7 = i6;
            j6 = j;
        }
        this.f12388B = j5;
        Iterator it = ((CopyOnWriteArrayList) this.f12393t.f16645s).iterator();
        while (it.hasNext()) {
            SG sg = (SG) it.next();
            if (!sg.f11831c) {
                sg.f11829a.post(new RG(sg, i7, j6, j5));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0052, code lost:
        if (r10.f12399z >= 524288) goto L_0x0058;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void e(com.google.android.gms.internal.ads.Dw r11, boolean r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            r1 = 1
            if (r12 == 0) goto L_0x000d
            r11.getClass()     // Catch:{ all -> 0x0055 }
            r11 = r1
            goto L_0x000e
        L_0x000a:
            r4 = r10
            goto L_0x007f
        L_0x000d:
            r11 = r0
        L_0x000e:
            if (r11 != 0) goto L_0x0012
            monitor-exit(r10)
            return
        L_0x0012:
            int r11 = r10.f12395v     // Catch:{ all -> 0x0073 }
            if (r11 <= 0) goto L_0x0017
            r0 = r1
        L_0x0017:
            com.google.android.gms.internal.ads.C7.k0(r0)     // Catch:{ all -> 0x0073 }
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0073 }
            long r0 = r10.f12396w     // Catch:{ all -> 0x0073 }
            long r0 = r11 - r0
            long r2 = r10.f12398y     // Catch:{ all -> 0x0073 }
            int r5 = (int) r0     // Catch:{ all -> 0x0073 }
            long r0 = (long) r5     // Catch:{ all -> 0x0073 }
            long r2 = r2 + r0
            r10.f12398y = r2     // Catch:{ all -> 0x0073 }
            long r0 = r10.f12399z     // Catch:{ all -> 0x0073 }
            long r2 = r10.f12397x     // Catch:{ all -> 0x0073 }
            long r0 = r0 + r2
            r10.f12399z = r0     // Catch:{ all -> 0x0073 }
            if (r5 <= 0) goto L_0x0076
            float r0 = (float) r2     // Catch:{ all -> 0x0073 }
            com.google.android.gms.internal.ads.aH r1 = r10.f12394u     // Catch:{ all -> 0x0073 }
            double r2 = (double) r2     // Catch:{ all -> 0x0073 }
            double r2 = java.lang.Math.sqrt(r2)     // Catch:{ all -> 0x0073 }
            int r2 = (int) r2     // Catch:{ all -> 0x0073 }
            r3 = 1174011904(0x45fa0000, float:8000.0)
            float r0 = r0 * r3
            float r3 = (float) r5     // Catch:{ all -> 0x0073 }
            float r0 = r0 / r3
            r1.b(r0, r2)     // Catch:{ all -> 0x0073 }
            long r0 = r10.f12398y     // Catch:{ all -> 0x0073 }
            r2 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x0058
            long r0 = r10.f12399z     // Catch:{ all -> 0x0055 }
            r2 = 524288(0x80000, double:2.590327E-318)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x0061
            goto L_0x0058
        L_0x0055:
            r0 = move-exception
            r11 = r0
            goto L_0x000a
        L_0x0058:
            com.google.android.gms.internal.ads.aH r0 = r10.f12394u     // Catch:{ all -> 0x0073 }
            float r0 = r0.a()     // Catch:{ all -> 0x0073 }
            long r0 = (long) r0     // Catch:{ all -> 0x0073 }
            r10.f12387A = r0     // Catch:{ all -> 0x0073 }
        L_0x0061:
            long r6 = r10.f12397x     // Catch:{ all -> 0x0073 }
            long r8 = r10.f12387A     // Catch:{ all -> 0x0073 }
            r4 = r10
            r4.c(r5, r6, r8)     // Catch:{ all -> 0x0070 }
            r4.f12396w = r11     // Catch:{ all -> 0x0070 }
            r11 = 0
            r4.f12397x = r11     // Catch:{ all -> 0x0070 }
            goto L_0x0077
        L_0x0070:
            r0 = move-exception
        L_0x0071:
            r11 = r0
            goto L_0x007f
        L_0x0073:
            r0 = move-exception
            r4 = r10
            goto L_0x0071
        L_0x0076:
            r4 = r10
        L_0x0077:
            int r11 = r4.f12395v     // Catch:{ all -> 0x0070 }
            int r11 = r11 + -1
            r4.f12395v = r11     // Catch:{ all -> 0x0070 }
            monitor-exit(r10)
            return
        L_0x007f:
            monitor-exit(r10)     // Catch:{ all -> 0x0070 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.VG.e(com.google.android.gms.internal.ads.Dw, boolean):void");
    }

    public final synchronized void g(C1703st stVar, Dw dw, boolean z3) {
        boolean z6;
        if (z3) {
            try {
                dw.getClass();
                z6 = true;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        } else {
            z6 = false;
        }
        if (z6) {
            if (this.f12395v == 0) {
                this.f12396w = SystemClock.elapsedRealtime();
            }
            this.f12395v++;
        }
    }

    public final synchronized void j(Dw dw, boolean z3, int i6) {
        boolean z6;
        if (z3) {
            dw.getClass();
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            this.f12397x += (long) i6;
        }
    }
}
