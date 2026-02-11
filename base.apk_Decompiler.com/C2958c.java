package z4;

import A4.i;
import B4.b;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.internal.measurement.D0;
import java.util.HashMap;
import javax.crypto.Cipher;

/* renamed from: z4.c  reason: case insensitive filesystem */
public final class C2958c implements C2966k {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f23159r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f23160s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2960e f23161t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f23162u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f23163v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C2966k f23164w;

    public C2958c(C2960e eVar, b bVar, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, C2963h hVar) {
        this.f23161t = eVar;
        this.f23162u = bVar;
        this.f23160s = sharedPreferences;
        this.f23163v = sharedPreferences2;
        this.f23164w = hVar;
    }

    public final void c(Object obj) {
        switch (this.f23159r) {
            case 0:
                C2956a.j(obj);
                D0 d02 = (D0) this.f23164w;
                C2960e eVar = this.f23161t;
                try {
                    Log.d("FlutterSecureStorage", "Step 5/6: Initializing current biometric cipher...");
                    i d6 = eVar.f23171e.d(eVar.f23168b, (Cipher) this.f23162u);
                    Log.d("FlutterSecureStorage", "Step 6/6: Encrypting all data with current biometric cipher...");
                    C2960e.e((HashMap) this.f23163v, this.f23160s, d6);
                    eVar.f23170d = d6;
                    Log.i("FlutterSecureStorage", "Non-biometric→Biometric migration completed! Data now requires biometric authentication.");
                    d02.c((Object) null);
                    return;
                } catch (Exception e4) {
                    Log.e("FlutterSecureStorage", "Failed to complete migration after authentication", e4);
                    d02.e(e4);
                    return;
                }
            default:
                Void voidR = (Void) obj;
                C2963h hVar = (C2963h) this.f23164w;
                SharedPreferences sharedPreferences = this.f23160s;
                b bVar = (b) this.f23162u;
                C2960e eVar2 = this.f23161t;
                try {
                    C2960e.a(eVar2, bVar, sharedPreferences);
                    eVar2.f23169c = sharedPreferences;
                    Log.i("FlutterSecureStorage", "Migration completed successfully. Now using custom cipher storage.");
                    SharedPreferences.Editor edit = ((SharedPreferences) this.f23163v).edit();
                    edit.putBoolean("ENCRYPTED_PREFERENCES_MIGRATED", true);
                    edit.commit();
                    hVar.c((Object) null);
                    return;
                } catch (Exception e6) {
                    Log.e("FlutterSecureStorage", "Migration failed. Falling back to EncryptedSharedPreferences.", e6);
                    eVar2.f23169c = bVar;
                    hVar.c((Object) null);
                    return;
                }
        }
    }

    public final void e(Exception exc) {
        switch (this.f23159r) {
            case 0:
                Log.e("FlutterSecureStorage", "Biometric authentication failed for migration", exc);
                ((D0) this.f23164w).e(new Exception("Migration cancelled: Biometric authentication failed", exc));
                return;
            default:
                Log.e("FlutterSecureStorage", "Cipher initialization failed during migration. Using EncryptedSharedPreferences.", exc);
                this.f23161t.f23169c = (b) this.f23162u;
                ((C2963h) this.f23164w).c((Object) null);
                return;
        }
    }

    public C2958c(C2960e eVar, Cipher cipher, HashMap hashMap, SharedPreferences sharedPreferences, D0 d02) {
        this.f23161t = eVar;
        this.f23162u = cipher;
        this.f23163v = hashMap;
        this.f23160s = sharedPreferences;
        this.f23164w = d02;
    }
}
