package com.google.android.gms.internal.ads;

import S1.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.Za  reason: case insensitive filesystem */
public final class C0868Za implements n {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f13063a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f13064b;

    /* renamed from: c  reason: collision with root package name */
    public final int f13065c;

    /* renamed from: d  reason: collision with root package name */
    public final D8 f13066d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f13067e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final boolean f13068f;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f13069g = new HashMap();

    public C0868Za(HashSet hashSet, boolean z3, int i6, D8 d8, ArrayList arrayList, boolean z6) {
        this.f13063a = hashSet;
        this.f13064b = z3;
        this.f13065c = i6;
        this.f13066d = d8;
        this.f13068f = z6;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.startsWith("custom:")) {
                    String[] split = str.split(":", 3);
                    if (split.length == 3) {
                        if ("true".equals(split[2])) {
                            this.f13069g.put(split[1], Boolean.TRUE);
                        } else if ("false".equals(split[2])) {
                            this.f13069g.put(split[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.f13067e.add(str);
                }
            }
        }
    }

    public final boolean a() {
        return this.f13068f;
    }

    public final boolean b() {
        return this.f13064b;
    }

    public final Set c() {
        return this.f13063a;
    }

    public final int d() {
        return this.f13065c;
    }
}
