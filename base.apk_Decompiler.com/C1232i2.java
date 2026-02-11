package com.google.android.gms.internal.ads;

import android.graphics.Color;
import io.flutter.embedding.android.KeyboardMap;

/* renamed from: com.google.android.gms.internal.ads.i2  reason: case insensitive filesystem */
public final class C1232i2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f14494a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14495b;

    /* renamed from: c  reason: collision with root package name */
    public final Integer f14496c;

    /* renamed from: d  reason: collision with root package name */
    public final Integer f14497d;

    /* renamed from: e  reason: collision with root package name */
    public final float f14498e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14499f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f14500g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f14501h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f14502i;
    public final int j;

    public C1232i2(String str, int i6, Integer num, Integer num2, float f6, boolean z3, boolean z6, boolean z7, boolean z8, int i7) {
        this.f14494a = str;
        this.f14495b = i6;
        this.f14496c = num;
        this.f14497d = num2;
        this.f14498e = f6;
        this.f14499f = z3;
        this.f14500g = z6;
        this.f14501h = z7;
        this.f14502i = z8;
        this.j = i7;
    }

    public static Integer a(String str) {
        long j5;
        boolean z3;
        try {
            if (str.startsWith("&H")) {
                j5 = Long.parseLong(str.substring(2), 16);
            } else {
                j5 = Long.parseLong(str);
            }
            if (j5 <= KeyboardMap.kValueMask) {
                z3 = true;
            } else {
                z3 = false;
            }
            C7.V(z3);
            int u6 = J7.u(((j5 >> 24) & 255) ^ 255);
            int u7 = J7.u((j5 >> 16) & 255);
            return Integer.valueOf(Color.argb(u6, J7.u(j5 & 255), J7.u((j5 >> 8) & 255), u7));
        } catch (IllegalArgumentException e4) {
            Ih.P("SsaStyle", "Failed to parse color expression: '" + str + "'", e4);
            return null;
        }
    }

    public static boolean b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt == 1 || parseInt == -1) {
                return true;
            }
            return false;
        } catch (NumberFormatException e4) {
            Ih.P("SsaStyle", "Failed to parse boolean value: '" + str + "'", e4);
            return false;
        }
    }
}
