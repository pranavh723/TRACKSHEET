package z4;

import java.util.Map;

/* renamed from: z4.f  reason: case insensitive filesystem */
public final class C2961f {

    /* renamed from: a  reason: collision with root package name */
    public final String f23172a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23173b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f23174c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f23175d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f23176e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f23177f;

    /* renamed from: g  reason: collision with root package name */
    public final String f23178g;

    /* renamed from: h  reason: collision with root package name */
    public final String f23179h;

    /* renamed from: i  reason: collision with root package name */
    public final String f23180i;
    public final String j;

    public C2961f(Map map) {
        this.f23172a = b("sharedPreferencesName", "FlutterSecureStorage", map);
        this.f23173b = b("preferencesKeyPrefix", "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg", map);
        this.f23174c = a("resetOnError", map, false);
        this.f23175d = a("migrateOnAlgorithmChange", map, true);
        this.f23176e = a("encryptedSharedPreferences", map, false);
        this.f23177f = a("enforceBiometrics", map, false);
        this.f23178g = b("prefOptionBiometricPromptTitle", "Authenticate to access", map);
        this.f23179h = b("prefOptionBiometricPromptSubtitle", "Use biometrics or device credentials", map);
        this.j = b("storageCipherAlgorithm", "AES_GCM_NoPadding", map);
        this.f23180i = b("keyCipherAlgorithm", "RSA_ECB_PKCS1Padding", map);
    }

    public static boolean a(String str, Map map, boolean z3) {
        Object obj = map.get(str);
        if (obj instanceof String) {
            return Boolean.parseBoolean((String) obj);
        }
        return z3;
    }

    public static String b(String str, String str2, Map map) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!str3.isEmpty()) {
                    return str3;
                }
            }
        }
        return str2;
    }

    public final String toString() {
        return "FlutterSecureStorageConfig{sharedPreferencesName='" + this.f23172a + "', sharedPreferencesKeyPrefix='" + this.f23173b + "', deleteOnFailure=" + this.f23174c + ", migrateOnAlgorithmChange=" + this.f23175d + ", enforceBiometrics=" + this.f23177f + '}';
    }
}
