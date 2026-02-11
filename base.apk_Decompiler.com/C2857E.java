package x3;

import n.C2477s;

/* renamed from: x3.E  reason: case insensitive filesystem */
public final class C2857E extends p0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22663a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22664b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22665c;

    public C2857E(String str, String str2, String str3) {
        this.f22663a = str;
        this.f22664b = str2;
        this.f22665c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p0) {
            p0 p0Var = (p0) obj;
            if (this.f22663a.equals(((C2857E) p0Var).f22663a)) {
                C2857E e4 = (C2857E) p0Var;
                if (!this.f22664b.equals(e4.f22664b) || !this.f22665c.equals(e4.f22665c)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f22663a.hashCode() ^ 1000003) * 1000003) ^ this.f22664b.hashCode()) * 1000003) ^ this.f22665c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuildIdMappingForArch{arch=");
        sb.append(this.f22663a);
        sb.append(", libraryName=");
        sb.append(this.f22664b);
        sb.append(", buildId=");
        return C2477s.h(sb, this.f22665c, "}");
    }
}
