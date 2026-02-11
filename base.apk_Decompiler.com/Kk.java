package com.google.android.gms.internal.ads;

import Q1.j;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

public final class Kk {

    /* renamed from: a  reason: collision with root package name */
    public final Kq f10561a;

    /* renamed from: b  reason: collision with root package name */
    public final Jk f10562b;

    public Kk(Kq kq, Jk jk) {
        this.f10561a = kq;
        this.f10562b = jk;
    }

    public final C1422mb a(String str) {
        C0756Ja ja = (C0756Ja) ((AtomicReference) this.f10561a.f10600u).get();
        if (ja != null) {
            C1422mb C6 = ja.C(str);
            Jk jk = this.f10562b;
            synchronized (jk) {
                if (jk.f10439a.containsKey(str)) {
                    return C6;
                }
                try {
                    jk.f10439a.put(str, new Ik(str, C6.c(), C6.f(), true));
                    return C6;
                } catch (Throwable unused) {
                    return C6;
                }
            }
        } else {
            j.i("Unexpected call to adapter creator.");
            throw new RemoteException();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(r7) != false) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.Lq b(java.lang.String r7, org.json.JSONObject r8) {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.Jk r0 = r6.f10562b
            java.lang.String r1 = "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter"
            com.google.android.gms.internal.ads.Lq r2 = new com.google.android.gms.internal.ads.Lq     // Catch:{ all -> 0x0019 }
            java.lang.String r3 = "com.google.ads.mediation.admob.AdMobAdapter"
            boolean r3 = r3.equals(r7)     // Catch:{ all -> 0x0019 }
            if (r3 == 0) goto L_0x001c
            com.google.android.gms.internal.ads.Xa r8 = new com.google.android.gms.internal.ads.Xa     // Catch:{ all -> 0x0019 }
            com.google.ads.mediation.admob.AdMobAdapter r1 = new com.google.ads.mediation.admob.AdMobAdapter     // Catch:{ all -> 0x0019 }
            r1.<init>()     // Catch:{ all -> 0x0019 }
            r8.<init>((S1.e) r1)     // Catch:{ all -> 0x0019 }
            goto L_0x0077
        L_0x0019:
            r8 = move-exception
            goto L_0x0089
        L_0x001c:
            java.lang.String r3 = "com.google.ads.mediation.admob.AdMobCustomTabsAdapter"
            boolean r3 = r3.equals(r7)     // Catch:{ all -> 0x0019 }
            if (r3 == 0) goto L_0x002f
            com.google.android.gms.internal.ads.Xa r8 = new com.google.android.gms.internal.ads.Xa     // Catch:{ all -> 0x0019 }
            com.google.android.gms.internal.ads.zzbrg r1 = new com.google.android.gms.internal.ads.zzbrg     // Catch:{ all -> 0x0019 }
            r1.<init>()     // Catch:{ all -> 0x0019 }
            r8.<init>((S1.e) r1)     // Catch:{ all -> 0x0019 }
            goto L_0x0077
        L_0x002f:
            com.google.android.gms.internal.ads.Kq r3 = r6.f10561a     // Catch:{ all -> 0x0019 }
            java.lang.Object r3 = r3.f10600u     // Catch:{ all -> 0x0019 }
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3     // Catch:{ all -> 0x0019 }
            java.lang.Object r3 = r3.get()     // Catch:{ all -> 0x0019 }
            com.google.android.gms.internal.ads.Ja r3 = (com.google.android.gms.internal.ads.C0756Ja) r3     // Catch:{ all -> 0x0019 }
            if (r3 == 0) goto L_0x007e
            boolean r4 = r1.equals(r7)     // Catch:{ all -> 0x0019 }
            java.lang.String r5 = "com.google.ads.mediation.customevent.CustomEventAdapter"
            if (r4 != 0) goto L_0x004b
            boolean r4 = r5.equals(r7)     // Catch:{ all -> 0x0019 }
            if (r4 == 0) goto L_0x0073
        L_0x004b:
            java.lang.String r4 = "class_name"
            java.lang.String r8 = r8.getString(r4)     // Catch:{ JSONException -> 0x005c }
            boolean r4 = r3.Z(r8)     // Catch:{ JSONException -> 0x005c }
            if (r4 == 0) goto L_0x005e
            com.google.android.gms.internal.ads.La r8 = r3.E(r1)     // Catch:{ JSONException -> 0x005c }
            goto L_0x0077
        L_0x005c:
            r8 = move-exception
            goto L_0x006e
        L_0x005e:
            boolean r1 = r3.H(r8)     // Catch:{ JSONException -> 0x005c }
            if (r1 == 0) goto L_0x0069
            com.google.android.gms.internal.ads.La r8 = r3.E(r8)     // Catch:{ JSONException -> 0x005c }
            goto L_0x0077
        L_0x0069:
            com.google.android.gms.internal.ads.La r8 = r3.E(r5)     // Catch:{ JSONException -> 0x005c }
            goto L_0x0077
        L_0x006e:
            java.lang.String r1 = "Invalid custom event."
            Q1.j.g(r1, r8)     // Catch:{ all -> 0x0019 }
        L_0x0073:
            com.google.android.gms.internal.ads.La r8 = r3.E(r7)     // Catch:{ all -> 0x0019 }
        L_0x0077:
            r2.<init>(r8)     // Catch:{ all -> 0x0019 }
            r0.b(r7, r2)
            return r2
        L_0x007e:
            java.lang.String r8 = "Unexpected call to adapter creator."
            Q1.j.i(r8)     // Catch:{ all -> 0x0019 }
            android.os.RemoteException r8 = new android.os.RemoteException     // Catch:{ all -> 0x0019 }
            r8.<init>()     // Catch:{ all -> 0x0019 }
            throw r8     // Catch:{ all -> 0x0019 }
        L_0x0089:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.d9
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x009f
            r1 = 0
            r0.b(r7, r1)
        L_0x009f:
            com.google.android.gms.internal.ads.Fq r7 = new com.google.android.gms.internal.ads.Fq
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Kk.b(java.lang.String, org.json.JSONObject):com.google.android.gms.internal.ads.Lq");
    }
}
