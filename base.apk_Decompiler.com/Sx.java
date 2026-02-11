package com.google.android.gms.internal.ads;

import com.google.firebase.messaging.u;
import io.flutter.Build;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import v.C2717e;

public final /* synthetic */ class Sx implements Gy, C1533oy, C1445my, Jy, Oy {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11918r;

    public /* synthetic */ Sx(int i6) {
        this.f11918r = i6;
    }

    public Ty b(I7 i7) {
        switch (this.f11918r) {
            case 1:
                C1488nx nxVar = (C1488nx) i7;
                Mz x6 = Nz.x();
                C1620qx qxVar = nxVar.f15466c;
                Qz x7 = Rz.x();
                int i6 = qxVar.f16186b;
                x7.d();
                ((Rz) x7.f17338s).zzc = i6;
                x6.d();
                Nz.D((Nz) x6.f17338s, (Rz) x7.b());
                byte[] b6 = ((C0932bB) nxVar.f15467d.f16645s).b();
                C1197hB v6 = C1283jB.v(b6, 0, b6.length);
                x6.d();
                ((Nz) x6.f17338s).zzf = v6;
                return Ty.a("type.googleapis.com/google.crypto.tink.AesEaxKey", ((Nz) x6.b()).b(), 2, Tx.b(nxVar.f15466c.f16187c), nxVar.f15469f);
            case 5:
                C1707sx sxVar = (C1707sx) i7;
                Sz x8 = Tz.x();
                byte[] b7 = ((C0932bB) sxVar.f16661d.f16645s).b();
                C1197hB v7 = C1283jB.v(b7, 0, b7.length);
                x8.d();
                ((Tz) x8.f17338s).zzd = v7;
                return Ty.a("type.googleapis.com/google.crypto.tink.AesGcmKey", ((Tz) x8.b()).b(), 2, Vx.b(sxVar.f16660c.f17116b), sxVar.f16663f);
            case 9:
                C1839vx vxVar = (C1839vx) i7;
                Wz x9 = Xz.x();
                byte[] b8 = ((C0932bB) vxVar.f17317d.f16645s).b();
                C1197hB v8 = C1283jB.v(b8, 0, b8.length);
                x9.d();
                ((Xz) x9.f17338s).zzd = v8;
                return Ty.a("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((Xz) x9.b()).b(), 2, Wx.b(vxVar.f17316c.f17669b), vxVar.f17319f);
            case 13:
                C1971yx yxVar = (C1971yx) i7;
                C0886aA x10 = C0931bA.x();
                byte[] b9 = ((C0932bB) yxVar.f17911d.f16645s).b();
                C1197hB v9 = C1283jB.v(b9, 0, b9.length);
                x10.d();
                ((C0931bA) x10.f17338s).zzd = v9;
                return Ty.a("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((C0931bA) x10.b()).b(), 2, Yx.b(yxVar.f17910c.f9052a), yxVar.f17913f);
            case 17:
                Lx lx = (Lx) i7;
                JA x11 = KA.x();
                byte[] b10 = ((C0932bB) lx.f10754d.f16645s).b();
                C1197hB v10 = C1283jB.v(b10, 0, b10.length);
                x11.d();
                ((KA) x11.f17338s).zzf = v10;
                NA x12 = OA.x();
                Mx mx = lx.f10753c;
                x12.d();
                ((OA) x12.f17338s).zzc = mx.f10894b;
                x11.d();
                KA.C((KA) x11.f17338s, (OA) x12.b());
                return Ty.a("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((KA) x11.b()).b(), 2, C1139fy.b(mx.f10893a), lx.f10756f);
            case 21:
                Nx nx = (Nx) i7;
                PA x13 = QA.x();
                byte[] b11 = ((C0932bB) nx.f11170d.f16645s).b();
                C1197hB v11 = C1283jB.v(b11, 0, b11.length);
                x13.d();
                ((QA) x13.f17338s).zzd = v11;
                return Ty.a("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((QA) x13.b()).b(), 2, C1183gy.b(nx.f11169c.f11447a), nx.f11172f);
            default:
                Ty ty = ((C1708sy) i7).f16664c;
                int i8 = C1621qy.f16189b[C2717e.d(ty.f12059d)];
                return ty;
        }
    }

    public Uy d(Rw rw) {
        switch (this.f11918r) {
            case 3:
                C1795ux uxVar = (C1795ux) rw;
                C1458nA w6 = C1502oA.w();
                w6.g("type.googleapis.com/google.crypto.tink.AesGcmKey");
                Uz y2 = Vz.y();
                int i6 = uxVar.f17115a;
                y2.d();
                ((Vz) y2.f17338s).zzc = i6;
                w6.h(((Vz) y2.b()).b());
                w6.f(Vx.b(uxVar.f17116b));
                return Uy.a((C1502oA) w6.b());
            case 7:
                C1927xx xxVar = (C1927xx) rw;
                C1458nA w7 = C1502oA.w();
                w7.g("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
                Yz y6 = Zz.y();
                int i7 = xxVar.f17668a;
                y6.d();
                ((Zz) y6.f17338s).zzc = i7;
                w7.h(((Zz) y6.b()).b());
                w7.f(Wx.b(xxVar.f17669b));
                return Uy.a((C1502oA) w7.b());
            case 11:
                C1458nA w8 = C1502oA.w();
                w8.g("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
                w8.h(C0975cA.w().b());
                w8.f(Yx.b(((Bx) rw).f9052a));
                return Uy.a((C1502oA) w8.b());
            case 15:
                Mx mx = (Mx) rw;
                C1458nA w9 = C1502oA.w();
                w9.g("type.googleapis.com/google.crypto.tink.XAesGcmKey");
                LA x6 = MA.x();
                NA x7 = OA.x();
                int i8 = mx.f10894b;
                x7.d();
                ((OA) x7.f17338s).zzc = i8;
                x6.d();
                MA.A((MA) x6.f17338s, (OA) x7.b());
                w9.h(((MA) x6.b()).b());
                w9.f(C1139fy.b(mx.f10893a));
                return Uy.a((C1502oA) w9.b());
            default:
                C1458nA w10 = C1502oA.w();
                w10.g("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
                w10.h(RA.x().b());
                w10.f(C1183gy.b(((Px) rw).f11447a));
                return Uy.a((C1502oA) w10.b());
        }
    }

    public Rw g(Uy uy) {
        switch (this.f11918r) {
            case 0:
                C1502oA oAVar = uy.f12319b;
                if (oAVar.B().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    try {
                        C1283jB A2 = oAVar.A();
                        C1634rB rBVar = C1634rB.f16231a;
                        YB yb = YB.f12805c;
                        Pz y2 = Pz.y(A2, C1634rB.f16232b);
                        u uVar = new u(26);
                        uVar.I(y2.w());
                        uVar.F(y2.z().w());
                        uVar.K();
                        uVar.f18911v = Tx.a(oAVar.z());
                        return uVar.P();
                    } catch (IB e4) {
                        throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e4);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar.B())));
                }
            case 4:
                C1502oA oAVar2 = uy.f12319b;
                if (oAVar2.B().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    try {
                        C1283jB A6 = oAVar2.A();
                        C1634rB rBVar2 = C1634rB.f16231a;
                        YB yb2 = YB.f12805c;
                        Vz z3 = Vz.z(A6, C1634rB.f16232b);
                        if (z3.x() == 0) {
                            C0986cd cdVar = new C0986cd(26);
                            cdVar.x(z3.w());
                            cdVar.s();
                            cdVar.y();
                            cdVar.f13674v = Vx.a(oAVar2.z());
                            return cdVar.C();
                        }
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    } catch (IB e6) {
                        throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e6);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar2.B())));
                }
            case 8:
                C1502oA oAVar3 = uy.f12319b;
                if (oAVar3.B().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    try {
                        C1283jB A7 = oAVar3.A();
                        C1634rB rBVar3 = C1634rB.f16231a;
                        YB yb3 = YB.f12805c;
                        Zz z6 = Zz.z(A7, C1634rB.f16232b);
                        if (z6.x() == 0) {
                            int w6 = z6.w();
                            if (w6 == 16 || w6 == 32) {
                                return new C1927xx(w6, Wx.a(oAVar3.z()));
                            }
                            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(w6)}));
                        }
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    } catch (IB e7) {
                        throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e7);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar3.B())));
                }
            case 12:
                C1502oA oAVar4 = uy.f12319b;
                if (oAVar4.B().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    try {
                        C1283jB A8 = oAVar4.A();
                        C1634rB rBVar4 = C1634rB.f16231a;
                        YB yb4 = YB.f12805c;
                        C0975cA.x(A8, C1634rB.f16232b);
                        return new Bx(Yx.a(oAVar4.z()));
                    } catch (IB e8) {
                        throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e8);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar4.B())));
                }
            case 16:
                C1502oA oAVar5 = uy.f12319b;
                if (oAVar5.B().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    try {
                        C1283jB A9 = oAVar5.A();
                        C1634rB rBVar5 = C1634rB.f16231a;
                        YB yb5 = YB.f12805c;
                        MA y6 = MA.y(A9, C1634rB.f16232b);
                        if (y6.w() == 0) {
                            return Mx.b(C1139fy.a(oAVar5.z()), y6.z().w());
                        }
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    } catch (IB e9) {
                        throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e9);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar5.B())));
                }
            default:
                C1502oA oAVar6 = uy.f12319b;
                if (oAVar6.B().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    try {
                        C1283jB A10 = oAVar6.A();
                        C1634rB rBVar6 = C1634rB.f16231a;
                        YB yb6 = YB.f12805c;
                        if (RA.y(A10, C1634rB.f16232b).w() == 0) {
                            return new Px(C1183gy.a(oAVar6.z()));
                        }
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    } catch (IB e10) {
                        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e10);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar6.B())));
                }
        }
    }

    public I7 h(Ty ty) {
        switch (this.f11918r) {
            case 2:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    try {
                        C1283jB jBVar = ty.f12058c;
                        C1634rB rBVar = C1634rB.f16231a;
                        YB yb = YB.f12805c;
                        Nz y2 = Nz.y(jBVar, C1634rB.f16232b);
                        if (y2.w() == 0) {
                            u uVar = new u(26);
                            uVar.I(y2.A().h());
                            uVar.F(y2.z().w());
                            uVar.K();
                            uVar.f18911v = Tx.a(ty.f12060e);
                            C1620qx P6 = uVar.P();
                            Kq kq = new Kq(29);
                            kq.f10598s = P6;
                            kq.f10599t = C1701sr.e(y2.A().b());
                            kq.f10600u = ty.f12061f;
                            return kq.v();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB unused) {
                        throw new GeneralSecurityException("Parsing AesEaxcKey failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                }
            case 6:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    try {
                        C1283jB jBVar2 = ty.f12058c;
                        C1634rB rBVar2 = C1634rB.f16231a;
                        YB yb2 = YB.f12805c;
                        Tz y6 = Tz.y(jBVar2, C1634rB.f16232b);
                        if (y6.w() == 0) {
                            C0986cd cdVar = new C0986cd(26);
                            cdVar.x(y6.z().h());
                            cdVar.s();
                            cdVar.y();
                            cdVar.f13674v = Vx.a(ty.f12060e);
                            C1795ux C6 = cdVar.C();
                            C1663rx rxVar = new C1663rx(false);
                            rxVar.f16344t = C6;
                            rxVar.f16342r = C1701sr.e(y6.z().b());
                            rxVar.f16343s = ty.f12061f;
                            return rxVar.e();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB unused2) {
                        throw new GeneralSecurityException("Parsing AesGcmKey failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                }
            case 10:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    try {
                        C1283jB jBVar3 = ty.f12058c;
                        C1634rB rBVar3 = C1634rB.f16231a;
                        YB yb3 = YB.f12805c;
                        Xz y7 = Xz.y(jBVar3, C1634rB.f16232b);
                        if (y7.w() == 0) {
                            int h6 = y7.z().h();
                            if (h6 != 16) {
                                if (h6 != 32) {
                                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(h6)}));
                                }
                            }
                            C1927xx xxVar = new C1927xx(h6, Wx.a(ty.f12060e));
                            C1663rx rxVar2 = new C1663rx(false);
                            rxVar2.f16344t = xxVar;
                            rxVar2.f16342r = C1701sr.e(y7.z().b());
                            rxVar2.f16343s = ty.f12061f;
                            return rxVar2.f();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB unused3) {
                        throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                }
            case 14:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    try {
                        C1283jB jBVar4 = ty.f12058c;
                        C1634rB rBVar4 = C1634rB.f16231a;
                        YB yb4 = YB.f12805c;
                        C0931bA y8 = C0931bA.y(jBVar4, C1634rB.f16232b);
                        if (y8.w() == 0) {
                            return C1971yx.V(Yx.a(ty.f12060e), C1701sr.e(y8.z().b()), ty.f12061f);
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB unused4) {
                        throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                }
            case 18:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    try {
                        C1283jB jBVar5 = ty.f12058c;
                        C1634rB rBVar5 = C1634rB.f16231a;
                        YB yb5 = YB.f12805c;
                        KA y9 = KA.y(jBVar5, C1634rB.f16232b);
                        if (y9.w() != 0) {
                            throw new GeneralSecurityException("Only version 0 keys are accepted");
                        } else if (y9.A().h() == 32) {
                            return Lx.V(Mx.b(C1139fy.a(ty.f12060e), y9.z().w()), C1701sr.e(y9.A().b()), ty.f12061f);
                        } else {
                            throw new GeneralSecurityException("Only 32 byte key size is accepted");
                        }
                    } catch (IB unused5) {
                        throw new GeneralSecurityException("Parsing XAesGcmKey failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                }
            default:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    try {
                        C1283jB jBVar6 = ty.f12058c;
                        C1634rB rBVar6 = C1634rB.f16231a;
                        YB yb6 = YB.f12805c;
                        QA y10 = QA.y(jBVar6, C1634rB.f16232b);
                        if (y10.w() == 0) {
                            return Nx.V(C1183gy.a(ty.f12060e), C1701sr.e(y10.z().b()), ty.f12061f);
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB unused6) {
                        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                }
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public Object m19b(I7 i7) {
        switch (this.f11918r) {
            case Build.API_LEVELS.API_25 /*25*/:
                if (((C1008cz) i7).f13762c.f14069a == 32) {
                    Object obj = new Object();
                    if (I7.q(1)) {
                        return obj;
                    }
                    throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            case Build.API_LEVELS.API_26 /*26*/:
                C1008cz czVar = (C1008cz) i7;
                if (czVar.f13762c.f14069a == 32) {
                    return new C0887aB(czVar);
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            case Build.API_LEVELS.API_27 /*27*/:
                C1228hz hzVar = (C1228hz) i7;
                Object obj2 = new Object();
                if (I7.q(2)) {
                    return obj2;
                }
                throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            case Build.API_LEVELS.API_28 /*28*/:
                return new C0887aB((C1228hz) i7);
            default:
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
                Qw qw = (Qw) Uw.a((C1414mA) w6.b(), Qw.class);
                int ordinal = ty.f12060e.ordinal();
                Ty ty2 = syVar.f16664c;
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            Ey.f9554a.b();
                        } else if (ordinal != 4) {
                            throw new GeneralSecurityException("unknown output prefix type");
                        }
                    }
                    Ey.a(ty2.f12061f.intValue()).b();
                } else {
                    Ey.b(ty2.f12061f.intValue()).b();
                }
                return new Object();
        }
    }
}
