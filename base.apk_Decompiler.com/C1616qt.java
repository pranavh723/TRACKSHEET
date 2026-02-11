package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.qt  reason: case insensitive filesystem */
public final class C1616qt extends C1572pt {

    /* renamed from: i  reason: collision with root package name */
    public static C1616qt f16182i;

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.qt, com.google.android.gms.internal.ads.pt] */
    public static final C1616qt f(Context context) {
        C1616qt qtVar;
        synchronized (C1616qt.class) {
            try {
                if (f16182i == null) {
                    f16182i = new C1572pt(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
                }
                qtVar = f16182i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qtVar;
    }
}
