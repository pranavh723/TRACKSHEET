package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.function.Consumer;

public final /* synthetic */ class Et implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9545b;

    public /* synthetic */ Et(int i6, Object obj) {
        this.f9544a = i6;
        this.f9545b = obj;
    }

    public final void accept(Object obj) {
        Object obj2 = this.f9545b;
        String str = (String) obj;
        switch (this.f9544a) {
            case 0:
                C1400lx lxVar = Ht.f10223c;
                ((Bundle) obj2).putString("sessionToken", str);
                return;
            case 1:
                C1400lx lxVar2 = Ht.f10223c;
                ((Bundle) obj2).putString("deeplinkUrl", str);
                return;
            case 2:
                C1400lx lxVar3 = Ht.f10223c;
                ((Bundle) obj2).putString("sessionToken", str);
                return;
            case 3:
                C1400lx lxVar4 = Ht.f10223c;
                ((Bundle) obj2).putString("appId", str);
                return;
            case 4:
                C1400lx lxVar5 = Ht.f10223c;
                ((Bundle) obj2).putString("thirdPartyAuthCallerId", str);
                return;
            case 5:
                C1400lx lxVar6 = Ht.f10223c;
                ((Bundle) obj2).putString("appId", str);
                return;
            case 6:
                C1400lx lxVar7 = Ht.f10223c;
                ((Bundle) obj2).putString("sessionToken", str);
                return;
            case 7:
                C1400lx lxVar8 = Ht.f10223c;
                ((Bundle) obj2).putString("appId", str);
                return;
            case 8:
                C1400lx lxVar9 = Ht.f10223c;
                ((Bundle) obj2).putString("adFieldEnifd", str);
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putString("mediaUrl", str);
                ((C0731Fd) obj2).b(bundle);
                return;
        }
    }
}
