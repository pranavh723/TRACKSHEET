package com.google.android.gms.internal.ads;

public final class IG extends KG implements Comparable {

    /* renamed from: A  reason: collision with root package name */
    public final int f10272A;

    /* renamed from: B  reason: collision with root package name */
    public final int f10273B;

    /* renamed from: C  reason: collision with root package name */
    public final int f10274C;

    /* renamed from: D  reason: collision with root package name */
    public final boolean f10275D;

    /* renamed from: v  reason: collision with root package name */
    public final int f10276v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f10277w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f10278x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f10279y;

    /* renamed from: z  reason: collision with root package name */
    public final int f10280z;

    public IG(int i6, C0707Ca ca, int i7, GG gg, int i8, String str, String str2) {
        super(i6, ca, i7);
        boolean z3;
        boolean z6;
        C0960bv bvVar;
        int i9;
        int i10;
        int i11;
        boolean z7;
        boolean z8;
        boolean z9;
        int i12 = 0;
        this.f10277w = C7.v(i8, false);
        int i13 = this.f10543u.f12546e;
        gg.getClass();
        if (1 != (i13 & 1)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f10278x = z3;
        if ((i13 & 2) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f10279y = z6;
        C0960bv bvVar2 = gg.f11385p;
        if (str2 != null) {
            bvVar = Mu.r(str2);
        } else if (bvVar2.isEmpty()) {
            bvVar = Mu.r("");
        } else {
            bvVar = bvVar2;
        }
        int i14 = 0;
        while (true) {
            i9 = Integer.MAX_VALUE;
            if (i14 >= bvVar.f13575u) {
                i10 = 0;
                i14 = Integer.MAX_VALUE;
                break;
            }
            i10 = MG.a(this.f10543u, (String) bvVar.get(i14), false);
            if (i10 > 0) {
                break;
            }
            i14++;
        }
        this.f10280z = i14;
        this.f10272A = i10;
        if (str2 != null) {
            i11 = 1088;
        } else {
            i11 = 0;
        }
        int i15 = this.f10543u.f12547f;
        i9 = (i15 == 0 || i15 != i11) ? Integer.bitCount(i11 & i15) : i9;
        this.f10273B = i9;
        if ((1088 & this.f10543u.f12547f) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f10275D = z7;
        if (MG.b(str) == null) {
            z8 = true;
        } else {
            z8 = false;
        }
        int a6 = MG.a(this.f10543u, str, z8);
        this.f10274C = a6;
        if (i10 > 0 || ((bvVar2.isEmpty() && i9 > 0) || this.f10278x || (this.f10279y && a6 > 0))) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (C7.v(i8, gg.f9740y) && z9) {
            i12 = 1;
        }
        this.f10276v = i12;
    }

    public final int a() {
        return this.f10276v;
    }

    public final /* bridge */ /* synthetic */ boolean b(KG kg) {
        IG ig = (IG) kg;
        return false;
    }

    /* renamed from: c */
    public final int compareTo(IG ig) {
        Eu d6 = Eu.f9546a.d(this.f10277w, ig.f10277w);
        Integer valueOf = Integer.valueOf(this.f10280z);
        Integer valueOf2 = Integer.valueOf(ig.f10280z);
        Zu zu = Zu.f13118t;
        Eu c2 = d6.c(valueOf, valueOf2, zu);
        int i6 = this.f10272A;
        Eu b6 = c2.b(i6, ig.f10272A);
        int i7 = this.f10273B;
        Eu d7 = b6.b(i7, ig.f10273B).d(this.f10278x, ig.f10278x);
        Boolean valueOf3 = Boolean.valueOf(this.f10279y);
        Boolean valueOf4 = Boolean.valueOf(ig.f10279y);
        if (i6 == 0) {
            zu = Zu.f13117s;
        }
        Eu b7 = d7.c(valueOf3, valueOf4, zu).b(this.f10274C, ig.f10274C);
        if (i7 == 0) {
            b7 = b7.e(this.f10275D, ig.f10275D);
        }
        return b7.a();
    }
}
