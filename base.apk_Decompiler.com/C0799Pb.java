package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Pb  reason: case insensitive filesystem */
public class C0799Pb {

    /* renamed from: a  reason: collision with root package name */
    public final int f11371a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11372b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11373c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11374d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11375e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11376f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f11377g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f11378h;

    /* renamed from: i  reason: collision with root package name */
    public final C0960bv f11379i;
    public final C0960bv j;

    /* renamed from: k  reason: collision with root package name */
    public final C0960bv f11380k;

    /* renamed from: l  reason: collision with root package name */
    public final int f11381l;

    /* renamed from: m  reason: collision with root package name */
    public final int f11382m;

    /* renamed from: n  reason: collision with root package name */
    public final C0960bv f11383n;

    /* renamed from: o  reason: collision with root package name */
    public final C1598qb f11384o;

    /* renamed from: p  reason: collision with root package name */
    public final C0960bv f11385p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f11386q;

    /* renamed from: r  reason: collision with root package name */
    public final C1180gv f11387r;

    /* renamed from: s  reason: collision with root package name */
    public final Pu f11388s;

    static {
        new C0799Pb(new C0708Cb());
        int i6 = So.f11890a;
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

    public C0799Pb(C0708Cb cb) {
        this.f11371a = cb.f9132a;
        this.f11372b = cb.f9133b;
        this.f11373c = cb.f9134c;
        this.f11374d = cb.f9135d;
        this.f11375e = cb.f9136e;
        this.f11376f = cb.f9137f;
        this.f11377g = cb.f9138g;
        this.f11378h = cb.f9139h;
        this.f11379i = cb.f9140i;
        this.j = cb.j;
        this.f11380k = cb.f9141k;
        this.f11381l = cb.f9142l;
        this.f11382m = cb.f9143m;
        this.f11383n = cb.f9144n;
        this.f11384o = cb.f9145o;
        this.f11385p = cb.f9146p;
        this.f11386q = cb.f9147q;
        this.f11387r = C1180gv.a(cb.f9148r);
        Object[] array = cb.f9149s.toArray();
        this.f11388s = Pu.q(array.length, array);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0799Pb pb = (C0799Pb) obj;
        if (this.f11371a != pb.f11371a || this.f11372b != pb.f11372b || this.f11373c != pb.f11373c || this.f11374d != pb.f11374d || this.f11378h != pb.f11378h || this.f11375e != pb.f11375e || this.f11376f != pb.f11376f || this.f11377g != pb.f11377g || !this.f11379i.equals(pb.f11379i) || !this.j.equals(pb.j) || !this.f11380k.equals(pb.f11380k) || this.f11381l != pb.f11381l || this.f11382m != pb.f11382m || !this.f11383n.equals(pb.f11383n) || !this.f11384o.equals(pb.f11384o) || !this.f11385p.equals(pb.f11385p) || this.f11386q != pb.f11386q) {
            return false;
        }
        C1180gv gvVar = this.f11387r;
        gvVar.getClass();
        if (!I7.E(pb.f11387r, gvVar) || !this.f11388s.equals(pb.f11388s)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = this.f11379i.hashCode();
        int hashCode2 = this.j.hashCode();
        int hashCode3 = this.f11380k.hashCode();
        int hashCode4 = this.f11383n.hashCode();
        int hashCode5 = this.f11385p.hashCode();
        int hashCode6 = this.f11387r.hashCode();
        return this.f11388s.hashCode() + ((hashCode6 + ((((hashCode5 + ((((hashCode4 + ((((((hashCode3 + ((hashCode2 + ((hashCode + ((((((((((((((((this.f11371a + 31) * 31) + this.f11372b) * 31) + this.f11373c) * 31) + this.f11374d) * 28629151) + (this.f11378h ? 1 : 0)) * 31) + this.f11375e) * 31) + this.f11376f) * 31) + (this.f11377g ? 1 : 0)) * 31)) * 31)) * 961)) * 961) + this.f11381l) * 31) + this.f11382m) * 31)) * 31) + 29791) * 31)) * 961) + (this.f11386q ? 1 : 0)) * 887503681)) * 31);
    }
}
