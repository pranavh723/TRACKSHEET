package c4;

import L5.m;
import n.C2477s;
import v.C2717e;

/* renamed from: c4.a  reason: case insensitive filesystem */
public final class C0683a {

    /* renamed from: a  reason: collision with root package name */
    public final String f8555a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8556b;

    /* renamed from: c  reason: collision with root package name */
    public final String f8557c;

    /* renamed from: d  reason: collision with root package name */
    public final String f8558d;

    /* renamed from: e  reason: collision with root package name */
    public final long f8559e;

    /* renamed from: f  reason: collision with root package name */
    public final long f8560f;

    /* renamed from: g  reason: collision with root package name */
    public final String f8561g;

    public C0683a(String str, int i6, String str2, String str3, long j, long j5, String str4) {
        this.f8555a = str;
        this.f8556b = i6;
        this.f8557c = str2;
        this.f8558d = str3;
        this.f8559e = j;
        this.f8560f = j5;
        this.f8561g = str4;
    }

    public final m a() {
        m mVar = new m();
        mVar.f2832c = this.f8555a;
        mVar.f2831b = this.f8556b;
        mVar.f2833d = this.f8557c;
        mVar.f2834e = this.f8558d;
        mVar.f2835f = Long.valueOf(this.f8559e);
        mVar.f2836g = Long.valueOf(this.f8560f);
        mVar.f2837h = this.f8561g;
        return mVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0683a)) {
            return false;
        }
        C0683a aVar = (C0683a) obj;
        String str = this.f8555a;
        if (str == null) {
            if (aVar.f8555a != null) {
                return false;
            }
        } else if (!str.equals(aVar.f8555a)) {
            return false;
        }
        if (!C2717e.b(this.f8556b, aVar.f8556b)) {
            return false;
        }
        String str2 = aVar.f8557c;
        String str3 = this.f8557c;
        if (str3 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str3.equals(str2)) {
            return false;
        }
        String str4 = aVar.f8558d;
        String str5 = this.f8558d;
        if (str5 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str5.equals(str4)) {
            return false;
        }
        if (this.f8559e != aVar.f8559e || this.f8560f != aVar.f8560f) {
            return false;
        }
        String str6 = aVar.f8561g;
        String str7 = this.f8561g;
        if (str7 == null) {
            if (str6 == null) {
                return true;
            }
            return false;
        } else if (str7.equals(str6)) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        String str = this.f8555a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int d6 = (((i6 ^ 1000003) * 1000003) ^ C2717e.d(this.f8556b)) * 1000003;
        String str2 = this.f8557c;
        if (str2 == null) {
            i7 = 0;
        } else {
            i7 = str2.hashCode();
        }
        int i10 = (d6 ^ i7) * 1000003;
        String str3 = this.f8558d;
        if (str3 == null) {
            i8 = 0;
        } else {
            i8 = str3.hashCode();
        }
        long j = this.f8559e;
        long j5 = this.f8560f;
        int i11 = (((((i10 ^ i8) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        String str4 = this.f8561g;
        if (str4 != null) {
            i9 = str4.hashCode();
        }
        return i9 ^ i11;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f8555a);
        sb.append(", registrationStatus=");
        int i6 = this.f8556b;
        if (i6 == 1) {
            str = "ATTEMPT_MIGRATION";
        } else if (i6 == 2) {
            str = "NOT_GENERATED";
        } else if (i6 == 3) {
            str = "UNREGISTERED";
        } else if (i6 == 4) {
            str = "REGISTERED";
        } else if (i6 != 5) {
            str = "null";
        } else {
            str = "REGISTER_ERROR";
        }
        sb.append(str);
        sb.append(", authToken=");
        sb.append(this.f8557c);
        sb.append(", refreshToken=");
        sb.append(this.f8558d);
        sb.append(", expiresInSecs=");
        sb.append(this.f8559e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f8560f);
        sb.append(", fisError=");
        return C2477s.h(sb, this.f8561g, "}");
    }
}
