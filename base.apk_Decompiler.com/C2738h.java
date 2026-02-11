package v0;

import Z4.v;
import a5.C0510i;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.measurement.G1;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import m5.l;
import n5.g;
import n5.h;
import u3.C2694i;
import x5.Z;

/* renamed from: v0.h  reason: case insensitive filesystem */
public final /* synthetic */ class C2738h extends g implements l {

    /* renamed from: z  reason: collision with root package name */
    public final /* synthetic */ int f22019z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2738h(int i6, Object obj, Class cls, String str, String str2, int i7, int i8) {
        super(i6, obj, cls, str, str2, i7);
        this.f22019z = i8;
    }

    /* JADX INFO: finally extract failed */
    public final Object d(Object obj) {
        switch (this.f22019z) {
            case 0:
                Set set = (Set) obj;
                h.e("p0", set);
                C2741k kVar = (C2741k) this.f20825s;
                ReentrantLock reentrantLock = kVar.f22028e;
                reentrantLock.lock();
                try {
                    List<t> k0 = Z4.l.k0(kVar.f22027d.values());
                    reentrantLock.unlock();
                    for (t tVar : k0) {
                        tVar.getClass();
                        int[] iArr = tVar.f22062b;
                        int length = iArr.length;
                        Collection collection = v.f7152r;
                        if (length != 0) {
                            if (length != 1) {
                                C0510i iVar = new C0510i();
                                int length2 = iArr.length;
                                int i6 = 0;
                                int i7 = 0;
                                while (i6 < length2) {
                                    int i8 = i7 + 1;
                                    if (set.contains(Integer.valueOf(iArr[i6]))) {
                                        iVar.add(tVar.f22063c[i7]);
                                    }
                                    i6++;
                                    i7 = i8;
                                }
                                collection = G1.c(iVar);
                            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                                collection = tVar.f22064d;
                            }
                        }
                        if (!collection.isEmpty()) {
                            C2694i iVar2 = tVar.f22061a;
                            iVar2.getClass();
                            C2745o oVar = (C2745o) iVar2.f21745t;
                            if (!oVar.f22045e.get()) {
                                try {
                                    C2736f fVar = oVar.f22047g;
                                    if (fVar != null) {
                                        fVar.s3(oVar.f22046f, (String[]) collection.toArray(new String[0]));
                                    }
                                } catch (RemoteException e4) {
                                    Log.w("ROOM", "Cannot broadcast invalidation", e4);
                                }
                            }
                        }
                    }
                    return Y4.l.f6971a;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            default:
                ((Z) this.f20825s).k((Throwable) obj);
                return Y4.l.f6971a;
        }
    }
}
