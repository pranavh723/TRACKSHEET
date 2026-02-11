package X2;

import java.security.Provider;
import java.security.Security;

/* renamed from: X2.a  reason: case insensitive filesystem */
public abstract class C0443a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6653a = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    public static Provider a() {
        String[] strArr = f6653a;
        for (int i6 = 0; i6 < 3; i6++) {
            Provider provider = Security.getProvider(strArr[i6]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }
}
