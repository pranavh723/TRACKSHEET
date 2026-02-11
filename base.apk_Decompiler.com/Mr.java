package com.google.android.gms.internal.ads;

import N2.c;
import Q1.i;
import Q1.l;
import com.google.firebase.messaging.u;

public final /* synthetic */ class Mr implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f10869a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f10870b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f10871c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f10872d;

    public /* synthetic */ Mr(u uVar, int i6, long j, String str) {
        this.f10869a = uVar;
        this.f10870b = i6;
        this.f10871c = j;
        this.f10872d = str;
    }

    public final c k(Object obj) {
        l lVar = (l) obj;
        if (lVar != l.f5044t) {
            return C7.t0(lVar);
        }
        u uVar = this.f10869a;
        i iVar = (i) uVar.f18908s;
        long j = (long) iVar.f5038b;
        int i6 = this.f10870b;
        if (i6 != 1) {
            j = (long) (iVar.f5039c * ((double) this.f10871c));
        }
        return uVar.O(i6 + 1, this.f10872d, j);
    }
}
