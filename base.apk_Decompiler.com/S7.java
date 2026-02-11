package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.google.android.gms.internal.measurement.D0;
import java.util.List;
import r.g;
import s2.e;

public final class S7 {

    /* renamed from: a  reason: collision with root package name */
    public D0 f11764a;

    /* renamed from: b  reason: collision with root package name */
    public g f11765b;

    /* renamed from: c  reason: collision with root package name */
    public C1768uD f11766c;

    /* renamed from: d  reason: collision with root package name */
    public e f11767d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (!(queryIntentActivities == null || resolveActivity == null)) {
                for (int i6 = 0; i6 < queryIntentActivities.size(); i6++) {
                    if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i6).activityInfo.name)) {
                        return resolveActivity.activityInfo.packageName.equals(J7.i(context));
                    }
                }
            }
        }
        return false;
    }
}
