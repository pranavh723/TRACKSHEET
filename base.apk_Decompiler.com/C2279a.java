package f4;

import M3.a;
import M3.c;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import f3.C2269b;

/* renamed from: f4.a  reason: case insensitive filesystem */
public final class C2279a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f19488a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f19489b;

    /* renamed from: c  reason: collision with root package name */
    public final c f19490c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f19491d;

    public C2279a(Context context, String str, c cVar) {
        boolean z3;
        Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        this.f19488a = createDeviceProtectedStorageContext;
        SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f19489b = sharedPreferences;
        this.f19490c = cVar;
        if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
            z3 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
        } else {
            z3 = a();
        }
        this.f19491d = z3;
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f19488a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public final synchronized void b(boolean z3) {
        if (this.f19491d != z3) {
            this.f19491d = z3;
            this.f19490c.a(new a(new C2269b(0, z3)));
        }
    }
}
