package z4;

import android.content.Context;
import android.hardware.biometrics.BiometricPrompt;
import javax.crypto.Cipher;

/* renamed from: z4.a  reason: case insensitive filesystem */
public abstract /* synthetic */ class C2956a {
    public static /* bridge */ /* synthetic */ BiometricPrompt.AuthenticationResult a(Object obj) {
        return (BiometricPrompt.AuthenticationResult) obj;
    }

    public static /* synthetic */ BiometricPrompt.Builder b(Context context) {
        return new BiometricPrompt.Builder(context);
    }

    public static /* synthetic */ BiometricPrompt.CryptoObject e(Cipher cipher) {
        return new BiometricPrompt.CryptoObject(cipher);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(MethodInlineVisitor.java:57)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(MethodInlineVisitor.java:47)
        */
    public static /* synthetic */ void h() {
        /*
            android.hardware.biometrics.BiometricPrompt$Builder r0 = new android.hardware.biometrics.BiometricPrompt$Builder
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.C2956a.h():void");
    }

    public static /* bridge */ /* synthetic */ void j(Object obj) {
        BiometricPrompt.AuthenticationResult authenticationResult = (BiometricPrompt.AuthenticationResult) obj;
    }
}
