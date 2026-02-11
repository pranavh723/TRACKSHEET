package z4;

import A.d;
import A4.c;
import A4.i;
import B4.a;
import B4.b;
import M1.C0153n;
import P2.C0348a;
import P5.m;
import U2.e;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.CancellationSignal;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.measurement.D0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import n.Q0;
import u3.C2694i;

/* renamed from: z4.e  reason: case insensitive filesystem */
public final class C2960e {

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f23166f = StandardCharsets.UTF_8;

    /* renamed from: a  reason: collision with root package name */
    public C2961f f23167a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f23168b;

    /* renamed from: c  reason: collision with root package name */
    public SharedPreferences f23169c;

    /* renamed from: d  reason: collision with root package name */
    public i f23170d;

    /* renamed from: e  reason: collision with root package name */
    public C0153n f23171e;

    public C2960e(Context context) {
        this.f23168b = context.getApplicationContext();
    }

    public static void a(C2960e eVar, b bVar, SharedPreferences sharedPreferences) {
        eVar.getClass();
        int i6 = 0;
        for (Map.Entry entry : ((HashMap) bVar.getAll()).entrySet()) {
            Object value = entry.getValue();
            String str = (String) entry.getKey();
            if (value instanceof String) {
                String str2 = (String) value;
                if (str.contains(eVar.f23167a.f23173b)) {
                    sharedPreferences.edit().putString(str, Base64.encodeToString(eVar.f23170d.i(str2.getBytes(f23166f)), 0)).apply();
                    a aVar = (a) bVar.edit();
                    aVar.remove(str);
                    aVar.apply();
                    i6++;
                    StringBuilder sb = new StringBuilder("Migrated key: ");
                    sb.append(str.replaceFirst(eVar.f23167a.f23173b + '_', ""));
                    Log.d("FlutterSecureStorage", sb.toString());
                }
            }
        }
        Log.i("FlutterSecureStorage", "Migration complete: " + i6 + " items migrated from EncryptedSharedPreferences to custom cipher storage");
    }

