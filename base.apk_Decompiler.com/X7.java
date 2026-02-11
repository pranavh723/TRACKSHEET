package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.concurrent.ScheduledExecutorService;

public final class X7 implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12681a;

    /* renamed from: b  reason: collision with root package name */
    public final C1338kf f12682b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f12683c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f12684d;

    public /* synthetic */ X7(C1338kf kfVar, C1417mD mDVar, C1417mD mDVar2, int i6) {
        this.f12681a = i6;
        this.f12682b = kfVar;
        this.f12683c = mDVar;
        this.f12684d = mDVar2;
    }

    public C1962yo a() {
        return new C1962yo((ApplicationInfo) this.f12683c.e(), (PackageInfo) this.f12684d.e(), this.f12682b.b(), 2);
    }

    public final Object e() {
        switch (this.f12681a) {
            case 0:
                this.f12682b.b();
                C1745tr trVar = (C1745tr) this.f12684d.e();
                return new W7((ScheduledExecutorService) this.f12683c.e());
            case 1:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new Ho(this.f12682b.b(), (C1907xd) this.f12683c.e(), (ScheduledExecutorService) this.f12684d.e(), cd);
            default:
                return a();
        }
    }

    public X7(C1417mD mDVar, C1417mD mDVar2, C1338kf kfVar) {
        this.f12681a = 2;
        this.f12683c = mDVar;
        this.f12684d = mDVar2;
        this.f12682b = kfVar;
    }
}
