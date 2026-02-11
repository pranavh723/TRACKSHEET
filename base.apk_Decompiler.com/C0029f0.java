package B2;

import android.text.TextUtils;
import i2.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: B2.f0  reason: case insensitive filesystem */
public final class C0029f0 {

    /* renamed from: A  reason: collision with root package name */
    public Long f1039A;

    /* renamed from: B  reason: collision with root package name */
    public long f1040B;

    /* renamed from: C  reason: collision with root package name */
    public String f1041C;

    /* renamed from: D  reason: collision with root package name */
    public int f1042D;
    public int E;

    /* renamed from: F  reason: collision with root package name */
    public long f1043F;

    /* renamed from: G  reason: collision with root package name */
    public String f1044G;

    /* renamed from: H  reason: collision with root package name */
    public byte[] f1045H;
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public long f1046J;

    /* renamed from: K  reason: collision with root package name */
    public long f1047K;

    /* renamed from: L  reason: collision with root package name */
    public long f1048L;

    /* renamed from: M  reason: collision with root package name */
    public long f1049M;

    /* renamed from: N  reason: collision with root package name */
    public long f1050N;

    /* renamed from: O  reason: collision with root package name */
    public long f1051O;

    /* renamed from: P  reason: collision with root package name */
    public String f1052P;

    /* renamed from: Q  reason: collision with root package name */
    public boolean f1053Q;

    /* renamed from: R  reason: collision with root package name */
    public long f1054R;

    /* renamed from: S  reason: collision with root package name */
    public long f1055S;

    /* renamed from: a  reason: collision with root package name */
    public final C0088z0 f1056a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1057b;

    /* renamed from: c  reason: collision with root package name */
    public String f1058c;

    /* renamed from: d  reason: collision with root package name */
    public String f1059d;

    /* renamed from: e  reason: collision with root package name */
    public String f1060e;

    /* renamed from: f  reason: collision with root package name */
    public String f1061f;

    /* renamed from: g  reason: collision with root package name */
    public long f1062g;

    /* renamed from: h  reason: collision with root package name */
    public long f1063h;

    /* renamed from: i  reason: collision with root package name */
    public long f1064i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public long f1065k;

    /* renamed from: l  reason: collision with root package name */
    public String f1066l;

    /* renamed from: m  reason: collision with root package name */
    public long f1067m;

    /* renamed from: n  reason: collision with root package name */
    public long f1068n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1069o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f1070p;

    /* renamed from: q  reason: collision with root package name */
    public Boolean f1071q;

    /* renamed from: r  reason: collision with root package name */
    public long f1072r;

    /* renamed from: s  reason: collision with root package name */
    public ArrayList f1073s;

    /* renamed from: t  reason: collision with root package name */
    public String f1074t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f1075u;

    /* renamed from: v  reason: collision with root package name */
    public long f1076v;

    /* renamed from: w  reason: collision with root package name */
    public long f1077w;

    /* renamed from: x  reason: collision with root package name */
    public int f1078x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f1079y;

    /* renamed from: z  reason: collision with root package name */
    public Long f1080z;

    public C0029f0(C0088z0 z0Var, String str) {
        y.h(z0Var);
        y.e(str);
        this.f1056a = z0Var;
        this.f1057b = str;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
    }

    public final void A(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1077w != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1077w = j5;
    }

    public final void B(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1040B != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1040B = j5;
    }

