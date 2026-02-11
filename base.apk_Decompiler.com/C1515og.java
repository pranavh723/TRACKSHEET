package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.og  reason: case insensitive filesystem */
public final class C1515og {

    /* renamed from: A  reason: collision with root package name */
    public static final String f15658A = Integer.toString(10, 36);

    /* renamed from: B  reason: collision with root package name */
    public static final String f15659B = Integer.toString(11, 36);

    /* renamed from: C  reason: collision with root package name */
    public static final String f15660C = Integer.toString(12, 36);

    /* renamed from: D  reason: collision with root package name */
    public static final String f15661D = Integer.toString(13, 36);
    public static final String E = Integer.toString(14, 36);

    /* renamed from: F  reason: collision with root package name */
    public static final String f15662F = Integer.toString(15, 36);

    /* renamed from: G  reason: collision with root package name */
    public static final String f15663G = Integer.toString(16, 36);

    /* renamed from: p  reason: collision with root package name */
    public static final String f15664p = Integer.toString(0, 36);

    /* renamed from: q  reason: collision with root package name */
    public static final String f15665q = Integer.toString(17, 36);

    /* renamed from: r  reason: collision with root package name */
    public static final String f15666r = Integer.toString(1, 36);

    /* renamed from: s  reason: collision with root package name */
    public static final String f15667s = Integer.toString(2, 36);

    /* renamed from: t  reason: collision with root package name */
    public static final String f15668t = Integer.toString(18, 36);

    /* renamed from: u  reason: collision with root package name */
    public static final String f15669u = Integer.toString(4, 36);

    /* renamed from: v  reason: collision with root package name */
    public static final String f15670v = Integer.toString(5, 36);

    /* renamed from: w  reason: collision with root package name */
    public static final String f15671w = Integer.toString(6, 36);

    /* renamed from: x  reason: collision with root package name */
    public static final String f15672x = Integer.toString(7, 36);

    /* renamed from: y  reason: collision with root package name */
    public static final String f15673y = Integer.toString(8, 36);

    /* renamed from: z  reason: collision with root package name */
    public static final String f15674z = Integer.toString(9, 36);

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f15675a;

    /* renamed from: b  reason: collision with root package name */
    public final Layout.Alignment f15676b;

    /* renamed from: c  reason: collision with root package name */
    public final Layout.Alignment f15677c;

    /* renamed from: d  reason: collision with root package name */
    public final Bitmap f15678d;

    /* renamed from: e  reason: collision with root package name */
    public final float f15679e;

    /* renamed from: f  reason: collision with root package name */
    public final int f15680f;

    /* renamed from: g  reason: collision with root package name */
    public final int f15681g;

    /* renamed from: h  reason: collision with root package name */
    public final float f15682h;

    /* renamed from: i  reason: collision with root package name */
    public final int f15683i;
    public final float j;

    /* renamed from: k  reason: collision with root package name */
    public final float f15684k;

    /* renamed from: l  reason: collision with root package name */
    public final int f15685l;

    /* renamed from: m  reason: collision with root package name */
    public final float f15686m;

    /* renamed from: n  reason: collision with root package name */
    public final int f15687n;

    /* renamed from: o  reason: collision with root package name */
    public final float f15688o;

    static {
        new C1515og("", (Layout.Alignment) null, (Layout.Alignment) null, (Bitmap) null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, 0.0f);
        int i6 = So.f11890a;
        Integer.toString(3, 36);
    }

    public /* synthetic */ C1515og(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f6, int i6, int i7, float f7, int i8, int i9, float f8, float f9, float f10, int i10, float f11) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            C7.V(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f15675a = SpannedString.valueOf(charSequence);
        } else {
            this.f15675a = charSequence != null ? charSequence.toString() : null;
        }
        this.f15676b = alignment;
        this.f15677c = alignment2;
        this.f15678d = bitmap;
        this.f15679e = f6;
        this.f15680f = i6;
        this.f15681g = i7;
        this.f15682h = f7;
        this.f15683i = i8;
        this.j = f9;
        this.f15684k = f10;
        this.f15685l = i9;
        this.f15686m = f8;
        this.f15687n = i10;
        this.f15688o = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1515og.class != obj.getClass()) {
            return false;
        }
        C1515og ogVar = (C1515og) obj;
        if (!TextUtils.equals(this.f15675a, ogVar.f15675a) || this.f15676b != ogVar.f15676b || this.f15677c != ogVar.f15677c) {
            return false;
        }
        Bitmap bitmap = ogVar.f15678d;
        Bitmap bitmap2 = this.f15678d;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        if (this.f15679e == ogVar.f15679e && this.f15680f == ogVar.f15680f && this.f15681g == ogVar.f15681g && this.f15682h == ogVar.f15682h && this.f15683i == ogVar.f15683i && this.j == ogVar.j && this.f15684k == ogVar.f15684k && this.f15685l == ogVar.f15685l && this.f15686m == ogVar.f15686m && this.f15687n == ogVar.f15687n && this.f15688o == ogVar.f15688o) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Float valueOf = Float.valueOf(this.f15679e);
        Integer valueOf2 = Integer.valueOf(this.f15680f);
        Integer valueOf3 = Integer.valueOf(this.f15681g);
        Float valueOf4 = Float.valueOf(this.f15682h);
        Integer valueOf5 = Integer.valueOf(this.f15683i);
        Float valueOf6 = Float.valueOf(this.j);
        Float valueOf7 = Float.valueOf(this.f15684k);
        Boolean bool = Boolean.FALSE;
        Integer valueOf8 = Integer.valueOf(this.f15685l);
        Float valueOf9 = Float.valueOf(this.f15686m);
        Integer valueOf10 = Integer.valueOf(this.f15687n);
        Float valueOf11 = Float.valueOf(this.f15688o);
        return Arrays.hashCode(new Object[]{this.f15675a, this.f15676b, this.f15677c, this.f15678d, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, bool, -16777216, valueOf8, valueOf9, valueOf10, valueOf11});
    }
}
