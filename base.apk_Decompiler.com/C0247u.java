package N3;

import A.d;
import T3.j;
import Y0.P;
import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: N3.u  reason: case insensitive filesystem */
public final class C0247u {

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f3535b = Pattern.compile("[~*/\\[\\]]");

    /* renamed from: c  reason: collision with root package name */
    public static final C0247u f3536c = new C0247u(j.f5908s);

    /* renamed from: a  reason: collision with root package name */
    public final j f3537a;

    /* JADX WARNING: type inference failed for: r0v1, types: [T3.e] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0247u(java.util.List r2) {
        /*
            r1 = this;
            r1.<init>()
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x000c
            T3.j r2 = T3.j.f5909t
            goto L_0x0012
        L_0x000c:
            T3.j r0 = new T3.j
            r0.<init>(r2)
            r2 = r0
        L_0x0012:
            r1.f3537a = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.C0247u.<init>(java.util.List):void");
    }

    public static C0247u a(String str) {
        P.d("Provided field path must not be null.", str);
        P.b("Use FieldPath.of() for field names containing '~*/[]'.", !f3535b.matcher(str).find(), new Object[0]);
        try {
            return b(str.split("\\.", -1));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException(d.k("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
        }
    }

    public static C0247u b(String... strArr) {
        boolean z3;
        boolean z6;
        if (strArr.length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        P.b("Invalid field path. Provided path must not be empty.", z3, new Object[0]);
        int i6 = 0;
        while (i6 < strArr.length) {
            String str = strArr[i6];
            if (str == null || str.isEmpty()) {
                z6 = false;
            } else {
                z6 = true;
            }
            StringBuilder sb = new StringBuilder("Invalid field name at argument ");
            i6++;
            sb.append(i6);
            sb.append(". Field names must not be null or empty.");
            P.b(sb.toString(), z6, new Object[0]);
        }
        return new C0247u(Arrays.asList(strArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0247u.class != obj.getClass()) {
            return false;
        }
        return this.f3537a.equals(((C0247u) obj).f3537a);
    }

    public final int hashCode() {
        return this.f3537a.hashCode();
    }

    public final String toString() {
        return this.f3537a.c();
    }

    public C0247u(j jVar) {
        this.f3537a = jVar;
    }
}
