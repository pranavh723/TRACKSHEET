package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.h2  reason: case insensitive filesystem */
public final class C1188h2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f14364a = Pattern.compile("\\{([^}]*)\\}");

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f14365b;

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f14366c;

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f14367d = Pattern.compile("\\\\an(\\d+)");

    static {
        int i6 = So.f11890a;
        Locale locale = Locale.US;
        f14365b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
        f14366c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
    }
}
