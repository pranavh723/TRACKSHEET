package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.C0344m;
import P1.D;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final /* synthetic */ class A7 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8730a;

    public /* synthetic */ A7(int i6) {
        this.f8730a = i6;
    }

    public final Object call() {
        String str;
        switch (this.f8730a) {
            case 0:
                return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
            case 1:
                m mVar = m.f2706B;
                mVar.j.getClass();
                return new Uo(System.currentTimeMillis() - mVar.f2714g.d().n().f17215f);
            case 2:
                m mVar2 = m.f2706B;
                C0344m mVar3 = mVar2.f2720n;
                synchronized (mVar3.f4574c) {
                    str = (String) mVar3.f4576e;
                }
                return new Fo(1, str, mVar2.f2720n.o());
            case 3:
                Bundle bundle = new Bundle();
                Runtime runtime = Runtime.getRuntime();
                bundle.putLong("runtime_free", runtime.freeMemory());
                bundle.putLong("runtime_max", runtime.maxMemory());
                bundle.putLong("runtime_total", runtime.totalMemory());
                bundle.putInt("web_view_count", m.f2706B.f2714g.j.get());
                return new Co(1, bundle);
            case 4:
                return new C0998cp(1, new JSONObject());
            case 5:
                HashMap hashMap = new HashMap();
                D7 d7 = H7.f9920P;
                r rVar = r.f3035d;
                String str2 = (String) rVar.f3038c.a(d7);
                if (str2 != null && !str2.isEmpty()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) rVar.f3038c.a(H7.f9927Q)).intValue()) {
                        for (String str3 : str2.split(",", -1)) {
                            hashMap.put(str3, D.a(str3));
                        }
                    }
                }
                return new C0998cp(3, hashMap);
            default:
                return null;
        }
    }
}
