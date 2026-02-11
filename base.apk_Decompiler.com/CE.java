package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Random;

public final class CE {

    /* renamed from: h  reason: collision with root package name */
    public static final Random f9101h = new Random();

    /* renamed from: a  reason: collision with root package name */
    public final C1115fa f9102a = new C1115fa();

    /* renamed from: b  reason: collision with root package name */
    public final Q9 f9103b = new Q9();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f9104c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public FE f9105d;

    /* renamed from: e  reason: collision with root package name */
    public C1597qa f9106e = C1597qa.f16093a;

    /* renamed from: f  reason: collision with root package name */
    public String f9107f;

    /* renamed from: g  reason: collision with root package name */
    public long f9108g = -1;

    public final synchronized String a(C1597qa qaVar, WF wf) {
        return c(qaVar.n(wf.f12527a, this.f9103b).f11488c, wf).f8967a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ec, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00ee, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0033 A[Catch:{ all -> 0x004c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(com.google.android.gms.internal.ads.C1813vE r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.FE r0 = r9.f9105d     // Catch:{ all -> 0x004c }
            if (r0 == 0) goto L_0x00ef
            com.google.android.gms.internal.ads.qa r0 = r10.f17190b     // Catch:{ all -> 0x004c }
            boolean r0 = r0.o()     // Catch:{ all -> 0x004c }
            if (r0 == 0) goto L_0x000f
            goto L_0x00ed
        L_0x000f:
            com.google.android.gms.internal.ads.WF r0 = r10.f17192d     // Catch:{ all -> 0x004c }
            if (r0 == 0) goto L_0x004f
            java.util.HashMap r1 = r9.f9104c     // Catch:{ all -> 0x004c }
            java.lang.String r2 = r9.f9107f     // Catch:{ all -> 0x004c }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.BE r1 = (com.google.android.gms.internal.ads.BE) r1     // Catch:{ all -> 0x004c }
            r2 = -1
            if (r1 == 0) goto L_0x0028
            long r4 = r1.f8969c     // Catch:{ all -> 0x004c }
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x0028
            goto L_0x002d
        L_0x0028:
            long r4 = r9.f9108g     // Catch:{ all -> 0x004c }
            r6 = 1
            long r4 = r4 + r6
        L_0x002d:
            long r0 = r0.f12530d     // Catch:{ all -> 0x004c }
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x00ed
            java.util.HashMap r0 = r9.f9104c     // Catch:{ all -> 0x004c }
            java.lang.String r1 = r9.f9107f     // Catch:{ all -> 0x004c }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.BE r0 = (com.google.android.gms.internal.ads.BE) r0     // Catch:{ all -> 0x004c }
            if (r0 == 0) goto L_0x004f
            long r4 = r0.f8969c     // Catch:{ all -> 0x004c }
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x004f
            int r0 = r0.f8968b     // Catch:{ all -> 0x004c }
            int r1 = r10.f17191c     // Catch:{ all -> 0x004c }
            if (r0 != r1) goto L_0x00ed
            goto L_0x004f
        L_0x004c:
            r10 = move-exception
            goto L_0x00f1
        L_0x004f:
            int r0 = r10.f17191c     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.WF r1 = r10.f17192d     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.BE r0 = r9.c(r0, r1)     // Catch:{ all -> 0x004c }
            java.lang.String r1 = r9.f9107f     // Catch:{ all -> 0x004c }
            if (r1 != 0) goto L_0x005f
            java.lang.String r1 = r0.f8967a     // Catch:{ all -> 0x004c }
            r9.f9107f = r1     // Catch:{ all -> 0x004c }
        L_0x005f:
            com.google.android.gms.internal.ads.WF r1 = r10.f17192d     // Catch:{ all -> 0x004c }
            r2 = 1
            if (r1 == 0) goto L_0x00a9
            boolean r3 = r1.b()     // Catch:{ all -> 0x004c }
            if (r3 == 0) goto L_0x00a9
            java.lang.Object r3 = r1.f12527a     // Catch:{ all -> 0x004c }
            long r4 = r1.f12530d     // Catch:{ all -> 0x004c }
            int r1 = r1.f12528b     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.WF r6 = new com.google.android.gms.internal.ads.WF     // Catch:{ all -> 0x004c }
            r6.<init>(r3, r4, r1)     // Catch:{ all -> 0x004c }
            int r1 = r10.f17191c     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.BE r1 = r9.c(r1, r6)     // Catch:{ all -> 0x004c }
            boolean r3 = r1.f8971e     // Catch:{ all -> 0x004c }
            if (r3 != 0) goto L_0x00a9
            r1.f8971e = r2     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.qa r1 = r10.f17190b     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.WF r3 = r10.f17192d     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.Q9 r4 = r9.f9103b     // Catch:{ all -> 0x004c }
            java.lang.Object r3 = r3.f12527a     // Catch:{ all -> 0x004c }
            r1.n(r3, r4)     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.Q9 r1 = r9.f9103b     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.WF r3 = r10.f17192d     // Catch:{ all -> 0x004c }
            int r3 = r3.f12528b     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.m6 r1 = r1.f11491f     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.a r1 = r1.a(r3)     // Catch:{ all -> 0x004c }
            r1.getClass()     // Catch:{ all -> 0x004c }
            r3 = 0
            long r5 = com.google.android.gms.internal.ads.So.w(r3)     // Catch:{ all -> 0x004c }
            long r7 = com.google.android.gms.internal.ads.So.w(r3)     // Catch:{ all -> 0x004c }
            long r5 = r5 + r7
            java.lang.Math.max(r3, r5)     // Catch:{ all -> 0x004c }
        L_0x00a9:
            boolean r1 = r0.f8971e     // Catch:{ all -> 0x004c }
            if (r1 != 0) goto L_0x00af
            r0.f8971e = r2     // Catch:{ all -> 0x004c }
        L_0x00af:
            java.lang.String r1 = r0.f8967a     // Catch:{ all -> 0x004c }
            java.lang.String r3 = r9.f9107f     // Catch:{ all -> 0x004c }
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x004c }
            if (r1 == 0) goto L_0x00ed
            boolean r1 = r0.f8972f     // Catch:{ all -> 0x004c }
            if (r1 != 0) goto L_0x00ed
            r0.f8972f = r2     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.FE r1 = r9.f9105d     // Catch:{ all -> 0x004c }
            java.lang.String r0 = r0.f8967a     // Catch:{ all -> 0x004c }
            r1.getClass()     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.WF r2 = r10.f17192d     // Catch:{ all -> 0x004c }
            if (r2 == 0) goto L_0x00d1
            boolean r2 = r2.b()     // Catch:{ all -> 0x004c }
            if (r2 == 0) goto L_0x00d1
            goto L_0x00eb
        L_0x00d1:
            r1.p()     // Catch:{ all -> 0x004c }
            r1.f9589A = r0     // Catch:{ all -> 0x004c }
            android.media.metrics.PlaybackMetrics$Builder r0 = com.google.android.gms.internal.ads.DE.c()     // Catch:{ all -> 0x004c }
            android.media.metrics.PlaybackMetrics$Builder r0 = r0.setPlayerName("AndroidXMedia3")     // Catch:{ all -> 0x004c }
            android.media.metrics.PlaybackMetrics$Builder r0 = r0.setPlayerVersion("1.6.0-beta01")     // Catch:{ all -> 0x004c }
            r1.f9590B = r0     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.qa r0 = r10.f17190b     // Catch:{ all -> 0x004c }
            com.google.android.gms.internal.ads.WF r10 = r10.f17192d     // Catch:{ all -> 0x004c }
            r1.e(r0, r10)     // Catch:{ all -> 0x004c }
        L_0x00eb:
            monitor-exit(r9)
            return
        L_0x00ed:
            monitor-exit(r9)
            return
        L_0x00ef:
            r10 = 0
            throw r10     // Catch:{ all -> 0x004c }
        L_0x00f1:
            monitor-exit(r9)     // Catch:{ all -> 0x004c }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.CE.b(com.google.android.gms.internal.ads.vE):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0042, code lost:
        if (r13 != -1) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.BE c(int r18, com.google.android.gms.internal.ads.WF r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.util.HashMap r3 = r0.f9104c
            java.util.Collection r4 = r3.values()
            java.util.Iterator r4 = r4.iterator()
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r7 = 0
        L_0x0016:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x009d
            java.lang.Object r8 = r4.next()
            com.google.android.gms.internal.ads.BE r8 = (com.google.android.gms.internal.ads.BE) r8
            long r9 = r8.f8969c
            r11 = -1
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L_0x0052
            int r9 = r8.f8968b
            if (r1 != r9) goto L_0x0052
            if (r2 == 0) goto L_0x0052
            com.google.android.gms.internal.ads.CE r9 = r8.f8973g
            java.util.HashMap r10 = r9.f9104c
            java.lang.String r13 = r9.f9107f
            java.lang.Object r10 = r10.get(r13)
            com.google.android.gms.internal.ads.BE r10 = (com.google.android.gms.internal.ads.BE) r10
            if (r10 == 0) goto L_0x0045
            long r13 = r10.f8969c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 == 0) goto L_0x0045
            goto L_0x004a
        L_0x0045:
            long r9 = r9.f9108g
            r13 = 1
            long r13 = r13 + r9
        L_0x004a:
            long r9 = r2.f12530d
            int r13 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r13 < 0) goto L_0x0052
            r8.f8969c = r9
        L_0x0052:
            com.google.android.gms.internal.ads.WF r9 = r8.f8970d
            if (r2 != 0) goto L_0x005c
            int r10 = r8.f8968b
            if (r1 != r10) goto L_0x0016
            r15 = r11
            goto L_0x0081
        L_0x005c:
            long r13 = r2.f12530d
            if (r9 != 0) goto L_0x006e
            boolean r10 = r2.b()
            if (r10 != 0) goto L_0x0016
            r15 = r11
            long r11 = r8.f8969c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 != 0) goto L_0x0016
            goto L_0x0081
        L_0x006e:
            r15 = r11
            long r10 = r9.f12530d
            int r10 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r10 != 0) goto L_0x0016
            int r10 = r2.f12528b
            int r11 = r9.f12528b
            if (r10 != r11) goto L_0x0016
            int r10 = r2.f12529c
            int r11 = r9.f12529c
            if (r10 != r11) goto L_0x0016
        L_0x0081:
            long r10 = r8.f8969c
            int r12 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r12 == 0) goto L_0x0099
            int r12 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r12 >= 0) goto L_0x008c
            goto L_0x0099
        L_0x008c:
            if (r12 != 0) goto L_0x0016
            int r10 = com.google.android.gms.internal.ads.So.f11890a
            com.google.android.gms.internal.ads.WF r10 = r7.f8970d
            if (r10 == 0) goto L_0x0016
            if (r9 == 0) goto L_0x0016
            r7 = r8
            goto L_0x0016
        L_0x0099:
            r7 = r8
            r5 = r10
            goto L_0x0016
        L_0x009d:
            if (r7 != 0) goto L_0x00b7
            r4 = 12
            byte[] r4 = new byte[r4]
            java.util.Random r5 = f9101h
            r5.nextBytes(r4)
            r5 = 10
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r5)
            com.google.android.gms.internal.ads.BE r5 = new com.google.android.gms.internal.ads.BE
            r5.<init>(r0, r4, r1, r2)
            r3.put(r4, r5)
            return r5
        L_0x00b7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.CE.c(int, com.google.android.gms.internal.ads.WF):com.google.android.gms.internal.ads.BE");
    }

    public final void d(BE be) {
        long j = be.f8969c;
        if (j != -1) {
            this.f9108g = j;
        }
        this.f9107f = null;
    }

    public final void e(C1813vE vEVar) {
        WF wf;
        boolean o6 = vEVar.f17190b.o();
        HashMap hashMap = this.f9104c;
        if (o6) {
            String str = this.f9107f;
            if (str != null) {
                BE be = (BE) hashMap.get(str);
                be.getClass();
                d(be);
                return;
            }
            return;
        }
        BE be2 = (BE) hashMap.get(this.f9107f);
        int i6 = vEVar.f17191c;
        WF wf2 = vEVar.f17192d;
        this.f9107f = c(i6, wf2).f8967a;
        b(vEVar);
        if (wf2 != null && wf2.b()) {
            long j = wf2.f12530d;
            if (be2 == null || be2.f8969c != j || (wf = be2.f8970d) == null || wf.f12528b != wf2.f12528b || wf.f12529c != wf2.f12529c) {
                c(i6, new WF(wf2.f12527a, j));
            }
        }
    }
}
