package T;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m5.p;
import w4.C2801C;

/* renamed from: T.h  reason: case insensitive filesystem */
public final class C0409h extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public Iterator f5794r;

    /* renamed from: s  reason: collision with root package name */
    public Object f5795s;

    /* renamed from: t  reason: collision with root package name */
    public int f5796t;

    /* renamed from: u  reason: collision with root package name */
    public /* synthetic */ Object f5797u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ List f5798v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ ArrayList f5799w;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0409h(List list, ArrayList arrayList, C0686c cVar) {
        super(2, cVar);
        this.f5798v = list;
        this.f5799w = arrayList;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C0409h hVar = new C0409h(this.f5798v, this.f5799w, cVar);
        hVar.f5797u = obj;
        return hVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0409h) create(obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        Iterator it;
        a aVar = a.f19221r;
        int i6 = this.f5796t;
        if (i6 == 0) {
            C2801C.A(obj);
            obj = this.f5797u;
            it = this.f5798v.iterator();
            list = this.f5799w;
        } else if (i6 == 1) {
            Object obj2 = this.f5795s;
            Iterator it2 = this.f5794r;
            List list2 = (List) this.f5797u;
            C2801C.A(obj);
            if (!((Boolean) obj).booleanValue()) {
                obj = obj2;
                it = it2;
                list = list2;
            } else {
                list2.add(new C2254g(1, (C0686c) null));
                this.f5797u = list2;
                this.f5794r = it2;
                this.f5795s = null;
                this.f5796t = 2;
                throw null;
            }
        } else if (i6 == 2) {
            it = this.f5794r;
            list = (List) this.f5797u;
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() == null) {
            this.f5797u = list;
            this.f5794r = it;
            this.f5795s = obj;
            this.f5796t = 1;
            throw null;
        }
        throw new ClassCastException();
    }
}
