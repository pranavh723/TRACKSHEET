package z4;

import A4.c;
import A4.i;
import M1.C0153n;
import Y0.V;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.internal.measurement.D0;
import java.util.HashMap;
import javax.crypto.Cipher;

/* renamed from: z4.b  reason: case insensitive filesystem */
public final class C2957b implements C2966k {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f23153r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Cipher f23154s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f23155t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f23156u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ D0 f23157v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C2960e f23158w;

    public /* synthetic */ C2957b(C2960e eVar, Cipher cipher, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, D0 d02, int i6) {
        this.f23153r = i6;
        this.f23158w = eVar;
        this.f23154s = cipher;
        this.f23155t = sharedPreferences;
        this.f23156u = sharedPreferences2;
        this.f23157v = d02;
    }

    public final void c(Object obj) {
        boolean z3;
        boolean z6;
        switch (this.f23153r) {
            case 0:
                C2956a.j(obj);
                D0 d02 = this.f23157v;
                SharedPreferences sharedPreferences = this.f23155t;
                C2960e eVar = this.f23158w;
                try {
                    Log.d("FlutterSecureStorage", "Step 2/6: Decrypting all data with saved biometric cipher...");
                    C0153n nVar = eVar.f23171e;
                    Context context = eVar.f23168b;
                    i h6 = nVar.h(context, this.f23154s);
                    HashMap c2 = eVar.c(sharedPreferences, h6);
                    Log.d("FlutterSecureStorage", "Step 3/6: Deleting old biometric AES key from Android KeyStore...");
                    C0153n nVar2 = eVar.f23171e;
                    if (((c) nVar2.f3022s) != ((c) nVar2.f3024u)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        try {
                            nVar2.g(context).d();
                            h6.v(context);
                            Log.d("FlutterSecureStorage", "Old key deleted from KeyStore");
                        } catch (Exception e4) {
                            Log.w("FlutterSecureStorage", "Failed to delete old key from KeyStore (may not exist)", e4);
                        }
                    }
                    Log.d("FlutterSecureStorage", "Step 4/6: Updating algorithm markers to current...");
                    eVar.q(this.f23156u);
                    Log.d("FlutterSecureStorage", "Step 5/6: Initializing current non-biometric cipher...");
                    i d6 = eVar.f23171e.d(context, (Cipher) null);
                    Log.d("FlutterSecureStorage", "Step 6/6: Encrypting all data with current cipher...");
                    C2960e.e(c2, sharedPreferences, d6);
                    eVar.f23170d = d6;
                    Log.i("FlutterSecureStorage", "Biometric→Non-biometric migration completed! Data no longer requires biometric authentication.");
                    d02.c((Object) null);
                    return;
                } catch (Exception e6) {
                    Log.e("FlutterSecureStorage", "Failed to complete migration after authentication", e6);
                    d02.e(e6);
                    return;
                }
            default:
                C2956a.j(obj);
                C2960e eVar2 = this.f23158w;
                try {
                    Log.d("FlutterSecureStorage", "Step 2/7: Decrypting all data with saved biometric cipher...");
                    C0153n nVar3 = eVar2.f23171e;
                    Context context2 = eVar2.f23168b;
                    i h7 = nVar3.h(context2, this.f23154s);
                    HashMap c6 = eVar2.c(this.f23155t, h7);
                    Log.d("FlutterSecureStorage", "Step 3/7: Deleting old biometric AES key from Android KeyStore...");
                    C0153n nVar4 = eVar2.f23171e;
                    if (((c) nVar4.f3022s) != ((c) nVar4.f3024u)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        try {
                            nVar4.g(context2).d();
                            h7.v(context2);
                            Log.d("FlutterSecureStorage", "Old key deleted from KeyStore");
                        } catch (Exception e7) {
                            Log.w("FlutterSecureStorage", "Failed to delete old key from KeyStore (may not exist)", e7);
                        }
                    }
                    Log.d("FlutterSecureStorage", "Step 4/7: Updating algorithm markers to current...");
                    eVar2.q(this.f23156u);
                    Log.d("FlutterSecureStorage", "Step 5/7: Getting current biometric cipher...");
                    C0153n nVar5 = eVar2.f23171e;
                    Cipher a6 = ((c) nVar5.f3024u).f300r.c(context2, (C2961f) nVar5.f3026w).a(context2);
                    if (a6 != null) {
                        Log.i("FlutterSecureStorage", "Authenticating with NEW biometric cipher to encrypt data...");
                        eVar2.b(a6, new V(this, a6, c6));
                        return;
                    }
                    throw new Exception("Failed to get current biometric cipher");
                } catch (Exception e8) {
                    Log.e("FlutterSecureStorage", "Failed after first authentication", e8);
                    this.f23157v.e(e8);
                    return;
                }
        }
    }

    public final void e(Exception exc) {
        switch (this.f23153r) {
            case 0:
                Log.e("FlutterSecureStorage", "Biometric authentication failed for migration", exc);
                this.f23157v.e(new Exception("Migration cancelled: Biometric authentication failed", exc));
                return;
            default:
                Log.e("FlutterSecureStorage", "First biometric authentication failed for migration", exc);
                this.f23157v.e(new Exception("Migration cancelled: First biometric authentication failed", exc));
                return;
        }
    }
}
