package com.google.android.gms.internal.ads;

import Q1.j;
import S1.l;
import android.os.RemoteException;
import com.google.ads.mediation.e;
import i2.y;

/* renamed from: com.google.android.gms.internal.ads.l9  reason: case insensitive filesystem */
public final class C1369l9 extends E5 implements C0974c9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Kq f14985r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1369l9(Kq kq) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
        this.f14985r = kq;
    }

    public final void S1(W8 w8) {
        Sn sn;
        String str;
        Kq kq = this.f14985r;
        e eVar = (e) kq.f10598s;
        synchronized (kq) {
            sn = (Sn) kq.f10600u;
            if (sn == null) {
                sn = new Sn(w8);
                kq.f10600u = sn;
            }
        }
        Kq kq2 = (Kq) ((l) eVar.f8614t);
        kq2.getClass();
        y.d("#008 Must be called on the main UI thread.");
        try {
            str = ((W8) sn.f11889s).d();
        } catch (RemoteException e4) {
            j.g("", e4);
            str = null;
        }
        j.d("Adapter called onAdLoaded with template id ".concat(String.valueOf(str)));
        kq2.f10600u = sn;
        try {
            ((C0791Oa) kq2.f10598s).a();
        } catch (RemoteException e6) {
            j.k("#007 Could not call remote method.", e6);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r4, android.os.Parcel r5, android.os.Parcel r6) {
        /*
            r3 = this;
            r0 = 1
            if (r4 != r0) goto L_0x0029
            android.os.IBinder r4 = r5.readStrongBinder()
            if (r4 != 0) goto L_0x000b
            r4 = 0
            goto L_0x001f
        L_0x000b:
            java.lang.String r1 = "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd"
            android.os.IInterface r1 = r4.queryLocalInterface(r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.ads.W8
            if (r2 == 0) goto L_0x0019
            r4 = r1
            com.google.android.gms.internal.ads.W8 r4 = (com.google.android.gms.internal.ads.W8) r4
            goto L_0x001f
        L_0x0019:
            com.google.android.gms.internal.ads.V8 r1 = new com.google.android.gms.internal.ads.V8
            r1.<init>(r4)
            r4 = r1
        L_0x001f:
            com.google.android.gms.internal.ads.F5.b(r5)
            r3.S1(r4)
            r6.writeNoException()
            return r0
        L_0x0029:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1369l9.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
