package x3;

import V4.i;

/* renamed from: x3.m0  reason: case insensitive filesystem */
public final class C2895m0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22902a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22903b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22904c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22905d;

    /* renamed from: e  reason: collision with root package name */
    public final int f22906e;

    /* renamed from: f  reason: collision with root package name */
    public final i f22907f;

    public C2895m0(String str, String str2, String str3, String str4, int i6, i iVar) {
        if (str != null) {
            this.f22902a = str;
            if (str2 != null) {
                this.f22903b = str2;
                if (str3 != null) {
                    this.f22904c = str3;
                    if (str4 != null) {
                        this.f22905d = str4;
                        this.f22906e = i6;
                        this.f22907f = iVar;
                        return;
                    }
                    throw new NullPointerException("Null installUuid");
                }
                throw new NullPointerException("Null versionName");
            }
            throw new NullPointerException("Null versionCode");
        }
        throw new NullPointerException("Null appIdentifier");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2895m0)) {
            return false;
        }
        C2895m0 m0Var = (C2895m0) obj;
        if (!this.f22902a.equals(m0Var.f22902a) || !this.f22903b.equals(m0Var.f22903b) || !this.f22904c.equals(m0Var.f22904c) || !this.f22905d.equals(m0Var.f22905d) || this.f22906e != m0Var.f22906e || !this.f22907f.equals(m0Var.f22907f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((this.f22902a.hashCode() ^ 1000003) * 1000003) ^ this.f22903b.hashCode()) * 1000003) ^ this.f22904c.hashCode()) * 1000003) ^ this.f22905d.hashCode()) * 1000003) ^ this.f22906e) * 1000003) ^ this.f22907f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f22902a + ", versionCode=" + this.f22903b + ", versionName=" + this.f22904c + ", installUuid=" + this.f22905d + ", deliveryMechanism=" + this.f22906e + ", developmentPlatformProvider=" + this.f22907f + "}";
    }
}
