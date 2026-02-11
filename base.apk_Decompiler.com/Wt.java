package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;

public final /* synthetic */ class Wt implements C0914au, WA {

    /* renamed from: r  reason: collision with root package name */
    public Object f12653r;

    public /* synthetic */ Wt(Object obj) {
        this.f12653r = obj;
    }

    public void a(Exception exc) {
        Ih.B("MediaCodecAudioRenderer", "Audio sink error", exc);
        C0956br brVar = ((C0891aF) this.f12653r).f13224R0;
        Handler handler = (Handler) brVar.f13568s;
        if (handler != null) {
            handler.post(new ME(brVar, exc, 6));
        }
    }

    public Iterator b(C1262iq iqVar, CharSequence charSequence) {
        return new Xt(charSequence, new C1437mq(((Qt) this.f12653r).f11564s.matcher(charSequence)), 1);
    }

    public void c(int i6, Object obj, C1066eC eCVar) {
        C1591qB qBVar = (C1591qB) this.f12653r;
        qBVar.j0(i6, 3);
        eCVar.j((C0976cB) obj, qBVar.f16055c);
        qBVar.j0(i6, 4);
    }

    public Object e(String str) {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 2; i6++) {
            Provider provider = Security.getProvider(strArr[i6]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C1578pz pzVar = (C1578pz) this.f12653r;
            if (!hasNext) {
                return pzVar.j(str, (Provider) null);
            }
            try {
                return pzVar.j(str, (Provider) it.next());
            } catch (Exception unused) {
            }
        }
    }
}
