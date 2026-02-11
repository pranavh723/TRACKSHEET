package com.google.android.gms.internal.ads;

import com.google.firebase.messaging.u;
import io.flutter.Build;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.pz  reason: case insensitive filesystem */
public final class C1578pz implements Jy, Gy, C1533oy, C1445my, QB, C0959bu, C1343kk, C1914xk {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16016r;

    public /* synthetic */ C1578pz(int i6) {
        this.f16016r = i6;
    }

    public static final FB i(Object obj, long j) {
        int i6;
        FB fb = (FB) C1460nC.i(obj, j);
        if (((C1021dB) fb).f13856r) {
            return fb;
        }
        int size = fb.size();
        if (size == 0) {
            i6 = 10;
        } else {
            i6 = size + size;
        }
        FB e4 = fb.e(i6);
        C1460nC.n(obj, j, e4);
        return e4;
    }

    public static final OB l(Object obj, Object obj2) {
        OB ob = (OB) obj;
        OB ob2 = (OB) obj2;
        if (!ob2.isEmpty()) {
            if (!ob.f11205r) {
                ob = ob.a();
            }
            ob.c();
            if (!ob2.isEmpty()) {
                ob.putAll(ob2);
            }
        }
        return ob;
    }

    public static String m(byte[] bArr, int i6, int i7) {
        boolean z3;
        int i8;
        int length = bArr.length;
        if ((((length - i6) - i7) | i6 | i7) >= 0) {
            int i9 = i6 + i7;
            char[] cArr = new char[i7];
            int i10 = 0;
            while (r8 < i9) {
                byte b6 = bArr[r8];
                if (b6 < 0) {
                    break;
                }
                i6 = r8 + 1;
                cArr[i10] = (char) b6;
                i10++;
            }
            int i11 = i10;
            while (r8 < i9) {
                int i12 = r8 + 1;
                byte b7 = bArr[r8];
                if (b7 >= 0) {
                    cArr[i11] = (char) b7;
                    i11++;
                    r8 = i12;
                    while (r8 < i9) {
                        byte b8 = bArr[r8];
                        if (b8 < 0) {
                            break;
                        }
                        r8++;
                        cArr[i11] = (char) b8;
                        i11++;
                    }
                } else {
                    if (b7 < -32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        if (i12 < i9) {
                            i8 = i11 + 1;
                            r8 = r8 + 2;
                            C7.O(b7, bArr[i12], cArr, i11);
                        } else {
                            throw new IOException("Protocol message had invalid UTF-8.");
                        }
                    } else if (b7 < -16) {
                        if (i12 < i9 - 1) {
                            i8 = i11 + 1;
                            int i13 = r8 + 2;
                            r8 = r8 + 3;
                            C7.G(b7, bArr[i12], bArr[i13], cArr, i11);
                        } else {
                            throw new IOException("Protocol message had invalid UTF-8.");
                        }
                    } else if (i12 < i9 - 2) {
                        int i14 = r8 + 3;
                        r8 += 4;
                        C7.l(b7, bArr[i12], bArr[r8 + 2], bArr[i14], cArr, i11);
                        i11 += 2;
                    } else {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                    i11 = i8;
                }
            }
            return new String(cArr, 0, i11);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(i6), Integer.valueOf(i7)}));
    }

    public static final String n(int i6, ByteBuffer byteBuffer, int i7) {
        boolean z3;
        int i8;
        if ((((byteBuffer.limit() - i6) - i7) | i6 | i7) >= 0) {
            int i9 = i6 + i7;
            char[] cArr = new char[i7];
            int i10 = 0;
            while (r7 < i9) {
                byte b6 = byteBuffer.get(r7);
                if (b6 < 0) {
                    break;
                }
                i6 = r7 + 1;
                cArr[i10] = (char) b6;
                i10++;
            }
            int i11 = i10;
            while (r7 < i9) {
                int i12 = r7 + 1;
                byte b7 = byteBuffer.get(r7);
                if (b7 >= 0) {
                    cArr[i11] = (char) b7;
                    i11++;
                    r7 = i12;
                    while (r7 < i9) {
                        byte b8 = byteBuffer.get(r7);
                        if (b8 < 0) {
                            break;
                        }
                        r7++;
                        cArr[i11] = (char) b8;
                        i11++;
                    }
                } else {
                    if (b7 < -32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        if (i12 < i9) {
                            i8 = i11 + 1;
                            r7 = r7 + 2;
                            C7.O(b7, byteBuffer.get(i12), cArr, i11);
                        } else {
                            throw new IOException("Protocol message had invalid UTF-8.");
                        }
                    } else if (b7 < -16) {
                        if (i12 < i9 - 1) {
                            i8 = i11 + 1;
                            int i13 = r7 + 2;
                            r7 = r7 + 3;
                            C7.G(b7, byteBuffer.get(i12), byteBuffer.get(i13), cArr, i11);
                        } else {
                            throw new IOException("Protocol message had invalid UTF-8.");
                        }
                    } else if (i12 < i9 - 2) {
                        int i14 = r7 + 3;
                        r7 += 4;
                        C7.l(b7, byteBuffer.get(i12), byteBuffer.get(r7 + 2), byteBuffer.get(i14), cArr, i11);
                        i11 += 2;
                    } else {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                    i11 = i8;
                }
            }
            return new String(cArr, 0, i11);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i6), Integer.valueOf(i7)}));
    }

    public Object a() {
        return new BD();
    }

    public Ty b(I7 i7) {
        switch (this.f16016r) {
            case 3:
                C1008cz czVar = (C1008cz) i7;
                C1841vz x6 = C1885wz.x();
                C1096ez ezVar = czVar.f13762c;
                C2017zz x7 = Az.x();
                int i6 = ezVar.f14070b;
                x7.d();
                ((Az) x7.f17338s).zzc = i6;
                x6.d();
                C1885wz.D((C1885wz) x6.f17338s, (Az) x7.b());
                byte[] b6 = ((C0932bB) czVar.f13763d.f16645s).b();
                C1197hB v6 = C1283jB.v(b6, 0, b6.length);
                x6.d();
                ((C1885wz) x6.f17338s).zze = v6;
                return Ty.a("type.googleapis.com/google.crypto.tink.AesCmacKey", ((C1885wz) x6.b()).b(), 2, C1709sz.b(czVar.f13762c.f14071c), czVar.f13765f);
            default:
                C1228hz hzVar = (C1228hz) i7;
                C1064eA x8 = C1108fA.x();
                C1402lz lzVar = hzVar.f14481c;
                C1240iA y2 = C1282jA.y();
                int i8 = lzVar.f15150b;
                y2.d();
                ((C1282jA) y2.f17338s).zzd = i8;
                y2.d();
                ((C1282jA) y2.f17338s).zzc = ((C1020dA) C1753tz.f16829b.u(lzVar.f15152d)).a();
                x8.d();
                C1108fA.E((C1108fA) x8.f17338s, (C1282jA) y2.b());
                byte[] b7 = ((C0932bB) hzVar.f14482d.f16645s).b();
                C1197hB v7 = C1283jB.v(b7, 0, b7.length);
                x8.d();
                ((C1108fA) x8.f17338s).zzf = v7;
                return Ty.a("type.googleapis.com/google.crypto.tink.HmacKey", ((C1108fA) x8.b()).b(), 2, (HA) C1753tz.f16828a.u(hzVar.f14481c.f15151c), hzVar.f14484f);
        }
    }

    public C0888aC c(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    public Uy d(Rw rw) {
        switch (this.f16016r) {
            case 1:
                C1096ez ezVar = (C1096ez) rw;
                C1458nA w6 = C1502oA.w();
                w6.g("type.googleapis.com/google.crypto.tink.AesCmacKey");
                C1929xz x6 = C1973yz.x();
                C2017zz x7 = Az.x();
                int i6 = ezVar.f14070b;
                x7.d();
                ((Az) x7.f17338s).zzc = i6;
                x6.d();
                C1973yz.B((C1973yz) x6.f17338s, (Az) x7.b());
                x6.d();
                ((C1973yz) x6.f17338s).zzd = ezVar.f14069a;
                w6.h(((C1973yz) x6.b()).b());
                w6.f(C1709sz.b(ezVar.f14071c));
                return Uy.a((C1502oA) w6.b());
            default:
                C1402lz lzVar = (C1402lz) rw;
                C1458nA w7 = C1502oA.w();
                w7.g("type.googleapis.com/google.crypto.tink.HmacKey");
                C1152gA y2 = C1196hA.y();
                C1240iA y6 = C1282jA.y();
                int i7 = lzVar.f15150b;
                y6.d();
                ((C1282jA) y6.f17338s).zzd = i7;
                y6.d();
                ((C1282jA) y6.f17338s).zzc = ((C1020dA) C1753tz.f16829b.u(lzVar.f15152d)).a();
                y2.d();
                C1196hA.D((C1196hA) y2.f17338s, (C1282jA) y6.b());
                y2.d();
                ((C1196hA) y2.f17338s).zze = lzVar.f15149a;
                w7.h(((C1196hA) y2.b()).b());
                w7.f((HA) C1753tz.f16828a.u(lzVar.f15151c));
                return Uy.a((C1502oA) w7.b());
        }
    }

    public void e(Object obj, C0892aG aGVar) {
        AE ae = (AE) obj;
    }

    public boolean f(Class cls) {
        return false;
    }

    public Rw g(Uy uy) {
        switch (this.f16016r) {
            case 2:
                C1502oA oAVar = uy.f12319b;
                if (oAVar.B().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    try {
                        C1283jB A2 = oAVar.A();
                        C1634rB rBVar = C1634rB.f16231a;
                        YB yb = YB.f12805c;
                        C1973yz y2 = C1973yz.y(A2, C1634rB.f16232b);
                        C1663rx rxVar = new C1663rx();
                        rxVar.a(y2.w());
                        rxVar.d(y2.z().w());
                        rxVar.f16342r = C1709sz.a(oAVar.z());
                        return rxVar.h();
                    } catch (IB e4) {
                        throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e4);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar.B())));
                }
            default:
                C1502oA oAVar2 = uy.f12319b;
                if (oAVar2.B().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    try {
                        C1283jB A6 = oAVar2.A();
                        C1634rB rBVar2 = C1634rB.f16231a;
                        YB yb2 = YB.f12805c;
                        C1196hA A7 = C1196hA.A(A6, C1634rB.f16232b);
                        if (A7.x() == 0) {
                            u uVar = new u(28);
                            uVar.I(A7.w());
                            uVar.L(A7.B().w());
                            uVar.f18910u = (C1314jz) C1753tz.f16829b.z(A7.B().x());
                            uVar.f18911v = (C1358kz) C1753tz.f16828a.z(oAVar2.z());
                            return uVar.Q();
                        }
                        throw new GeneralSecurityException(C2477s.c(A7.x(), "Parsing HmacParameters failed: unknown Version "));
                    } catch (IB e6) {
                        throw new GeneralSecurityException("Parsing HmacParameters failed: ", e6);
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(oAVar2.B())));
                }
        }
    }

    public I7 h(Ty ty) {
        switch (this.f16016r) {
            case 4:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    try {
                        C1283jB jBVar = ty.f12058c;
                        C1634rB rBVar = C1634rB.f16231a;
                        YB yb = YB.f12805c;
                        C1885wz y2 = C1885wz.y(jBVar, C1634rB.f16232b);
                        if (y2.w() == 0) {
                            C1663rx rxVar = new C1663rx();
                            rxVar.a(y2.A().h());
                            rxVar.d(y2.z().w());
                            rxVar.f16342r = C1709sz.a(ty.f12060e);
                            C1096ez h6 = rxVar.h();
                            C1663rx rxVar2 = new C1663rx(false);
                            rxVar2.f16344t = h6;
                            rxVar2.f16342r = C1701sr.e(y2.A().b());
                            rxVar2.f16343s = ty.f12061f;
                            return rxVar2.g();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB | IllegalArgumentException unused) {
                        throw new GeneralSecurityException("Parsing AesCmacKey failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                }
            default:
                if (ty.f12056a.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    try {
                        C1283jB jBVar2 = ty.f12058c;
                        C1634rB rBVar2 = C1634rB.f16231a;
                        YB yb2 = YB.f12805c;
                        C1108fA z3 = C1108fA.z(jBVar2, C1634rB.f16232b);
                        if (z3.w() == 0) {
                            u uVar = new u(28);
                            uVar.I(z3.B().h());
                            uVar.L(z3.A().w());
                            uVar.f18910u = (C1314jz) C1753tz.f16829b.z(z3.A().x());
                            uVar.f18911v = (C1358kz) C1753tz.f16828a.z(ty.f12060e);
                            C1402lz Q6 = uVar.Q();
                            C1663rx rxVar3 = new C1663rx(false);
                            rxVar3.f16344t = Q6;
                            rxVar3.f16342r = C1701sr.e(z3.B().b());
                            rxVar3.f16343s = ty.f12061f;
                            return rxVar3.i();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (IB | IllegalArgumentException unused2) {
                        throw new GeneralSecurityException("Parsing HmacKey failed");
                    }
                } else {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
        }
    }

    public /* bridge */ Object j(String str, Provider provider) {
        switch (this.f16016r) {
            case 9:
                if (provider == null) {
                    return Cipher.getInstance(str);
                }
                return Cipher.getInstance(str, provider);
            case 10:
                if (provider == null) {
                    return KeyAgreement.getInstance(str);
                }
                return KeyAgreement.getInstance(str, provider);
            case 11:
                if (provider == null) {
                    return KeyFactory.getInstance(str);
                }
                return KeyFactory.getInstance(str, provider);
            case 12:
                if (provider == null) {
                    return KeyPairGenerator.getInstance(str);
                }
                return KeyPairGenerator.getInstance(str, provider);
            case 13:
                if (provider == null) {
                    return Mac.getInstance(str);
                }
                return Mac.getInstance(str, provider);
            case 14:
                if (provider == null) {
                    return MessageDigest.getInstance(str);
                }
                return MessageDigest.getInstance(str, provider);
            default:
                if (provider == null) {
                    return Signature.getInstance(str);
                }
                return Signature.getInstance(str, provider);
        }
    }

    public void k(Object obj) {
        C1813vE vEVar;
        AE ae = (AE) obj;
        switch (this.f16016r) {
            case 24:
                int i6 = PD.f11312q0;
                ae.i(ae.g(), 14, new C1945yE(8));
                return;
            case Build.API_LEVELS.API_25 /*25*/:
                int i7 = PD.f11312q0;
                ae.i(ae.l(), 22, new KD(12));
                return;
            case Build.API_LEVELS.API_26 /*26*/:
                int i8 = PD.f11312q0;
                ae.i(ae.l(), 24, new C1945yE(9));
                return;
            case Build.API_LEVELS.API_27 /*27*/:
                int i9 = PD.f11312q0;
                DD dd = new DD(2, new RuntimeException("Player release timed out."), 1003);
                ae.getClass();
                WF wf = dd.f9323y;
                if (wf != null) {
                    vEVar = ae.j(wf);
                } else {
                    vEVar = ae.g();
                }
                ae.i(vEVar, 10, new C1437mq(vEVar, dd));
                return;
            default:
                int i10 = PD.f11312q0;
                ae.i(ae.l(), 21, new C1945yE(1));
                return;
        }
    }
}
