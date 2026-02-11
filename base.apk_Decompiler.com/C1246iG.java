package com.google.android.gms.internal.ads;

import Q3.z;
import android.net.Uri;
import f3.C2269b;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.iG  reason: case insensitive filesystem */
public final class C1246iG {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f14549a;

    /* renamed from: b  reason: collision with root package name */
    public final C1371lB f14550b;

    /* renamed from: c  reason: collision with root package name */
    public final C1663rx f14551c;

    /* renamed from: d  reason: collision with root package name */
    public final C1376lG f14552d;

    /* renamed from: e  reason: collision with root package name */
    public final C2269b f14553e;

    /* renamed from: f  reason: collision with root package name */
    public final z f14554f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f14555g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f14556h = true;

    /* renamed from: i  reason: collision with root package name */
    public long f14557i;
    public Dw j;

    /* renamed from: k  reason: collision with root package name */
    public C0965c0 f14558k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f14559l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ C1376lG f14560m;

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, Q3.z] */
    public C1246iG(C1376lG lGVar, Uri uri, Xu xu, C1663rx rxVar, C1376lG lGVar2, C2269b bVar) {
        this.f14560m = lGVar;
        this.f14549a = uri;
        this.f14550b = new C1371lB(xu);
        this.f14551c = rxVar;
        this.f14552d = lGVar2;
        this.f14553e = bVar;
        OF.f11209a.getAndIncrement();
        this.j = b(0);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:69|70) */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        com.google.android.gms.internal.ads.Ih.M("IcyHeaders", "Invalid metadata interval: ".concat(java.lang.String.valueOf(r4)));
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:129:0x0208 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0135 */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0212  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x024a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x020f A[EDGE_INSN: B:160:0x020f->B:133:0x020f ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b1 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bb A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c7 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d1 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00dd A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00e7 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f3 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0103 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x010f A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0143 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0158 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0177 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x018f A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01a4 A[Catch:{ all -> 0x0174 }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01b7 A[SYNTHETIC, Splitter:B:94:0x01b7] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r25 = this;
            r1 = r25
            java.lang.String r0 = "Invalid metadata interval: "
        L_0x0004:
            boolean r2 = r1.f14555g
            if (r2 != 0) goto L_0x024a
            r2 = 0
            r3 = -1
            r5 = 1
            Q3.z r6 = r1.f14554f     // Catch:{ all -> 0x022d }
            long r11 = r6.f5280a     // Catch:{ all -> 0x022d }
            com.google.android.gms.internal.ads.Dw r6 = r1.b(r11)     // Catch:{ all -> 0x022d }
            r1.j = r6     // Catch:{ all -> 0x022d }
            com.google.android.gms.internal.ads.lB r7 = r1.f14550b     // Catch:{ all -> 0x022d }
            long r6 = r7.a(r6)     // Catch:{ all -> 0x022d }
            boolean r8 = r1.f14555g     // Catch:{ all -> 0x022d }
            if (r8 == 0) goto L_0x0039
            com.google.android.gms.internal.ads.rx r0 = r1.f14551c
            long r5 = r0.c()
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x0032
            Q3.z r2 = r1.f14554f
            long r3 = r0.c()
            r2.f5280a = r3
        L_0x0032:
            com.google.android.gms.internal.ads.lB r0 = r1.f14550b
            r0.h()     // Catch:{ IOException -> 0x024a }
            goto L_0x024a
        L_0x0039:
            int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r8 == 0) goto L_0x004b
            long r6 = r6 + r11
            com.google.android.gms.internal.ads.lG r8 = r1.f14560m     // Catch:{ all -> 0x022d }
            com.google.android.gms.internal.ads.gG r9 = new com.google.android.gms.internal.ads.gG     // Catch:{ all -> 0x022d }
            r10 = 0
            r9.<init>(r8, r10)     // Catch:{ all -> 0x022d }
            android.os.Handler r8 = r8.E     // Catch:{ all -> 0x022d }
            r8.post(r9)     // Catch:{ all -> 0x022d }
        L_0x004b:
            r13 = r6
            com.google.android.gms.internal.ads.lG r6 = r1.f14560m     // Catch:{ all -> 0x022d }
            com.google.android.gms.internal.ads.lB r7 = r1.f14550b     // Catch:{ all -> 0x022d }
            com.google.android.gms.internal.ads.Xu r7 = r7.f14986r     // Catch:{ all -> 0x022d }
            java.util.Map r7 = r7.b()     // Catch:{ all -> 0x022d }
            java.lang.String r8 = "icy-br"
            java.lang.Object r8 = r7.get(r8)     // Catch:{ all -> 0x022d }
            java.util.List r8 = (java.util.List) r8     // Catch:{ all -> 0x022d }
            java.lang.String r9 = "IcyHeaders"
            r10 = -1
            if (r8 == 0) goto L_0x00a3
            java.lang.Object r8 = r8.get(r2)     // Catch:{ all -> 0x022d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x022d }
            int r15 = java.lang.Integer.parseInt(r8)     // Catch:{ NumberFormatException -> 0x0091 }
            int r15 = r15 * 1000
            if (r15 <= 0) goto L_0x0077
            r16 = r3
            r3 = r5
        L_0x0074:
            r19 = r15
            goto L_0x00a6
        L_0x0077:
            r16 = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0094 }
            r3.<init>()     // Catch:{ NumberFormatException -> 0x0094 }
            java.lang.String r4 = "Invalid bitrate: "
            r3.append(r4)     // Catch:{ NumberFormatException -> 0x0094 }
            r3.append(r8)     // Catch:{ NumberFormatException -> 0x0094 }
            java.lang.String r3 = r3.toString()     // Catch:{ NumberFormatException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r9, r3)     // Catch:{ NumberFormatException -> 0x0094 }
        L_0x008d:
            r3 = r2
            r19 = r10
            goto L_0x00a6
        L_0x0091:
            r16 = r3
            r15 = r10
        L_0x0094:
            java.lang.String r3 = "Invalid bitrate header: "
            java.lang.String r4 = java.lang.String.valueOf(r8)     // Catch:{ all -> 0x0174 }
            java.lang.String r3 = r3.concat(r4)     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.Ih.M(r9, r3)     // Catch:{ all -> 0x0174 }
            r3 = r2
            goto L_0x0074
        L_0x00a3:
            r16 = r3
            goto L_0x008d
        L_0x00a6:
            java.lang.String r4 = "icy-genre"
            java.lang.Object r4 = r7.get(r4)     // Catch:{ all -> 0x0174 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0174 }
            r8 = 0
            if (r4 == 0) goto L_0x00bb
            java.lang.Object r3 = r4.get(r2)     // Catch:{ all -> 0x0174 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0174 }
            r21 = r3
            r3 = r5
            goto L_0x00bd
        L_0x00bb:
            r21 = r8
        L_0x00bd:
            java.lang.String r4 = "icy-name"
            java.lang.Object r4 = r7.get(r4)     // Catch:{ all -> 0x0174 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0174 }
            if (r4 == 0) goto L_0x00d1
            java.lang.Object r3 = r4.get(r2)     // Catch:{ all -> 0x0174 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0174 }
            r22 = r3
            r3 = r5
            goto L_0x00d3
        L_0x00d1:
            r22 = r8
        L_0x00d3:
            java.lang.String r4 = "icy-url"
            java.lang.Object r4 = r7.get(r4)     // Catch:{ all -> 0x0174 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0174 }
            if (r4 == 0) goto L_0x00e7
            java.lang.Object r3 = r4.get(r2)     // Catch:{ all -> 0x0174 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0174 }
            r23 = r3
            r3 = r5
            goto L_0x00e9
        L_0x00e7:
            r23 = r8
        L_0x00e9:
            java.lang.String r4 = "icy-pub"
            java.lang.Object r4 = r7.get(r4)     // Catch:{ all -> 0x0174 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0174 }
            if (r4 == 0) goto L_0x0103
            java.lang.Object r3 = r4.get(r2)     // Catch:{ all -> 0x0174 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0174 }
            java.lang.String r4 = "1"
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x0174 }
            r24 = r3
            r3 = r5
            goto L_0x0105
        L_0x0103:
            r24 = r2
        L_0x0105:
            java.lang.String r4 = "icy-metaint"
            java.lang.Object r4 = r7.get(r4)     // Catch:{ all -> 0x0174 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0174 }
            if (r4 == 0) goto L_0x0131
            java.lang.Object r4 = r4.get(r2)     // Catch:{ all -> 0x0174 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0174 }
            int r7 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x0134 }
            if (r7 <= 0) goto L_0x011f
            r3 = r5
        L_0x011c:
            r20 = r7
            goto L_0x0141
        L_0x011f:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0135 }
            r15.<init>()     // Catch:{ NumberFormatException -> 0x0135 }
            r15.append(r0)     // Catch:{ NumberFormatException -> 0x0135 }
            r15.append(r4)     // Catch:{ NumberFormatException -> 0x0135 }
            java.lang.String r15 = r15.toString()     // Catch:{ NumberFormatException -> 0x0135 }
            com.google.android.gms.internal.ads.Ih.M(r9, r15)     // Catch:{ NumberFormatException -> 0x0135 }
        L_0x0131:
            r20 = r10
            goto L_0x0141
        L_0x0134:
            r7 = r10
        L_0x0135:
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x0174 }
            java.lang.String r4 = r0.concat(r4)     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.Ih.M(r9, r4)     // Catch:{ all -> 0x0174 }
            goto L_0x011c
        L_0x0141:
            if (r3 == 0) goto L_0x014a
            com.google.android.gms.internal.ads.D0 r18 = new com.google.android.gms.internal.ads.D0     // Catch:{ all -> 0x0174 }
            r18.<init>(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0174 }
            r8 = r18
        L_0x014a:
            r6.f15019G = r8     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.lB r3 = r1.f14550b     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.lG r4 = r1.f14560m     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.D0 r4 = r4.f15019G     // Catch:{ all -> 0x0174 }
            if (r4 == 0) goto L_0x0177
            int r4 = r4.f9257f     // Catch:{ all -> 0x0174 }
            if (r4 == r10) goto L_0x0177
            com.google.android.gms.internal.ads.NF r6 = new com.google.android.gms.internal.ads.NF     // Catch:{ all -> 0x0174 }
            r6.<init>(r3, r4, r1)     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.lG r3 = r1.f14560m     // Catch:{ all -> 0x0174 }
            r3.getClass()     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.kG r4 = new com.google.android.gms.internal.ads.kG     // Catch:{ all -> 0x0174 }
            r4.<init>(r2, r5)     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.c0 r3 = r3.u(r4)     // Catch:{ all -> 0x0174 }
            r1.f14558k = r3     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.WG r4 = com.google.android.gms.internal.ads.C1376lG.f15013f0     // Catch:{ all -> 0x0174 }
            r3.f(r4)     // Catch:{ all -> 0x0174 }
            r8 = r6
            goto L_0x0178
        L_0x0174:
            r0 = move-exception
            goto L_0x0230
        L_0x0177:
            r8 = r3
        L_0x0178:
            com.google.android.gms.internal.ads.rx r7 = r1.f14551c     // Catch:{ all -> 0x0174 }
            android.net.Uri r9 = r1.f14549a     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.lB r3 = r1.f14550b     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.Xu r3 = r3.f14986r     // Catch:{ all -> 0x0174 }
            java.util.Map r10 = r3.b()     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.lG r15 = r1.f14552d     // Catch:{ all -> 0x0174 }
            r7.j(r8, r9, r10, r11, r13, r15)     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.lG r3 = r1.f14560m     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.D0 r3 = r3.f15019G     // Catch:{ all -> 0x0174 }
            if (r3 == 0) goto L_0x01a0
            com.google.android.gms.internal.ads.rx r3 = r1.f14551c     // Catch:{ all -> 0x0174 }
            java.lang.Object r3 = r3.f16342r     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.I r3 = (com.google.android.gms.internal.ads.I) r3     // Catch:{ all -> 0x0174 }
            if (r3 != 0) goto L_0x0198
            goto L_0x01a0
        L_0x0198:
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.C1099f1     // Catch:{ all -> 0x0174 }
            if (r4 == 0) goto L_0x01a0
            com.google.android.gms.internal.ads.f1 r3 = (com.google.android.gms.internal.ads.C1099f1) r3     // Catch:{ all -> 0x0174 }
            r3.f14101p = r5     // Catch:{ all -> 0x0174 }
        L_0x01a0:
            boolean r3 = r1.f14556h     // Catch:{ all -> 0x0174 }
            if (r3 == 0) goto L_0x01b4
            com.google.android.gms.internal.ads.rx r3 = r1.f14551c     // Catch:{ all -> 0x0174 }
            long r6 = r1.f14557i     // Catch:{ all -> 0x0174 }
            java.lang.Object r3 = r3.f16342r     // Catch:{ all -> 0x0174 }
            com.google.android.gms.internal.ads.I r3 = (com.google.android.gms.internal.ads.I) r3     // Catch:{ all -> 0x0174 }
            r3.getClass()     // Catch:{ all -> 0x0174 }
            r3.e(r11, r6)     // Catch:{ all -> 0x0174 }
            r1.f14556h = r2     // Catch:{ all -> 0x0174 }
        L_0x01b4:
            r3 = r2
        L_0x01b5:
            if (r3 != 0) goto L_0x020f
            boolean r4 = r1.f14555g     // Catch:{ all -> 0x01ff }
            if (r4 != 0) goto L_0x020e
            f3.b r4 = r1.f14553e     // Catch:{ InterruptedException -> 0x0208 }
            monitor-enter(r4)     // Catch:{ InterruptedException -> 0x0208 }
        L_0x01be:
            boolean r6 = r4.f19456s     // Catch:{ all -> 0x01c6 }
            if (r6 != 0) goto L_0x01c8
            r4.wait()     // Catch:{ all -> 0x01c6 }
            goto L_0x01be
        L_0x01c6:
            r0 = move-exception
            goto L_0x0206
        L_0x01c8:
            monitor-exit(r4)     // Catch:{ InterruptedException -> 0x0208 }
            com.google.android.gms.internal.ads.rx r4 = r1.f14551c     // Catch:{ all -> 0x01ff }
            Q3.z r6 = r1.f14554f     // Catch:{ all -> 0x01ff }
            java.lang.Object r7 = r4.f16342r     // Catch:{ all -> 0x01ff }
            com.google.android.gms.internal.ads.I r7 = (com.google.android.gms.internal.ads.I) r7     // Catch:{ all -> 0x01ff }
            r7.getClass()     // Catch:{ all -> 0x01ff }
            java.lang.Object r4 = r4.f16343s     // Catch:{ all -> 0x01ff }
            com.google.android.gms.internal.ads.E r4 = (com.google.android.gms.internal.ads.E) r4     // Catch:{ all -> 0x01ff }
            r4.getClass()     // Catch:{ all -> 0x01ff }
            int r3 = r7.i(r4, r6)     // Catch:{ all -> 0x01ff }
            com.google.android.gms.internal.ads.rx r4 = r1.f14551c     // Catch:{ all -> 0x01ff }
            long r6 = r4.c()     // Catch:{ all -> 0x01ff }
            com.google.android.gms.internal.ads.lG r4 = r1.f14560m     // Catch:{ all -> 0x01ff }
            long r8 = r4.f15047x     // Catch:{ all -> 0x01ff }
            long r8 = r8 + r11
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 <= 0) goto L_0x01b5
            f3.b r4 = r1.f14553e     // Catch:{ all -> 0x01ff }
            monitor-enter(r4)     // Catch:{ all -> 0x01ff }
            r4.f19456s = r2     // Catch:{ all -> 0x0201 }
            monitor-exit(r4)     // Catch:{ all -> 0x01ff }
            com.google.android.gms.internal.ads.lG r4 = r1.f14560m     // Catch:{ all -> 0x01ff }
            android.os.Handler r8 = r4.E     // Catch:{ all -> 0x01ff }
            com.google.android.gms.internal.ads.gG r4 = r4.f15017D     // Catch:{ all -> 0x01ff }
            r8.post(r4)     // Catch:{ all -> 0x01ff }
            r11 = r6
            goto L_0x01b5
        L_0x01ff:
            r0 = move-exception
            goto L_0x0204
        L_0x0201:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0201 }
            throw r0     // Catch:{ all -> 0x01ff }
        L_0x0204:
            r2 = r3
            goto L_0x0230
        L_0x0206:
            monitor-exit(r4)     // Catch:{ all -> 0x01c6 }
            throw r0     // Catch:{ InterruptedException -> 0x0208 }
        L_0x0208:
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException     // Catch:{ all -> 0x01ff }
            r0.<init>()     // Catch:{ all -> 0x01ff }
            throw r0     // Catch:{ all -> 0x01ff }
        L_0x020e:
            r3 = r2
        L_0x020f:
            if (r3 != r5) goto L_0x0212
            goto L_0x0225
        L_0x0212:
            com.google.android.gms.internal.ads.rx r2 = r1.f14551c
            long r4 = r2.c()
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto L_0x0224
            Q3.z r4 = r1.f14554f
            long r5 = r2.c()
            r4.f5280a = r5
        L_0x0224:
            r2 = r3
        L_0x0225:
            com.google.android.gms.internal.ads.lB r3 = r1.f14550b
            r3.h()     // Catch:{ IOException -> 0x022a }
        L_0x022a:
            if (r2 == 0) goto L_0x0004
            goto L_0x024a
        L_0x022d:
            r0 = move-exception
            r16 = r3
        L_0x0230:
            if (r2 == r5) goto L_0x0244
            com.google.android.gms.internal.ads.rx r2 = r1.f14551c
            long r3 = r2.c()
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r3 == 0) goto L_0x0244
            Q3.z r3 = r1.f14554f
            long r4 = r2.c()
            r3.f5280a = r4
        L_0x0244:
            com.google.android.gms.internal.ads.lB r2 = r1.f14550b
            r2.h()     // Catch:{ IOException -> 0x0249 }
        L_0x0249:
            throw r0
        L_0x024a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1246iG.a():void");
    }

    public final Dw b(long j5) {
        Map map = Collections.EMPTY_MAP;
        Map map2 = C1376lG.f15012e0;
        Uri uri = this.f14549a;
        if (uri != null) {
            return new Dw(uri, map2, j5, -1, 6);
        }
        throw new IllegalStateException("The uri must be set.");
    }
}
