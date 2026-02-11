package com.google.android.gms.internal.ads;

import M1.r;
import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class Bk implements View.OnTouchListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Ck f8998r;

    public /* synthetic */ Bk(Ck ck) {
        this.f8998r = ck;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Ck ck = this.f8998r;
        if (((Boolean) r.f3035d.f3038c.a(H7.L9)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
            ck.f9192r.f9774a = motionEvent;
        }
        ck.j.f2654b = true;
        if (view == null) {
            return false;
        }
        view.performClick();
        return false;
    }
}
