package a3;

import O2.i;
import P5.d;
import W1.l;
import e3.C2247a;
import java.security.GeneralSecurityException;

/* renamed from: a3.a  reason: case insensitive filesystem */
public final class C0497a extends d {

    /* renamed from: e  reason: collision with root package name */
    public final C0498b f7248e;

    /* renamed from: f  reason: collision with root package name */
    public final l f7249f;

    public C0497a(C0498b bVar, l lVar) {
        this.f7248e = bVar;
        this.f7249f = lVar;
    }

    public static C0497a L(C0498b bVar, l lVar) {
        if (bVar.f7250a == ((C2247a) lVar.f6343s).f19373a.length) {
            return new C0497a(bVar, lVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    public final Integer p() {
        return null;
    }

    public final i q() {
        return this.f7248e;
    }
}
