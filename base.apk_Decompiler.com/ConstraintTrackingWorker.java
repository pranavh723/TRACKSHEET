package androidx.work.impl.workers;

import Y0.C0465h;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c5.C0686c;
import j1.C2368b;
import java.util.concurrent.Executor;
import n5.h;
import x5.C2931v;

public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* renamed from: x  reason: collision with root package name */
    public final WorkerParameters f8412x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        h.e("appContext", context);
        h.e("workerParameters", workerParameters);
        this.f8412x = workerParameters;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object c(androidx.work.impl.workers.ConstraintTrackingWorker r4, Y0.z r5, c1.m r6, g1.r r7, e5.C2250c r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof j1.C2369c
            if (r0 == 0) goto L_0x0016
            r0 = r8
            j1.c r0 = (j1.C2369c) r0
            int r1 = r0.f20184t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f20184t = r1
            goto L_0x001b
        L_0x0016:
            j1.c r0 = new j1.c
            r0.<init>(r4, r8)
        L_0x001b:
            java.lang.Object r4 = r0.f20182r
            d5.a r8 = d5.a.f19221r
            int r1 = r0.f20184t
            r2 = 1
            if (r1 == 0) goto L_0x0032
            if (r1 != r2) goto L_0x002a
            w4.C2801C.A(r4)
            goto L_0x0044
        L_0x002a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0032:
            w4.C2801C.A(r4)
            j1.e r4 = new j1.e
            r1 = 0
            r4.<init>(r5, r6, r7, r1)
            r0.f20184t = r2
            java.lang.Object r4 = x5.C2931v.f(r4, r0)
            if (r4 != r8) goto L_0x0044
            return r8
        L_0x0044:
            java.lang.String r5 = "coroutineScope(...)"
            n5.h.d(r5, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.c(androidx.work.impl.workers.ConstraintTrackingWorker, Y0.z, c1.m, g1.r, e5.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object d(androidx.work.impl.workers.ConstraintTrackingWorker r19, e5.C2250c r20) {
        /*
            r1 = r19
            r0 = r20
            androidx.work.WorkerParameters r2 = r1.f8412x
            boolean r3 = r0 instanceof j1.f
            if (r3 == 0) goto L_0x001a
            r3 = r0
            j1.f r3 = (j1.f) r3
            int r4 = r3.f20200u
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001a
            int r4 = r4 - r5
            r3.f20200u = r4
        L_0x0018:
            r6 = r3
            goto L_0x0020
        L_0x001a:
            j1.f r3 = new j1.f
            r3.<init>(r1, r0)
            goto L_0x0018
        L_0x0020:
            java.lang.Object r0 = r6.f20198s
            d5.a r7 = d5.a.f19221r
            int r3 = r6.f20200u
            r8 = 1
            if (r3 == 0) goto L_0x003d
            if (r3 != r8) goto L_0x0035
            Y0.z r2 = r6.f20197r
            w4.C2801C.A(r0)     // Catch:{ CancellationException -> 0x0032 }
            goto L_0x0156
        L_0x0032:
            r0 = move-exception
            goto L_0x015b
        L_0x0035:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003d:
            w4.C2801C.A(r0)
            Y0.k r0 = r1.getInputData()
            java.lang.String r3 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"
            java.lang.String r0 = r0.a(r3)
            java.lang.String r3 = "No worker to delegate to."
            if (r0 == 0) goto L_0x0054
            int r4 = r0.length()
            if (r4 != 0) goto L_0x0057
        L_0x0054:
            r9 = r3
            goto L_0x01ac
        L_0x0057:
            android.content.Context r4 = r1.getApplicationContext()
            Z0.v r4 = Z0.v.z(r4)
            androidx.work.impl.WorkDatabase r5 = r4.f7094c
            g1.w r5 = r5.w()
            java.util.UUID r9 = r1.getId()
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "toString(...)"
            n5.h.d(r10, r9)
            g1.r r5 = r5.e(r9)
            if (r5 != 0) goto L_0x007e
            Y0.v r0 = new Y0.v
            r0.<init>()
            return r0
        L_0x007e:
            r9 = r3
            c1.m r3 = new c1.m
            java.lang.String r10 = "getTrackers(...)"
            M1.n r11 = r4.j
            n5.h.d(r10, r11)
            r3.<init>(r11)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r10 = r3.f8515a
            java.util.Iterator r10 = r10.iterator()
        L_0x0096:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x00ad
            java.lang.Object r11 = r10.next()
            r13 = r11
            d1.e r13 = (d1.e) r13
            boolean r13 = r13.a(r5)
            if (r13 == 0) goto L_0x0096
            r12.add(r11)
            goto L_0x0096
        L_0x00ad:
            boolean r10 = r12.isEmpty()
            if (r10 != 0) goto L_0x00eb
            Y0.A r10 = Y0.A.e()
            java.lang.String r11 = c1.o.f8520a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Work "
            r13.<init>(r14)
            java.lang.String r14 = r5.f19569a
            r13.append(r14)
            java.lang.String r14 = " constrained by "
            r13.append(r14)
            Y0.i r14 = new Y0.i
            r15 = 1
            r14.<init>((int) r15)
            r16 = r14
            r14 = 0
            r15 = 0
            r17 = r13
            r13 = 0
            r18 = r17
            r17 = 31
            r8 = r18
            java.lang.String r13 = Z4.l.c0(r12, r13, r14, r15, r16, r17)
            r8.append(r13)
            java.lang.String r8 = r8.toString()
            r10.a(r11, r8)
        L_0x00eb:
            boolean r8 = r12.isEmpty()
            if (r8 != 0) goto L_0x0113
            java.lang.String r1 = j1.k.f20212a
            Y0.A r2 = Y0.A.e()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Constraints not met for delegate "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ". Requesting retry."
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.a(r1, r0)
            Y0.w r0 = new Y0.w
            r0.<init>()
            return r0
        L_0x0113:
            java.lang.String r8 = j1.k.f20212a
            Y0.A r10 = Y0.A.e()
            java.lang.String r11 = "Constraints met for delegate "
            java.lang.String r11 = r11.concat(r0)
            r10.a(r8, r11)
            Y0.T r8 = r1.getWorkerFactory()     // Catch:{ all -> 0x0198 }
            android.content.Context r10 = r1.getApplicationContext()     // Catch:{ all -> 0x0198 }
            java.lang.String r11 = "getApplicationContext(...)"
            n5.h.d(r11, r10)     // Catch:{ all -> 0x0198 }
            Y0.z r4 = r8.a(r10, r0, r2)     // Catch:{ all -> 0x0198 }
            com.google.android.gms.internal.ads.cd r0 = r2.f8390h
            java.lang.Object r0 = r0.f13674v
            B2.V0 r0 = (B2.V0) r0
            java.lang.String r2 = "getMainThreadExecutor(...)"
            n5.h.d(r2, r0)
            x5.q r8 = x5.C2931v.j(r0)     // Catch:{ CancellationException -> 0x0159 }
            j1.g r0 = new j1.g     // Catch:{ CancellationException -> 0x0159 }
            r2 = r4
            r4 = r5
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ CancellationException -> 0x0032 }
            r6.f20197r = r2     // Catch:{ CancellationException -> 0x0032 }
            r1 = 1
            r6.f20200u = r1     // Catch:{ CancellationException -> 0x0032 }
            java.lang.Object r0 = x5.C2931v.y(r8, r0, r6)     // Catch:{ CancellationException -> 0x0032 }
            if (r0 != r7) goto L_0x0156
            return r7
        L_0x0156:
            Y0.y r0 = (Y0.y) r0     // Catch:{ CancellationException -> 0x0032 }
            return r0
        L_0x0159:
            r0 = move-exception
            r2 = r4
        L_0x015b:
            boolean r1 = r19.isStopped()
            if (r1 != 0) goto L_0x0165
            boolean r1 = r0 instanceof j1.C2367a
            if (r1 == 0) goto L_0x0185
        L_0x0165:
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r1 >= r3) goto L_0x016e
            r1 = -512(0xfffffffffffffe00, float:NaN)
            goto L_0x0182
        L_0x016e:
            boolean r1 = r19.isStopped()
            if (r1 == 0) goto L_0x0179
            int r1 = r19.getStopReason()
            goto L_0x0182
        L_0x0179:
            boolean r1 = r0 instanceof j1.C2367a
            if (r1 == 0) goto L_0x0190
            r1 = r0
            j1.a r1 = (j1.C2367a) r1
            int r1 = r1.f20179r
        L_0x0182:
            r2.stop(r1)
        L_0x0185:
            boolean r1 = r0 instanceof j1.C2367a
            if (r1 == 0) goto L_0x018f
            Y0.w r0 = new Y0.w
            r0.<init>()
            goto L_0x01ab
        L_0x018f:
            throw r0
        L_0x0190:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unreachable"
            r0.<init>(r1)
            throw r0
        L_0x0198:
            java.lang.String r0 = j1.k.f20212a
            Y0.A r1 = Y0.A.e()
            r1.a(r0, r9)
            Y0.b r0 = r4.f7093b
            r0.getClass()
            Y0.v r0 = new Y0.v
            r0.<init>()
        L_0x01ab:
            return r0
        L_0x01ac:
            java.lang.String r0 = j1.k.f20212a
            Y0.A r1 = Y0.A.e()
            r1.c(r0, r9)
            Y0.v r0 = new Y0.v
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.d(androidx.work.impl.workers.ConstraintTrackingWorker, e5.c):java.lang.Object");
    }

    public final Object a(C0465h hVar) {
        Executor backgroundExecutor = getBackgroundExecutor();
        h.d("getBackgroundExecutor(...)", backgroundExecutor);
        return C2931v.y(C2931v.j(backgroundExecutor), new C2368b(this, (C0686c) null), hVar);
    }
}
