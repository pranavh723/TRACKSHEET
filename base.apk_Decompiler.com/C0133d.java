package M1;

import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.internal.ads.C0742Ha;
import com.google.android.gms.internal.ads.H7;
import p2.C2574b;

/* renamed from: M1.d  reason: case insensitive filesystem */
public final class C0133d extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OutOfContextTestingActivity f2957b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0742Ha f2958c;

    public C0133d(OutOfContextTestingActivity outOfContextTestingActivity, C0742Ha ha) {
        this.f2957b = outOfContextTestingActivity;
        this.f2958c = ha;
    }

    public final /* bridge */ /* synthetic */ Object a() {
        C0153n.x(this.f2957b, "out_of_context_tester");
        return null;
    }

    public final Object b(T t4) {
        OutOfContextTestingActivity outOfContextTestingActivity = this.f2957b;
        C2574b bVar = new C2574b(outOfContextTestingActivity);
        H7.a(outOfContextTestingActivity);
        if (((Boolean) r.f3035d.f3038c.a(H7.f9)).booleanValue()) {
            return t4.Q1(bVar, this.f2958c, 250930000);
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c() {
        /*
            r7 = this;
            p2.b r0 = new p2.b
            com.google.android.gms.ads.OutOfContextTestingActivity r1 = r7.f2957b
            r0.<init>(r1)
            com.google.android.gms.internal.ads.H7.a(r1)
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r3 = 0
            if (r2 == 0) goto L_0x005d
            java.lang.String r2 = "com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl"
            q2.d r4 = Q1.j.b(r1)     // Catch:{ Exception -> 0x004d }
            android.os.IBinder r2 = r4.b(r2)     // Catch:{ Exception -> 0x004d }
            android.os.IBinder r2 = (android.os.IBinder) r2     // Catch:{ Exception -> 0x004d }
            if (r2 != 0) goto L_0x002d
            r5 = r3
            goto L_0x0040
        L_0x002d:
            java.lang.String r4 = "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator"
            android.os.IInterface r5 = r2.queryLocalInterface(r4)     // Catch:{ Exception -> 0x004d }
            boolean r6 = r5 instanceof M1.C0161r0     // Catch:{ Exception -> 0x004d }
            if (r6 == 0) goto L_0x003a
            M1.r0 r5 = (M1.C0161r0) r5     // Catch:{ Exception -> 0x004d }
            goto L_0x0040
        L_0x003a:
            M1.r0 r5 = new M1.r0     // Catch:{ Exception -> 0x004d }
            r6 = 0
            r5.<init>(r2, r4, r6)     // Catch:{ Exception -> 0x004d }
        L_0x0040:
            com.google.android.gms.internal.ads.Ha r2 = r7.f2958c     // Catch:{ k -> 0x004b, RemoteException -> 0x0049, NullPointerException -> 0x0047 }
            M1.q0 r0 = r5.F3(r0, r2)     // Catch:{ k -> 0x004b, RemoteException -> 0x0049, NullPointerException -> 0x0047 }
            return r0
        L_0x0047:
            r0 = move-exception
            goto L_0x0054
        L_0x0049:
            r0 = move-exception
            goto L_0x0054
        L_0x004b:
            r0 = move-exception
            goto L_0x0054
        L_0x004d:
            r0 = move-exception
            Q1.k r2 = new Q1.k     // Catch:{ k -> 0x004b, RemoteException -> 0x0049, NullPointerException -> 0x0047 }
            r2.<init>(r0)     // Catch:{ k -> 0x004b, RemoteException -> 0x0049, NullPointerException -> 0x0047 }
            throw r2     // Catch:{ k -> 0x004b, RemoteException -> 0x0049, NullPointerException -> 0x0047 }
        L_0x0054:
            com.google.android.gms.internal.ads.Zb r1 = com.google.android.gms.internal.ads.C0862Yb.a(r1)
            java.lang.String r2 = "ClientApiBroker.getOutOfContextTester"
            r1.b(r2, r0)
        L_0x005d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0133d.c():java.lang.Object");
    }
}
