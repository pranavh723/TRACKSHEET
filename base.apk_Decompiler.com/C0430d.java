package W1;

import java.util.concurrent.Callable;

/* renamed from: W1.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0430d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6285a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6286b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f6287c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f6288d;

    public /* synthetic */ C0430d(Object obj, Object obj2, Object obj3, int i6) {
        this.f6285a = i6;
        this.f6286b = obj;
        this.f6288d = obj2;
        this.f6287c = obj3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00f6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r7 = this;
            int r0 = r7.f6285a
            switch(r0) {
                case 0: goto L_0x00a7;
                case 1: goto L_0x002e;
                case 2: goto L_0x001a;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r7.f6287c
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            java.lang.Object r1 = r7.f6286b
            w2.w r1 = (w2.w) r1
            java.lang.Object r2 = r7.f6288d
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = r1.b(r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L_0x001a:
            java.lang.Object r0 = r7.f6286b
            W1.D r0 = (W1.D) r0
            android.content.Context r0 = r0.f6233c
            java.lang.Object r1 = r7.f6288d
            F1.i r1 = (F1.i) r1
            java.lang.Object r2 = r7.f6287c
            W1.E r2 = (W1.E) r2
            W1.l.o(r0, r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L_0x002e:
            java.lang.Object r0 = r7.f6286b
            W1.j r0 = (W1.C0436j) r0
            com.google.android.gms.internal.ads.T4 r1 = r0.f6324u
            com.google.android.gms.internal.ads.R4 r1 = r1.f11951b
            if (r1 == 0) goto L_0x004a
            android.content.Context r2 = r0.f6323t
            java.lang.Object r3 = r7.f6287c
            p2.a r3 = (p2.C2573a) r3
            java.lang.Object r3 = p2.C2574b.j2(r3)
            android.view.View r3 = (android.view.View) r3
            r4 = 0
            java.lang.String r1 = r1.e(r2, r3, r4)
            goto L_0x004c
        L_0x004a:
            java.lang.String r1 = ""
        L_0x004c:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x009f
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r3 = r7.f6288d
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x005f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0090
            java.lang.Object r4 = r3.next()
            android.net.Uri r4 = (android.net.Uri) r4
            java.util.ArrayList r5 = r0.f6315Q
            java.util.ArrayList r6 = r0.f6316R
            boolean r5 = W1.C0436j.i4(r4, r5, r6)
            if (r5 != 0) goto L_0x0086
            java.lang.String r5 = java.lang.String.valueOf(r4)
            java.lang.String r6 = "Not a Google URL: "
            java.lang.String r5 = r6.concat(r5)
            Q1.j.i(r5)
            r2.add(r4)
            goto L_0x005f
        L_0x0086:
            java.lang.String r5 = "ms"
            android.net.Uri r4 = W1.C0436j.k4(r4, r5, r1)
            r2.add(r4)
            goto L_0x005f
        L_0x0090:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L_0x0097
            return r2
        L_0x0097:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "Empty impression URLs result."
            r0.<init>(r1)
            throw r0
        L_0x009f:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "Failed to get view signals."
            r0.<init>(r1)
            throw r0
        L_0x00a7:
            java.lang.Object r0 = r7.f6288d
            android.net.Uri r0 = (android.net.Uri) r0
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.Ib     // Catch:{ U4 -> 0x00d7 }
            M1.r r2 = M1.r.f3035d     // Catch:{ U4 -> 0x00d7 }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ U4 -> 0x00d7 }
            java.lang.Object r1 = r2.a(r1)     // Catch:{ U4 -> 0x00d7 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ U4 -> 0x00d7 }
            boolean r1 = r1.booleanValue()     // Catch:{ U4 -> 0x00d7 }
            java.lang.Object r2 = r7.f6286b
            W1.j r2 = (W1.C0436j) r2
            java.lang.Object r3 = r7.f6287c
            p2.a r3 = (p2.C2573a) r3
            r4 = 0
            if (r1 == 0) goto L_0x00d9
            com.google.android.gms.internal.ads.Eq r1 = r2.f6325v     // Catch:{ U4 -> 0x00d7 }
            if (r1 == 0) goto L_0x00d9
            android.content.Context r2 = r2.f6323t     // Catch:{ U4 -> 0x00d7 }
            java.lang.Object r3 = p2.C2574b.j2(r3)     // Catch:{ U4 -> 0x00d7 }
            android.view.View r3 = (android.view.View) r3     // Catch:{ U4 -> 0x00d7 }
            android.net.Uri r0 = r1.a(r0, r2, r3, r4)     // Catch:{ U4 -> 0x00d7 }
            goto L_0x00ed
        L_0x00d7:
            r1 = move-exception
            goto L_0x00e8
        L_0x00d9:
            com.google.android.gms.internal.ads.T4 r1 = r2.f6324u     // Catch:{ U4 -> 0x00d7 }
            android.content.Context r2 = r2.f6323t     // Catch:{ U4 -> 0x00d7 }
            java.lang.Object r3 = p2.C2574b.j2(r3)     // Catch:{ U4 -> 0x00d7 }
            android.view.View r3 = (android.view.View) r3     // Catch:{ U4 -> 0x00d7 }
            android.net.Uri r0 = r1.a(r0, r2, r3, r4)     // Catch:{ U4 -> 0x00d7 }
            goto L_0x00ed
        L_0x00e8:
            java.lang.String r2 = ""
            Q1.j.j(r2, r1)
        L_0x00ed:
            java.lang.String r1 = "ms"
            java.lang.String r1 = r0.getQueryParameter(r1)
            if (r1 == 0) goto L_0x00f6
            return r0
        L_0x00f6:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "Failed to append spam signals to click url."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.C0430d.call():java.lang.Object");
    }
}
