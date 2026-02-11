package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n.C2477s;

public final class WG {

    /* renamed from: L  reason: collision with root package name */
    public static final /* synthetic */ int f12532L = 0;

    /* renamed from: A  reason: collision with root package name */
    public final SD f12533A;

    /* renamed from: B  reason: collision with root package name */
    public final int f12534B;

    /* renamed from: C  reason: collision with root package name */
    public final int f12535C;

    /* renamed from: D  reason: collision with root package name */
    public final int f12536D;
    public final int E;

    /* renamed from: F  reason: collision with root package name */
    public final int f12537F;

    /* renamed from: G  reason: collision with root package name */
    public final int f12538G;

    /* renamed from: H  reason: collision with root package name */
    public final int f12539H;
    public final int I;

    /* renamed from: J  reason: collision with root package name */
    public final int f12540J;

    /* renamed from: K  reason: collision with root package name */
    public int f12541K;

    /* renamed from: a  reason: collision with root package name */
    public final String f12542a;

    /* renamed from: b  reason: collision with root package name */
    public final String f12543b;

    /* renamed from: c  reason: collision with root package name */
    public final Mu f12544c;

    /* renamed from: d  reason: collision with root package name */
    public final String f12545d;

    /* renamed from: e  reason: collision with root package name */
    public final int f12546e;

    /* renamed from: f  reason: collision with root package name */
    public final int f12547f;

    /* renamed from: g  reason: collision with root package name */
    public final int f12548g;

    /* renamed from: h  reason: collision with root package name */
    public final int f12549h;

    /* renamed from: i  reason: collision with root package name */
    public final int f12550i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final C0881a5 f12551k;

    /* renamed from: l  reason: collision with root package name */
    public final String f12552l;

    /* renamed from: m  reason: collision with root package name */
    public final String f12553m;

    /* renamed from: n  reason: collision with root package name */
    public final int f12554n;

    /* renamed from: o  reason: collision with root package name */
    public final int f12555o;

    /* renamed from: p  reason: collision with root package name */
    public final List f12556p;

    /* renamed from: q  reason: collision with root package name */
    public final C1375lF f12557q;

    /* renamed from: r  reason: collision with root package name */
    public final long f12558r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f12559s;

    /* renamed from: t  reason: collision with root package name */
    public final int f12560t;

    /* renamed from: u  reason: collision with root package name */
    public final int f12561u;

    /* renamed from: v  reason: collision with root package name */
    public final float f12562v;

    /* renamed from: w  reason: collision with root package name */
    public final int f12563w;

    /* renamed from: x  reason: collision with root package name */
    public final float f12564x;

    /* renamed from: y  reason: collision with root package name */
    public final byte[] f12565y;

    /* renamed from: z  reason: collision with root package name */
    public final int f12566z;

    static {
        new WG(new C1947yG());
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
    }

