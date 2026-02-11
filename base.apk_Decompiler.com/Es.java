package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

public final class Es extends Cs {

    /* renamed from: c  reason: collision with root package name */
    public final HashSet f9540c;

    /* renamed from: d  reason: collision with root package name */
    public final JSONObject f9541d;

    /* renamed from: e  reason: collision with root package name */
    public final long f9542e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f9543f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Es(C0956br brVar, HashSet hashSet, JSONObject jSONObject, long j, int i6) {
        super(brVar);
        this.f9543f = i6;
        this.f9540c = new HashSet(hashSet);
        this.f9541d = jSONObject;
        this.f9542e = j;
    }

    public final void a(String str) {
        C1483ns nsVar;
        switch (this.f9543f) {
            case 0:
                b(str);
                super.onPostExecute(str);
                return;
            default:
                if (!TextUtils.isEmpty(str) && (nsVar = C1483ns.f15461c) != null) {
                    for (C1133fs fsVar : Collections.unmodifiableCollection(nsVar.f15462a)) {
                        if (this.f9540c.contains(fsVar.f14214g)) {
                            C1834vs vsVar = fsVar.f14211d;
                            if (this.f9542e >= vsVar.f17307c) {
                                vsVar.f17308d = 2;
                                I7.z(vsVar.a(), "setNativeViewHierarchy", str, vsVar.f17305a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                return;
        }
    }

    public void b(String str) {
        C1483ns nsVar = C1483ns.f15461c;
        if (nsVar != null) {
            for (C1133fs fsVar : Collections.unmodifiableCollection(nsVar.f15462a)) {
                if (this.f9540c.contains(fsVar.f14214g)) {
                    C1834vs vsVar = fsVar.f14211d;
                    if (this.f9542e >= vsVar.f17307c && vsVar.f17308d != 3) {
                        vsVar.f17308d = 3;
                        I7.z(vsVar.a(), "setNativeViewHierarchy", str, vsVar.f17305a);
                    }
                }
            }
        }
    }

    public final Object doInBackground(Object[] objArr) {
        switch (this.f9543f) {
            case 0:
                return this.f9541d.toString();
            default:
                C0956br brVar = this.f9235b;
                JSONObject jSONObject = this.f9541d;
                if (C1966ys.e(jSONObject, (JSONObject) brVar.f13568s)) {
                    return null;
                }
                brVar.f13568s = jSONObject;
                return jSONObject.toString();
        }
    }

    public final /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f9543f) {
            case 0:
                String str = (String) obj;
                b(str);
                super.onPostExecute(str);
                return;
            default:
                a((String) obj);
                return;
        }
    }
}
