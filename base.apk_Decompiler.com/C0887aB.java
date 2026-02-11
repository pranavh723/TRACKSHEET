package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.aB  reason: case insensitive filesystem */
public final class C0887aB implements Qw {

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f13199e = {0};

    /* renamed from: a  reason: collision with root package name */
    public final C1797uz f13200a;

    /* renamed from: b  reason: collision with root package name */
    public final int f13201b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f13202c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f13203d;

    public C0887aB(C1008cz czVar) {
        this.f13200a = new YA(((C0932bB) czVar.f13763d.f16645s).b());
        C1096ez ezVar = czVar.f13762c;
        this.f13201b = ezVar.f14070b;
        this.f13202c = czVar.f13764e.b();
        if (ezVar.f14071c.equals(Mw.f10883H)) {
            this.f13203d = Arrays.copyOf(f13199e, 1);
        } else {
            this.f13203d = new byte[0];
        }
    }

    public C0887aB(C1228hz hzVar) {
        String valueOf = String.valueOf(hzVar.f14481c.f15152d);
        this.f13200a = new Xs("HMAC".concat(valueOf), new SecretKeySpec(((C0932bB) hzVar.f14482d.f16645s).b(), "HMAC"));
        C1402lz lzVar = hzVar.f14481c;
        this.f13201b = lzVar.f15150b;
        this.f13202c = hzVar.f14483e.b();
        if (lzVar.f15151c.equals(C1358kz.f14930d)) {
            this.f13203d = Arrays.copyOf(f13199e, 1);
        } else {
            this.f13203d = new byte[0];
        }
    }

    public C0887aB(Xs xs, int i6) {
        this.f13200a = xs;
        this.f13201b = i6;
        this.f13202c = new byte[0];
        this.f13203d = new byte[0];
        xs.a(i6, new byte[0]);
    }
}
