package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.tq  reason: case insensitive filesystem */
public final class C1744tq {

    /* renamed from: a  reason: collision with root package name */
    public final int f16797a;

    /* renamed from: b  reason: collision with root package name */
    public final int f16798b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f16799c;

    public C1744tq(int i6, boolean z3, int i7) {
        this.f16797a = i6;
        this.f16798b = i7;
        this.f16799c = z3;
    }

    public static ArrayList a(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            int i6 = 0;
            int i7 = 0;
            boolean z3 = false;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if ("width".equals(nextName)) {
                    i6 = jsonReader.nextInt();
                } else if ("height".equals(nextName)) {
                    i7 = jsonReader.nextInt();
                } else if ("is_fluid_height".equals(nextName)) {
                    z3 = jsonReader.nextBoolean();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            arrayList.add(new C1744tq(i6, z3, i7));
        }
        jsonReader.endArray();
        return arrayList;
    }
}
