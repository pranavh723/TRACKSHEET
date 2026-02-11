package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.Spanned;

/* renamed from: com.google.android.gms.internal.ads.Bg  reason: case insensitive filesystem */
public abstract class C0706Bg {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8986a = Integer.toString(0, 36);

    /* renamed from: b  reason: collision with root package name */
    public static final String f8987b = Integer.toString(1, 36);

    /* renamed from: c  reason: collision with root package name */
    public static final String f8988c = Integer.toString(2, 36);

    /* renamed from: d  reason: collision with root package name */
    public static final String f8989d = Integer.toString(3, 36);

    /* renamed from: e  reason: collision with root package name */
    public static final String f8990e = Integer.toString(4, 36);

    static {
        int i6 = So.f11890a;
    }

    public static Bundle a(Spanned spanned, Object obj, int i6, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f8986a, spanned.getSpanStart(obj));
        bundle2.putInt(f8987b, spanned.getSpanEnd(obj));
        bundle2.putInt(f8988c, spanned.getSpanFlags(obj));
        bundle2.putInt(f8989d, i6);
        if (bundle != null) {
            bundle2.putBundle(f8990e, bundle);
        }
        return bundle2;
    }
}
