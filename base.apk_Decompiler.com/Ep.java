package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.Callable;

public final /* synthetic */ class Ep implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9537a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9538b;

    public /* synthetic */ Ep(int i6, Object obj) {
        this.f9537a = i6;
        this.f9538b = obj;
    }

    public final Object call() {
        Object obj = this.f9538b;
        switch (this.f9537a) {
            case 0:
                C1662rw rwVar = C1662rw.f16339s;
                return new Vo(2, (String) ((C1662rw) obj).f16341r, (Object) null);
            case 1:
                return new Ao(2, (ArrayList) ((C1786uo) obj).f17073c);
            case 2:
                ((C1263ir) obj).a();
                return null;
            default:
                Context context = (Context) ((C0986cd) obj).f13671s;
                return C7.g(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        }
    }

    public /* synthetic */ Ep(C1662rw rwVar) {
        this.f9537a = 0;
        C1662rw rwVar2 = C1662rw.f16339s;
        this.f9538b = rwVar;
    }
}
