package com.google.android.gms.internal.ads;

import L1.m;
import java.util.LinkedList;

public final class Pq {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f11428a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    public final int f11429b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11430c;

    /* renamed from: d  reason: collision with root package name */
    public final C1088er f11431d;

    public Pq(int i6, int i7) {
        this.f11429b = i6;
        this.f11430c = i7;
        this.f11431d = new C1088er();
    }

    public final void a() {
        while (true) {
            LinkedList linkedList = this.f11428a;
            if (!linkedList.isEmpty()) {
                m.f2706B.j.getClass();
                if (System.currentTimeMillis() - ((Uq) linkedList.getFirst()).f12304d >= ((long) this.f11430c)) {
                    C1088er erVar = this.f11431d;
                    erVar.f14052f++;
                    erVar.f14048b.f13940s++;
                    linkedList.remove();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
