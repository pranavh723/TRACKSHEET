package com.google.android.gms.internal.ads;

import M1.r;
import android.text.TextUtils;
import n.C2477s;

public final class Bn {

    /* renamed from: a  reason: collision with root package name */
    public final String f9007a;

    /* renamed from: b  reason: collision with root package name */
    public final String f9008b;

    /* renamed from: c  reason: collision with root package name */
    public int f9009c;

    /* renamed from: d  reason: collision with root package name */
    public long f9010d;

    /* renamed from: e  reason: collision with root package name */
    public final Integer f9011e;

    public Bn(String str, String str2, int i6, long j, Integer num) {
        this.f9007a = str;
        this.f9008b = str2;
        this.f9009c = i6;
        this.f9010d = j;
        this.f9011e = num;
    }

    public final String toString() {
        Integer num;
        String str = this.f9007a + "." + this.f9009c + "." + this.f9010d;
        String str2 = this.f9008b;
        if (!TextUtils.isEmpty(str2)) {
            str = C2477s.e(str, ".", str2);
        }
        if (!((Boolean) r.f3035d.f3038c.a(H7.f9850E1)).booleanValue() || (num = this.f9011e) == null || TextUtils.isEmpty(str2)) {
            return str;
        }
        return str + "." + num;
    }
}
