package com.google.android.gms.internal.ads;

import B2.C0044k0;
import V4.i;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import b.b;
import java.lang.ref.WeakReference;
import r.C2614a;
import r.g;
import r.h;
import s2.e;

/* renamed from: com.google.android.gms.internal.ads.uD  reason: case insensitive filesystem */
public final class C1768uD extends h {

    /* renamed from: s  reason: collision with root package name */
    public final WeakReference f16904s;

    public C1768uD(S7 s7) {
        this.f16904s = new WeakReference(s7);
    }

    public final void a(g gVar) {
        S7 s7 = (S7) this.f16904s.get();
        if (s7 != null) {
            s7.f11765b = gVar;
            try {
                ((b) gVar.f21235a).L1();
            } catch (RemoteException unused) {
            }
            e eVar = s7.f11767d;
            if (eVar != null) {
                S7 s72 = (S7) eVar.f21361t;
                g gVar2 = s72.f11765b;
                if (gVar2 == null) {
                    s72.f11764a = null;
                } else if (s72.f11764a == null) {
                    s72.f11764a = gVar2.c((C2614a) null);
                }
                i f6 = new C0044k0(s72.f11764a).f();
                Context context = (Context) eVar.f21360s;
                String i6 = J7.i(context);
                Intent intent = (Intent) f6.f6147s;
                intent.setPackage(i6);
                intent.setData((Uri) eVar.f21362u);
                context.startActivity(intent, (Bundle) f6.f6148t);
                Activity activity = (Activity) context;
                C1768uD uDVar = s72.f11766c;
                if (uDVar != null) {
                    activity.unbindService(uDVar);
                    s72.f11765b = null;
                    s72.f11764a = null;
                    s72.f11766c = null;
                }
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        S7 s7 = (S7) this.f16904s.get();
        if (s7 != null) {
            s7.f11765b = null;
            s7.f11764a = null;
        }
    }
}
