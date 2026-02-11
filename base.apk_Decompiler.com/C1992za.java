package com.google.android.gms.internal.ads;

import java.util.List;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.za  reason: case insensitive filesystem */
public final /* synthetic */ class C1992za implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18009a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f18010b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f18011c;

    public /* synthetic */ C1992za(int i6, Object obj, Object obj2) {
        this.f18009a = i6;
        this.f18010b = obj;
        this.f18011c = obj2;
    }

    public final Object apply(Object obj) {
        switch (this.f18009a) {
            case 0:
                C1684sa saVar = (C1684sa) obj;
                saVar.p((String) this.f18010b, (C1852w9) this.f18011c);
                return saVar;
            default:
                List list = (List) obj;
                Integer num = null;
                if (list == null || list.isEmpty()) {
                    return null;
                }
                JSONObject jSONObject = (JSONObject) this.f18011c;
                String optString = jSONObject.optString("text");
                Integer d6 = Tj.d("bg_color", jSONObject);
                Integer d7 = Tj.d("text_color", jSONObject);
                int optInt = jSONObject.optInt("text_size", -1);
                jSONObject.optBoolean("allow_pub_rendering");
                int optInt2 = jSONObject.optInt("animation_ms", 1000);
                int optInt3 = jSONObject.optInt("presentation_ms", 4000);
                int i6 = optInt;
                if (i6 > 0) {
                    num = Integer.valueOf(i6);
                }
                return new C1983z8(optString, list, d6, d7, num, optInt3 + optInt2, ((Tj) this.f18010b).f11997h.f9307v);
        }
    }
}
