package com.google.android.gms.internal.ads;

import P1.C0341j;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

public final class Fk extends FrameLayout {

    /* renamed from: r  reason: collision with root package name */
    public final C0341j f9659r;

    public Fk(Context context, View view, C0341j jVar) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(view);
        this.f9659r = jVar;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f9659r.a(motionEvent);
        return false;
    }

    public final void removeAllViews() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && (childAt instanceof C0767Ke)) {
                arrayList.add((C0767Ke) childAt);
            }
        }
        super.removeAllViews();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((C0767Ke) arrayList.get(i7)).destroy();
        }
    }
}
