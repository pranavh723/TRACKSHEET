package com.google.firebase;

import Y0.P;
import Y3.e;
import Y3.f;
import Y3.g;
import Z2.c;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import i4.C2355a;
import i4.b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import l3.C2389a;
import o3.C2505b;
import o3.h;
import o3.p;

public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        Class<b> cls = b.class;
        Im a6 = C2505b.a(cls);
        a6.a(new h(2, 0, C2355a.class));
        a6.f10354f = new c(20);
        arrayList.add(a6.b());
        p pVar = new p(C2389a.class, Executor.class);
        Im im = new Im(e.class, new Class[]{g.class, Y3.h.class});
        im.a(h.b(Context.class));
        im.a(h.b(C2274g.class));
        im.a(new h(2, 0, f.class));
        im.a(new h(1, 1, (Class) cls));
        im.a(new h(pVar, 1, 0));
        im.f10354f = new Y3.b(pVar, 0);
        arrayList.add(im.b());
        arrayList.add(P.h("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(P.h("fire-core", "21.0.0"));
        arrayList.add(P.h("device-name", a(Build.PRODUCT)));
        arrayList.add(P.h("device-model", a(Build.DEVICE)));
        arrayList.add(P.h("device-brand", a(Build.BRAND)));
        arrayList.add(P.o("android-target-sdk", new c(14)));
        arrayList.add(P.o("android-min-sdk", new c(15)));
        arrayList.add(P.o("android-platform", new c(16)));
        arrayList.add(P.o("android-installer", new c(17)));
        try {
            Y4.c.f6960s.getClass();
            str = "2.2.0";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(P.h("kotlin", str));
        }
        return arrayList;
    }
}
