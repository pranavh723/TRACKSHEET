package com.google.android.gms.internal.ads;

import B2.a2;
import L1.m;
import M1.r;
import P1.G;
import P1.K;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import f3.C2274g;
import f3.C2277j;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayOutputStream;
import java.util.List;
import m2.b;
import o2.C2503b;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.tl  reason: case insensitive filesystem */
public final class C1739tl {

    /* renamed from: a  reason: collision with root package name */
    public final Context f16770a;

    /* renamed from: b  reason: collision with root package name */
    public String f16771b;

    /* renamed from: c  reason: collision with root package name */
    public int f16772c;

    /* renamed from: d  reason: collision with root package name */
    public int f16773d;

    /* renamed from: e  reason: collision with root package name */
    public Object f16774e;

    public C1739tl(Context context, int i6) {
        switch (i6) {
            case 1:
                this.f16773d = 0;
                this.f16770a = context;
                return;
            default:
                this.f16771b = "";
                this.f16770a = context;
                this.f16774e = context.getApplicationInfo();
                D7 d7 = H7.T8;
                r rVar = r.f3035d;
                this.f16772c = ((Integer) rVar.f3038c.a(d7)).intValue();
                this.f16773d = ((Integer) rVar.f3038c.a(H7.U8)).intValue();
                return;
        }
    }

    public static String b(C2274g gVar) {
        gVar.a();
        C2277j jVar = gVar.f19465c;
        String str = jVar.f19481e;
        if (str != null) {
            return str;
        }
        gVar.a();
        String str2 = jVar.f19478b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] split = str2.split(":");
        if (split.length < 2) {
            return null;
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public synchronized String a() {
        try {
            if (this.f16771b == null) {
                e();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f16771b;
    }

    public PackageInfo c(String str) {
        try {
            return this.f16770a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e4) {
            Log.w("FirebaseMessaging", "Failed to find package " + e4);
            return null;
        }
    }

    public boolean d() {
        int i6;
        synchronized (this) {
            i6 = this.f16773d;
            if (i6 == 0) {
                PackageManager packageManager = this.f16770a.getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i6 = 0;
                } else {
                    if (!b.h()) {
                        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                        intent.setPackage("com.google.android.gms");
                        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                        if (queryIntentServices != null && queryIntentServices.size() > 0) {
                            this.f16773d = 1;
                            i6 = 1;
                        }
                    }
                    Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent2.setPackage("com.google.android.gms");
                    List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
                    if (queryBroadcastReceivers == null || queryBroadcastReceivers.size() <= 0) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (b.h()) {
                            this.f16773d = 2;
                        } else {
                            this.f16773d = 1;
                        }
                        i6 = this.f16773d;
                    } else {
                        this.f16773d = 2;
                        i6 = 2;
                    }
                }
            }
        }
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public synchronized void e() {
        PackageInfo c2 = c(this.f16770a.getPackageName());
        if (c2 != null) {
            this.f16771b = Integer.toString(c2.versionCode);
            this.f16774e = c2.versionName;
        }
    }

    public JSONObject f() {
        String str;
        String str2;
        ApplicationInfo applicationInfo = (ApplicationInfo) this.f16774e;
        Context context = this.f16770a;
        JSONObject jSONObject = new JSONObject();
        try {
            String str3 = applicationInfo.packageName;
            G g6 = K.f4520l;
            jSONObject.put(Constants.NAME, C2503b.a(context).c(str3));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", applicationInfo.packageName);
        K k5 = m.f2706B.f2710c;
        Drawable drawable = null;
        try {
            str = K.F(context);
        } catch (RemoteException unused2) {
            str = null;
        }
        jSONObject.put("adMobAppId", str);
        boolean isEmpty = this.f16771b.isEmpty();
        int i6 = this.f16773d;
        int i7 = this.f16772c;
        if (isEmpty) {
            try {
                a2 a6 = C2503b.a(context);
                String str4 = applicationInfo.packageName;
                Context context2 = a6.f967a;
                ApplicationInfo applicationInfo2 = context2.getPackageManager().getApplicationInfo(str4, 0);
                context2.getPackageManager().getApplicationLabel(applicationInfo2);
                drawable = context2.getPackageManager().getApplicationIcon(applicationInfo2);
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if (drawable == null) {
                str2 = "";
            } else {
                drawable.setBounds(0, 0, i7, i6);
                Bitmap createBitmap = Bitmap.createBitmap(i7, i6, Bitmap.Config.ARGB_8888);
                drawable.draw(new Canvas(createBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                str2 = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.f16771b = str2;
        }
        if (!this.f16771b.isEmpty()) {
            jSONObject.put("icon", this.f16771b);
            jSONObject.put("iconWidthPx", i7);
            jSONObject.put("iconHeightPx", i6);
        }
        return jSONObject;
    }
}
