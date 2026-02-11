package com.google.android.gms.internal.ads;

import N0.h;
import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public final class Ht {

    /* renamed from: c  reason: collision with root package name */
    public static final C1400lx f10223c = new C1400lx("OverlayDisplayService");

    /* renamed from: d  reason: collision with root package name */
    public static final Intent f10224d = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");

    /* renamed from: a  reason: collision with root package name */
    public final C0862Yb f10225a;

    /* renamed from: b  reason: collision with root package name */
    public final String f10226b;

    public Ht(Context context) {
        if (Mt.a(context)) {
            this.f10225a = new C0862Yb(context.getApplicationContext(), f10223c, f10224d);
        } else {
            this.f10225a = null;
        }
        this.f10226b = context.getPackageName();
    }

    public static void b(String str, Consumer consumer) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (!str2.trim().isEmpty()) {
            str.getClass();
            consumer.accept(str.trim());
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.function.Predicate, java.lang.Object] */
    public static boolean c(h hVar, String str, List list) {
        if (list.stream().anyMatch(new Object())) {
            return true;
        }
        f10223c.b(str, new Object[0]);
        hVar.u(new Ct(8160, (String) null));
        return false;
    }

    public final void a(Dt dt, h hVar, int i6) {
        C0862Yb yb = this.f10225a;
        if (yb == null) {
            f10223c.b("error: %s", "Play Store not found.");
            return;
        }
        if (c(hVar, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(new String[]{dt.f9390a, dt.f9391b}))) {
            yb.l(new Kt(yb, new C1469ne(this, dt, i6, hVar), 1));
        }
    }
}
