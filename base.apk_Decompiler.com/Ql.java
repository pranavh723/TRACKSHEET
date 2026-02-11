package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class Ql implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11526a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ T4 f11527b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f11528c;

    public /* synthetic */ Ql(T4 t4, Context context, int i6) {
        this.f11526a = i6;
        this.f11527b = t4;
        this.f11528c = context;
    }

    public final Object call() {
        switch (this.f11526a) {
            case 0:
                return this.f11527b.f11951b.f(this.f11528c);
            default:
                return this.f11527b.f11951b.c(this.f11528c);
        }
    }
}
