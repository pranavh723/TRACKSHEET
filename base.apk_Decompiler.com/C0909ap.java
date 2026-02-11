package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.ap  reason: case insensitive filesystem */
public final class C0909ap extends C1919xp {

    /* renamed from: c  reason: collision with root package name */
    public final long f13308c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f13309d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f13310e = new ArrayList();

    public C0909ap(long j, int i6) {
        super(i6);
        this.f13308c = j;
    }

    public final C0909ap d(int i6) {
        ArrayList arrayList = this.f13310e;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0909ap apVar = (C0909ap) arrayList.get(i7);
            if (apVar.f17652b == i6) {
                return apVar;
            }
        }
        return null;
    }

    public final C1174gp e(int i6) {
        ArrayList arrayList = this.f13309d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C1174gp gpVar = (C1174gp) arrayList.get(i7);
            if (gpVar.f17652b == i6) {
                return gpVar;
            }
        }
        return null;
    }

    public final String toString() {
        ArrayList arrayList = this.f13309d;
        String b6 = C1919xp.b(this.f17652b);
        String arrays = Arrays.toString(arrayList.toArray());
        String arrays2 = Arrays.toString(this.f13310e.toArray());
        return b6 + " leaves: " + arrays + " containers: " + arrays2;
    }
}
