package x3;

import A.d;

/* renamed from: x3.f0  reason: case insensitive filesystem */
public final class C2881f0 extends I0 {

    /* renamed from: a  reason: collision with root package name */
    public final C2883g0 f22833a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22834b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22835c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22836d;

    public C2881f0(C2883g0 g0Var, String str, String str2, long j) {
        this.f22833a = g0Var;
        this.f22834b = str;
        this.f22835c = str2;
        this.f22836d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof I0)) {
            return false;
        }
        C2881f0 f0Var = (C2881f0) ((I0) obj);
        if (!this.f22833a.equals(f0Var.f22833a)) {
            return false;
        }
        if (!this.f22834b.equals(f0Var.f22834b) || !this.f22835c.equals(f0Var.f22835c) || this.f22836d != f0Var.f22836d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f22836d;
        return ((((((this.f22833a.hashCode() ^ 1000003) * 1000003) ^ this.f22834b.hashCode()) * 1000003) ^ this.f22835c.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb.append(this.f22833a);
        sb.append(", parameterKey=");
        sb.append(this.f22834b);
        sb.append(", parameterValue=");
        sb.append(this.f22835c);
        sb.append(", templateVersion=");
        return d.m(sb, this.f22836d, "}");
    }
}
