package com.google.android.gms.internal.ads;

import M1.H0;
import M1.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.google.android.gms.internal.ads.zl  reason: case insensitive filesystem */
public final class C2003zl {

    /* renamed from: a  reason: collision with root package name */
    public final C1651rl f18055a;

    /* renamed from: b  reason: collision with root package name */
    public final Jk f18056b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f18057c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f18058d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f18059e;

    public C2003zl(C1651rl rlVar, Jk jk) {
        this.f18055a = rlVar;
        this.f18056b = jk;
        this.f18058d = new ArrayList();
    }

    public final JSONArray a() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f18057c) {
            try {
                if (!this.f18059e) {
                    C1651rl rlVar = this.f18055a;
                    if (rlVar.f16284b) {
                        b(rlVar.a());
                    } else {
                        H0 h02 = new H0(1, this);
                        C1651rl rlVar2 = this.f18055a;
                        rlVar2.getClass();
                        rlVar2.f16287e.f9630r.a(new C1575pw(24, rlVar2, h02), rlVar2.j);
                        return jSONArray;
                    }
                }
                Iterator it = this.f18058d.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C1959yl) it.next()).a());
                }
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(List list) {
        String str;
        boolean z3;
        String str2;
        Ik a6;
        synchronized (this.f18057c) {
            try {
                if (!this.f18059e) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        O9 o9 = (O9) it.next();
                        D7 d7 = H7.c9;
                        r rVar = r.f3035d;
                        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                            Ik a7 = this.f18056b.a(o9.f11200r);
                            if (a7 != null) {
                                C1685sb sbVar = a7.f10344c;
                                if (sbVar != null) {
                                    str = sbVar.toString();
                                }
                            }
                            str = "";
                        } else {
                            str = "";
                        }
                        String str3 = str;
                        if (!((Boolean) rVar.f3038c.a(H7.d9)).booleanValue() || (a6 = this.f18056b.a(o9.f11200r)) == null || !a6.f10345d) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        ArrayList arrayList = this.f18058d;
                        String str4 = o9.f11200r;
                        Ik a8 = this.f18056b.a(str4);
                        if (a8 != null) {
                            C1685sb sbVar2 = a8.f10343b;
                            if (sbVar2 != null) {
                                str2 = sbVar2.toString();
                                String str5 = str2;
                                arrayList.add(new C1959yl(str4, str3, str5, o9.f11201s ? 1 : 0, o9.f11203u, o9.f11202t, z3));
                            }
                        }
                        str2 = "";
                        String str52 = str2;
                        arrayList.add(new C1959yl(str4, str3, str52, o9.f11201s ? 1 : 0, o9.f11203u, o9.f11202t, z3));
                    }
                    this.f18059e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
