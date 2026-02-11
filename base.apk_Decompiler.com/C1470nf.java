package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.gms.internal.ads.nf  reason: case insensitive filesystem */
public abstract class C1470nf implements C1120ff {

    /* renamed from: b  reason: collision with root package name */
    public C0753Ie f15391b;

    /* renamed from: c  reason: collision with root package name */
    public C0753Ie f15392c;

    /* renamed from: d  reason: collision with root package name */
    public C0753Ie f15393d;

    /* renamed from: e  reason: collision with root package name */
    public C0753Ie f15394e;

    /* renamed from: f  reason: collision with root package name */
    public ByteBuffer f15395f;

    /* renamed from: g  reason: collision with root package name */
    public ByteBuffer f15396g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f15397h;

    public C1470nf() {
        ByteBuffer byteBuffer = C1120ff.f14163a;
        this.f15395f = byteBuffer;
        this.f15396g = byteBuffer;
        C0753Ie ie = C0753Ie.f10282e;
        this.f15393d = ie;
        this.f15394e = ie;
        this.f15391b = ie;
        this.f15392c = ie;
    }

    public final C0753Ie a(C0753Ie ie) {
        this.f15393d = ie;
        this.f15394e = d(ie);
        if (f()) {
            return this.f15394e;
        }
        return C0753Ie.f10282e;
    }

    public final void c() {
        j();
        this.f15395f = C1120ff.f14163a;
        C0753Ie ie = C0753Ie.f10282e;
        this.f15393d = ie;
        this.f15394e = ie;
        this.f15391b = ie;
        this.f15392c = ie;
        m();
    }

    public abstract C0753Ie d(C0753Ie ie);

    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.f15396g;
        this.f15396g = C1120ff.f14163a;
        return byteBuffer;
    }

    public boolean f() {
        if (this.f15394e != C0753Ie.f10282e) {
            return true;
        }
        return false;
    }

    public boolean g() {
        return this.f15397h && this.f15396g == C1120ff.f14163a;
    }

    public final void h() {
        this.f15397h = true;
        l();
    }

    public final ByteBuffer i(int i6) {
        if (this.f15395f.capacity() < i6) {
            this.f15395f = ByteBuffer.allocateDirect(i6).order(ByteOrder.nativeOrder());
        } else {
            this.f15395f.clear();
        }
        ByteBuffer byteBuffer = this.f15395f;
        this.f15396g = byteBuffer;
        return byteBuffer;
    }

    public final void j() {
        this.f15396g = C1120ff.f14163a;
        this.f15397h = false;
        this.f15391b = this.f15393d;
        this.f15392c = this.f15394e;
        k();
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }
}
