package com.google.android.gms.internal.ads;

import L5.m;
import P1.F;

/* renamed from: com.google.android.gms.internal.ads.na  reason: case insensitive filesystem */
public final class C1465na implements C0745Hd, C0738Gd {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1640ra f15373r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1570pr f15374s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ m f15375t;

    public /* synthetic */ C1465na(m mVar, C1640ra raVar, C1570pr prVar) {
        this.f15373r = raVar;
        this.f15374s = prVar;
        this.f15375t = mVar;
    }

    public void a() {
        C1789ur urVar;
        F.m("loadNewJavascriptEngine (failure): Trying to acquire lock");
        synchronized (this.f15375t.f2836g) {
            try {
                F.m("loadNewJavascriptEngine (failure): Lock acquired");
                this.f15375t.f2831b = 1;
                F.m("Failed loading new engine. Marking new engine destroyable.");
                this.f15373r.m();
                if (((Boolean) C1062e8.f13995d.p()).booleanValue() && (urVar = (C1789ur) this.f15375t.f2835f) != null) {
                    C1570pr prVar = this.f15374s;
                    prVar.C("Failed loading new engine");
                    prVar.f0(false);
                    urVar.b(prVar.m());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        F.m("loadNewJavascriptEngine (failure): Lock released");
    }

    public /* bridge */ /* synthetic */ void k(Object obj) {
        C1789ur urVar;
        C1203ha haVar = (C1203ha) obj;
        F.m("loadNewJavascriptEngine (success): Trying to acquire lock");
        synchronized (this.f15375t.f2836g) {
            try {
                F.m("loadNewJavascriptEngine (success): Lock acquired");
                m mVar = this.f15375t;
                mVar.f2831b = 0;
                C1640ra raVar = (C1640ra) mVar.f2837h;
                if (!(raVar == null || this.f15373r == raVar)) {
                    F.m("New JS engine is loaded, marking previous one as destroyable.");
                    ((C1640ra) this.f15375t.f2837h).m();
                }
                this.f15375t.f2837h = this.f15373r;
                if (((Boolean) C1062e8.f13995d.p()).booleanValue() && (urVar = (C1789ur) this.f15375t.f2835f) != null) {
                    C1570pr prVar = this.f15374s;
                    prVar.f0(true);
                    urVar.b(prVar.m());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        F.m("loadNewJavascriptEngine (success): Lock released");
    }
}
