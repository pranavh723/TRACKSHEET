package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.n5  reason: case insensitive filesystem */
public final class C1453n5 {

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f15334e = {"android:establish_vpn_service", "android:establish_vpn_manager"};

    /* renamed from: a  reason: collision with root package name */
    public long f15335a;

    /* renamed from: b  reason: collision with root package name */
    public long f15336b;

    /* renamed from: c  reason: collision with root package name */
    public long f15337c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f15338d;

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.n5, java.lang.Object] */
    public static C1453n5 a(Context context, Executor executor) {
        String[] strArr = f15334e;
        ? obj = new Object();
        obj.f15335a = 0;
        obj.f15336b = 0;
        obj.f15337c = -1;
        obj.f15338d = false;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ((AppOpsManager) context.getSystemService("appops")).startWatchingActive(strArr, executor, new C1409m5(obj));
            } catch (IllegalArgumentException | NoSuchMethodError unused) {
            }
        }
        return obj;
    }
}
