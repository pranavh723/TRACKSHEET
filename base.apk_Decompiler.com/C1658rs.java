package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.rs  reason: case insensitive filesystem */
public final class C1658rs {

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f16326b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f16327a = new ArrayList();

    public final void a(View view, C1221hs hsVar) {
        C1615qs qsVar;
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        } else if (f16326b.matcher("Ad overlay").matches()) {
            ArrayList arrayList = this.f16327a;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    qsVar = null;
                    break;
                }
                qsVar = (C1615qs) it.next();
                if (qsVar.f16178a.get() == view) {
                    break;
                }
            }
            if (qsVar == null) {
                arrayList.add(new C1615qs(view, hsVar));
            }
        } else {
            throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
        }
    }
}
