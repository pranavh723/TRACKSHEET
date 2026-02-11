package B2;

import J2.j;
import M4.p0;
import O4.C0;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.U;
import i2.y;
import java.util.concurrent.ScheduledExecutorService;

public final class S0 {

    /* renamed from: a  reason: collision with root package name */
    public long f846a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f847b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f848c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f849d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f850e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f851f;

    /* renamed from: g  reason: collision with root package name */
    public Comparable f852g;

    public S0(Context context, U u6, Long l5) {
        this.f847b = true;
        y.h(context);
        Context applicationContext = context.getApplicationContext();
        y.h(applicationContext);
        this.f848c = applicationContext;
        this.f851f = l5;
        if (u6 != null) {
            this.f850e = u6;
            this.f847b = u6.f18252t;
            this.f846a = u6.f18251s;
            this.f852g = u6.f18254v;
            Bundle bundle = u6.f18253u;
            if (bundle != null) {
                this.f849d = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }

    public S0(C0 c02, p0 p0Var, ScheduledExecutorService scheduledExecutorService, j jVar) {
        this.f850e = c02;
        this.f849d = p0Var;
        this.f848c = scheduledExecutorService;
        this.f851f = jVar;
        jVar.b();
    }
}
