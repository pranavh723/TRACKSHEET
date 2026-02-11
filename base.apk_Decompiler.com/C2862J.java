package x3;

import java.util.List;
import n.C2477s;

/* renamed from: x3.J  reason: case insensitive filesystem */
public final class C2862J extends N0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22684a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22685b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22686c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22687d;

    /* renamed from: e  reason: collision with root package name */
    public final Long f22688e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f22689f;

    /* renamed from: g  reason: collision with root package name */
    public final C2863K f22690g;

    /* renamed from: h  reason: collision with root package name */
    public final C2891k0 f22691h;

    /* renamed from: i  reason: collision with root package name */
    public final C2889j0 f22692i;
    public final C2866N j;

    /* renamed from: k  reason: collision with root package name */
    public final List f22693k;

    /* renamed from: l  reason: collision with root package name */
    public final int f22694l;

    public C2862J(String str, String str2, String str3, long j5, Long l5, boolean z3, C2863K k5, C2891k0 k0Var, C2889j0 j0Var, C2866N n6, List list, int i6) {
        this.f22684a = str;
        this.f22685b = str2;
        this.f22686c = str3;
        this.f22687d = j5;
        this.f22688e = l5;
        this.f22689f = z3;
        this.f22690g = k5;
        this.f22691h = k0Var;
        this.f22692i = j0Var;
        this.j = n6;
        this.f22693k = list;
        this.f22694l = i6;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [x3.I, java.lang.Object] */
    public final C2861I a() {
        ? obj = new Object();
        obj.f22672a = this.f22684a;
        obj.f22673b = this.f22685b;
        obj.f22674c = this.f22686c;
        obj.f22675d = this.f22687d;
        obj.f22676e = this.f22688e;
        obj.f22677f = this.f22689f;
        obj.f22678g = this.f22690g;
        obj.f22679h = this.f22691h;
        obj.f22680i = this.f22692i;
        obj.j = this.j;
        obj.f22681k = this.f22693k;
        obj.f22682l = this.f22694l;
        obj.f22683m = 7;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof N0)) {
            return false;
        }
        C2862J j5 = (C2862J) ((N0) obj);
        if (!this.f22684a.equals(j5.f22684a)) {
            return false;
        }
        if (!this.f22685b.equals(j5.f22685b)) {
            return false;
        }
        String str = j5.f22686c;
        String str2 = this.f22686c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f22687d != j5.f22687d) {
            return false;
        }
        Long l5 = j5.f22688e;
        Long l6 = this.f22688e;
        if (l6 == null) {
            if (l5 != null) {
                return false;
            }
        } else if (!l6.equals(l5)) {
            return false;
        }
        if (this.f22689f != j5.f22689f || !this.f22690g.equals(j5.f22690g)) {
            return false;
        }
        C2891k0 k0Var = j5.f22691h;
        C2891k0 k0Var2 = this.f22691h;
        if (k0Var2 == null) {
            if (k0Var != null) {
                return false;
            }
        } else if (!k0Var2.equals(k0Var)) {
            return false;
        }
        C2889j0 j0Var = j5.f22692i;
        C2889j0 j0Var2 = this.f22692i;
        if (j0Var2 == null) {
            if (j0Var != null) {
                return false;
            }
        } else if (!j0Var2.equals(j0Var)) {
            return false;
        }
        C2866N n6 = j5.j;
        C2866N n7 = this.j;
        if (n7 == null) {
            if (n6 != null) {
                return false;
            }
        } else if (!n7.equals(n6)) {
            return false;
        }
        List list = j5.f22693k;
        List list2 = this.f22693k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        if (this.f22694l == j5.f22694l) {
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
        int hashCode = (((this.f22684a.hashCode() ^ 1000003) * 1000003) ^ this.f22685b.hashCode()) * 1000003;
        int i12 = 0;
        String str = this.f22686c;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        long j5 = this.f22687d;
        int i13 = (((hashCode ^ i6) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        Long l5 = this.f22688e;
        if (l5 == null) {
            i7 = 0;
        } else {
            i7 = l5.hashCode();
        }
        int i14 = (i13 ^ i7) * 1000003;
        if (this.f22689f) {
            i8 = 1231;
        } else {
            i8 = 1237;
        }
        int hashCode2 = (((i14 ^ i8) * 1000003) ^ this.f22690g.hashCode()) * 1000003;
        C2891k0 k0Var = this.f22691h;
        if (k0Var == null) {
            i9 = 0;
        } else {
            i9 = k0Var.hashCode();
        }
        int i15 = (hashCode2 ^ i9) * 1000003;
        C2889j0 j0Var = this.f22692i;
        if (j0Var == null) {
            i10 = 0;
        } else {
            i10 = j0Var.hashCode();
        }
        int i16 = (i15 ^ i10) * 1000003;
        C2866N n6 = this.j;
        if (n6 == null) {
            i11 = 0;
        } else {
            i11 = n6.hashCode();
        }
        int i17 = (i16 ^ i11) * 1000003;
        List list = this.f22693k;
        if (list != null) {
            i12 = list.hashCode();
        }
        return ((i17 ^ i12) * 1000003) ^ this.f22694l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.f22684a);
        sb.append(", identifier=");
        sb.append(this.f22685b);
        sb.append(", appQualitySessionId=");
        sb.append(this.f22686c);
        sb.append(", startedAt=");
        sb.append(this.f22687d);
        sb.append(", endedAt=");
        sb.append(this.f22688e);
        sb.append(", crashed=");
        sb.append(this.f22689f);
        sb.append(", app=");
        sb.append(this.f22690g);
        sb.append(", user=");
        sb.append(this.f22691h);
        sb.append(", os=");
        sb.append(this.f22692i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.f22693k);
        sb.append(", generatorType=");
        return C2477s.g(sb, this.f22694l, "}");
    }
}
