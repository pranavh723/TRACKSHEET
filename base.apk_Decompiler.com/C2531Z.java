package o4;

import Y4.l;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.session.b;
import android.util.Log;
import c5.C0686c;
import com.google.android.gms.internal.measurement.D0;
import d5.a;
import e5.C2254g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import m5.p;
import p4.C2588c;
import u3.C2693h;
import w4.C2801C;
import x5.C2929t;

/* renamed from: o4.Z  reason: case insensitive filesystem */
public final class C2531Z extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f20992r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ D0 f20993s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ ArrayList f20994t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2531Z(D0 d02, ArrayList arrayList, C0686c cVar) {
        super(2, cVar);
        this.f20993s = d02;
        this.f20994t = arrayList;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2531Z(this.f20993s, this.f20994t, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2531Z) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, java.util.Comparator] */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = a.f19221r;
        int i6 = this.f20992r;
        if (i6 == 0) {
            C2801C.A(obj);
            C2588c cVar = C2588c.f21171a;
            this.f20992r = 1;
            obj = cVar.b(this);
            if (obj == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Map map = (Map) obj;
        if (map.isEmpty()) {
            Log.d("SessionLifecycleClient", "Sessions SDK did not have any dependent SDKs register as dependencies. Events will not be sent.");
        } else {
            Collection values = map.values();
            if (values == null || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((C2693h) it.next()).f21741a.g()) {
                        ArrayList arrayList = this.f20994t;
                        D0 d02 = this.f20993s;
                        for (Message message : Z4.l.h0(Z4.l.Y(b.A(D0.a(d02, arrayList, 2), D0.a(d02, arrayList, 1))), new Object())) {
                            if (((Messenger) d02.f18113s) != null) {
                                try {
                                    Log.d("SessionLifecycleClient", "Sending lifecycle " + message.what + " to service");
                                    Messenger messenger = (Messenger) d02.f18113s;
                                    if (messenger != null) {
                                        messenger.send(message);
                                    }
                                } catch (RemoteException e4) {
                                    Log.w("SessionLifecycleClient", "Unable to deliver message: " + message.what, e4);
                                    d02.d(message);
                                }
                            } else {
                                d02.d(message);
                            }
                        }
                    }
                }
            }
            Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
        }
        return l.f6971a;
    }
}
