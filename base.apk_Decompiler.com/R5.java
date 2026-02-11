package com.google.android.gms.internal.ads;

import K.h;
import L1.m;
import Q1.j;
import java.util.ArrayList;
import n.C2477s;

public final class R5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11596a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11597b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11598c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f11599d;

    /* renamed from: e  reason: collision with root package name */
    public final h f11600e;

    /* renamed from: f  reason: collision with root package name */
    public final C0966c1 f11601f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f11602g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f11603h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f11604i = new ArrayList();
    public final ArrayList j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public int f11605k = 0;

    /* renamed from: l  reason: collision with root package name */
    public int f11606l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f11607m = 0;

    /* renamed from: n  reason: collision with root package name */
    public int f11608n;

    /* renamed from: o  reason: collision with root package name */
    public String f11609o = "";

    /* renamed from: p  reason: collision with root package name */
    public String f11610p = "";

    /* renamed from: q  reason: collision with root package name */
    public String f11611q = "";

    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.Object, com.google.android.gms.internal.ads.c1] */
    public R5(int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z3) {
        this.f11596a = i6;
        this.f11597b = i7;
        this.f11598c = i8;
        this.f11599d = z3;
        this.f11600e = new h(i9, 5);
        ? obj = new Object();
        obj.f13615r = i10;
        i11 = (i11 > 64 || i11 < 0) ? 64 : i11;
        if (i12 <= 0) {
            obj.f13616s = 1;
        } else {
            obj.f13616s = i12;
        }
        obj.f13617t = new C0882a6(i11);
        this.f11601f = obj;
    }

    public static final String d(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            sb.append((String) arrayList.get(i6));
            sb.append(' ');
            i6++;
            if (sb.length() > 100) {
                break;
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        String sb2 = sb.toString();
        if (sb2.length() < 100) {
            return sb2;
        }
        return sb2.substring(0, 100);
    }

    public final void a(String str, boolean z3, float f6, float f7, float f8, float f9) {
        c(str, z3, f6, f7, f8, f9);
        synchronized (this.f11602g) {
            try {
                if (this.f11607m < 0) {
                    j.d("ActivityContent: negative number of WebViews.");
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f11602g) {
            try {
                int i6 = this.f11605k;
                int i7 = this.f11606l;
                boolean z3 = this.f11599d;
                int i8 = this.f11597b;
                if (!z3) {
                    i8 = (i7 * i8) + (i6 * this.f11596a);
                }
                if (i8 > this.f11608n) {
                    this.f11608n = i8;
                    m mVar = m.f2706B;
                    if (!mVar.f2714g.d().i()) {
                        this.f11609o = this.f11600e.k(this.f11603h);
                        this.f11610p = this.f11600e.k(this.f11604i);
                    }
                    if (!mVar.f2714g.d().j()) {
                        this.f11611q = this.f11601f.b(this.f11604i, this.j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str, boolean z3, float f6, float f7, float f8, float f9) {
        if (str != null && str.length() >= this.f11598c) {
            synchronized (this.f11602g) {
                try {
                    this.f11603h.add(str);
                    this.f11605k += str.length();
                    if (z3) {
                        this.f11604i.add(str);
                        this.j.add(new W5(f6, f7, f8, f9, this.f11604i.size() - 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof R5)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = ((R5) obj).f11609o;
        if (str == null || !str.equals(this.f11609o)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f11609o.hashCode();
    }

    public final String toString() {
        ArrayList arrayList = this.f11603h;
        int i6 = this.f11606l;
        int i7 = this.f11608n;
        int i8 = this.f11605k;
        String d6 = d(arrayList);
        String d7 = d(this.f11604i);
        String str = this.f11609o;
        String str2 = this.f11610p;
        String str3 = this.f11611q;
        StringBuilder k5 = C2477s.k("ActivityContent fetchId: ", i6, " score:", i7, " total_length:");
        k5.append(i8);
        k5.append("\n text: ");
        k5.append(d6);
        k5.append("\n viewableText");
        k5.append(d7);
        k5.append("\n signture: ");
        k5.append(str);
        k5.append("\n viewableSignture: ");
        k5.append(str2);
        k5.append("\n viewableSignatureForVertical: ");
        k5.append(str3);
        return k5.toString();
    }
}
