package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Base64;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.p5  reason: case insensitive filesystem */
public final class C1541p5 extends C1980z5 {

    /* renamed from: i  reason: collision with root package name */
    public static final C1528ot f15752i = new C1528ot(5);

    /* renamed from: h  reason: collision with root package name */
    public final Context f15753h;

    public C1541p5(C1191h5 h5Var, C1190h4 h4Var, int i6, Context context) {
        super(h5Var, "Ao1l1J/gSn9Cy+MApMOTpHsBjuoY9zqSxq1+8qf+G4tKnVjUtrc2evw0XGJczOw/", "2yEUF0yl11FlF7CO4+/ZW6XNRqnQG1tr8tD2OdUjlVM=", h4Var, i6, 29);
        this.f15753h = context;
    }

    public final void a() {
        C1190h4 h4Var = this.f17969d;
        h4Var.d();
        C1627r4.B0((C1627r4) h4Var.f17338s, "E");
        AtomicReference e4 = f15752i.e(this.f15753h.getPackageName());
        if (e4.get() == null) {
            synchronized (e4) {
                try {
                    if (e4.get() == null) {
                        e4.set((String) this.f17970e.invoke((Object) null, new Object[]{this.f15753h}));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String str = (String) e4.get();
        synchronized (this.f17969d) {
            C1190h4 h4Var2 = this.f17969d;
            String encodeToString = Base64.encodeToString(str.getBytes(), 11);
            h4Var2.d();
            C1627r4.B0((C1627r4) h4Var2.f17338s, encodeToString);
        }
    }
}
