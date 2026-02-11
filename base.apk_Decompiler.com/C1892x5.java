package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.x5  reason: case insensitive filesystem */
public final class C1892x5 extends C1980z5 {

    /* renamed from: h  reason: collision with root package name */
    public final C1365l5 f17478h;

    /* renamed from: i  reason: collision with root package name */
    public final long f17479i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1892x5(C1191h5 h5Var, C1190h4 h4Var, int i6, C1365l5 l5Var) {
        super(h5Var, "mL/M8ecQGt8RmCRDQPcbWEE+oWeZ4Wc+YCIErjOqEy2nibA6S7moTyTBkn8UDgvs", "KC/lBg1nYoL5pL7BWJbzywoEHmWUpTVVfaLhnCVLguw=", h4Var, i6, 53);
        View view;
        this.f17478h = l5Var;
        if (l5Var != null) {
            if (l5Var.f14961C <= -2) {
                WeakReference weakReference = l5Var.f14969y;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                } else {
                    view = null;
                }
                if (view == null) {
                    l5Var.f14961C = -3;
                }
            }
            this.f17479i = l5Var.f14961C;
        }
    }

    public final void a() {
        if (this.f17478h != null) {
            long longValue = ((Long) this.f17970e.invoke((Object) null, new Object[]{Long.valueOf(this.f17479i)})).longValue();
            C1190h4 h4Var = this.f17969d;
            h4Var.d();
            C1627r4.Q((C1627r4) h4Var.f17338s, longValue);
        }
    }
}
