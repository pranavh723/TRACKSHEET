package M1;

import android.content.Context;
import com.google.android.gms.internal.ads.C0723Ec;
import com.google.android.gms.internal.ads.C0742Ha;
import p2.C2574b;

/* renamed from: M1.b  reason: case insensitive filesystem */
public final class C0129b extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f2928b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f2929c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0742Ha f2930d;

    public C0129b(Context context, String str, C0742Ha ha) {
        this.f2928b = context;
        this.f2929c = str;
        this.f2930d = ha;
    }

    public final Object a() {
        C0153n.x(this.f2928b, "rewarded");
        return new C0723Ec();
    }

    public final Object b(T t4) {
        return t4.e2(new C2574b(this.f2928b), this.f2929c, this.f2930d, 250930000);
    }

    /* JADX WARNING: type inference failed for: r6v2, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c() {
        /*
            r8 = this;
            java.lang.String r0 = r8.f2929c
            com.google.android.gms.internal.ads.Ha r1 = r8.f2930d
            p2.b r2 = new p2.b
            android.content.Context r3 = r8.f2928b
            r2.<init>(r3)
            r4 = 0
            java.lang.String r5 = "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl"
            q2.d r3 = Q1.j.b(r3)     // Catch:{ Exception -> 0x004d }
            android.os.IBinder r3 = r3.b(r5)     // Catch:{ Exception -> 0x004d }
            android.os.IBinder r3 = (android.os.IBinder) r3     // Catch:{ Exception -> 0x004d }
            if (r3 != 0) goto L_0x001c
            r6 = r4
            goto L_0x002f
        L_0x001c:
            java.lang.String r5 = "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator"
            android.os.IInterface r6 = r3.queryLocalInterface(r5)     // Catch:{ Exception -> 0x004d }
            boolean r7 = r6 instanceof com.google.android.gms.internal.ads.C0758Jc     // Catch:{ Exception -> 0x004d }
            if (r7 == 0) goto L_0x0029
            com.google.android.gms.internal.ads.Jc r6 = (com.google.android.gms.internal.ads.C0758Jc) r6     // Catch:{ Exception -> 0x004d }
            goto L_0x002f
        L_0x0029:
            com.google.android.gms.internal.ads.Jc r6 = new com.google.android.gms.internal.ads.Jc     // Catch:{ Exception -> 0x004d }
            r7 = 0
            r6.<init>(r3, r5, r7)     // Catch:{ Exception -> 0x004d }
        L_0x002f:
            android.os.IBinder r0 = r6.F3(r2, r0, r1)     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            if (r0 != 0) goto L_0x0036
            goto L_0x0059
        L_0x0036:
            java.lang.String r1 = "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd"
            android.os.IInterface r1 = r0.queryLocalInterface(r1)     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            boolean r2 = r1 instanceof com.google.android.gms.internal.ads.C0730Fc     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            if (r2 == 0) goto L_0x0047
            com.google.android.gms.internal.ads.Fc r1 = (com.google.android.gms.internal.ads.C0730Fc) r1     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            return r1
        L_0x0043:
            r0 = move-exception
            goto L_0x0054
        L_0x0045:
            r0 = move-exception
            goto L_0x0054
        L_0x0047:
            com.google.android.gms.internal.ads.Dc r1 = new com.google.android.gms.internal.ads.Dc     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            r1.<init>(r0)     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            return r1
        L_0x004d:
            r0 = move-exception
            Q1.k r1 = new Q1.k     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            r1.<init>(r0)     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
            throw r1     // Catch:{ k -> 0x0045, RemoteException -> 0x0043 }
        L_0x0054:
            java.lang.String r1 = "#007 Could not call remote method."
            Q1.j.k(r1, r0)
        L_0x0059:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0129b.c():java.lang.Object");
    }
}
