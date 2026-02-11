package B2;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class Y0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f893r = 3;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f894s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f895t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ boolean f896u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f897v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Object f898w;

    public Y0(C0024d1 d1Var, boolean z3, Uri uri, String str, String str2) {
        this.f896u = z3;
        this.f897v = uri;
        this.f894s = str;
        this.f895t = str2;
        Objects.requireNonNull(d1Var);
        this.f898w = d1Var;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: B2.w} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x014d A[Catch:{ RuntimeException -> 0x00e1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0156 A[Catch:{ RuntimeException -> 0x00e1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0158 A[Catch:{ RuntimeException -> 0x00e1 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r19 = this;
            r1 = r19
            int r0 = r1.f893r
            switch(r0) {
                case 0: goto L_0x022b;
                case 1: goto L_0x01fa;
                case 2: goto L_0x0054;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f898w
            B2.C1 r0 = (B2.C1) r0
            B2.K r2 = r0.f589v
            java.lang.Object r3 = r0.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            java.lang.String r4 = "Failed to send default event parameters to service"
            if (r2 != 0) goto L_0x0020
            B2.Z r0 = r3.f1414w
            B2.C0088z0.l(r0)
            B2.X r0 = r0.f910x
            r0.f(r4)
            goto L_0x0053
        L_0x0020:
            B2.h r5 = r3.f1412u
            B2.G r6 = B2.H.f702c1
            r7 = 0
            boolean r5 = r5.B(r7, r6)
            java.lang.Object r6 = r1.f897v
            B2.h2 r6 = (B2.h2) r6
            if (r5 == 0) goto L_0x003d
            boolean r3 = r1.f896u
            if (r3 == 0) goto L_0x0034
            goto L_0x0039
        L_0x0034:
            java.lang.Object r3 = r1.f894s
            r7 = r3
            B2.w r7 = (B2.C0078w) r7
        L_0x0039:
            r0.J(r2, r7, r6)
            goto L_0x0053
        L_0x003d:
            java.lang.Object r5 = r1.f895t     // Catch:{ RemoteException -> 0x0048 }
            android.os.Bundle r5 = (android.os.Bundle) r5     // Catch:{ RemoteException -> 0x0048 }
            r2.E3(r6, r5)     // Catch:{ RemoteException -> 0x0048 }
            r0.E()     // Catch:{ RemoteException -> 0x0048 }
            goto L_0x0053
        L_0x0048:
            r0 = move-exception
            B2.Z r2 = r3.f1414w
            B2.C0088z0.l(r2)
            B2.X r2 = r2.f910x
            r2.g(r4, r0)
        L_0x0053:
            return
        L_0x0054:
            java.lang.String r0 = "gclid="
            java.lang.Object r2 = r1.f898w
            B2.d1 r2 = (B2.C0024d1) r2
            java.lang.Object r3 = r2.f1018s
            r4 = r3
            B2.g1 r4 = (B2.C0033g1) r4
            r4.r()
            java.lang.Object r3 = r4.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            java.lang.Object r5 = r1.f895t
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r1.f897v
            android.net.Uri r5 = (android.net.Uri) r5
            B2.f2 r6 = r3.f1417z     // Catch:{ RuntimeException -> 0x01e0 }
            B2.Z r8 = r3.f1414w
            B2.C0088z0.j(r6)     // Catch:{ RuntimeException -> 0x01e0 }
            java.lang.String r9 = "https://google.com/search?"
            boolean r10 = android.text.TextUtils.isEmpty(r7)     // Catch:{ RuntimeException -> 0x01dc }
            java.lang.String r11 = "_cis"
            java.lang.String r12 = "Activity created with data 'referrer' without required params"
            java.lang.String r13 = "utm_medium"
            java.lang.String r14 = "utm_source"
            java.lang.String r15 = "utm_campaign"
            r16 = r10
            java.lang.String r10 = "gclid"
            if (r16 == 0) goto L_0x0090
            r16 = r2
        L_0x008e:
            r2 = 0
            goto L_0x00fb
        L_0x0090:
            boolean r16 = r7.contains(r10)     // Catch:{ RuntimeException -> 0x01dc }
            if (r16 != 0) goto L_0x00e6
            r16 = r2
            java.lang.String r2 = "gbraid"
            boolean r2 = r7.contains(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            boolean r2 = r7.contains(r15)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            boolean r2 = r7.contains(r14)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            boolean r2 = r7.contains(r13)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            java.lang.String r2 = "utm_id"
            boolean r2 = r7.contains(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            java.lang.String r2 = "dclid"
            boolean r2 = r7.contains(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            java.lang.String r2 = "srsltid"
            boolean r2 = r7.contains(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            java.lang.String r2 = "sfmc_id"
            boolean r2 = r7.contains(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 != 0) goto L_0x00e8
            java.lang.Object r2 = r6.f768s     // Catch:{ RuntimeException -> 0x00e1 }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ RuntimeException -> 0x00e1 }
            B2.Z r2 = r2.f1414w     // Catch:{ RuntimeException -> 0x00e1 }
            B2.C0088z0.l(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            B2.X r2 = r2.E     // Catch:{ RuntimeException -> 0x00e1 }
            r2.f(r12)     // Catch:{ RuntimeException -> 0x00e1 }
            goto L_0x008e
        L_0x00e1:
            r0 = move-exception
        L_0x00e2:
            r2 = r16
            goto L_0x01e5
        L_0x00e6:
            r16 = r2
        L_0x00e8:
            java.lang.String r2 = r9.concat(r7)     // Catch:{ RuntimeException -> 0x00e1 }
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            android.os.Bundle r2 = r6.p0(r2)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r2 == 0) goto L_0x00fb
            java.lang.String r6 = "referrer"
            r2.putString(r11, r6)     // Catch:{ RuntimeException -> 0x00e1 }
        L_0x00fb:
            java.lang.Object r6 = r1.f894s
            java.lang.String r6 = (java.lang.String) r6
            boolean r9 = r1.f896u
            r17 = r9
            java.lang.String r9 = "_cmp"
            B2.x0 r1 = r4.f1100J
            if (r17 == 0) goto L_0x014d
            r17 = r12
            B2.f2 r12 = r3.f1417z     // Catch:{ RuntimeException -> 0x00e1 }
            B2.C0088z0.j(r12)     // Catch:{ RuntimeException -> 0x00e1 }
            android.os.Bundle r5 = r12.p0(r5)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r5 == 0) goto L_0x014a
            java.lang.String r12 = "intent"
            r5.putString(r11, r12)     // Catch:{ RuntimeException -> 0x00e1 }
            boolean r11 = r5.containsKey(r10)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r11 != 0) goto L_0x0141
            if (r2 == 0) goto L_0x0141
            boolean r11 = r2.containsKey(r10)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r11 == 0) goto L_0x0141
            java.lang.String r11 = "_cer"
            java.lang.String r12 = r2.getString(r10)     // Catch:{ RuntimeException -> 0x00e1 }
            r18 = r13
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x00e1 }
            r13.<init>(r0)     // Catch:{ RuntimeException -> 0x00e1 }
            r13.append(r12)     // Catch:{ RuntimeException -> 0x00e1 }
            java.lang.String r0 = r13.toString()     // Catch:{ RuntimeException -> 0x00e1 }
            r5.putString(r11, r0)     // Catch:{ RuntimeException -> 0x00e1 }
            goto L_0x0143
        L_0x0141:
            r18 = r13
        L_0x0143:
            r4.y(r6, r9, r5)     // Catch:{ RuntimeException -> 0x00e1 }
            r1.a(r5, r6)     // Catch:{ RuntimeException -> 0x00e1 }
            goto L_0x0150
        L_0x014a:
            r18 = r13
            goto L_0x0150
        L_0x014d:
            r17 = r12
            goto L_0x014a
        L_0x0150:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r0 == 0) goto L_0x0158
            goto L_0x01f9
        L_0x0158:
            B2.C0088z0.l(r8)     // Catch:{ RuntimeException -> 0x00e1 }
            B2.X r0 = r8.E
            java.lang.String r5 = "Activity created with referrer"
            r0.g(r5, r7)     // Catch:{ RuntimeException -> 0x00e1 }
            B2.h r5 = r3.f1412u     // Catch:{ RuntimeException -> 0x00e1 }
            B2.G r11 = B2.H.f659G0     // Catch:{ RuntimeException -> 0x00e1 }
            r12 = 0
            boolean r5 = r5.B(r12, r11)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r5 == 0) goto L_0x0191
            if (r2 == 0) goto L_0x0176
            r4.y(r6, r9, r2)     // Catch:{ RuntimeException -> 0x00e1 }
            r1.a(r2, r6)     // Catch:{ RuntimeException -> 0x00e1 }
            goto L_0x017e
        L_0x0176:
            B2.C0088z0.l(r8)     // Catch:{ RuntimeException -> 0x00e1 }
            java.lang.String r1 = "Referrer does not contain valid parameters"
            r0.g(r1, r7)     // Catch:{ RuntimeException -> 0x00e1 }
        L_0x017e:
            m2.a r0 = r3.f1392B     // Catch:{ RuntimeException -> 0x00e1 }
            r0.getClass()     // Catch:{ RuntimeException -> 0x00e1 }
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ RuntimeException -> 0x00e1 }
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_ldl"
            r8 = 1
            r7 = r12
            r4.B(r5, r6, r7, r8, r9)     // Catch:{ RuntimeException -> 0x00e1 }
            goto L_0x01f9
        L_0x0191:
            boolean r1 = r7.contains(r10)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r1 == 0) goto L_0x01d3
            boolean r1 = r7.contains(r15)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r1 != 0) goto L_0x01bb
            boolean r1 = r7.contains(r14)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r1 != 0) goto L_0x01bb
            r1 = r18
            boolean r1 = r7.contains(r1)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r1 != 0) goto L_0x01bb
            java.lang.String r1 = "utm_term"
            boolean r1 = r7.contains(r1)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r1 != 0) goto L_0x01bb
            java.lang.String r1 = "utm_content"
            boolean r1 = r7.contains(r1)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r1 == 0) goto L_0x01d3
        L_0x01bb:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch:{ RuntimeException -> 0x00e1 }
            if (r0 != 0) goto L_0x01f9
            m2.a r0 = r3.f1392B     // Catch:{ RuntimeException -> 0x00e1 }
            r0.getClass()     // Catch:{ RuntimeException -> 0x00e1 }
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ RuntimeException -> 0x00e1 }
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_ldl"
            r8 = 1
            r4.B(r5, r6, r7, r8, r9)     // Catch:{ RuntimeException -> 0x00e1 }
            goto L_0x01f9
        L_0x01d3:
            B2.C0088z0.l(r8)     // Catch:{ RuntimeException -> 0x00e1 }
            r1 = r17
            r0.f(r1)     // Catch:{ RuntimeException -> 0x00e1 }
            goto L_0x01f9
        L_0x01dc:
            r0 = move-exception
            r16 = r2
            goto L_0x01e5
        L_0x01e0:
            r0 = move-exception
            r16 = r2
            goto L_0x00e2
        L_0x01e5:
            java.lang.Object r1 = r2.f1018s
            B2.g1 r1 = (B2.C0033g1) r1
            java.lang.Object r1 = r1.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.Z r1 = r1.f1414w
            B2.C0088z0.l(r1)
            java.lang.String r2 = "Throwable caught in handleReferrerForOnActivityCreated"
            B2.X r1 = r1.f910x
            r1.g(r2, r0)
        L_0x01f9:
            return
        L_0x01fa:
            java.lang.Object r0 = r1.f898w
            B2.g1 r0 = (B2.C0033g1) r0
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.C1 r3 = r0.o()
            r3.r()
            r3.s()
            r0 = 0
            B2.h2 r7 = r3.H(r0)
            B2.t1 r2 = new B2.t1
            java.lang.Object r0 = r1.f897v
            r4 = r0
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4
            java.lang.Object r0 = r1.f895t
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            boolean r8 = r1.f896u
            java.lang.Object r0 = r1.f894s
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            r2.<init>((B2.C1) r3, (java.util.concurrent.atomic.AtomicReference) r4, (java.lang.String) r5, (java.lang.String) r6, (B2.h2) r7, (boolean) r8)
            r3.F(r2)
            return
        L_0x022b:
            java.lang.Object r0 = r1.f898w
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            B2.z0 r0 = r0.f18647r
            B2.C1 r3 = r0.o()
            r3.r()
            r3.s()
            r0 = 0
            B2.h2 r6 = r3.H(r0)
            B2.t1 r2 = new B2.t1
            boolean r7 = r1.f896u
            java.lang.Object r0 = r1.f897v
            r8 = r0
            com.google.android.gms.internal.measurement.L r8 = (com.google.android.gms.internal.measurement.L) r8
            java.lang.Object r0 = r1.f894s
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r1.f895t
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            r2.<init>((B2.C1) r3, (java.lang.String) r4, (java.lang.String) r5, (B2.h2) r6, (boolean) r7, (com.google.android.gms.internal.measurement.L) r8)
            r3.F(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Y0.run():void");
    }

    public Y0(C0033g1 g1Var, AtomicReference atomicReference, String str, String str2, boolean z3) {
        this.f897v = atomicReference;
        this.f894s = str;
        this.f895t = str2;
        this.f896u = z3;
        Objects.requireNonNull(g1Var);
        this.f898w = g1Var;
    }

    public Y0(C1 c12, h2 h2Var, boolean z3, C0078w wVar, Bundle bundle) {
        this.f897v = h2Var;
        this.f896u = z3;
        this.f894s = wVar;
        this.f895t = bundle;
        Objects.requireNonNull(c12);
        this.f898w = c12;
    }

    public Y0(AppMeasurementDynamiteService appMeasurementDynamiteService, L l5, String str, String str2, boolean z3) {
        this.f897v = l5;
        this.f894s = str;
        this.f895t = str2;
        this.f896u = z3;
        this.f898w = appMeasurementDynamiteService;
    }
}