    public static void e(HashMap hashMap, SharedPreferences sharedPreferences, i iVar) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i6 = 0;
        for (Map.Entry entry : hashMap.entrySet()) {
            try {
                edit.putString((String) entry.getKey(), Base64.encodeToString(iVar.i(((String) entry.getValue()).getBytes(f23166f)), 0));
                i6++;
            } catch (Exception e4) {
                Log.e("FlutterSecureStorage", "Failed to encrypt key: " + ((String) entry.getKey()), e4);
                throw new Exception("Failed to encrypt data with current cipher for key: " + ((String) entry.getKey()), e4);
            }
        }
        edit.apply();
        Log.d("FlutterSecureStorage", "Successfully encrypted and saved " + i6 + " items with current cipher");
    }

    public final void b(Cipher cipher, C2966k kVar) {
        boolean z3 = this.f23167a.f23177f;
        int i6 = Build.VERSION.SDK_INT;
        Context context = this.f23168b;
        if (i6 < 28) {
            if (z3) {
                throw new Exception("BIOMETRIC_UNAVAILABLE: Biometric authentication requires Android 9 (API 28) or higher");
            }
        } else if (!j()) {
            if (!z3) {
                Log.w("FlutterSecureStorage", "Device has no security. Biometric authentication will be skipped (enforceBiometrics=false).");
            } else {
                throw new Exception("BIOMETRIC_UNAVAILABLE: Device has no PIN, pattern, password, or biometric enrolled. Please secure your device in Settings.");
            }
        } else if (i6 >= 30) {
            BiometricManager b6 = io.flutter.plugin.editing.a.b(context.getSystemService(io.flutter.plugin.editing.a.k()));
            if (b6 != null) {
                int c2 = b6.canAuthenticate(32783);
                if (c2 != 0) {
                    if (c2 != 1) {
                        if (c2 != 11) {
                            if (c2 != 12) {
                                if (c2 != 15) {
                                    if (z3) {
                                        throw new Exception(d.h(c2, "BIOMETRIC_UNAVAILABLE: Unknown biometric status (code: ", ")"));
                                    }
                                } else if (z3) {
                                    throw new Exception("BIOMETRIC_UNAVAILABLE: Security update required for biometric authentication");
                                }
                            } else if (z3) {
                                throw new Exception("BIOMETRIC_UNAVAILABLE: No biometric hardware detected on this device");
                            }
                        } else if (z3) {
                            throw new Exception("BIOMETRIC_UNAVAILABLE: No fingerprint or face enrolled. Please enroll in Settings.");
                        }
                    } else if (z3) {
                        throw new Exception("BIOMETRIC_UNAVAILABLE: Biometric hardware temporarily unavailable");
                    }
                    Log.w("FlutterSecureStorage", "Biometric check failed with code " + c2 + ", but continuing (enforceBiometrics=false)");
                }
            } else if (z3) {
                throw new Exception("BIOMETRIC_UNAVAILABLE: BiometricManager not available on this device");
            }
        }
        if (i6 >= 28) {
            BiometricPrompt.CryptoObject e4 = C2956a.e(cipher);
            C2956a.h();
            BiometricPrompt.Builder k5 = C2956a.b(context).setTitle(this.f23167a.f23178g).setSubtitle(this.f23167a.f23179h);
            if (i6 >= 30) {
                k5.setAllowedAuthenticators(32783);
            }
            k5.build().authenticate(e4, new CancellationSignal(), Executors.newSingleThreadExecutor(), new C2959d(kVar));
        } else if (z3) {
            throw new Exception("BIOMETRIC_UNAVAILABLE: Biometric authentication requires Android 9 (API 28) or higher");
        }
    }

    public final HashMap c(SharedPreferences sharedPreferences, i iVar) {
        HashMap hashMap = new HashMap();
        int i6 = 0;
        for (Map.Entry next : sharedPreferences.getAll().entrySet()) {
            String str = (String) next.getKey();
            Object value = next.getValue();
            if ((value instanceof String) && str.contains(this.f23167a.f23173b)) {
                try {
                    hashMap.put(str, new String(iVar.A(Base64.decode((String) value, 0)), f23166f));
                    i6++;
                } catch (Exception e4) {
                    Log.e("FlutterSecureStorage", "Failed to decrypt key: ".concat(str), e4);
                    throw new Exception("Failed to decrypt existing data with saved cipher for key: ".concat(str), e4);
                }
            }
        }
        Log.d("FlutterSecureStorage", "Successfully decrypted " + i6 + " items with saved cipher");
        return hashMap;
    }

    public final void d(SharedPreferences sharedPreferences, C2966k kVar) {
        Context context = this.f23168b;
        try {
            C0153n nVar = this.f23171e;
            ((c) nVar.f3024u).f300r.c(context, (C2961f) nVar.f3026w).d();
            Log.i("FlutterSecureStorage", "Deleted key from AndroidKeyStore");
        } catch (Exception e4) {
            try {
                Log.w("FlutterSecureStorage", "Failed to delete key from AndroidKeyStore (may not exist)", e4);
            } catch (Exception e6) {
                Log.e("FlutterSecureStorage", "Failed to clean up after key mismatch", e6);
                kVar.e(e6);
                return;
            }
        }
        context.getSharedPreferences(this.f23167a.f23172a, 0).edit().clear().apply();
        Log.d("FlutterSecureStorage", "Deleted all encrypted data");
        context.getSharedPreferences("FlutterSecureKeyStorage", 0).edit().clear().apply();
        Log.d("FlutterSecureStorage", "Deleted wrapped keys from SharedPreferences");
        SharedPreferences.Editor edit = sharedPreferences.edit();
        this.f23171e.n(edit);
        edit.apply();
        Log.d("FlutterSecureStorage", "Updated algorithm markers to current");
        Log.w("FlutterSecureStorage", "All data deleted. Reinitializing with new algorithm...");
        i(sharedPreferences, kVar);
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [java.lang.Object, com.google.android.gms.internal.measurement.D0] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0069  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.content.SharedPreferences r10, z4.C2966k r11, java.security.GeneralSecurityException r12, java.lang.String r13) {
        /*
            r9 = this;
            java.lang.String r0 = "Key mismatch detected during cipher initialization: "
            java.lang.String r0 = r0.concat(r13)
            java.lang.String r1 = "FlutterSecureStorage"
            android.util.Log.e(r1, r0, r12)
            java.lang.String r0 = "This typically occurs after an algorithm change."
            android.util.Log.e(r1, r0)
            java.lang.String r0 = "Stored key cannot be decrypted with current algorithm."
            android.util.Log.e(r1, r0)
            z4.f r0 = r9.f23167a
            boolean r0 = r0.f23175d
            if (r0 == 0) goto L_0x00bd
            java.lang.String r12 = "migrateOnAlgorithmChange is enabled. Attempting data migration..."
            android.util.Log.i(r1, r12)
            z4.f r12 = r9.f23167a
            java.lang.String r12 = r12.f23172a
            android.content.Context r0 = r9.f23168b
            r2 = 0
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r12, r2)
            com.google.android.gms.internal.measurement.D0 r8 = new com.google.android.gms.internal.measurement.D0
            r8.<init>()
            r8.f18115u = r9
            r8.f18112r = r10
            r8.f18113s = r11
            r8.f18114t = r13
            java.lang.String r11 = "Detected biometric migration: FROM="
            java.lang.String r12 = "Detected non-biometric migration: FROM="
            java.lang.String r13 = "Starting data migration from saved to current cipher algorithms..."
            android.util.Log.i(r1, r13)
            M1.n r13 = r9.f23171e     // Catch:{ Exception -> 0x00aa }
            A4.a r13 = r13.g(r0)     // Catch:{ Exception -> 0x00aa }
            java.lang.String r13 = r13.toString()     // Catch:{ Exception -> 0x00aa }
            z4.f r0 = r9.f23167a     // Catch:{ Exception -> 0x00aa }
            java.lang.String r0 = r0.j     // Catch:{ Exception -> 0x00aa }
            r3 = 1
            java.lang.String r4 = "BIOMETRIC"
            if (r13 == 0) goto L_0x005e
            boolean r6 = r13.contains(r4)     // Catch:{ Exception -> 0x008a }
            if (r6 == 0) goto L_0x005e
            r6 = r3
            goto L_0x005f
        L_0x005c:
            r3 = r9
            goto L_0x00ad
        L_0x005e:
            r6 = r2
        L_0x005f:
            if (r0 == 0) goto L_0x0069
            boolean r4 = r0.contains(r4)     // Catch:{ Exception -> 0x008a }
            if (r4 == 0) goto L_0x0069
            r7 = r3
            goto L_0x006a
        L_0x0069:
            r7 = r2
        L_0x006a:
            java.lang.String r2 = ", TO="
            if (r6 != 0) goto L_0x008d
            if (r7 == 0) goto L_0x0071
            goto L_0x008d
        L_0x0071:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x008a }
            r11.<init>(r12)     // Catch:{ Exception -> 0x008a }
            r11.append(r13)     // Catch:{ Exception -> 0x008a }
            r11.append(r2)     // Catch:{ Exception -> 0x008a }
            r11.append(r0)     // Catch:{ Exception -> 0x008a }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x008a }
            android.util.Log.i(r1, r11)     // Catch:{ Exception -> 0x008a }
            r9.o(r10, r5, r8)     // Catch:{ Exception -> 0x008a }
            return
        L_0x008a:
            r0 = move-exception
            r10 = r0
            goto L_0x005c
        L_0x008d:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00aa }
            r12.<init>(r11)     // Catch:{ Exception -> 0x00aa }
            r12.append(r13)     // Catch:{ Exception -> 0x00aa }
            r12.append(r2)     // Catch:{ Exception -> 0x00aa }
            r12.append(r0)     // Catch:{ Exception -> 0x00aa }
            java.lang.String r11 = r12.toString()     // Catch:{ Exception -> 0x00aa }
            android.util.Log.i(r1, r11)     // Catch:{ Exception -> 0x00aa }
            r3 = r9
            r4 = r10
            r3.k(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00a8 }
            return
        L_0x00a8:
            r0 = move-exception
            goto L_0x00ac
        L_0x00aa:
            r0 = move-exception
            r3 = r9
        L_0x00ac:
            r10 = r0
        L_0x00ad:
            java.lang.String r11 = "Failed to start migration"
            android.util.Log.e(r1, r11, r10)
            java.lang.Exception r11 = new java.lang.Exception
            java.lang.String r12 = "Migration initialization failed"
            r11.<init>(r12, r10)
            r8.e(r11)
            return
        L_0x00bd:
            r3 = r9
            r4 = r10
            java.lang.String r10 = "migrateOnAlgorithmChange is disabled. Skipping data migration."
            android.util.Log.w(r1, r10)
            z4.f r10 = r3.f23167a
            boolean r10 = r10.f23174c
            if (r10 == 0) goto L_0x00d3
            java.lang.String r10 = "resetOnError is enabled. Deleting all data and keys to recover."
            android.util.Log.w(r1, r10)
            r9.d(r4, r11)
            return
        L_0x00d3:
            java.lang.String r10 = "Set resetOnError=true to automatically delete data and recover."
            android.util.Log.e(r1, r10)
            java.lang.String r10 = "Or set migrateOnAlgorithmChange=true to preserve data during algorithm changes."
            android.util.Log.e(r1, r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Key mismatch after algorithm change ("
            r10.<init>(r0)
            java.lang.String r0 = "). Enable migrateOnAlgorithmChange=true to preserve data, or resetOnError=true to delete."
            java.lang.String r10 = n.C2477s.h(r10, r13, r0)
            java.lang.Exception r13 = new java.lang.Exception
            r13.<init>(r10, r12)
            r11.e(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.C2960e.f(android.content.SharedPreferences, z4.k, java.security.GeneralSecurityException, java.lang.String):void");
    }

    public final boolean g(String str, String str2, Exception exc) {
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z3 = this.f23167a.f23174c;
        if (str2 != null) {
            str3 = d.k("key '", str2, "'");
        } else {
            str3 = "all data";
        }
        if (z3) {
            str4 = "Attempting to delete corrupted data and retry...";
        } else {
            str4 = "Set resetOnError=true to automatically delete corrupted data.";
        }
        Log.e("FlutterSecureStorage", "Storage operation '" + str + "' failed for " + str3 + ". " + str4, exc);
        if (!z3) {
            return false;
        }
        if (str2 != null) {
            try {
                SharedPreferences.Editor edit = this.f23169c.edit();
                edit.remove(str2);
                edit.apply();
            } catch (Exception e4) {
                if (str2 != null) {
                    str6 = "delete data for key";
                } else {
                    str6 = "delete all data";
                }
                Log.e("FlutterSecureStorage", "Failed to " + str6 + " during error handling.", e4);
                return false;
            }
        } else {
            SharedPreferences.Editor edit2 = this.f23169c.edit();
            edit2.clear();
            edit2.apply();
        }
        if (str2 != null) {
            str5 = "Data for key has been deleted";
        } else {
            str5 = "All data has been deleted";
        }
        Log.w("FlutterSecureStorage", str5.concat(" completed. Retrying operation..."));
        return true;
    }

    public final b h(Context context) {
        context.getApplicationContext();
        KeyGenParameterSpec build = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings(new String[]{"NoPadding"}).setBlockModes(new String[]{"GCM"}).setKeySize(256).build();
        if (!"_androidx_security_master_key_".equals(B4.c.a(build))) {
            throw new IllegalArgumentException("KeyGenParamSpec's key alias does not match provided alias (_androidx_security_master_key_ vs " + B4.c.a(build));
        } else if (build == null) {
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        } else if (build.getKeySize() != 256) {
            throw new IllegalArgumentException("invalid key size, want 256 bits got " + build.getKeySize() + " bits");
        } else if (!Arrays.equals(build.getBlockModes(), new String[]{"GCM"})) {
            throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(build.getBlockModes()));
        } else if (build.getPurposes() != 3) {
            throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + build.getPurposes());
        } else if (!Arrays.equals(build.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(build.getEncryptionPaddings()));
        } else if (!build.isUserAuthenticationRequired() || build.getUserAuthenticationValidityDurationSeconds() >= 1) {
            synchronized (B4.d.f1449a) {
                String keystoreAlias = build.getKeystoreAlias();
                KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
                instance.load((KeyStore.LoadStoreParameter) null);
                if (!instance.containsAlias(keystoreAlias)) {
                    try {
                        KeyGenerator instance2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                        instance2.init(build);
                        instance2.generateKey();
                    } catch (ProviderException e4) {
                        throw new GeneralSecurityException(e4.getMessage(), e4);
                    }
                }
            }
            String keystoreAlias2 = build.getKeystoreAlias();
            String str = this.f23167a.f23172a;
            e.a();
            C0348a.a();
            Context applicationContext = context.getApplicationContext();
            Q0 q02 = new Q0(1);
            q02.f20650w = m.v("AES256_SIV");
            if (applicationContext != null) {
                q02.f20645r = applicationContext;
                q02.f20646s = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
                q02.f20647t = str;
                String j = d.j("android-keystore://", keystoreAlias2);
                if (j.startsWith("android-keystore://")) {
                    q02.f20648u = j;
                    s2.e a6 = q02.b().a();
                    Q0 q03 = new Q0(1);
                    q03.f20650w = m.v("AES256_GCM");
                    q03.f20645r = applicationContext;
                    q03.f20646s = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
                    q03.f20647t = str;
                    String j5 = d.j("android-keystore://", keystoreAlias2);
                    if (j5.startsWith("android-keystore://")) {
                        q03.f20648u = j5;
                        O2.a aVar = (O2.a) q03.b().a().b0(O2.a.class);
                        return new b(str, applicationContext.getSharedPreferences(str, 0), aVar, (O2.b) a6.b0(O2.b.class));
                    }
                    throw new IllegalArgumentException("key URI must start with android-keystore://");
                }
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            throw new IllegalArgumentException("need an Android context");
        } else {
            throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
        }
    }

    public final void i(SharedPreferences sharedPreferences, C2966k kVar) {
        Context context = this.f23168b;
        try {
            C2961f fVar = this.f23167a;
            C0153n nVar = new C0153n(sharedPreferences, fVar.f23180i, fVar.j, fVar);
            this.f23171e = nVar;
            if (nVar.k()) {
                Log.w("FlutterSecureStorage", "Algorithm changed detected.");
                f(sharedPreferences, kVar, (GeneralSecurityException) null, "Algorithm changed detected");
                return;
            }
            C0153n nVar2 = this.f23171e;
            Cipher a6 = ((c) nVar2.f3024u).f300r.c(context, (C2961f) nVar2.f3026w).a(context);
            boolean z3 = this.f23167a.f23177f;
            boolean j = j();
            if (a6 != null && Build.VERSION.SDK_INT >= 28) {
                if (z3 || j) {
                    b(a6, new C2694i(15, this, kVar));
                    return;
                }
            }
            this.f23170d = this.f23171e.d(context, a6);
            kVar.c((Object) null);
        } catch (BadPaddingException e4) {
            f(sharedPreferences, kVar, e4, "Bad padding, wrong key for cipher algorithm");
        } catch (InvalidKeyException e6) {
            f(sharedPreferences, kVar, e6, "Invalid key, key type incompatible with cipher");
        } catch (IllegalBlockSizeException e7) {
            f(sharedPreferences, kVar, e7, "Illegal block size, wrong cipher configuration");
        } catch (NoSuchAlgorithmException e8) {
            Log.e("FlutterSecureStorage", "Cryptographic algorithm not available on this device", e8);
            kVar.e(new Exception("Required cryptographic algorithm not supported by device.", e8));
        } catch (Exception e9) {
            Log.e("FlutterSecureStorage", "Failed to initialize storage cipher", e9);
            kVar.e(e9);
        }
    }

    public final boolean j() {
        KeyguardManager keyguardManager = (KeyguardManager) this.f23168b.getSystemService("keyguard");
        if (keyguardManager == null || !keyguardManager.isDeviceSecure()) {
            return false;
        }
        return true;
    }

    public final void k(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, boolean z3, boolean z6, D0 d02) {
        Log.i("FlutterSecureStorage", "Starting biometric migration (authentication required)...");
        Log.i("FlutterSecureStorage", "Migration direction: FROM biometric=" + z3 + ", TO biometric=" + z6);
        if (z3 && !z6) {
            try {
                Log.i("FlutterSecureStorage", "You will be prompted to authenticate with your OLD biometric settings to decrypt existing data.");
                m(sharedPreferences, sharedPreferences2, d02);
            } catch (Exception e4) {
                Log.e("FlutterSecureStorage", "Biometric migration failed", e4);
                d02.e(new Exception("Biometric migration failed", e4));
            }
        } else if (z3 || !z6) {
            Log.i("FlutterSecureStorage", "You will be prompted to authenticate twice (once for decrypt, once for encrypt).");
            l(sharedPreferences, sharedPreferences2, d02);
        } else {
            Log.i("FlutterSecureStorage", "You will be prompted to authenticate with your NEW biometric settings to encrypt data.");
            n(sharedPreferences, sharedPreferences2, d02);
        }
    }

    public final void l(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, D0 d02) {
        D0 d03;
        Context context = this.f23168b;
        try {
            Log.d("FlutterSecureStorage", "Step 1/7: Getting saved biometric cipher...");
            Cipher a6 = this.f23171e.g(context).a(context);
            if (a6 != null) {
                Log.i("FlutterSecureStorage", "Authenticating with OLD biometric cipher to decrypt data...");
                d03 = d02;
                try {
                    b(a6, new C2957b(this, a6, sharedPreferences2, sharedPreferences, d03, 1));
                } catch (Exception e4) {
                    e = e4;
                    Exception exc = e;
                    Log.e("FlutterSecureStorage", "Failed to initialize biometric-to-biometric migration", exc);
                    d03.e(exc);
                }
            } else {
                D0 d04 = d02;
                throw new Exception("Failed to get saved biometric cipher");
            }
        } catch (Exception e6) {
            e = e6;
            d03 = d02;
            Exception exc2 = e;
            Log.e("FlutterSecureStorage", "Failed to initialize biometric-to-biometric migration", exc2);
            d03.e(exc2);
        }
    }

    public final void m(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, D0 d02) {
        D0 d03;
        Context context = this.f23168b;
        try {
            Log.d("FlutterSecureStorage", "Step 1/6: Getting saved biometric cipher...");
            Cipher a6 = this.f23171e.g(context).a(context);
            if (a6 != null) {
                Log.i("FlutterSecureStorage", "Authenticating with OLD biometric cipher to decrypt data...");
                d03 = d02;
                try {
                    b(a6, new C2957b(this, a6, sharedPreferences2, sharedPreferences, d03, 0));
                } catch (Exception e4) {
                    e = e4;
                    Exception exc = e;
                    Log.e("FlutterSecureStorage", "Failed to initialize biometric migration", exc);
                    d03.e(exc);
                }
            } else {
                D0 d04 = d02;
                throw new Exception("Failed to get saved biometric cipher");
            }
        } catch (Exception e6) {
            e = e6;
            d03 = d02;
            Exception exc2 = e;
            Log.e("FlutterSecureStorage", "Failed to initialize biometric migration", exc2);
            d03.e(exc2);
        }
    }

    public final void n(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, D0 d02) {
        Exception exc;
        D0 d03;
        boolean z3;
        Context context = this.f23168b;
        try {
            Log.d("FlutterSecureStorage", "Step 1/6: Decrypting all data with saved non-biometric cipher...");
            i h6 = this.f23171e.h(context, (Cipher) null);
            HashMap c2 = c(sharedPreferences2, h6);
            Log.d("FlutterSecureStorage", "Step 2/6: Deleting old RSA key from Android KeyStore...");
            C0153n nVar = this.f23171e;
            if (((c) nVar.f3022s) != ((c) nVar.f3024u)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                try {
                    nVar.g(context).d();
                    h6.v(context);
                    Log.d("FlutterSecureStorage", "Old key deleted from KeyStore");
                } catch (Exception e4) {
                    try {
                        Log.w("FlutterSecureStorage", "Failed to delete old key from KeyStore (may not exist)", e4);
                    } catch (Exception e6) {
                        exc = e6;
                        d03 = d02;
                    }
                }
            }
            Log.d("FlutterSecureStorage", "Step 3/6: Updating algorithm markers to current...");
            q(sharedPreferences);
            Log.d("FlutterSecureStorage", "Step 4/6: Getting current biometric cipher...");
            C0153n nVar2 = this.f23171e;
            Cipher a6 = ((c) nVar2.f3024u).f300r.c(context, (C2961f) nVar2.f3026w).a(context);
            if (a6 != null) {
                Log.i("FlutterSecureStorage", "Authenticating with NEW biometric cipher to encrypt data...");
                d03 = d02;
                try {
                    b(a6, new C2958c(this, a6, c2, sharedPreferences2, d03));
                } catch (Exception e7) {
                    e = e7;
                    exc = e;
                    Log.e("FlutterSecureStorage", "Failed to initialize biometric migration", exc);
                    d03.e(exc);
                }
            } else {
                D0 d04 = d02;
                throw new Exception("Failed to get current biometric cipher");
            }
        } catch (Exception e8) {
            e = e8;
            d03 = d02;
            exc = e;
            Log.e("FlutterSecureStorage", "Failed to initialize biometric migration", exc);
            d03.e(exc);
        }
    }

    public final void o(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, D0 d02) {
        boolean z3;
        Context context = this.f23168b;
        Log.i("FlutterSecureStorage", "Starting non-biometric migration (no authentication required)...");
        try {
            Log.d("FlutterSecureStorage", "Step 1/6: Initializing saved cipher...");
            i h6 = this.f23171e.h(context, (Cipher) null);
            Log.d("FlutterSecureStorage", "Step 2/6: Decrypting all data with saved cipher...");
            HashMap c2 = c(sharedPreferences2, h6);
            Log.d("FlutterSecureStorage", "Step 3/6: Deleting old RSA key from Android KeyStore...");
            C0153n nVar = this.f23171e;
            if (((c) nVar.f3022s) != ((c) nVar.f3024u)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                try {
                    nVar.g(context).d();
                    h6.v(context);
                    Log.d("FlutterSecureStorage", "Old key deleted from KeyStore");
                } catch (Exception e4) {
                    Log.w("FlutterSecureStorage", "Failed to delete old key from KeyStore (may not exist)", e4);
                }
            }
            Log.d("FlutterSecureStorage", "Step 4/6: Updating algorithm markers to current...");
            q(sharedPreferences);
            Log.d("FlutterSecureStorage", "Step 5/6: Initializing current cipher with fresh AES key...");
            i d6 = this.f23171e.d(context, (Cipher) null);
            if (c2.isEmpty()) {
                Log.i("FlutterSecureStorage", "Step 6/6: No data to migrate, continuing...");
            } else {
                Log.d("FlutterSecureStorage", "Step 6/6: Encrypting all data with current cipher...");
                e(c2, sharedPreferences2, d6);
            }
            this.f23170d = d6;
            Log.i("FlutterSecureStorage", "Non-biometric migration completed successfully! Migrated " + c2.size() + " items.");
            d02.c((Object) null);
        } catch (Exception e6) {
            Log.e("FlutterSecureStorage", "Non-biometric migration failed", e6);
            d02.e(new Exception("Non-biometric migration failed", e6));
        }
    }

    public final HashMap p() {
        String str;
        Map<String, ?> all = this.f23169c.getAll();
        HashMap hashMap = new HashMap();
        for (Map.Entry next : all.entrySet()) {
            if (((String) next.getKey()).contains(this.f23167a.f23173b)) {
                String replaceFirst = ((String) next.getKey()).replaceFirst(this.f23167a.f23173b + '_', "");
                C2961f fVar = this.f23167a;
                if (!fVar.f23176e || fVar.f23175d) {
                    String str2 = (String) next.getValue();
                    if (str2 == null) {
                        str = null;
                    } else {
                        str = new String(this.f23170d.A(Base64.decode(str2, 0)), f23166f);
                    }
                    hashMap.put(replaceFirst, str);
                } else {
                    hashMap.put(replaceFirst, (String) next.getValue());
                }
            }
        }
        return hashMap;
    }

    public final void q(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        this.f23171e.n(edit);
        edit.commit();
        Log.d("FlutterSecureStorage", "Algorithm markers updated to current");
    }

    public final void r(String str, String str2) {
        SharedPreferences.Editor edit = this.f23169c.edit();
        C2961f fVar = this.f23167a;
        if (!fVar.f23176e || fVar.f23175d) {
            edit.putString(str, Base64.encodeToString(this.f23170d.i(str2.getBytes(f23166f)), 0));
        } else {
            edit.putString(str, str2);
        }
        edit.apply();
    }
}
