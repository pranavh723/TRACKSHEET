package com.google.android.gms.internal.ads;

import L1.m;
import P1.H;
import android.content.Context;
import com.google.android.gms.internal.measurement.M1;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Rf  reason: case insensitive filesystem */
public final class C0817Rf implements C0761Jf {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11639a;

    /* renamed from: b  reason: collision with root package name */
    public final H f11640b = m.f2706B.f2714g.d();

    public C0817Rf(Context context) {
        this.f11639a = context;
    }

    public final void a(HashMap hashMap) {
        String str;
        if (!hashMap.isEmpty() && (str = (String) hashMap.get("gad_idless")) != null) {
            boolean parseBoolean = Boolean.parseBoolean(str);
            this.f11640b.c(parseBoolean);
            if (parseBoolean) {
                M1.s(this.f11639a);
            }
        }
    }
}
