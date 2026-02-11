package com.google.android.gms.internal.ads;

import F1.c;
import M1.O;
import M1.V0;
import M1.r;
import Q1.a;
import android.content.Context;
import com.google.android.gms.ads.internal.ClientApi;
import java.util.concurrent.ScheduledExecutorService;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.cs  reason: case insensitive filesystem */
public final class C1001cs {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13736a;

    /* renamed from: b  reason: collision with root package name */
    public final a f13737b;

    /* renamed from: c  reason: collision with root package name */
    public final ScheduledExecutorService f13738c;

    /* renamed from: d  reason: collision with root package name */
    public final ClientApi f13739d = new ClientApi();

    /* renamed from: e  reason: collision with root package name */
    public C0756Ja f13740e;

    /* renamed from: f  reason: collision with root package name */
    public final C2399a f13741f;

    public C1001cs(Context context, a aVar, ScheduledExecutorService scheduledExecutorService, C2399a aVar2) {
        this.f13736a = context;
        this.f13737b = aVar;
        this.f13738c = scheduledExecutorService;
        this.f13741f = aVar2;
    }

    public static Ur b() {
        D7 d7 = H7.f10147y;
        r rVar = r.f3035d;
        return new Ur(((Long) rVar.f3038c.a(d7)).longValue(), ((Long) rVar.f3038c.a(H7.f10152z)).longValue());
    }

    public final Tr a(V0 v02, O o6) {
        c a6 = c.a(v02.f2916s);
        if (a6 == null) {
            return null;
        }
        int ordinal = a6.ordinal();
        a aVar = this.f13737b;
        Context context = this.f13736a;
        if (ordinal == 1) {
            int i6 = aVar.f5013t;
            C0756Ja ja = this.f13740e;
            Ur b6 = b();
            ScheduledExecutorService scheduledExecutorService = this.f13738c;
            C2399a aVar2 = this.f13741f;
            return new Tr(this.f13739d, context, i6, ja, v02, o6, scheduledExecutorService, b6, aVar2, 1);
        } else if (ordinal == 2) {
            int i7 = aVar.f5013t;
            C0756Ja ja2 = this.f13740e;
            Ur b7 = b();
            ScheduledExecutorService scheduledExecutorService2 = this.f13738c;
            C2399a aVar3 = this.f13741f;
            return new Tr(this.f13739d, context, i7, ja2, v02, o6, scheduledExecutorService2, b7, aVar3, 2);
        } else if (ordinal != 5) {
            return null;
        } else {
            int i8 = aVar.f5013t;
            C0756Ja ja3 = this.f13740e;
            Ur b8 = b();
            return new Tr(this.f13739d, context, i8, ja3, v02, o6, this.f13738c, b8, this.f13741f, 0);
        }
    }
}
