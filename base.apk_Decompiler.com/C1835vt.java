package com.google.android.gms.internal.ads;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;

/* renamed from: com.google.android.gms.internal.ads.vt  reason: case insensitive filesystem */
public abstract class C1835vt {

    /* renamed from: a  reason: collision with root package name */
    public static final ClipData f17309a = ClipData.newIntent("", new Intent());

    public static Intent a(int i6, Intent intent) {
        boolean z3;
        if (intent.getComponent() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        I7.O("Must set component on Intent.", z3);
        if (b(0, 1)) {
            I7.O("Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.", !b(i6, 67108864));
        } else {
            I7.O("Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.", b(i6, 67108864));
        }
        Intent intent2 = new Intent(intent);
        if (!b(i6, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!b(0, 3) && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!b(0, 9) && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!b(0, 5) && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!b(0, 17) && intent2.getClipData() == null) {
                intent2.setClipData(f17309a);
            }
        }
        return intent2;
    }

    public static boolean b(int i6, int i7) {
        return (i6 & i7) == i7;
    }
}