    public WG(C1947yG yGVar) {
        boolean z3;
        String str;
        this.f12542a = yGVar.f17731a;
        String a6 = So.a(yGVar.f17734d);
        this.f12545d = a6;
        int i6 = 0;
        if (yGVar.f17733c.isEmpty() && yGVar.f17732b != null) {
            this.f12544c = Mu.r(new C1579q(a6, yGVar.f17732b));
            this.f12543b = yGVar.f17732b;
        } else if (yGVar.f17733c.isEmpty() || yGVar.f17732b != null) {
            if (!yGVar.f17733c.isEmpty() || yGVar.f17732b != null) {
                int i7 = 0;
                while (true) {
                    if (i7 >= yGVar.f17733c.size()) {
                        z3 = false;
                        break;
                    } else if (((C1579q) yGVar.f17733c.get(i7)).f16018b.equals(yGVar.f17732b)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                C7.k0(z3);
                this.f12544c = yGVar.f17733c;
                this.f12543b = yGVar.f17732b;
            }
            z3 = true;
            C7.k0(z3);
            this.f12544c = yGVar.f17733c;
            this.f12543b = yGVar.f17732b;
        } else {
            Mu mu = yGVar.f17733c;
            this.f12544c = mu;
            Iterator it = mu.iterator();
            while (true) {
                Ku ku = (Ku) it;
                if (!ku.hasNext()) {
                    str = ((C1579q) mu.get(0)).f16018b;
                    break;
                }
                C1579q qVar = (C1579q) ku.next();
                if (TextUtils.equals(qVar.f16017a, a6)) {
                    str = qVar.f16018b;
                    break;
                }
            }
            this.f12543b = str;
        }
        this.f12546e = yGVar.f17735e;
        this.f12547f = yGVar.f17736f;
        int i8 = yGVar.f17737g;
        this.f12548g = i8;
        int i9 = yGVar.f17738h;
        this.f12549h = i9;
        this.f12550i = i9 != -1 ? i9 : i8;
        this.j = yGVar.f17739i;
        this.f12551k = yGVar.j;
        this.f12552l = yGVar.f17740k;
        this.f12553m = yGVar.f17741l;
        this.f12554n = yGVar.f17742m;
        this.f12555o = yGVar.f17743n;
        List list = yGVar.f17744o;
        this.f12556p = list == null ? Collections.EMPTY_LIST : list;
        C1375lF lFVar = yGVar.f17745p;
        this.f12557q = lFVar;
        this.f12558r = yGVar.f17746q;
        this.f12559s = yGVar.f17747r;
        this.f12560t = yGVar.f17748s;
        this.f12561u = yGVar.f17749t;
        this.f12562v = yGVar.f17750u;
        int i10 = yGVar.f17751v;
        this.f12563w = i10 == -1 ? 0 : i10;
        float f6 = yGVar.f17752w;
        this.f12564x = f6 == -1.0f ? 1.0f : f6;
        this.f12565y = yGVar.f17753x;
        this.f12566z = yGVar.f17754y;
        this.f12533A = yGVar.f17755z;
        this.f12534B = yGVar.f17724A;
        this.f12535C = yGVar.f17725B;
        this.f12536D = yGVar.f17726C;
        this.E = yGVar.f17727D;
        int i11 = yGVar.E;
        this.f12537F = i11 == -1 ? 0 : i11;
        int i12 = yGVar.f17728F;
        this.f12538G = i12 != -1 ? i12 : i6;
        this.f12539H = yGVar.f17729G;
        this.I = yGVar.f17730H;
        int i13 = yGVar.I;
        if (i13 != 0 || lFVar == null) {
            this.f12540J = i13;
        } else {
            this.f12540J = 1;
        }
    }

    public final C1947yG a() {
        return new C1947yG(this);
    }

    public final boolean b(WG wg) {
        List list = this.f12556p;
        if (list.size() != wg.f12556p.size()) {
            return false;
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (!Arrays.equals((byte[]) list.get(i6), (byte[]) wg.f12556p.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i6;
        if (this == obj) {
            return true;
        }
        if (obj == null || WG.class != obj.getClass()) {
            return false;
        }
        WG wg = (WG) obj;
        int i7 = this.f12541K;
        if ((i7 == 0 || (i6 = wg.f12541K) == 0 || i7 == i6) && this.f12546e == wg.f12546e && this.f12547f == wg.f12547f && this.f12548g == wg.f12548g && this.f12549h == wg.f12549h && this.f12554n == wg.f12554n && this.f12558r == wg.f12558r && this.f12560t == wg.f12560t && this.f12561u == wg.f12561u && this.f12563w == wg.f12563w && this.f12566z == wg.f12566z && this.f12534B == wg.f12534B && this.f12535C == wg.f12535C && this.f12536D == wg.f12536D && this.E == wg.E && this.f12537F == wg.f12537F && this.f12538G == wg.f12538G && this.f12539H == wg.f12539H && this.f12540J == wg.f12540J && Float.compare(this.f12562v, wg.f12562v) == 0 && Float.compare(this.f12564x, wg.f12564x) == 0 && Objects.equals(this.f12542a, wg.f12542a) && Objects.equals(this.f12543b, wg.f12543b) && this.f12544c.equals(wg.f12544c) && Objects.equals(this.j, wg.j) && Objects.equals(this.f12552l, wg.f12552l) && Objects.equals(this.f12553m, wg.f12553m) && Objects.equals(this.f12545d, wg.f12545d) && Arrays.equals(this.f12565y, wg.f12565y) && Objects.equals(this.f12551k, wg.f12551k) && Objects.equals(this.f12533A, wg.f12533A) && Objects.equals(this.f12557q, wg.f12557q) && b(wg)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = this.f12541K;
        if (i12 != 0) {
            return i12;
        }
        int i13 = 0;
        String str = this.f12542a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        String str2 = this.f12543b;
        if (str2 == null) {
            i7 = 0;
        } else {
            i7 = str2.hashCode();
        }
        int hashCode = this.f12544c.hashCode() + ((((i6 + 527) * 31) + i7) * 31);
        String str3 = this.f12545d;
        if (str3 == null) {
            i8 = 0;
        } else {
            i8 = str3.hashCode();
        }
        int i14 = ((((((((((hashCode * 31) + i8) * 31) + this.f12546e) * 31) + this.f12547f) * 961) + this.f12548g) * 31) + this.f12549h) * 31;
        String str4 = this.j;
        if (str4 == null) {
            i9 = 0;
        } else {
            i9 = str4.hashCode();
        }
        int i15 = (i14 + i9) * 31;
        C0881a5 a5Var = this.f12551k;
        if (a5Var == null) {
            i10 = 0;
        } else {
            i10 = a5Var.hashCode();
        }
        int i16 = i15 + i10;
        String str5 = this.f12552l;
        if (str5 == null) {
            i11 = 0;
        } else {
            i11 = str5.hashCode();
        }
        int i17 = ((i16 * 961) + i11) * 31;
        String str6 = this.f12553m;
        if (str6 != null) {
            i13 = str6.hashCode();
        }
        int floatToIntBits = Float.floatToIntBits(this.f12562v);
        int floatToIntBits2 = ((((((((((((((((((((((Float.floatToIntBits(this.f12564x) + ((((floatToIntBits + ((((((((((i17 + i13) * 31) + this.f12554n) * 31) + ((int) this.f12558r)) * 31) + this.f12560t) * 31) + this.f12561u) * 31)) * 31) + this.f12563w) * 31)) * 31) + this.f12566z) * 31) + this.f12534B) * 31) + this.f12535C) * 31) + this.f12536D) * 31) + this.E) * 31) + this.f12537F) * 31) + this.f12538G) * 31) + this.f12539H) * 31) - 1) * 31) - 1) * 31) + this.f12540J;
        this.f12541K = floatToIntBits2;
        return floatToIntBits2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f12533A);
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.f12542a);
        sb.append(", ");
        sb.append(this.f12543b);
        sb.append(", ");
        sb.append(this.f12552l);
        sb.append(", ");
        sb.append(this.f12553m);
        sb.append(", ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(this.f12550i);
        sb.append(", ");
        sb.append(this.f12545d);
        sb.append(", [");
        sb.append(this.f12560t);
        sb.append(", ");
        sb.append(this.f12561u);
        sb.append(", ");
        sb.append(this.f12562v);
        sb.append(", ");
        sb.append(valueOf);
        sb.append("], [");
        sb.append(this.f12535C);
        sb.append(", ");
        return C2477s.g(sb, this.f12536D, "])");
    }
}
