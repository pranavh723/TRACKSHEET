package com.google.android.gms.internal.ads;

import L1.m;
import P1.K;
import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;

/* renamed from: com.google.android.gms.internal.ads.ub  reason: case insensitive filesystem */
public final class C1773ub implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16924a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1817vb f16925b;

    public /* synthetic */ C1773ub(C1817vb vbVar, int i6) {
        this.f16924a = i6;
        this.f16925b = vbVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f16924a) {
            case 0:
                C1817vb vbVar = this.f16925b;
                Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
                data.putExtra("title", vbVar.f17207x);
                data.putExtra("eventLocation", vbVar.f17204B);
                data.putExtra("description", vbVar.f17203A);
                long j = vbVar.f17208y;
                if (j > -1) {
                    data.putExtra("beginTime", j);
                }
                long j5 = vbVar.f17209z;
                if (j5 > -1) {
                    data.putExtra("endTime", j5);
                }
                data.setFlags(268435456);
                K k5 = m.f2706B.f2710c;
                K.p(vbVar.f17206w, data);
                return;
            default:
                this.f16925b.r("Operation denied by user.");
                return;
        }
    }
}
