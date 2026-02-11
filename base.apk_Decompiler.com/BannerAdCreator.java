package io.flutter.plugins.googlemobileads;

import F1.l;
import F1.n;
import G1.c;
import android.content.Context;
import i2.y;

public class BannerAdCreator {
    private final Context context;

    public BannerAdCreator(Context context2) {
        this.context = context2;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [F1.n, G1.c] */
    public c createAdManagerAdView() {
        Context context2 = this.context;
        ? nVar = new n(context2);
        y.i("Context cannot be null", context2);
        return nVar;
    }

    public l createAdView() {
        return new l(this.context);
    }
}
