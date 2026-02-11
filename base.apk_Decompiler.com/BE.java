package com.google.android.gms.internal.ads;

public final class BE {

    /* renamed from: a  reason: collision with root package name */
    public final String f8967a;

    /* renamed from: b  reason: collision with root package name */
    public int f8968b;

    /* renamed from: c  reason: collision with root package name */
    public long f8969c;

    /* renamed from: d  reason: collision with root package name */
    public final WF f8970d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f8971e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f8972f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ CE f8973g;

    public BE(CE ce, String str, int i6, WF wf) {
        this.f8973g = ce;
        this.f8967a = str;
        this.f8968b = i6;
        this.f8969c = wf == null ? -1 : wf.f12530d;
        if (wf != null && wf.b()) {
            this.f8970d = wf;
        }
    }

    public final boolean a(C1813vE vEVar) {
        WF wf = vEVar.f17192d;
        if (wf != null) {
            long j = this.f8969c;
            if (j == -1) {
                return false;
            }
            if (wf.f12530d > j) {
                return true;
            }
            WF wf2 = this.f8970d;
            if (wf2 == null) {
                return false;
            }
            C1597qa qaVar = vEVar.f17190b;
            int a6 = qaVar.a(wf.f12527a);
            int a7 = qaVar.a(wf2.f12527a);
            if (wf.f12530d < wf2.f12530d || a6 < a7) {
                return false;
            }
            if (a6 > a7) {
                return true;
            }
            boolean b6 = wf.b();
            int i6 = wf2.f12528b;
            if (b6) {
                int i7 = wf.f12528b;
                if (i7 > i6) {
                    return true;
                }
                if (i7 != i6 || wf.f12529c <= wf2.f12529c) {
                    return false;
                }
                return true;
            }
            int i8 = wf.f12531e;
            if (i8 == -1 || i8 > i6) {
                return true;
            }
            return false;
        } else if (this.f8968b != vEVar.f17191c) {
            return true;
        } else {
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000e, code lost:
        if (r0 < r9.c()) goto L_0x003a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(com.google.android.gms.internal.ads.C1597qa r8, com.google.android.gms.internal.ads.C1597qa r9) {
        /*
            r7 = this;
            int r0 = r7.f8968b
            int r1 = r8.c()
            r2 = 0
            r3 = -1
            if (r0 < r1) goto L_0x0013
            int r8 = r9.c()
            if (r0 >= r8) goto L_0x0011
            goto L_0x003a
        L_0x0011:
            r0 = r3
            goto L_0x003a
        L_0x0013:
            com.google.android.gms.internal.ads.CE r1 = r7.f8973g
            com.google.android.gms.internal.ads.fa r4 = r1.f9102a
            r5 = 0
            r8.e(r0, r4, r5)
            com.google.android.gms.internal.ads.fa r0 = r1.f9102a
            int r4 = r0.f14151k
        L_0x0020:
            int r5 = r0.f14152l
            if (r4 > r5) goto L_0x0011
            java.lang.Object r5 = r8.f(r4)
            int r5 = r9.a(r5)
            if (r5 == r3) goto L_0x0037
            com.google.android.gms.internal.ads.Q9 r8 = r1.f9103b
            com.google.android.gms.internal.ads.Q9 r8 = r9.d(r5, r8, r2)
            int r0 = r8.f11488c
            goto L_0x003a
        L_0x0037:
            int r4 = r4 + 1
            goto L_0x0020
        L_0x003a:
            r7.f8968b = r0
            if (r0 != r3) goto L_0x003f
            goto L_0x004e
        L_0x003f:
            com.google.android.gms.internal.ads.WF r8 = r7.f8970d
            if (r8 != 0) goto L_0x0044
            goto L_0x004c
        L_0x0044:
            java.lang.Object r8 = r8.f12527a
            int r8 = r9.a(r8)
            if (r8 == r3) goto L_0x004e
        L_0x004c:
            r8 = 1
            return r8
        L_0x004e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.BE.b(com.google.android.gms.internal.ads.qa, com.google.android.gms.internal.ads.qa):boolean");
    }
}
