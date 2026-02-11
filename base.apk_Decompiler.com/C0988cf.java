package com.google.android.gms.internal.ads;

import P1.F;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;

/* renamed from: com.google.android.gms.internal.ads.cf  reason: case insensitive filesystem */
public final class C0988cf extends MutableContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    public Activity f13691a;

    /* renamed from: b  reason: collision with root package name */
    public Context f13692b;

    /* renamed from: c  reason: collision with root package name */
    public Context f13693c;

    public final void a(Intent intent) {
        if (this.f13691a != null) {
            String valueOf = String.valueOf(intent.getData());
            F.m("Starting activity for result with intent: " + valueOf + " and requestCode: 236");
            this.f13691a.startActivityForResult(intent, 236);
            return;
        }
        intent.setFlags(268435456);
        this.f13692b.startActivity(intent);
    }

    public final Object getSystemService(String str) {
        return this.f13693c.getSystemService(str);
    }

    public final void setBaseContext(Context context) {
        Activity activity;
        Context applicationContext = context.getApplicationContext();
        this.f13692b = applicationContext;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.f13691a = activity;
        this.f13693c = context;
        super.setBaseContext(applicationContext);
    }

    public final void startActivity(Intent intent) {
        Activity activity = this.f13691a;
        if (activity != null) {
            activity.startActivity(intent);
            return;
        }
        intent.setFlags(268435456);
        this.f13692b.startActivity(intent);
    }
}
