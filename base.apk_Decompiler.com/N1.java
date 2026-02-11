package B2;

import K2.c;
import K2.e;
import K2.i;
import K2.n;
import K2.p;
import Y0.P;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.T1;
import com.google.android.gms.internal.measurement.U1;

public abstract class N1 {

    /* renamed from: a  reason: collision with root package name */
    public static final i f793a;

    static {
        c cVar = e.f2566s;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        P.c(24, objArr);
        f793a = e.k(24, objArr);
    }

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static int b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    public static final boolean c(T1 t12, n nVar, n nVar2, p pVar, char[] cArr, int i6, int i7, int i8, String str, String str2, String str3, boolean z3, boolean z6) {
        char c2;
        M1 m1;
        int d6 = d(t12);
        if (d6 > 0 && !(i7 == 1 && i6 == 1)) {
            cArr[d6] = '2';
        }
        if (h(t12, nVar2) == U1.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c2 = '3';
        } else if (t12 == T1.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i8 == 1 && pVar.f2600u.equals(str)) {
            if (d6 > 0 && cArr[d6] != '2') {
                cArr[d6] = '1';
            }
            return true;
        } else {
            if (nVar.containsKey(t12) && (m1 = (M1) nVar.get(t12)) != null) {
                int ordinal = m1.ordinal();
                U1 u12 = U1.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (ordinal != 0) {
                    U1 u13 = U1.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                if (h(t12, nVar2) == u13) {
                                    return f(t12, cArr, str2, z3);
                                }
                                return g(t12, cArr, str3, z6);
                            }
                        } else if (h(t12, nVar2) == u12) {
                            return g(t12, cArr, str3, z6);
                        } else {
                            return f(t12, cArr, str2, z3);
                        }
                    } else if (h(t12, nVar2) != u13) {
                        return g(t12, cArr, str3, z6);
                    }
                } else if (h(t12, nVar2) != u12) {
                    return f(t12, cArr, str2, z3);
                }
                c2 = '8';
            }
            c2 = '0';
        }
        if (d6 <= 0 || cArr[d6] == '2') {
            return false;
        }
        cArr[d6] = c2;
        return false;
    }

    public static final int d(T1 t12) {
        if (t12 == T1.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (t12 == T1.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (t12 == T1.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        if (t12 == T1.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE) {
            return 4;
        }
        return -1;
    }

    public static final String e(T1 t12, String str, String str2) {
        String str3;
        String str4 = "0";
        if (TextUtils.isEmpty(str) || str.length() < t12.a()) {
            str3 = str4;
        } else {
            str3 = String.valueOf(str.charAt(t12.a() - 1));
        }
        if (!TextUtils.isEmpty(str2) && str2.length() >= t12.a()) {
            str4 = String.valueOf(str2.charAt(t12.a() - 1));
        }
        return String.valueOf(str3).concat(String.valueOf(str4));
    }

    public static final boolean f(T1 t12, char[] cArr, String str, boolean z3) {
        char c2;
        int d6 = d(t12);
        boolean z6 = false;
        if (!z3) {
            c2 = '4';
        } else if (str.length() < t12.a()) {
            c2 = '0';
        } else {
            char charAt = str.charAt(t12.a() - 1);
            char c6 = '1';
            if (charAt == '1') {
                z6 = true;
            }
            if (d6 > 0 && cArr[d6] != '2') {
                if (charAt != '1') {
                    c6 = '6';
                }
                cArr[d6] = c6;
            }
            return z6;
        }
        if (d6 > 0 && cArr[d6] != '2') {
            cArr[d6] = c2;
        }
        return false;
    }

    public static final boolean g(T1 t12, char[] cArr, String str, boolean z3) {
        char c2;
        int d6 = d(t12);
        boolean z6 = false;
        if (!z3) {
            c2 = '5';
        } else if (str.length() < t12.a()) {
            c2 = '0';
        } else {
            char charAt = str.charAt(t12.a() - 1);
            char c6 = '1';
            if (charAt == '1') {
                z6 = true;
            }
            if (d6 > 0 && cArr[d6] != '2') {
                if (charAt != '1') {
                    c6 = '7';
                }
                cArr[d6] = c6;
            }
            return z6;
        }
        if (d6 > 0 && cArr[d6] != '2') {
            cArr[d6] = c2;
        }
        return false;
    }

    public static final U1 h(T1 t12, n nVar) {
        Object obj = U1.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = nVar.get(t12);
        if (obj2 != null) {
            obj = obj2;
        }
        return (U1) obj;
    }
}
