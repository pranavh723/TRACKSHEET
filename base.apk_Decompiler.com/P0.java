package B2;

import android.os.Bundle;
import java.util.EnumMap;

public final class P0 {

    /* renamed from: c  reason: collision with root package name */
    public static final P0 f816c = new P0(100);

    /* renamed from: a  reason: collision with root package name */
    public final EnumMap f817a;

    /* renamed from: b  reason: collision with root package name */
    public final int f818b;

    public P0(int i6) {
        EnumMap enumMap = new EnumMap(O0.class);
        this.f817a = enumMap;
        O0 o02 = O0.AD_STORAGE;
        M0 m02 = M0.UNINITIALIZED;
        enumMap.put(o02, m02);
        enumMap.put(O0.ANALYTICS_STORAGE, m02);
        this.f818b = i6;
    }

    public static String a(int i6) {
        if (i6 == -30) {
            return "TCF";
        }
        if (i6 == -20) {
            return "API";
        }
        if (i6 == -10) {
            return "MANIFEST";
        }
        if (i6 == 0) {
            return "1P_API";
        }
        if (i6 == 30) {
            return "1P_INIT";
        }
        if (i6 == 90) {
            return "REMOTE_CONFIG";
        }
        if (i6 != 100) {
            return "OTHER";
        }
        return "UNKNOWN";
    }

    public static P0 b(int i6, Bundle bundle) {
        if (bundle == null) {
            return new P0(i6);
        }
        EnumMap enumMap = new EnumMap(O0.class);
        for (O0 o02 : N0.STORAGE.f792r) {
            enumMap.put(o02, d(bundle.getString(o02.f799r)));
        }
        return new P0(enumMap, i6);
    }

    public static P0 c(int i6, String str) {
        String str2;
        EnumMap enumMap = new EnumMap(O0.class);
        N0 n0 = N0.STORAGE;
        int i7 = 0;
        while (true) {
            O0[] o0Arr = n0.f792r;
            if (i7 >= o0Arr.length) {
                return new P0(enumMap, i6);
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            O0 o02 = o0Arr[i7];
            int i8 = i7 + 2;
            if (i8 < str2.length()) {
                enumMap.put(o02, e(str2.charAt(i8)));
            } else {
                enumMap.put(o02, M0.UNINITIALIZED);
            }
            i7++;
        }
    }

    public static M0 d(String str) {
        M0 m02 = M0.UNINITIALIZED;
        if (str == null) {
            return m02;
        }
        if (str.equals("granted")) {
            return M0.GRANTED;
        }
        if (str.equals("denied")) {
            return M0.DENIED;
        }
        return m02;
    }

    public static M0 e(char c2) {
        if (c2 == '+') {
            return M0.POLICY;
        }
        if (c2 == '0') {
            return M0.DENIED;
        }
        if (c2 != '1') {
            return M0.UNINITIALIZED;
        }
        return M0.GRANTED;
    }

    public static char h(M0 m02) {
        if (m02 == null) {
            return '-';
        }
        int ordinal = m02.ordinal();
        if (ordinal == 1) {
            return '+';
        }
        if (ordinal == 2) {
            return '0';
        }
        if (ordinal != 3) {
            return '-';
        }
        return '1';
    }

    public static boolean l(int i6, int i7) {
        int i8 = -30;
        if (i6 == -20) {
            if (i7 == -30) {
                return true;
            }
            i6 = -20;
        }
        if (i6 != -30) {
            i8 = i6;
        } else if (i7 == -20) {
            return true;
        }
        if (i8 != i7 && i6 >= i7) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof P0)) {
            return false;
        }
        P0 p02 = (P0) obj;
        for (O0 o02 : N0.STORAGE.f792r) {
            if (this.f817a.get(o02) != p02.f817a.get(o02)) {
                return false;
            }
        }
        if (this.f818b == p02.f818b) {
            return true;
        }
        return false;
    }

    public final String f() {
        int ordinal;
        StringBuilder sb = new StringBuilder("G1");
        for (O0 o02 : N0.STORAGE.f792r) {
            M0 m02 = (M0) this.f817a.get(o02);
            char c2 = '-';
            if (!(m02 == null || (ordinal = m02.ordinal()) == 0)) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c2 = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c2 = '1';
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (O0 o02 : N0.STORAGE.f792r) {
            sb.append(h((M0) this.f817a.get(o02)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        int i6 = this.f818b * 17;
        for (M0 hashCode : this.f817a.values()) {
            i6 = (i6 * 31) + hashCode.hashCode();
        }
        return i6;
    }

    public final boolean i(O0 o02) {
        if (((M0) this.f817a.get(o02)) == M0.DENIED) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.P0 j(B2.P0 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<B2.O0> r1 = B2.O0.class
            r0.<init>(r1)
            B2.N0 r1 = B2.N0.STORAGE
            B2.O0[] r1 = r1.f792r
            int r2 = r1.length
            r3 = 0
        L_0x000d:
            if (r3 >= r2) goto L_0x0048
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f817a
            java.lang.Object r5 = r5.get(r4)
            B2.M0 r5 = (B2.M0) r5
            java.util.EnumMap r6 = r9.f817a
            java.lang.Object r6 = r6.get(r4)
            B2.M0 r6 = (B2.M0) r6
            if (r5 != 0) goto L_0x0024
            goto L_0x0031
        L_0x0024:
            if (r6 == 0) goto L_0x0040
            B2.M0 r7 = B2.M0.UNINITIALIZED
            if (r5 != r7) goto L_0x002b
            goto L_0x0031
        L_0x002b:
            if (r6 == r7) goto L_0x0040
            B2.M0 r7 = B2.M0.POLICY
            if (r5 != r7) goto L_0x0033
        L_0x0031:
            r5 = r6
            goto L_0x0040
        L_0x0033:
            if (r6 == r7) goto L_0x0040
            B2.M0 r7 = B2.M0.DENIED
            if (r5 == r7) goto L_0x003f
            if (r6 != r7) goto L_0x003c
            goto L_0x003f
        L_0x003c:
            B2.M0 r5 = B2.M0.GRANTED
            goto L_0x0040
        L_0x003f:
            r5 = r7
        L_0x0040:
            if (r5 == 0) goto L_0x0045
            r0.put(r4, r5)
        L_0x0045:
            int r3 = r3 + 1
            goto L_0x000d
        L_0x0048:
            B2.P0 r9 = new B2.P0
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.P0.j(B2.P0):B2.P0");
    }

    public final P0 k(P0 p02) {
        EnumMap enumMap = new EnumMap(O0.class);
        for (O0 o02 : N0.STORAGE.f792r) {
            M0 m02 = (M0) this.f817a.get(o02);
            if (m02 == M0.UNINITIALIZED) {
                m02 = (M0) p02.f817a.get(o02);
            }
            if (m02 != null) {
                enumMap.put(o02, m02);
            }
        }
        return new P0(enumMap, this.f818b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.f818b));
        for (O0 o02 : N0.STORAGE.f792r) {
            sb.append(",");
            sb.append(o02.f799r);
            sb.append("=");
            M0 m02 = (M0) this.f817a.get(o02);
            if (m02 == null) {
                m02 = M0.UNINITIALIZED;
            }
            sb.append(m02);
        }
        return sb.toString();
    }

    public P0(EnumMap enumMap, int i6) {
        EnumMap enumMap2 = new EnumMap(O0.class);
        this.f817a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f818b = i6;
    }
}
