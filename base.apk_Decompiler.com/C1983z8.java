package com.google.android.gms.internal.ads;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.z8  reason: case insensitive filesystem */
public final class C1983z8 extends G8 {

    /* renamed from: A  reason: collision with root package name */
    public static final int f17977A;

    /* renamed from: z  reason: collision with root package name */
    public static final int f17978z = Color.rgb(204, 204, 204);

    /* renamed from: r  reason: collision with root package name */
    public final String f17979r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f17980s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f17981t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    public final int f17982u;

    /* renamed from: v  reason: collision with root package name */
    public final int f17983v;

    /* renamed from: w  reason: collision with root package name */
    public final int f17984w;

    /* renamed from: x  reason: collision with root package name */
    public final int f17985x;

    /* renamed from: y  reason: collision with root package name */
    public final int f17986y;

    static {
        int rgb = Color.rgb(12, 174, 206);
        f17977A = rgb;
    }

    public C1983z8(String str, List list, Integer num, Integer num2, Integer num3, int i6, int i7) {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        int i8;
        int i9;
        int i10;
        this.f17979r = str;
        for (int i11 = 0; i11 < list.size(); i11++) {
            B8 b8 = (B8) list.get(i11);
            this.f17980s.add(b8);
            this.f17981t.add(b8);
        }
        if (num != null) {
            i8 = num.intValue();
        } else {
            i8 = f17978z;
        }
        this.f17982u = i8;
        if (num2 != null) {
            i9 = num2.intValue();
        } else {
            i9 = f17977A;
        }
        this.f17983v = i9;
        if (num3 != null) {
            i10 = num3.intValue();
        } else {
            i10 = 12;
        }
        this.f17984w = i10;
        this.f17985x = i6;
        this.f17986y = i7;
    }

    public final String f() {
        return this.f17979r;
    }

    public final ArrayList g() {
        return this.f17981t;
    }
}
