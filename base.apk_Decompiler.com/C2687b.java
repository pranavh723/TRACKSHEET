package u3;

import n.C2477s;

/* renamed from: u3.b  reason: case insensitive filesystem */
public final class C2687b {

    /* renamed from: a  reason: collision with root package name */
    public final String f21723a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21724b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21725c;

    public C2687b(String str, String str2, String str3) {
        if (str != null) {
            this.f21723a = str;
            this.f21724b = str2;
            this.f21725c = str3;
            return;
        }
        throw new NullPointerException("Null crashlyticsInstallId");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2687b) {
            C2687b bVar = (C2687b) obj;
            if (this.f21723a.equals(bVar.f21723a)) {
                String str = bVar.f21724b;
                String str2 = this.f21724b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = bVar.f21725c;
                    String str4 = this.f21725c;
                    if (str4 != null ? !str4.equals(str3) : str3 != null) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f21723a.hashCode() ^ 1000003) * 1000003;
        int i7 = 0;
        String str = this.f21724b;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i8 = (hashCode ^ i6) * 1000003;
        String str2 = this.f21725c;
        if (str2 != null) {
            i7 = str2.hashCode();
        }
        return i8 ^ i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb.append(this.f21723a);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f21724b);
        sb.append(", firebaseAuthenticationToken=");
        return C2477s.h(sb, this.f21725c, "}");
    }
}
