package z4;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.util.Log;

/* renamed from: z4.d  reason: case insensitive filesystem */
public final class C2959d extends BiometricPrompt$AuthenticationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C2966k f23165a;

    public C2959d(C2966k kVar) {
        this.f23165a = kVar;
    }

    public final void onAuthenticationError(int i6, CharSequence charSequence) {
        super.onAuthenticationError(i6, charSequence);
        Log.e("FlutterSecureStorage", "Biometric authentication error [" + i6 + "]: " + charSequence);
        C2966k kVar = this.f23165a;
        kVar.e(new Exception("Biometric authentication error [" + i6 + "]: " + charSequence));
    }

    public final void onAuthenticationFailed() {
        super.onAuthenticationFailed();
        Log.w("FlutterSecureStorage", "Biometric authentication failed, user not recognized");
        this.f23165a.e(new Exception("Biometric authentication failed, user not recognized"));
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        super.onAuthenticationSucceeded(authenticationResult);
        this.f23165a.c(authenticationResult);
    }
}
