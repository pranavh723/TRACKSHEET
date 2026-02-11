package com.google.android.gms.internal.ads;

import io.flutter.Build;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import v.C2717e;

public final /* synthetic */ class Yw implements Oy, Jy, Gy, C1533oy, C1445my {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12982r;

    public /* synthetic */ Yw(int i6) {
        this.f12982r = i6;
    }

    public Ty b(I7 i7) {
        switch (this.f12982r) {
            case 17:
                Ex ex = (Ex) i7;
                C1941yA x6 = C1985zA.x();
                AA w6 = BA.w();
                Fx fx = ex.f9551c;
                w6.d();
                BA.A((BA) w6.f17338s, fx.f9685a);
                x6.d();
                C1985zA.B((C1985zA) x6.f17338s, (BA) w6.b());
                return Ty.a("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((C1985zA) x6.b()).b(), 5, Gx.b(ex.f9551c.f9686b), ex.f9553e);
            case 21:
                Hx hx = (Hx) i7;
                CA x7 = EA.x();
                GA b6 = Jx.b(hx.f10233c);
                x7.d();
                EA.B((EA) x7.f17338s, b6);
                return Ty.a("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((EA) x7.b()).b(), 5, Jx.c(hx.f10233c.f10376a), hx.f10235e);
            default:
                C1182gx gxVar = (C1182gx) i7;
                Bz x8 = Cz.x();
                Gz x9 = Hz.x();
                Kz x10 = Lz.x();
                int i6 = gxVar.f14338c.f15315c;
                x10.d();
                ((Lz) x10.f17338s).zzc = i6;
                x9.d();
                Hz.C((Hz) x9.f17338s, (Lz) x10.b());
                byte[] b7 = ((C0932bB) gxVar.f14339d.f16645s).b();
                C1197hB v6 = C1283jB.v(b7, 0, b7.length);
                x9.d();
                ((Hz) x9.f17338s).zzf = v6;
                x8.d();
                Cz.C((Cz) x8.f17338s, (Hz) x9.b());
                C1064eA x11 = C1108fA.x();
                C1444mx mxVar = gxVar.f14338c;
                C1282jA c2 = Rx.c(mxVar);
                x11.d();
                C1108fA.E((C1108fA) x11.f17338s, c2);
                byte[] b8 = ((C0932bB) gxVar.f14340e.f16645s).b();
                C1197hB v7 = C1283jB.v(b8, 0, b8.length);
                x11.d();
                ((C1108fA) x11.f17338s).zzf = v7;
                x8.d();
                Cz.D((Cz) x8.f17338s, (C1108fA) x11.b());
                return Ty.a("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((Cz) x8.b()).b(), 2, Rx.d(mxVar.f15317e), gxVar.f14342g);
        }
    }

    public Uy d(Rw rw) {
        switch (this.f12982r) {
            case 15:
                Fx fx = (Fx) rw;
                C1458nA w6 = C1502oA.w();
                w6.g("type.googleapis.com/google.crypto.tink.KmsAeadKey");
                AA w7 = BA.w();
                String str = fx.f9685a;
                w7.d();
                BA.A((BA) w7.f17338s, str);
                w6.h(((BA) w7.b()).b());
                w6.f(Gx.b(fx.f9686b));
                return Uy.a((C1502oA) w6.b());
            case 19:
                Ix ix = (Ix) rw;
                C1458nA w8 = C1502oA.w();
                w8.g("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
                w8.h(Jx.b(ix).b());
                w8.f(Jx.c(ix.f10376a));
                return Uy.a((C1502oA) w8.b());
            case Build.API_LEVELS.API_25 /*25*/:
                C1444mx mxVar = (C1444mx) rw;
                C1458nA w9 = C1502oA.w();
                w9.g("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
                Ez w10 = Fz.w();
                Iz x6 = Jz.x();
                Kz x7 = Lz.x();
                int i6 = mxVar.f15315c;
                x7.d();
                ((Lz) x7.f17338s).zzc = i6;
                x6.d();
                Jz.B((Jz) x6.f17338s, (Lz) x7.b());
                x6.d();
                ((Jz) x6.f17338s).zze = mxVar.f15313a;
                w10.d();
                Fz.A((Fz) w10.f17338s, (Jz) x6.b());
                C1152gA y2 = C1196hA.y();
                C1282jA c2 = Rx.c(mxVar);
                y2.d();
                C1196hA.D((C1196hA) y2.f17338s, c2);
                y2.d();
                ((C1196hA) y2.f17338s).zze = mxVar.f15314b;
                w10.d();
                Fz.B((Fz) w10.f17338s, (C1196hA) y2.b());
                w9.h(((Fz) w10.b()).b());
                w9.f(Rx.d(mxVar.f15317e));
                return Uy.a((C1502oA) w9.b());
            default:
                C1620qx qxVar = (C1620qx) rw;
                C1458nA w11 = C1502oA.w();
                w11.g("type.googleapis.com/google.crypto.tink.AesEaxKey");
                Oz x8 = Pz.x();
                Qz x9 = Rz.x();
                int i7 = qxVar.f16186b;
                x9.d();
                ((Rz) x9.f17338s).zzc = i7;
                x8.d();
                Pz.B((Pz) x8.f17338s, (Rz) x9.b());
                x8.d();
                ((Pz) x8.f17338s).zze = qxVar.f16185a;
                w11.h(((Pz) x8.b()).b());
                w11.f(Tx.b(qxVar.f16187c));
                return Uy.a((C1502oA) w11.b());
        }
    }

    public Rw g(Uy uy) {
        switch (this.f12982r) {
            case 16:
                C1502oA oAVar = uy.f12319b;
                if (oAVar.B().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    try {
                        C1283jB A2 = oAVar.A();
                        C1634rB rBVar = C1634rB.f16231a;
                        YB yb = YB.f12805c;
                        return new Fx(BA.y(A2, C1634rB.f16232b).z(), Gx.a(oAVar.z()));
                    } catch (IB e4) {
                        throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e4);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar.B())));
                }
            case 20:
                C1502oA oAVar2 = uy.f12319b;
                if (oAVar2.B().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    try {
                        C1283jB A6 = oAVar2.A();
                        C1634rB rBVar2 = C1634rB.f16231a;
                        YB yb2 = YB.f12805c;
                        return Jx.a(GA.z(A6, C1634rB.f16232b), oAVar2.z());
                    } catch (IB e6) {
                        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e6);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar2.B())));
                }
            default:
                C1502oA oAVar3 = uy.f12319b;
                if (oAVar3.B().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    try {
                        C1283jB A7 = oAVar3.A();
                        C1634rB rBVar3 = C1634rB.f16231a;
                        YB yb3 = YB.f12805c;
                        Fz x6 = Fz.x(A7, C1634rB.f16232b);
                        if (x6.z().x() == 0) {
                            C1498o6 o6Var = new C1498o6(6);
                            o6Var.c(x6.y().w());
                            o6Var.i(x6.z().w());
                            o6Var.k(x6.y().z().w());
                            o6Var.n(x6.z().B().w());
                            o6Var.f15510v = Rx.a(x6.z().B().x());
                            o6Var.f15511w = Rx.b(oAVar3.z());
                            return o6Var.q();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB e7) {
                        throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e7);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar3.B())));
                }
        }
    }

    public I7 h(Ty ty) {
        switch (this.f12982r) {
            case 18:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    try {
                        C1283jB jBVar = ty.f12058c;
                        C1634rB rBVar = C1634rB.f16231a;
                        YB yb = YB.f12805c;
                        C1985zA y2 = C1985zA.y(jBVar, C1634rB.f16232b);
                        if (y2.w() == 0) {
                            return Ex.V(new Fx(y2.z().z(), Gx.a(ty.f12060e)), ty.f12061f);
                        }
                        throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(y2)));
                    } catch (IB e4) {
                        throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e4);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                }
            case Build.API_LEVELS.API_22 /*22*/:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    try {
                        C1283jB jBVar2 = ty.f12058c;
                        C1634rB rBVar2 = C1634rB.f16231a;
                        YB yb2 = YB.f12805c;
                        EA y6 = EA.y(jBVar2, C1634rB.f16232b);
                        if (y6.w() == 0) {
                            return Hx.V(Jx.a(y6.z(), ty.f12060e), ty.f12061f);
                        }
                        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(y6)));
                    } catch (IB e6) {
                        throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e6);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                }
            default:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    try {
                        C1283jB jBVar3 = ty.f12058c;
                        C1634rB rBVar3 = C1634rB.f16231a;
                        YB yb3 = YB.f12805c;
                        Cz y7 = Cz.y(jBVar3, C1634rB.f16232b);
                        if (y7.w() != 0) {
                            throw new GeneralSecurityException("Only version 0 keys are accepted");
                        } else if (y7.z().w() != 0) {
                            throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                        } else if (y7.A().w() == 0) {
                            C1498o6 o6Var = new C1498o6(6);
                            o6Var.c(y7.z().A().h());
                            o6Var.i(y7.A().B().h());
                            o6Var.k(y7.z().z().w());
                            o6Var.n(y7.A().A().w());
                            o6Var.f15510v = Rx.a(y7.A().A().x());
                            o6Var.f15511w = Rx.b(ty.f12060e);
                            C1444mx q6 = o6Var.q();
                            C0986cd cdVar = new C0986cd(25);
                            cdVar.f13671s = q6;
                            cdVar.f13672t = C1701sr.e(y7.z().A().b());
                            cdVar.f13673u = C1701sr.e(y7.A().B().b());
                            cdVar.f13674v = ty.f12061f;
                            return cdVar.B();
                        } else {
                            throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                        }
                    } catch (IB unused) {
                        throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public Object m26b(I7 i7) {
        byte[] bArr;
        switch (this.f12982r) {
            case 0:
                return VA.b((C1182gx) i7);
            case 1:
                C1707sx sxVar = (C1707sx) i7;
                return new C1051dy(((C0932bB) sxVar.f16661d.f16645s).b(), sxVar.f16662e);
            case 2:
                C1839vx vxVar = (C1839vx) i7;
                return new C1227hy(((C0932bB) vxVar.f17317d.f16645s).b(), vxVar.f17318e.b());
            case 3:
                return UA.b((C1488nx) i7);
            case 4:
                C1971yx yxVar = (C1971yx) i7;
                C1701sr srVar = Zw.f13123a;
                if (Xx.f12774f.get() != null) {
                    return new Xx(((C0932bB) yxVar.f17911d.f16645s).b(), yxVar.f17912e.b());
                }
                return new C1051dy(3, ((C0932bB) yxVar.f17911d.f16645s).b(), yxVar.f17912e.b());
            case 5:
                Nx nx = (Nx) i7;
                C1701sr srVar2 = Zw.f13123a;
                if (((Cipher) Xx.f12774f.get()) != null) {
                    return new C1051dy(1, ((C0932bB) nx.f11170d.f16645s).b(), nx.f11171e.b());
                }
                return new C1051dy(4, ((C0932bB) nx.f11170d.f16645s).b(), nx.f11171e.b());
            case 6:
                Lx lx = (Lx) i7;
                return new C1095ey(((C0932bB) lx.f10754d.f16645s).b(), lx.f10755e, lx.f10753c.f10894b);
            case 7:
                C1708sy syVar = (C1708sy) i7;
                Ty ty = syVar.f16664c;
                int i6 = C1621qy.f16189b[C2717e.d(ty.f12059d)];
                C1326kA w6 = C1414mA.w();
                w6.d();
                C1414mA.C((C1414mA) w6.f17338s, ty.f12056a);
                w6.d();
                C1414mA.D((C1414mA) w6.f17338s, ty.f12058c);
                w6.d();
                C1414mA.B((C1414mA) w6.f17338s, ty.f12059d);
                Iw iw = (Iw) Uw.a((C1414mA) w6.b(), Iw.class);
                HA ha = ty.f12060e;
                int ordinal = ha.ordinal();
                Ty ty2 = syVar.f16664c;
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            bArr = Ey.f9554a.b();
                        } else if (ordinal != 4) {
                            throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(ha)));
                        }
                    }
                    bArr = Ey.a(ty2.f12061f.intValue()).b();
                } else {
                    bArr = Ey.b(ty2.f12061f.intValue()).b();
                }
                return new C1051dy(iw, bArr);
            case 8:
                return VA.b((C1182gx) i7);
            case 9:
                return UA.b((C1488nx) i7);
            case 10:
                C1707sx sxVar2 = (C1707sx) i7;
                return new C1051dy(((C0932bB) sxVar2.f16661d.f16645s).b(), sxVar2.f16662e);
            case 11:
                C1839vx vxVar2 = (C1839vx) i7;
                return new C1227hy(((C0932bB) vxVar2.f17317d.f16645s).b(), vxVar2.f17318e.b());
            case 12:
                C1971yx yxVar2 = (C1971yx) i7;
                Ny ny = C2015zx.f18093a;
                if (Xx.f12774f.get() != null) {
                    return new Xx(((C0932bB) yxVar2.f17911d.f16645s).b(), yxVar2.f17912e.b());
                }
                return new C1051dy(3, ((C0932bB) yxVar2.f17911d.f16645s).b(), yxVar2.f17912e.b());
            case 13:
                Ny ny2 = Cx.f9241a;
                Pw.a(((Ex) i7).f9551c.f9685a);
                throw null;
            case 14:
                C1577py pyVar = Dx.f9400a;
                Pw.a(((Hx) i7).f10233c.f10377b);
                throw null;
            case Build.API_LEVELS.API_23 /*23*/:
                Lx lx2 = (Lx) i7;
                return new C1095ey(((C0932bB) lx2.f10754d.f16645s).b(), lx2.f10755e, lx2.f10753c.f10894b);
            default:
                Nx nx2 = (Nx) i7;
                Ny ny3 = Ox.f11269a;
                if (((Cipher) Xx.f12774f.get()) != null) {
                    return new C1051dy(1, ((C0932bB) nx2.f11170d.f16645s).b(), nx2.f11171e.b());
                }
                return new C1051dy(4, ((C0932bB) nx2.f11170d.f16645s).b(), nx2.f11171e.b());
        }
    }
}
