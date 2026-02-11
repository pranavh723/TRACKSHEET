package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import m2.C2399a;

public final class Bj implements View.OnClickListener {

    /* renamed from: r  reason: collision with root package name */
    public final C1563pk f8991r;

    /* renamed from: s  reason: collision with root package name */
    public final C2399a f8992s;

    /* renamed from: t  reason: collision with root package name */
    public C1195h9 f8993t;

    /* renamed from: u  reason: collision with root package name */
    public C1720t9 f8994u;

    /* renamed from: v  reason: collision with root package name */
    public String f8995v;

    /* renamed from: w  reason: collision with root package name */
    public Long f8996w;

    /* renamed from: x  reason: collision with root package name */
    public WeakReference f8997x;

    public Bj(C1563pk pkVar, C2399a aVar) {
        this.f8991r = pkVar;
        this.f8992s = aVar;
    }

    public final void onClick(View view) {
        View view2;
        WeakReference weakReference = this.f8997x;
        if (weakReference != null && weakReference.get() == view) {
            if (!(this.f8995v == null || this.f8996w == null)) {
                HashMap hashMap = new HashMap();
                hashMap.put("id", this.f8995v);
                this.f8992s.getClass();
                hashMap.put("time_interval", String.valueOf(System.currentTimeMillis() - this.f8996w.longValue()));
                hashMap.put("messageType", "onePointFiveClick");
                this.f8991r.b(hashMap);
            }
            this.f8995v = null;
            this.f8996w = null;
            WeakReference weakReference2 = this.f8997x;
            if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null) {
                view2.setClickable(false);
                view2.setOnClickListener((View.OnClickListener) null);
                this.f8997x = null;
            }
        }
    }
}
