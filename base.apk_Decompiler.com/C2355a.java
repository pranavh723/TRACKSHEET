package i4;

import n.C2477s;

/* renamed from: i4.a  reason: case insensitive filesystem */
public final class C2355a {

    /* renamed from: a  reason: collision with root package name */
    public final String f19941a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19942b;

    public C2355a(String str, String str2) {
        this.f19941a = str;
        if (str2 != null) {
            this.f19942b = str2;
            return;
        }
        throw new NullPointerException("Null version");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2355a) {
            C2355a aVar = (C2355a) obj;
            if (!this.f19941a.equals(aVar.f19941a) || !this.f19942b.equals(aVar.f19942b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f19941a.hashCode() ^ 1000003) * 1000003) ^ this.f19942b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f19941a);
        sb.append(", version=");
        return C2477s.h(sb, this.f19942b, "}");
    }
}
