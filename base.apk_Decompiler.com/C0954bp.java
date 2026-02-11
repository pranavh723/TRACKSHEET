package com.google.android.gms.internal.ads;

import M1.r;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.bp  reason: case insensitive filesystem */
public final class C0954bp implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final String f13562a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f13563b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f13564c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f13565d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f13566e;

    public C0954bp(String str, boolean z3, boolean z6, boolean z7, boolean z8) {
        this.f13562a = str;
        this.f13563b = z3;
        this.f13564c = z6;
        this.f13565d = z7;
        this.f13566e = z8;
    }

    public final void k(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15078b;
        String str = this.f13562a;
        if (!str.isEmpty()) {
            bundle.putString("inspector_extras", str);
        }
        boolean z3 = this.f13563b;
        bundle.putInt("test_mode", z3 ? 1 : 0);
        boolean z6 = this.f13564c;
        bundle.putInt("linked_device", z6 ? 1 : 0);
        if (z3 || z6) {
            if (((Boolean) r.f3035d.f3038c.a(H7.a9)).booleanValue()) {
                bundle.putBoolean("collect_response_logs", this.f13566e);
            }
        }
    }

    public final void p(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15077a;
        String str = this.f13562a;
        if (!str.isEmpty()) {
            bundle.putString("inspector_extras", str);
        }
        boolean z3 = this.f13563b;
        bundle.putInt("test_mode", z3 ? 1 : 0);
        boolean z6 = this.f13564c;
        bundle.putInt("linked_device", z6 ? 1 : 0);
        if (z3 || z6) {
            D7 d7 = H7.W8;
            r rVar = r.f3035d;
            if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                bundle.putInt("risd", this.f13565d ^ true ? 1 : 0);
            }
            if (((Boolean) rVar.f3038c.a(H7.a9)).booleanValue()) {
                bundle.putBoolean("collect_response_logs", this.f13566e);
            }
        }
    }
}
