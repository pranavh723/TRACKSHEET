package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.e0  reason: case insensitive filesystem */
public final class C2039e0 extends C2069k0 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f18417v = 5;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Object f18418w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ Object f18419x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ Object f18420y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2039e0(C2084n0 n0Var, Activity activity, G g6) {
        super(n0Var.f18496r, true);
        this.f18419x = activity;
        this.f18420y = g6;
        this.f18418w = n0Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f5 A[Catch:{ Exception -> 0x00cf }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f7 A[Catch:{ Exception -> 0x00cf }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ff A[SYNTHETIC, Splitter:B:45:0x00ff] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0104 A[Catch:{ a -> 0x0102 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x011e A[Catch:{ Exception -> 0x00cf }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0126 A[Catch:{ Exception -> 0x00cf }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r17 = this;
            r1 = r17
            int r0 = r1.f18417v
            switch(r0) {
                case 0: goto L_0x00b2;
                case 1: goto L_0x008b;
                case 2: goto L_0x0074;
                case 3: goto L_0x005f;
                case 4: goto L_0x0024;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f18418w
            com.google.android.gms.internal.measurement.n0 r0 = (com.google.android.gms.internal.measurement.C2084n0) r0
            com.google.android.gms.internal.measurement.o0 r0 = r0.f18496r
            com.google.android.gms.internal.measurement.J r0 = r0.f18508g
            i2.y.h(r0)
            java.lang.Object r2 = r1.f18419x
            android.app.Activity r2 = (android.app.Activity) r2
            com.google.android.gms.internal.measurement.W r2 = com.google.android.gms.internal.measurement.W.b(r2)
            java.lang.Object r3 = r1.f18420y
            com.google.android.gms.internal.measurement.G r3 = (com.google.android.gms.internal.measurement.G) r3
            long r4 = r1.f18468s
            r0.onActivitySaveInstanceStateByScionActivityInfo(r2, r3, r4)
            return
        L_0x0024:
            java.lang.Object r0 = r1.f18420y
            android.os.Bundle r0 = (android.os.Bundle) r0
            if (r0 == 0) goto L_0x0045
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "com.google.app_measurement.screen_service"
            boolean r4 = r0.containsKey(r3)
            if (r4 == 0) goto L_0x0046
            java.lang.Object r0 = r0.get(r3)
            boolean r4 = r0 instanceof android.os.Bundle
            if (r4 == 0) goto L_0x0046
            android.os.Bundle r0 = (android.os.Bundle) r0
            r2.putBundle(r3, r0)
            goto L_0x0046
        L_0x0045:
            r2 = 0
        L_0x0046:
            java.lang.Object r0 = r1.f18418w
            com.google.android.gms.internal.measurement.n0 r0 = (com.google.android.gms.internal.measurement.C2084n0) r0
            com.google.android.gms.internal.measurement.o0 r0 = r0.f18496r
            com.google.android.gms.internal.measurement.J r0 = r0.f18508g
            i2.y.h(r0)
            java.lang.Object r3 = r1.f18419x
            android.app.Activity r3 = (android.app.Activity) r3
            long r4 = r1.f18468s
            com.google.android.gms.internal.measurement.W r3 = com.google.android.gms.internal.measurement.W.b(r3)
            r0.onActivityCreatedByScionActivityInfo(r3, r2, r4)
            return
        L_0x005f:
            java.lang.Object r0 = r1.f18418w
            com.google.android.gms.internal.measurement.o0 r0 = (com.google.android.gms.internal.measurement.C2089o0) r0
            com.google.android.gms.internal.measurement.J r0 = r0.f18508g
            i2.y.h(r0)
            java.lang.Object r2 = r1.f18419x
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.f18420y
            com.google.android.gms.internal.measurement.G r3 = (com.google.android.gms.internal.measurement.G) r3
            r0.getMaxUserProperties(r2, r3)
            return
        L_0x0074:
            java.lang.Object r0 = r1.f18418w
            com.google.android.gms.internal.measurement.o0 r0 = (com.google.android.gms.internal.measurement.C2089o0) r0
            com.google.android.gms.internal.measurement.J r0 = r0.f18508g
            i2.y.h(r0)
            java.lang.Object r2 = r1.f18420y
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.Object r3 = r1.f18419x
            com.google.android.gms.internal.measurement.G r3 = (com.google.android.gms.internal.measurement.G) r3
            long r4 = r1.f18467r
            r0.performAction(r2, r3, r4)
            return
        L_0x008b:
            java.lang.Object r0 = r1.f18418w
            com.google.android.gms.internal.measurement.o0 r0 = (com.google.android.gms.internal.measurement.C2089o0) r0
            com.google.android.gms.internal.measurement.J r2 = r0.f18508g
            i2.y.h(r2)
            java.lang.Object r0 = r1.f18420y
            java.lang.Exception r0 = (java.lang.Exception) r0
            java.lang.Object r3 = r1.f18419x
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            p2.b r5 = new p2.b
            r5.<init>(r0)
            p2.b r6 = new p2.b
            r0 = 0
            r6.<init>(r0)
            p2.b r7 = new p2.b
            r7.<init>(r0)
            r3 = 5
            r2.logHealthData(r3, r4, r5, r6, r7)
            return
        L_0x00b2:
            r2 = 0
            r3 = 1
            java.lang.Object r0 = r1.f18419x     // Catch:{ Exception -> 0x00cf }
            r4 = r0
            android.content.Context r4 = (android.content.Context) r4     // Catch:{ Exception -> 0x00cf }
            i2.y.h(r4)     // Catch:{ Exception -> 0x00cf }
            java.lang.String r0 = B2.Q0.a(r4)     // Catch:{ Exception -> 0x00cf }
            android.content.res.Resources r5 = r4.getResources()     // Catch:{ Exception -> 0x00cf }
            boolean r6 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x00cf }
            if (r6 == 0) goto L_0x00d2
            java.lang.String r0 = B2.Q0.a(r4)     // Catch:{ Exception -> 0x00cf }
            goto L_0x00d2
        L_0x00cf:
            r0 = move-exception
            goto L_0x0161
        L_0x00d2:
            java.lang.String r6 = "google_analytics_force_disable_updates"
            java.lang.String r7 = "bool"
            int r0 = r5.getIdentifier(r6, r7, r0)     // Catch:{ Exception -> 0x00cf }
            r6 = 0
            if (r0 != 0) goto L_0x00df
        L_0x00dd:
            r5 = r6
            goto L_0x00e8
        L_0x00df:
            boolean r0 = r5.getBoolean(r0)     // Catch:{ NotFoundException -> 0x00dd }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ NotFoundException -> 0x00dd }
            r5 = r0
        L_0x00e8:
            java.lang.Object r0 = r1.f18418w     // Catch:{ Exception -> 0x00cf }
            r7 = r0
            com.google.android.gms.internal.measurement.o0 r7 = (com.google.android.gms.internal.measurement.C2089o0) r7     // Catch:{ Exception -> 0x00cf }
            if (r5 == 0) goto L_0x00f5
            boolean r0 = r5.booleanValue()     // Catch:{ Exception -> 0x00cf }
            if (r0 != 0) goto L_0x00f7
        L_0x00f5:
            r0 = r3
            goto L_0x00f8
        L_0x00f7:
            r0 = r2
        L_0x00f8:
            r7.getClass()     // Catch:{ Exception -> 0x00cf }
            java.lang.String r8 = "com.google.android.gms.measurement.dynamite"
            if (r0 == 0) goto L_0x0104
            q2.g r0 = q2.C2599d.f21198d     // Catch:{ a -> 0x0102 }
            goto L_0x0106
        L_0x0102:
            r0 = move-exception
            goto L_0x0115
        L_0x0104:
            p1.c r0 = q2.C2599d.f21197c     // Catch:{ a -> 0x0102 }
        L_0x0106:
            q2.d r0 = q2.C2599d.c(r4, r0, r8)     // Catch:{ a -> 0x0102 }
            java.lang.String r9 = "com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"
            android.os.IBinder r0 = r0.b(r9)     // Catch:{ a -> 0x0102 }
            com.google.android.gms.internal.measurement.J r6 = com.google.android.gms.internal.measurement.I.asInterface(r0)     // Catch:{ a -> 0x0102 }
            goto L_0x0118
        L_0x0115:
            r7.d(r0, r3, r2)     // Catch:{ Exception -> 0x00cf }
        L_0x0118:
            r7.f18508g = r6     // Catch:{ Exception -> 0x00cf }
            com.google.android.gms.internal.measurement.J r0 = r7.f18508g     // Catch:{ Exception -> 0x00cf }
            if (r0 != 0) goto L_0x0126
            java.lang.String r0 = "FA"
            java.lang.String r4 = "Failed to connect to measurement client."
            android.util.Log.w(r0, r4)     // Catch:{ Exception -> 0x00cf }
            goto L_0x0168
        L_0x0126:
            int r0 = q2.C2599d.a(r4, r8)     // Catch:{ Exception -> 0x00cf }
            int r6 = q2.C2599d.d(r4, r8, r2)     // Catch:{ Exception -> 0x00cf }
            int r8 = java.lang.Math.max(r0, r6)     // Catch:{ Exception -> 0x00cf }
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00cf }
            boolean r5 = r9.equals(r5)     // Catch:{ Exception -> 0x00cf }
            if (r5 != 0) goto L_0x013c
            if (r6 >= r0) goto L_0x013e
        L_0x013c:
            r14 = r3
            goto L_0x013f
        L_0x013e:
            r14 = r2
        L_0x013f:
            com.google.android.gms.internal.measurement.U r9 = new com.google.android.gms.internal.measurement.U     // Catch:{ Exception -> 0x00cf }
            long r12 = (long) r8     // Catch:{ Exception -> 0x00cf }
            java.lang.Object r0 = r1.f18420y     // Catch:{ Exception -> 0x00cf }
            r15 = r0
            android.os.Bundle r15 = (android.os.Bundle) r15     // Catch:{ Exception -> 0x00cf }
            java.lang.String r16 = B2.Q0.a(r4)     // Catch:{ Exception -> 0x00cf }
            r10 = 130000(0x1fbd0, double:6.42285E-319)
            r9.<init>(r10, r12, r14, r15, r16)     // Catch:{ Exception -> 0x00cf }
            com.google.android.gms.internal.measurement.J r0 = r7.f18508g     // Catch:{ Exception -> 0x00cf }
            i2.y.h(r0)     // Catch:{ Exception -> 0x00cf }
            p2.b r5 = new p2.b     // Catch:{ Exception -> 0x00cf }
            r5.<init>(r4)     // Catch:{ Exception -> 0x00cf }
            long r6 = r1.f18467r     // Catch:{ Exception -> 0x00cf }
            r0.initialize(r5, r9, r6)     // Catch:{ Exception -> 0x00cf }
            goto L_0x0168
        L_0x0161:
            java.lang.Object r4 = r1.f18418w
            com.google.android.gms.internal.measurement.o0 r4 = (com.google.android.gms.internal.measurement.C2089o0) r4
            r4.d(r0, r3, r2)
        L_0x0168:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2039e0.a():void");
    }

    public void b() {
        switch (this.f18417v) {
            case 2:
                ((G) this.f18419x).l1((Bundle) null);
                return;
            case 3:
                ((G) this.f18420y).l1((Bundle) null);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2039e0(C2084n0 n0Var, Bundle bundle, Activity activity) {
        super(n0Var.f18496r, true);
        this.f18420y = bundle;
        this.f18419x = activity;
        this.f18418w = n0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2039e0(C2089o0 o0Var, Context context, Bundle bundle) {
        super(o0Var, true);
        this.f18419x = context;
        this.f18420y = bundle;
        Objects.requireNonNull(o0Var);
        this.f18418w = o0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2039e0(C2089o0 o0Var, Bundle bundle, G g6) {
        super(o0Var, true);
        this.f18420y = bundle;
        this.f18419x = g6;
        Objects.requireNonNull(o0Var);
        this.f18418w = o0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2039e0(C2089o0 o0Var, String str, G g6) {
        super(o0Var, true);
        this.f18419x = str;
        this.f18420y = g6;
        Objects.requireNonNull(o0Var);
        this.f18418w = o0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2039e0(C2089o0 o0Var, String str, Exception exc) {
        super(o0Var, false);
        this.f18419x = str;
        this.f18420y = exc;
        Objects.requireNonNull(o0Var);
        this.f18418w = o0Var;
    }
}
