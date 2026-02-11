package T;

import Y4.l;
import c5.C0686c;
import com.google.android.gms.internal.measurement.M1;
import d5.a;
import e5.C2254g;
import java.util.List;
import m5.p;
import w4.C2801C;

/* renamed from: T.e  reason: case insensitive filesystem */
public final class C0406e extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f5775r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f5776s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ List f5777t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0406e(List list, C0686c cVar) {
        super(2, cVar);
        this.f5777t = list;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C0406e eVar = new C0406e(this.f5777t, cVar);
        eVar.f5776s = obj;
        return eVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0406e) create((C0413l) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f5775r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f5775r = 1;
            if (M1.b(this.f5777t, (C0413l) this.f5776s, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return l.f6971a;
    }
}
