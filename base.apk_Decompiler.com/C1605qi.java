package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.qi  reason: case insensitive filesystem */
public final /* synthetic */ class C1605qi implements C1385li {

    /* renamed from: r  reason: collision with root package name */
    public final String f16131r;

    /* renamed from: s  reason: collision with root package name */
    public final String f16132s;

    public /* synthetic */ C1605qi(String str, String str2) {
        this.f16131r = str;
        this.f16132s = str2;
    }

    public static C1605qi a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Name is null or empty");
        } else if (!TextUtils.isEmpty(str2)) {
            return new C1605qi(str, str2);
        } else {
            throw new IllegalArgumentException("Version is null or empty");
        }
    }

    public void k(Object obj) {
        ((C1692si) obj).h(this.f16131r, this.f16132s);
    }
}
