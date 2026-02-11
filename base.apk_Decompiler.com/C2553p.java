package o4;

import Y4.l;
import c5.C0686c;
import c5.C0691h;
import e5.C2254g;
import m5.p;
import x5.C2929t;

/* renamed from: o4.p  reason: case insensitive filesystem */
public final class C2553p extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f21074r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2554q f21075s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0691h f21076t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2537c0 f21077u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2553p(C2554q qVar, C0691h hVar, C2537c0 c0Var, C0686c cVar) {
        super(2, cVar);
        this.f21075s = qVar;
        this.f21076t = hVar;
        this.f21077u = c0Var;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2553p(this.f21075s, this.f21076t, this.f21077u, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2553p) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: type inference failed for: r10v4, types: [java.lang.Object, com.google.android.gms.internal.measurement.D0] */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005e, code lost:
        if (r10.b(r9) == r0) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0060, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002b, code lost:
        if (r10 == r0) goto L_0x0060;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            d5.a r0 = d5.a.f19221r
            int r1 = r9.f21074r
            r2 = 1
            java.lang.String r3 = "FirebaseSessions"
            r4 = 2
            o4.q r5 = r9.f21075s
            if (r1 == 0) goto L_0x0020
            if (r1 == r2) goto L_0x001c
            if (r1 != r4) goto L_0x0014
            w4.C2801C.A(r10)
            goto L_0x0061
        L_0x0014:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x001c:
            w4.C2801C.A(r10)
            goto L_0x002e
        L_0x0020:
            w4.C2801C.A(r10)
            p4.c r10 = p4.C2588c.f21171a
            r9.f21074r = r2
            java.lang.Object r10 = r10.b(r9)
            if (r10 != r0) goto L_0x002e
            goto L_0x0060
        L_0x002e:
            java.util.Map r10 = (java.util.Map) r10
            java.util.Collection r10 = r10.values()
            if (r10 == 0) goto L_0x003e
            boolean r1 = r10.isEmpty()
            if (r1 == 0) goto L_0x003e
            goto L_0x0120
        L_0x003e:
            java.util.Iterator r10 = r10.iterator()
        L_0x0042:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L_0x0120
            java.lang.Object r1 = r10.next()
            u3.h r1 = (u3.C2693h) r1
            u3.u r1 = r1.f21741a
            boolean r1 = r1.g()
            if (r1 == 0) goto L_0x0042
            s4.j r10 = r5.f21079b
            r9.f21074r = r4
            java.lang.Object r10 = r10.b(r9)
            if (r10 != r0) goto L_0x0061
        L_0x0060:
            return r0
        L_0x0061:
            s4.j r10 = r5.f21079b
            s4.o r0 = r10.f21400a
            java.lang.Boolean r0 = r0.a()
            if (r0 == 0) goto L_0x0070
            boolean r10 = r0.booleanValue()
            goto L_0x007e
        L_0x0070:
            s4.o r10 = r10.f21401b
            java.lang.Boolean r10 = r10.a()
            if (r10 == 0) goto L_0x007d
            boolean r10 = r10.booleanValue()
            goto L_0x007e
        L_0x007d:
            r10 = r2
        L_0x007e:
            if (r10 != 0) goto L_0x0087
            java.lang.String r10 = "Sessions SDK disabled. Not listening to lifecycle events."
            android.util.Log.d(r3, r10)
            goto L_0x0125
        L_0x0087:
            com.google.android.gms.internal.measurement.D0 r10 = new com.google.android.gms.internal.measurement.D0
            c5.h r0 = r9.f21076t
            java.lang.String r1 = "backgroundDispatcher"
            n5.h.e(r1, r0)
            r10.<init>()
            r10.f18112r = r0
            java.util.concurrent.LinkedBlockingDeque r1 = new java.util.concurrent.LinkedBlockingDeque
            r3 = 20
            r1.<init>(r3)
            r10.f18114t = r1
            o4.a0 r1 = new o4.a0
            r3 = 0
            r1.<init>(r3, r10)
            r10.f18115u = r1
            o4.c0 r1 = r9.f21077u
            java.lang.String r3 = "sessionLifecycleServiceBinder"
            n5.h.e(r3, r1)
            android.os.Messenger r3 = new android.os.Messenger
            com.google.android.gms.internal.ads.mF r4 = new com.google.android.gms.internal.ads.mF
            r4.<init>(r0)
            r3.<init>(r4)
            java.lang.String r0 = "Session lifecycle service binding failed."
            java.lang.String r4 = "serviceConnection"
            java.lang.Object r6 = r10.f18115u
            o4.a0 r6 = (o4.C2533a0) r6
            n5.h.e(r4, r6)
            android.content.Intent r4 = new android.content.Intent
            android.content.Context r1 = r1.f21014a
            java.lang.Class<com.google.firebase.sessions.SessionLifecycleService> r7 = com.google.firebase.sessions.SessionLifecycleService.class
            r4.<init>(r1, r7)
            java.lang.String r7 = "LifecycleServiceBinder"
            java.lang.String r8 = "Binding service to application."
            android.util.Log.d(r7, r8)
            int r8 = android.os.Process.myPid()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r4.setAction(r8)
            java.lang.String r8 = "ClientCallbackMessenger"
            r4.putExtra(r8, r3)
            java.lang.String r3 = r1.getPackageName()
            r4.setPackage(r3)
            r3 = 65
            r8 = 0
            boolean r3 = r1.bindService(r4, r6, r3)     // Catch:{ SecurityException -> 0x00f1 }
            goto L_0x00f8
        L_0x00f1:
            r3 = move-exception
            java.lang.String r4 = "Failed to bind session lifecycle service to application."
            android.util.Log.w(r7, r4, r3)
            r3 = r8
        L_0x00f8:
            if (r3 != 0) goto L_0x0105
            r1.unbindService(r6)     // Catch:{ IllegalArgumentException -> 0x00fe }
            goto L_0x0102
        L_0x00fe:
            r1 = move-exception
            android.util.Log.w(r7, r0, r1)
        L_0x0102:
            android.util.Log.i(r7, r0)
        L_0x0105:
            o4.C2539d0.f21024t = r10
            boolean r0 = o4.C2539d0.f21023s
            if (r0 == 0) goto L_0x0110
            o4.C2539d0.f21023s = r8
            r10.f(r2)
        L_0x0110:
            o4.o r10 = new o4.o
            r10.<init>()
            f3.g r0 = r5.f21078a
            r0.a()
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.j
            r0.add(r10)
            goto L_0x0125
        L_0x0120:
            java.lang.String r10 = "No Sessions subscribers. Not listening to lifecycle events."
            android.util.Log.d(r3, r10)
        L_0x0125:
            Y4.l r10 = Y4.l.f6971a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.C2553p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
