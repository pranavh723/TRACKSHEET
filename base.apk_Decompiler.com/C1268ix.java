package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* renamed from: com.google.android.gms.internal.ads.ix  reason: case insensitive filesystem */
public final /* synthetic */ class C1268ix {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14614a;

    public /* synthetic */ C1268ix(int i6) {
        this.f14614a = i6;
    }

    public final I7 a(Rw rw, Integer num) {
        switch (this.f14614a) {
            case 0:
                C1444mx mxVar = (C1444mx) rw;
                Ny ny = C1312jx.f14741a;
                int i6 = mxVar.f15313a;
                if (i6 == 16 || i6 == 32) {
                    C0986cd cdVar = new C0986cd(25);
                    cdVar.f13671s = mxVar;
                    cdVar.f13674v = num;
                    cdVar.f13672t = C1701sr.f(i6);
                    cdVar.f13673u = C1701sr.f(mxVar.f15314b);
                    return cdVar.B();
                }
                throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
            case 1:
                C1620qx qxVar = (C1620qx) rw;
                Ny ny2 = C1532ox.f15726a;
                int i7 = qxVar.f16185a;
                if (i7 != 24) {
                    Kq kq = new Kq(29);
                    kq.f10598s = qxVar;
                    kq.f10600u = num;
                    kq.f10599t = C1701sr.f(i7);
                    return kq.v();
                }
                throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
            case 2:
                C1795ux uxVar = (C1795ux) rw;
                Ny ny3 = C1751tx.f16822a;
                int i8 = uxVar.f17115a;
                if (i8 != 24) {
                    C1663rx rxVar = new C1663rx(false);
                    rxVar.f16344t = uxVar;
                    rxVar.f16343s = num;
                    rxVar.f16342r = C1701sr.f(i8);
                    return rxVar.e();
                }
                throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
            case 3:
                C1927xx xxVar = (C1927xx) rw;
                Ny ny4 = C1883wx.f17442a;
                C1663rx rxVar2 = new C1663rx(false);
                rxVar2.f16344t = xxVar;
                rxVar2.f16343s = num;
                rxVar2.f16342r = C1701sr.f(xxVar.f17668a);
                return rxVar2.f();
            case 4:
                Ny ny5 = C2015zx.f18093a;
                return C1971yx.V(((Bx) rw).f9052a, C1701sr.f(32), num);
            case 5:
                Ny ny6 = Cx.f9241a;
                return Ex.V((Fx) rw, num);
            case 6:
                C1577py pyVar = Dx.f9400a;
                return Hx.V((Ix) rw, num);
            case 7:
                return Lx.V((Mx) rw, C1701sr.f(32), num);
            case 8:
                Ny ny7 = Ox.f11269a;
                return Nx.V(((Px) rw).f11447a, C1701sr.f(32), num);
            case 9:
                C1928xy xyVar = C1928xy.f17670b;
                Uy uy = ((C1752ty) rw).f16827a;
                C1357ky kyVar = C1357ky.f14925d;
                C1502oA oAVar = uy.f12319b;
                C1577py c2 = kyVar.c(oAVar.B());
                if (((Boolean) kyVar.f14927b.get(oAVar.B())).booleanValue()) {
                    C1283jB A2 = oAVar.A();
                    c2.getClass();
                    C1458nA w6 = C1502oA.w();
                    w6.g(c2.f16013a);
                    w6.h(A2);
                    w6.f(HA.RAW);
                    C1502oA oAVar2 = (C1502oA) w6.b();
                    Uy uy2 = new Uy(oAVar2, C0963bz.a(oAVar2.B()));
                    Dy dy = Dy.f9403b;
                    Ty ty = (Ty) dy.c(C1928xy.f17670b.a(dy.b(uy2), (Integer) null));
                    C1326kA w7 = C1414mA.w();
                    w7.d();
                    C1414mA.C((C1414mA) w7.f17338s, ty.f12056a);
                    w7.d();
                    C1414mA.D((C1414mA) w7.f17338s, ty.f12058c);
                    w7.d();
                    C1414mA.B((C1414mA) w7.f17338s, ty.f12059d);
                    C1414mA mAVar = (C1414mA) w7.b();
                    return new C1708sy(Ty.a(mAVar.A(), mAVar.z(), mAVar.x(), oAVar.z(), num));
                }
                throw new GeneralSecurityException("Creating new keys is not allowed.");
            case 10:
                C1096ez ezVar = (C1096ez) rw;
                int i9 = ezVar.f14069a;
                if (i9 == 32) {
                    C1663rx rxVar3 = new C1663rx(false);
                    rxVar3.f16344t = ezVar;
                    rxVar3.f16342r = C1701sr.f(i9);
                    rxVar3.f16343s = num;
                    return rxVar3.g();
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            default:
                C1402lz lzVar = (C1402lz) rw;
                Ny ny8 = C1270iz.f14617a;
                C1663rx rxVar4 = new C1663rx(false);
                rxVar4.f16344t = lzVar;
                rxVar4.f16342r = C1701sr.f(lzVar.f15149a);
                rxVar4.f16343s = num;
                return rxVar4.i();
        }
    }
}
