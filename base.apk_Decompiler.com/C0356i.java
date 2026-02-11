package P2;

import O2.i;
import P5.d;
import U2.b;
import W1.l;
import X2.C0445c;
import X2.C0450h;
import X2.C0452j;
import X2.C0453k;
import X2.C0455m;
import X2.G;
import X2.H;
import X2.O;
import X2.s;
import Y0.V;
import c3.C0655a0;
import c3.C0657b0;
import c3.W;
import c3.X;
import c3.Y;
import c3.t0;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.crypto.tink.shaded.protobuf.C2154h;
import java.security.GeneralSecurityException;
import s2.e;

/* renamed from: P2.i  reason: case insensitive filesystem */
public final /* synthetic */ class C0356i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4663a;

    public /* synthetic */ C0356i(int i6) {
        this.f4663a = i6;
    }

    public final d a(i iVar, Integer num) {
        switch (this.f4663a) {
            case 0:
                C0359l lVar = (C0359l) iVar;
                int i6 = lVar.f4703a;
                if (i6 == 16 || i6 == 32) {
                    C0986cd cdVar = new C0986cd(6, false);
                    cdVar.f13672t = null;
                    cdVar.f13673u = null;
                    cdVar.f13671s = lVar;
                    cdVar.f13674v = num;
                    cdVar.f13672t = l.u(i6);
                    cdVar.f13673u = l.u(lVar.f4704b);
                    return cdVar.a();
                }
                throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
            case 1:
                C0362o oVar = (C0362o) iVar;
                int i7 = oVar.f4716a;
                if (i7 != 24) {
                    e eVar = new e(16);
                    eVar.f21361t = null;
                    eVar.f21360s = oVar;
                    eVar.f21362u = num;
                    eVar.f21361t = l.u(i7);
                    return eVar.J();
                }
                throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
            case 2:
                r rVar = (r) iVar;
                int i8 = rVar.f4729a;
                if (i8 != 24) {
                    e eVar2 = new e(17);
                    eVar2.f21361t = null;
                    eVar2.f21360s = rVar;
                    eVar2.f21362u = num;
                    eVar2.f21361t = l.u(i8);
                    return eVar2.K();
                }
                throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
            case 3:
                u uVar = (u) iVar;
                e eVar3 = new e(18);
                eVar3.f21361t = null;
                eVar3.f21360s = uVar;
                eVar3.f21362u = num;
                eVar3.f21361t = l.u(uVar.f4741a);
                return eVar3.L();
            case 4:
                return v.M(((x) iVar).f4750a, l.u(32), num);
            case 5:
                return B.M((C) iVar, num);
            case 6:
                return F.M((G) iVar, num);
            case 7:
                return J.M((L) iVar, l.u(32), num);
            case 8:
                return M.M(((O) iVar).f4651a, l.u(32), num);
            case 9:
                U2.d dVar = (U2.d) iVar;
                b.a(dVar);
                e eVar4 = new e(26);
                eVar4.f21361t = null;
                eVar4.f21360s = dVar;
                eVar4.f21362u = num;
                eVar4.f21361t = l.u(dVar.f5973a);
                return eVar4.M();
            case 10:
                H h6 = ((C0453k) iVar).f6670a;
                C0445c cVar = C0445c.f6657d;
                C0657b0 b0Var = h6.f6638b;
                C0450h b6 = cVar.b(b0Var.E());
                if (((Boolean) cVar.f6659b.get(b0Var.E())).booleanValue()) {
                    C2154h F6 = b0Var.F();
                    b6.getClass();
                    C0655a0 G6 = C0657b0.G();
                    G6.i(b6.f6664a);
                    G6.j(F6);
                    G6.h(t0.RAW);
                    C0657b0 b0Var2 = (C0657b0) G6.b();
                    H h7 = new H(b0Var2, O.a(b0Var2.E()));
                    s sVar = s.f6684b;
                    G g6 = (G) sVar.g(C0455m.f6673b.b(sVar.b(h7), (Integer) null));
                    W G7 = Y.G();
                    G7.e();
                    Y.z((Y) G7.f18767s, g6.f6631a);
                    G7.e();
                    Y.A((Y) G7.f18767s, g6.f6633c);
                    X x6 = g6.f6634d;
                    G7.e();
                    Y.B((Y) G7.f18767s, x6);
                    Y y2 = (Y) G7.b();
                    return new C0452j(G.a(y2.E(), y2.F(), y2.D(), b0Var.D(), num));
                }
                throw new GeneralSecurityException("Creating new keys is not allowed.");
            case 11:
                Y2.d dVar2 = (Y2.d) iVar;
                int i9 = dVar2.f6883a;
                if (i9 == 32) {
                    V v6 = new V(1, false);
                    v6.f6798t = null;
                    v6.f6799u = null;
                    v6.f6797s = dVar2;
                    v6.f6798t = l.u(i9);
                    v6.f6799u = num;
                    return v6.f();
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            default:
                Y2.l lVar2 = (Y2.l) iVar;
                V v7 = new V(3, false);
                v7.f6798t = null;
                v7.f6799u = null;
                v7.f6797s = lVar2;
                v7.f6798t = l.u(lVar2.f6911a);
                v7.f6799u = num;
                return v7.i();
        }
    }
}
