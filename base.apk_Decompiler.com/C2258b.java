package f0;

import Y4.g;
import a.C0491a;
import android.os.Bundle;
import android.os.Parcel;
import androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver;
import androidx.glance.appwidget.protobuf.C0575h;
import androidx.glance.appwidget.protobuf.C0576i;
import d0.C2228a;
import d0.C2229b;
import e0.C2235a;
import g0.C2293a;
import g0.h;
import g0.i;
import g0.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import m5.l;

/* renamed from: f0.b  reason: case insensitive filesystem */
public final /* synthetic */ class C2258b implements l {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ String f19379r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2235a f19380s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2229b f19381t;

    public /* synthetic */ C2258b(String str, C2235a aVar, C2229b bVar) {
        this.f19379r = str;
        this.f19380s = aVar;
        this.f19381t = bVar;
    }

    public final Object d(Object obj) {
        C2293a aVar = (C2293a) obj;
        int i6 = ActionCallbackBroadcastReceiver.f8076a;
        h q6 = i.q();
        q6.c();
        i.k((i) q6.f8177s, this.f19379r);
        C2235a aVar2 = this.f19380s;
        q6.c();
        i.l((i) q6.f8177s, aVar2.f19281a);
        Map unmodifiableMap = Collections.unmodifiableMap(this.f19381t.f19151a);
        ArrayList arrayList = new ArrayList(unmodifiableMap.size());
        for (Map.Entry entry : unmodifiableMap.entrySet()) {
            arrayList.add(new g(((C2228a) entry.getKey()).f19150a, entry.getValue()));
        }
        g[] gVarArr = (g[]) arrayList.toArray(new g[0]);
        Bundle e4 = C0491a.e(new g("ActionCallbackBroadcastReceiver:parameters", C0491a.e((g[]) Arrays.copyOf(gVarArr, gVarArr.length))));
        Parcel obtain = Parcel.obtain();
        e4.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        C0575h f6 = C0576i.f(marshall, 0, marshall.length);
        q6.c();
        i.m((i) q6.f8177s, f6);
        aVar.c();
        k.k((k) aVar.f8177s, (i) q6.a());
        return Y4.l.f6971a;
    }
}
