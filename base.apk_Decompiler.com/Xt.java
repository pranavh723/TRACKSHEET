package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

public final class Xt extends Zt {

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ int f12769w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ Object f12770x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Xt(CharSequence charSequence, Object obj, int i6) {
        super(charSequence);
        this.f12769w = i6;
        this.f12770x = obj;
    }

    public final int a(int i6) {
        switch (this.f12769w) {
            case 0:
                return i6 + 1;
            default:
                return ((Matcher) ((C1437mq) this.f12770x).f15305s).end();
        }
    }

    public final int b(int i6) {
        switch (this.f12769w) {
            case 0:
                CharSequence charSequence = this.f13114t;
                int length = charSequence.length();
                I7.x(i6, length);
                while (i6 < length) {
                    if (((Ot) this.f12770x).a(charSequence.charAt(i6))) {
                        return i6;
                    }
                    i6++;
                }
                return -1;
            default:
                C1437mq mqVar = (C1437mq) this.f12770x;
                if (((Matcher) mqVar.f15305s).find(i6)) {
                    return ((Matcher) mqVar.f15305s).start();
                }
                return -1;
        }
    }
}
