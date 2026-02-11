package com.google.android.gms.internal.ads;

import M1.e1;

/* renamed from: com.google.android.gms.internal.ads.b  reason: case insensitive filesystem */
public final class C0920b {

    /* renamed from: a  reason: collision with root package name */
    public int f13333a;

    /* renamed from: b  reason: collision with root package name */
    public int f13334b;

    /* renamed from: c  reason: collision with root package name */
    public int f13335c;

    public C0920b() {
        this.f13333a = 0;
        this.f13334b = 0;
        this.f13335c = 0;
    }

    public static C0920b a(e1 e1Var) {
        if (e1Var.f2971u) {
            return new C0920b(3, 0, 0);
        }
        if (e1Var.f2976z) {
            return new C0920b(2, 0, 0);
        }
        if (e1Var.f2975y) {
            return new C0920b(0, 0, 0);
        }
        return new C0920b(1, e1Var.f2973w, e1Var.f2970t);
    }

    public boolean b() {
        if (this.f13333a == 3) {
            return true;
        }
        return false;
    }

    public C0920b(int i6, int i7, int i8) {
        this.f13333a = i6;
        this.f13335c = i7;
        this.f13334b = i8;
    }

    public /* synthetic */ C0920b(int i6, int i7, int i8, boolean z3) {
        this.f13333a = i6;
        this.f13334b = i7;
        this.f13335c = i8;
    }
}
