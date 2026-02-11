package n4;

import A.d;

/* renamed from: n4.c  reason: case insensitive filesystem */
public final class C2492c extends e {

    /* renamed from: b  reason: collision with root package name */
    public final String f20816b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20817c;

    /* renamed from: d  reason: collision with root package name */
    public final String f20818d;

    /* renamed from: e  reason: collision with root package name */
    public final String f20819e;

    /* renamed from: f  reason: collision with root package name */
    public final long f20820f;

    public C2492c(String str, String str2, String str3, String str4, long j) {
        this.f20816b = str;
        this.f20817c = str2;
        this.f20818d = str3;
        this.f20819e = str4;
        this.f20820f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f20816b.equals(((C2492c) eVar).f20816b)) {
                C2492c cVar = (C2492c) eVar;
                if (!this.f20817c.equals(cVar.f20817c) || !this.f20818d.equals(cVar.f20818d) || !this.f20819e.equals(cVar.f20819e) || this.f20820f != cVar.f20820f) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f20820f;
        return ((((((((this.f20816b.hashCode() ^ 1000003) * 1000003) ^ this.f20817c.hashCode()) * 1000003) ^ this.f20818d.hashCode()) * 1000003) ^ this.f20819e.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.f20816b);
        sb.append(", variantId=");
        sb.append(this.f20817c);
        sb.append(", parameterKey=");
        sb.append(this.f20818d);
        sb.append(", parameterValue=");
        sb.append(this.f20819e);
        sb.append(", templateVersion=");
        return d.m(sb, this.f20820f, "}");
    }
}
