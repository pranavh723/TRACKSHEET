package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.u5  reason: case insensitive filesystem */
public final class C1760u5 extends C1980z5 {

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f16872h;

    /* renamed from: i  reason: collision with root package name */
    public final View f16873i;
    public final Context j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1760u5(C1191h5 h5Var, C1190h4 h4Var, int i6, HashMap hashMap, View view, Context context) {
        super(h5Var, "W0Fet8GxcnKamBNZPK56yKE5tlEUkRkhJrfykhnxCthEGE3dgE5YcOONa3GOhJDD", "RFqgxDe56AlBv7LhYOQj7p8AeiYxusgi8LK0zEO/OSM=", h4Var, i6, 85);
        this.f16872h = hashMap;
        this.f16873i = view;
        this.j = context;
    }

    public final void a() {
        long j5;
        HashMap hashMap = this.f16872h;
        long j6 = Long.MIN_VALUE;
        if (hashMap.containsKey(1)) {
            j5 = ((Long) hashMap.get(1)).longValue();
        } else {
            j5 = Long.MIN_VALUE;
        }
        HashMap hashMap2 = this.f16872h;
        if (hashMap2.containsKey(2)) {
            j6 = ((Long) hashMap2.get(2)).longValue();
        }
        long[] jArr = {j5, j6};
        Context context = this.j;
        if (context == null) {
            context = this.f17966a.f14368a;
        }
        long[] jArr2 = (long[]) this.f17970e.invoke((Object) null, new Object[]{jArr, context, this.f16873i});
        long j7 = jArr2[0];
        this.f16872h.put(1, Long.valueOf(jArr2[1]));
        long j8 = jArr2[2];
        this.f16872h.put(2, Long.valueOf(jArr2[3]));
        synchronized (this.f17969d) {
            C1190h4 h4Var = this.f17969d;
            h4Var.d();
            C1627r4.w((C1627r4) h4Var.f17338s, j7);
            C1190h4 h4Var2 = this.f17969d;
            h4Var2.d();
            C1627r4.G0((C1627r4) h4Var2.f17338s, j8);
        }
    }
}
