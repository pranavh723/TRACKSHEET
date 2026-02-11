package k3;

import B2.Q0;
import K2.b;
import K2.c;
import K2.e;
import K2.g;
import K2.i;
import Y0.P;
import android.os.Bundle;

/* renamed from: k3.a  reason: case insensitive filesystem */
public abstract class C2381a {

    /* renamed from: a  reason: collision with root package name */
    public static final g f20262a;

    /* renamed from: b  reason: collision with root package name */
    public static final i f20263b;

    /* renamed from: c  reason: collision with root package name */
    public static final i f20264c;

    /* renamed from: d  reason: collision with root package name */
    public static final i f20265d;

    /* renamed from: e  reason: collision with root package name */
    public static final i f20266e;

    /* renamed from: f  reason: collision with root package name */
    public static final i f20267f;

    static {
        int i6 = g.f2570t;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}, 0, objArr, 6, 9);
        f20262a = g.l(15, objArr);
        c cVar = e.f2566s;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        P.c(7, objArr2);
        f20263b = e.k(7, objArr2);
        Object[] objArr3 = {"auto", "app", "am"};
        P.c(3, objArr3);
        f20264c = e.k(3, objArr3);
        Object[] objArr4 = {"_r", "_dbg"};
        P.c(2, objArr4);
        f20265d = e.k(2, objArr4);
        b bVar = new b();
        bVar.b(Q0.f833i);
        bVar.b(Q0.j);
        bVar.f2558c = true;
        f20266e = e.k(bVar.f2557b, (Object[]) bVar.f2559d);
        Object[] objArr5 = {"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"};
        P.c(2, objArr5);
        f20267f = e.k(2, objArr5);
    }

    public static boolean a(String str) {
        if (!f20264c.contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean b(Bundle bundle, String str) {
        if (!f20263b.contains(str)) {
            if (bundle == null) {
                return true;
            }
            i iVar = f20265d;
            int i6 = iVar.f2576u;
            int i7 = 0;
            while (i7 < i6) {
                boolean containsKey = bundle.containsKey((String) iVar.get(i7));
                i7++;
                if (containsKey) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            if (str.equals("fcm") || str.equals("frc")) {
                return true;
            }
        } else if ("_ln".equals(str2)) {
            if (str.equals("fcm") || str.equals("fiam")) {
                return true;
            }
        } else if (!f20266e.contains(str2)) {
            i iVar = f20267f;
            int i6 = iVar.f2576u;
            int i7 = 0;
            while (i7 < i6) {
                boolean matches = str2.matches((String) iVar.get(i7));
                i7++;
                if (matches) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(java.lang.String r5, java.lang.String r6, android.os.Bundle r7) {
        /*
            java.lang.String r0 = "_cmp"
            boolean r6 = r0.equals(r6)
            r0 = 1
            if (r6 != 0) goto L_0x000a
            return r0
        L_0x000a:
            boolean r6 = a(r5)
            r1 = 0
            if (r6 != 0) goto L_0x0012
            goto L_0x0067
        L_0x0012:
            if (r7 != 0) goto L_0x0015
            goto L_0x0067
        L_0x0015:
            K2.i r6 = f20265d
            int r2 = r6.f2576u
            r3 = r1
        L_0x001a:
            if (r3 >= r2) goto L_0x002b
            java.lang.Object r4 = r6.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r7.containsKey(r4)
            int r3 = r3 + 1
            if (r4 == 0) goto L_0x001a
            goto L_0x0067
        L_0x002b:
            int r6 = r5.hashCode()
            r2 = 101200(0x18b50, float:1.41811E-40)
            r3 = 2
            if (r6 == r2) goto L_0x0054
            r2 = 101230(0x18b6e, float:1.41853E-40)
            if (r6 == r2) goto L_0x004a
            r2 = 3142703(0x2ff42f, float:4.403865E-39)
            if (r6 == r2) goto L_0x0040
            goto L_0x005e
        L_0x0040:
            java.lang.String r6 = "fiam"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x005e
            r5 = r3
            goto L_0x005f
        L_0x004a:
            java.lang.String r6 = "fdl"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x005e
            r5 = r0
            goto L_0x005f
        L_0x0054:
            java.lang.String r6 = "fcm"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x005e
            r5 = r1
            goto L_0x005f
        L_0x005e:
            r5 = -1
        L_0x005f:
            java.lang.String r6 = "_cis"
            if (r5 == 0) goto L_0x0074
            if (r5 == r0) goto L_0x006e
            if (r5 == r3) goto L_0x0068
        L_0x0067:
            return r1
        L_0x0068:
            java.lang.String r5 = "fiam_integration"
            r7.putString(r6, r5)
            return r0
        L_0x006e:
            java.lang.String r5 = "fdl_integration"
            r7.putString(r6, r5)
            return r0
        L_0x0074:
            java.lang.String r5 = "fcm_integration"
            r7.putString(r6, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.C2381a.d(java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }
}
