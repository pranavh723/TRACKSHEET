package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

public final class Eo implements C1655rp {

    /* renamed from: d  reason: collision with root package name */
    public static String f9533d;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9534a;

    /* renamed from: b  reason: collision with root package name */
    public final C0710Cd f9535b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f9536c;

    public /* synthetic */ Eo(Context context, C0710Cd cd, int i6) {
        this.f9534a = i6;
        this.f9536c = context;
        this.f9535b = cd;
    }

    public final int a() {
        switch (this.f9534a) {
            case 0:
                return 61;
            case 1:
                return 13;
            case 2:
                return 14;
            case 3:
                return 18;
            case 4:
                return 57;
            case 5:
                return 27;
            case 6:
                return 37;
            case 7:
                return 59;
            case 8:
                return 38;
            default:
                return 39;
        }
    }

    public Intent b() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.Ja)).booleanValue();
        Context context = this.f9536c;
        if (!booleanValue || Build.VERSION.SDK_INT < 33) {
            return context.registerReceiver((BroadcastReceiver) null, intentFilter);
        }
        return context.registerReceiver((BroadcastReceiver) null, intentFilter, 4);
    }

    public final c e() {
        switch (this.f9534a) {
            case 0:
                if (!((Boolean) r.f3035d.f3038c.a(H7.zc)).booleanValue()) {
                    return C7.t0(new Fo(0, (Object) null, false));
                }
                ContentResolver contentResolver = this.f9536c.getContentResolver();
                if (contentResolver == null) {
                    return C7.t0(new Fo(0, (Object) null, false));
                }
                return this.f9535b.b(new V4(10, contentResolver));
            case 1:
                return this.f9535b.b(new V4(13, this));
            case 2:
                return this.f9535b.b(new V4(14, this));
            case 3:
                return this.f9535b.b(new V4(16, this));
            case 4:
                return this.f9535b.b(new V4(17, this));
            case 5:
                return this.f9535b.b(new V4(22, this));
            case 6:
                return this.f9535b.b(new V4(26, this));
            case 7:
                if (!((Boolean) C1018d8.f13839b.p()).booleanValue()) {
                    return C7.t0(new C1787up(-1, -1));
                }
                return this.f9535b.b(new V4(27, this));
            case 8:
                return this.f9535b.b(new V4(28, this));
            default:
                return this.f9535b.b(new V4(29, this));
        }
    }

    public /* synthetic */ Eo(C0710Cd cd, Context context, int i6) {
        this.f9534a = i6;
        this.f9535b = cd;
        this.f9536c = context;
    }
}