    public final String C() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1041C;
    }

    public final String D() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1057b;
    }

    public final String E() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1058c;
    }

    public final void F(String str) {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        this.f1053Q |= !Objects.equals(this.f1058c, str);
        this.f1058c = str;
    }

    public final String G() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1059d;
    }

    public final void H(String str) {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f1053Q |= true ^ Objects.equals(this.f1059d, str);
        this.f1059d = str;
    }

    public final void I(String str) {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        this.f1053Q |= !Objects.equals(this.f1060e, str);
        this.f1060e = str;
    }

    public final String J() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1061f;
    }

    public final void K(String str) {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        this.f1053Q |= !Objects.equals(this.f1061f, str);
        this.f1061f = str;
    }

    public final void L(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1063h != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1063h = j5;
    }

    public final void M(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1064i != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1064i = j5;
    }

    public final String N() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.j;
    }

    public final void O(String str) {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        this.f1053Q |= !Objects.equals(this.j, str);
        this.j = str;
    }

    public final long P() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1065k;
    }

    public final void Q(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1065k != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1065k = j5;
    }

    public final void R(String str) {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        this.f1053Q |= !Objects.equals(this.f1066l, str);
        this.f1066l = str;
    }

    public final void S(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1067m != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1067m = j5;
    }

    public final void a(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1068n != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1068n = j5;
    }

    public final long b() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1072r;
    }

    public final void c(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1072r != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1072r = j5;
    }

    public final void d(boolean z3) {
        boolean z6;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z7 = this.f1053Q;
        if (this.f1069o != z3) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f1053Q = z7 | z6;
        this.f1069o = z3;
    }

    public final void e(long j5) {
        boolean z3;
        boolean z6 = false;
        if (j5 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        y.b(z3);
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z7 = this.f1053Q;
        if (this.f1062g != j5) {
            z6 = true;
        }
        this.f1053Q = z7 | z6;
        this.f1062g = j5;
    }

    public final void f(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1054R != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1054R = j5;
    }

    public final void g(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1055S != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1055S = j5;
    }

    public final void h(long j5) {
        C0088z0 z0Var = this.f1056a;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        long j6 = this.f1062g + j5;
        int i6 = (j6 > 2147483647L ? 1 : (j6 == 2147483647L ? 0 : -1));
        String str = this.f1057b;
        Z z3 = z0Var.f1414w;
        if (i6 > 0) {
            C0088z0.l(z3);
            z3.f902A.g("Bundle index overflow. appId", Z.z(str));
            j6 = -1 + j5;
        }
        long j7 = this.f1043F + 1;
        if (j7 > 2147483647L) {
            C0088z0.l(z3);
            z3.f902A.g("Delivery index overflow. appId", Z.z(str));
            j7 = 0;
        }
        this.f1053Q = true;
        this.f1062g = j6;
        this.f1043F = j7;
    }

    public final void i(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1046J != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1046J = j5;
    }

    public final void j(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1047K != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1047K = j5;
    }

    public final void k(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1048L != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1048L = j5;
    }

    public final void l(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1049M != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1049M = j5;
    }

    public final void m(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1051O != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1051O = j5;
    }

    public final void n(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1050N != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1050N = j5;
    }

    public final boolean o() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1053Q;
    }

    public final void p(int i6) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1042D != i6) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1042D = i6;
    }

    public final void q(int i6) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.E != i6) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.E = i6;
    }

    public final void r(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1043F != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1043F = j5;
    }

    public final String s() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1044G;
    }

    public final int t() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.I;
    }

    public final String u() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        String str = this.f1052P;
        v((String) null);
        return str;
    }

    public final void v(String str) {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        this.f1053Q |= !Objects.equals(this.f1052P, str);
        this.f1052P = str;
    }

    public final Boolean w() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1071q;
    }

    public final void x(List list) {
        ArrayList arrayList;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        if (!Objects.equals(this.f1073s, list)) {
            this.f1053Q = true;
            if (list != null) {
                arrayList = new ArrayList(list);
            } else {
                arrayList = null;
            }
            this.f1073s = arrayList;
        }
    }

    public final boolean y() {
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        return this.f1075u;
    }

    public final void z(long j5) {
        boolean z3;
        C0076v0 v0Var = this.f1056a.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        boolean z6 = this.f1053Q;
        if (this.f1076v != j5) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1053Q = z6 | z3;
        this.f1076v = j5;
    }
}
