package o4;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import c5.C0686c;
import f3.C2274g;
import java.util.ArrayList;
import java.util.Iterator;
import n5.h;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;

/* renamed from: o4.b0  reason: case insensitive filesystem */
public final class C2535b0 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public boolean f21004a;

    /* renamed from: b  reason: collision with root package name */
    public long f21005b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f21006c = new ArrayList();

    public C2535b0(Looper looper) {
        super(looper);
    }

    public final void a() {
        Log.d("SessionLifecycleService", "Broadcasting new session");
        Class<C2557t> cls = C2557t.class;
        C2522P p6 = (C2522P) ((C2546i) ((C2557t) C2274g.e().c(cls))).f21057k.get();
        C2519M m6 = ((C2526U) ((C2546i) ((C2557t) C2274g.e().c(cls))).f21059m.get()).f20979e;
        if (m6 != null) {
            C2525T t4 = (C2525T) p6;
            t4.getClass();
            C2931v.p(C2931v.b(t4.f20974e), (C2928s) null, (C2930u) null, new C2523Q(t4, m6, (C0686c) null), 3);
            Iterator it = new ArrayList(this.f21006c).iterator();
            while (it.hasNext()) {
                Messenger messenger = (Messenger) it.next();
                h.d("it", messenger);
                b(messenger);
            }
            return;
        }
        h.i("currentSession");
        throw null;
    }

    public final void b(Messenger messenger) {
        try {
            String str = null;
            Class<C2557t> cls = C2557t.class;
            if (this.f21004a) {
                C2519M m6 = ((C2526U) ((C2546i) ((C2557t) C2274g.e().c(cls))).f21059m.get()).f20979e;
                if (m6 != null) {
                    d(messenger, m6.f20947a);
                } else {
                    h.i("currentSession");
                    throw null;
                }
            } else {
                C2561x xVar = (C2561x) ((C2517K) ((C2546i) ((C2557t) C2274g.e().c(cls))).j.get()).f20942c.get();
                if (xVar != null) {
                    str = xVar.f21090a;
                }
                Log.d("SessionLifecycleService", "App has not yet foregrounded. Using previously stored session.");
                if (str != null) {
                    d(messenger, str);
                }
            }
        } catch (IllegalStateException e4) {
            Log.w("SessionLifecycleService", "Failed to send session to client.", e4);
        }
    }

    public final void c() {
        String a6;
        Class<C2557t> cls = C2557t.class;
        try {
            C2526U u6 = (C2526U) ((C2546i) ((C2557t) C2274g.e().c(cls))).f21059m.get();
            int i6 = u6.f20978d + 1;
            u6.f20978d = i6;
            if (i6 == 0) {
                a6 = u6.f20977c;
            } else {
                a6 = u6.a();
            }
            String str = a6;
            int i7 = u6.f20978d;
            u6.f20975a.getClass();
            u6.f20979e = new C2519M(i7, System.currentTimeMillis() * 1000, str, u6.f20977c);
            Log.d("SessionLifecycleService", "Generated new session.");
            a();
            C2517K k5 = (C2517K) ((C2546i) ((C2557t) C2274g.e().c(cls))).j.get();
            C2519M m6 = ((C2526U) ((C2546i) ((C2557t) C2274g.e().c(cls))).f21059m.get()).f20979e;
            if (m6 != null) {
                String str2 = m6.f20947a;
                k5.getClass();
                h.e("sessionId", str2);
                C2931v.p(C2931v.b(k5.f20940a), (C2928s) null, (C2930u) null, new C2516J(k5, str2, (C0686c) null), 3);
                return;
            }
            h.i("currentSession");
            throw null;
        } catch (IllegalStateException e4) {
            Log.w("SessionLifecycleService", "Failed to generate new session.", e4);
        }
    }

    public final void d(Messenger messenger, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("SessionUpdateExtra", str);
            Message obtain = Message.obtain((Handler) null, 3, 0, 0);
            obtain.setData(bundle);
            messenger.send(obtain);
        } catch (DeadObjectException unused) {
            Log.d("SessionLifecycleService", "Removing dead client from list: " + messenger);
            this.f21006c.remove(messenger);
        } catch (Exception e4) {
            Log.w("SessionLifecycleService", "Unable to push new session to " + messenger + '.', e4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x010a, code lost:
        if (w5.C2843a.c(r8) == false) goto L_0x012e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0121, code lost:
        if (w5.C2843a.c(r8) == false) goto L_0x012e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r11) {
        /*
            r10 = this;
            java.lang.String r0 = "msg"
            n5.h.e(r0, r11)
            long r0 = r10.f21005b
            long r2 = r11.getWhen()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 46
            java.lang.String r2 = "SessionLifecycleService"
            if (r0 <= 0) goto L_0x0036
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Ignoring old message from "
            r0.<init>(r3)
            long r3 = r11.getWhen()
            r0.append(r3)
            java.lang.String r11 = " which is older than "
            r0.append(r11)
            long r3 = r10.f21005b
            r0.append(r3)
            r0.append(r1)
            java.lang.String r11 = r0.toString()
            android.util.Log.d(r2, r11)
            return
        L_0x0036:
            int r0 = r11.what
            r3 = 1
            if (r0 == r3) goto L_0x00af
            r1 = 2
            if (r0 == r1) goto L_0x0093
            r1 = 4
            if (r0 == r1) goto L_0x0056
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Received unexpected event from the SessionLifecycleClient: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r2, r0)
            super.handleMessage(r11)
            return
        L_0x0056:
            java.util.ArrayList r0 = r10.f21006c
            android.os.Messenger r1 = r11.replyTo
            r0.add(r1)
            android.os.Messenger r1 = r11.replyTo
            java.lang.String r3 = "msg.replyTo"
            n5.h.d(r3, r1)
            r10.b(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Client "
            r1.<init>(r3)
            android.os.Messenger r3 = r11.replyTo
            r1.append(r3)
            java.lang.String r3 = " bound at "
            r1.append(r3)
            long r3 = r11.getWhen()
            r1.append(r3)
            java.lang.String r11 = ". Clients: "
            r1.append(r11)
            int r11 = r0.size()
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            android.util.Log.d(r2, r11)
            return
        L_0x0093:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Activity backgrounding at "
            r0.<init>(r1)
            long r3 = r11.getWhen()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r2, r0)
            long r0 = r11.getWhen()
            r10.f21005b = r0
            return
        L_0x00af:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Activity foregrounding at "
            r0.<init>(r4)
            long r4 = r11.getWhen()
            r0.append(r4)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r2, r0)
            boolean r0 = r10.f21004a
            if (r0 != 0) goto L_0x00d7
            java.lang.String r0 = "Cold start detected."
            android.util.Log.d(r2, r0)
            r10.f21004a = r3
            r10.c()
            goto L_0x014d
        L_0x00d7:
            long r0 = r11.getWhen()
            long r4 = r10.f21005b
            long r0 = r0 - r4
            f3.g r4 = f3.C2274g.e()
            java.lang.Class<o4.t> r5 = o4.C2557t.class
            java.lang.Object r4 = r4.c(r5)
            o4.t r4 = (o4.C2557t) r4
            o4.i r4 = (o4.C2546i) r4
            X4.a r4 = r4.f21055h
            java.lang.Object r4 = r4.get()
            s4.j r4 = (s4.j) r4
            s4.o r5 = r4.f21400a
            w5.a r5 = r5.c()
            r6 = 0
            if (r5 == 0) goto L_0x010d
            int r8 = w5.C2843a.f22369u
            long r8 = r5.f22370r
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x010d
            boolean r5 = w5.C2843a.c(r8)
            if (r5 != 0) goto L_0x010d
            goto L_0x012e
        L_0x010d:
            s4.o r4 = r4.f21401b
            w5.a r4 = r4.c()
            if (r4 == 0) goto L_0x0124
            int r5 = w5.C2843a.f22369u
            long r8 = r4.f22370r
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x0124
            boolean r4 = w5.C2843a.c(r8)
            if (r4 != 0) goto L_0x0124
            goto L_0x012e
        L_0x0124:
            int r4 = w5.C2843a.f22369u
            r4 = 30
            w5.c r5 = w5.c.MINUTES
            long r8 = W5.b.A(r4, r5)
        L_0x012e:
            int r4 = (int) r8
            r4 = r4 & r3
            if (r4 != r3) goto L_0x013b
            boolean r4 = w5.C2843a.c(r8)
            if (r4 != 0) goto L_0x013b
            long r3 = r8 >> r3
            goto L_0x0141
        L_0x013b:
            w5.c r3 = w5.c.MILLISECONDS
            long r3 = w5.C2843a.d(r8, r3)
        L_0x0141:
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x014d
            java.lang.String r0 = "Session too long in background. Creating new session."
            android.util.Log.d(r2, r0)
            r10.c()
        L_0x014d:
            long r0 = r11.getWhen()
            r10.f21005b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.C2535b0.handleMessage(android.os.Message):void");
    }
}
