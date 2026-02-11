package com.google.android.gms.internal.ads;

import L1.m;

public final class Mw implements C1531ow, C1385li {

    /* renamed from: A  reason: collision with root package name */
    public static final Mw f10877A = new Mw("ASSUME_XCHACHA20POLY1305", 2);

    /* renamed from: B  reason: collision with root package name */
    public static final Mw f10878B = new Mw("ASSUME_CHACHA20POLY1305", 2);

    /* renamed from: C  reason: collision with root package name */
    public static final Mw f10879C = new Mw("ASSUME_AES_CTR_HMAC", 2);

    /* renamed from: D  reason: collision with root package name */
    public static final Mw f10880D = new Mw("ASSUME_AES_EAX", 2);
    public static final Mw E = new Mw("ASSUME_AES_GCM_SIV", 2);

    /* renamed from: F  reason: collision with root package name */
    public static final Mw f10881F = new Mw("TINK", 3);

    /* renamed from: G  reason: collision with root package name */
    public static final Mw f10882G = new Mw("CRUNCHY", 3);

    /* renamed from: H  reason: collision with root package name */
    public static final Mw f10883H = new Mw("LEGACY", 3);
    public static final Mw I = new Mw("NO_PREFIX", 3);

    /* renamed from: t  reason: collision with root package name */
    public static final Mw f10884t = new Mw("ENABLED", 0);

    /* renamed from: u  reason: collision with root package name */
    public static final Mw f10885u = new Mw("DISABLED", 0);

    /* renamed from: v  reason: collision with root package name */
    public static final Mw f10886v = new Mw("DESTROYED", 0);

    /* renamed from: w  reason: collision with root package name */
    public static final Mw f10887w = new Mw("TINK", 1);

    /* renamed from: x  reason: collision with root package name */
    public static final Mw f10888x = new Mw("CRUNCHY", 1);

    /* renamed from: y  reason: collision with root package name */
    public static final Mw f10889y = new Mw("NO_PREFIX", 1);

    /* renamed from: z  reason: collision with root package name */
    public static final Mw f10890z = new Mw("ASSUME_AES_GCM", 2);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10891r;

    /* renamed from: s  reason: collision with root package name */
    public final String f10892s;

    public /* synthetic */ Mw(String str, int i6) {
        this.f10891r = i6;
        this.f10892s = str;
    }

    public void k(Object obj) {
        switch (this.f10891r) {
            case 6:
                ((C1692si) obj).H(this.f10892s);
                return;
            default:
                ((Ii) obj).a(this.f10892s);
                return;
        }
    }

    public void t(Throwable th) {
        m.f2706B.f2714g.h(this.f10892s, th);
    }

    public String toString() {
        switch (this.f10891r) {
            case 0:
                return this.f10892s;
            case 1:
                return this.f10892s;
            case 2:
                return this.f10892s;
            case 3:
                return this.f10892s;
            default:
                return super.toString();
        }
    }

    public void p(Object obj) {
    }
}
