package w3;

import A.d;

/* renamed from: w3.b  reason: case insensitive filesystem */
public final class C2786b extends C2798n {

    /* renamed from: b  reason: collision with root package name */
    public final String f22267b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22268c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22269d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22270e;

    /* renamed from: f  reason: collision with root package name */
    public final long f22271f;

    public C2786b(String str, String str2, String str3, String str4, long j) {
        if (str != null) {
            this.f22267b = str;
            if (str2 != null) {
                this.f22268c = str2;
                if (str3 != null) {
                    this.f22269d = str3;
                    if (str4 != null) {
                        this.f22270e = str4;
                        this.f22271f = j;
                        return;
                    }
                    throw new NullPointerException("Null variantId");
                }
                throw new NullPointerException("Null parameterValue");
            }
            throw new NullPointerException("Null parameterKey");
        }
        throw new NullPointerException("Null rolloutId");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2798n) {
            C2798n nVar = (C2798n) obj;
            if (this.f22267b.equals(((C2786b) nVar).f22267b)) {
                C2786b bVar = (C2786b) nVar;
                if (!this.f22268c.equals(bVar.f22268c) || !this.f22269d.equals(bVar.f22269d) || !this.f22270e.equals(bVar.f22270e) || this.f22271f != bVar.f22271f) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f22271f;
        return ((((((((this.f22267b.hashCode() ^ 1000003) * 1000003) ^ this.f22268c.hashCode()) * 1000003) ^ this.f22269d.hashCode()) * 1000003) ^ this.f22270e.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.f22267b);
        sb.append(", parameterKey=");
        sb.append(this.f22268c);
        sb.append(", parameterValue=");
        sb.append(this.f22269d);
        sb.append(", variantId=");
        sb.append(this.f22270e);
        sb.append(", templateVersion=");
        return d.m(sb, this.f22271f, "}");
    }
}
