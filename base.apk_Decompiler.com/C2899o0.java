package x3;

import android.os.Build;

/* renamed from: x3.o0  reason: case insensitive filesystem */
public final class C2899o0 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f22924a;

    public C2899o0(boolean z3) {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.CODENAME;
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        } else if (str2 != null) {
            this.f22924a = z3;
        } else {
            throw new NullPointerException("Null osCodeName");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2899o0)) {
            return false;
        }
        C2899o0 o0Var = (C2899o0) obj;
        o0Var.getClass();
        String str = Build.VERSION.RELEASE;
        if (!str.equals(str)) {
            return false;
        }
        String str2 = Build.VERSION.CODENAME;
        if (!str2.equals(str2) || this.f22924a != o0Var.f22924a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((Build.VERSION.RELEASE.hashCode() ^ 1000003) * 1000003) ^ Build.VERSION.CODENAME.hashCode()) * 1000003;
        if (this.f22924a) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        return "OsData{osRelease=" + Build.VERSION.RELEASE + ", osCodeName=" + Build.VERSION.CODENAME + ", isRooted=" + this.f22924a + "}";
    }
}
