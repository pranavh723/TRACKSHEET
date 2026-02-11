package e0;

import B2.C;
import Y0.x;
import Y4.l;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.AsyncRequestWorker;
import androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver;
import androidx.glance.appwidget.protobuf.C0576i;
import androidx.glance.appwidget.protobuf.C0591y;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import f0.C2257a;
import f0.C2263g;
import g0.i;
import g0.k;
import m5.p;
import n5.h;
import w4.C2801C;
import x5.C2929t;

/* renamed from: e0.b  reason: case insensitive filesystem */
public final class C2236b extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f19282r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f19283s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ AsyncRequestWorker f19284t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2236b(AsyncRequestWorker asyncRequestWorker, C0686c cVar) {
        super(2, cVar);
        this.f19284t = asyncRequestWorker;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C2236b bVar = new C2236b(this.f19284t, cVar);
        bVar.f19283s = obj;
        return bVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2236b) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        byte[] bArr;
        a aVar = a.f19221r;
        int i6 = this.f19282r;
        if (i6 == 0) {
            C2801C.A(obj);
            C2929t tVar = (C2929t) this.f19283s;
            AsyncRequestWorker asyncRequestWorker = this.f19284t;
            boolean w6 = asyncRequestWorker.f8071y.w();
            k kVar = asyncRequestWorker.f8071y;
            if (w6) {
                C.e(kVar.q().l());
            } else if (kVar.r()) {
                C.e(kVar.m().l());
            } else if (kVar.s()) {
                C.e(kVar.n().l());
            } else if (kVar.v()) {
                i p6 = kVar.p();
                asyncRequestWorker.getApplicationContext();
                String o6 = p6.o();
                C0576i n6 = p6.n();
                int size = n6.size();
                if (size == 0) {
                    bArr = C0591y.f8182b;
                } else {
                    byte[] bArr2 = new byte[size];
                    n6.g(size, bArr2);
                    bArr = bArr2;
                }
                int i7 = ActionCallbackBroadcastReceiver.f8076a;
                Parcel obtain = Parcel.obtain();
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                obtain.recycle();
                C2263g.a((Bundle) Bundle.CREATOR.createFromParcel(obtain));
                this.f19282r = 4;
                Class<?> cls = Class.forName(o6);
                if (!C2257a.class.isAssignableFrom(cls)) {
                    throw new IllegalStateException("Provided class must implement ActionCallback.");
                }
                Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                h.c("null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback", newInstance);
                C0564w.s(newInstance);
                throw null;
            } else if (kVar.t()) {
                h hVar = new h(asyncRequestWorker.getApplicationContext());
                this.f19282r = 5;
                if (hVar.a(this) == aVar) {
                    return aVar;
                }
            } else if (kVar.u()) {
                C.e(kVar.o().l());
            }
        } else if (i6 == 1 || i6 == 4 || i6 == 5) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return new x();
    }
}
