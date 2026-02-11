package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* renamed from: com.google.android.gms.internal.ads.m5  reason: case insensitive filesystem */
public final class C1409m5 implements AppOpsManager$OnOpActiveChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1453n5 f15173a;

    public C1409m5(C1453n5 n5Var) {
        this.f15173a = n5Var;
    }

    public final void onOpActiveChanged(String str, int i6, String str2, boolean z3) {
        if (z3) {
            this.f15173a.f15335a = System.currentTimeMillis();
            this.f15173a.f15338d = true;
            return;
        }
        C1453n5 n5Var = this.f15173a;
        long currentTimeMillis = System.currentTimeMillis();
        if (n5Var.f15336b > 0) {
            C1453n5 n5Var2 = this.f15173a;
            long j = n5Var2.f15336b;
            if (currentTimeMillis >= j) {
                n5Var2.f15337c = currentTimeMillis - j;
            }
        }
        this.f15173a.f15338d = false;
    }
}
