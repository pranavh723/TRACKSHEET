package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ys  reason: case insensitive filesystem */
public abstract class C1966ys {

    /* renamed from: a  reason: collision with root package name */
    public static WindowManager f17902a;

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f17903b = {"x", "y", "width", "height"};

    /* renamed from: c  reason: collision with root package name */
    public static float f17904c = Resources.getSystem().getDisplayMetrics().density;

    public static JSONObject a(int i6, int i7, int i8, int i9) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", (double) (((float) i6) / f17904c));
            jSONObject.put("y", (double) (((float) i7) / f17904c));
            jSONObject.put("width", (double) (((float) i8) / f17904c));
            jSONObject.put("height", (double) (((float) i9) / f17904c));
            return jSONObject;
        } catch (JSONException e4) {
            C7.r("Error with creating viewStateObject", e4);
            return jSONObject;
        }
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
                jSONObject.put("childViews", optJSONArray);
            }
            optJSONArray.put(jSONObject2);
        } catch (JSONException e4) {
            e4.printStackTrace();
        }
    }

    public static void c(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e4) {
            C7.r("JSONException during JSONObject.put for name [" + str + "]", e4);
        }
    }

    public static void d(JSONObject jSONObject) {
        float f6;
        float f7;
        if (f17902a != null) {
            Point point = new Point(0, 0);
            f17902a.getDefaultDisplay().getRealSize(point);
            float f8 = f17904c;
            f6 = ((float) point.x) / f8;
            f7 = ((float) point.y) / f8;
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        try {
            jSONObject.put("width", (double) f6);
            jSONObject.put("height", (double) f7);
        } catch (JSONException e4) {
            e4.printStackTrace();
        }
    }

    public static boolean e(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject != null && jSONObject2 != null) {
            String[] strArr = f17903b;
            int i6 = 0;
            while (true) {
                if (i6 < 4) {
                    String str = strArr[i6];
                    if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                        break;
                    }
                    i6++;
                } else if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice"))) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")))) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
                    if (optJSONArray != null || optJSONArray2 != null) {
                        if ((optJSONArray == null && optJSONArray2 == null) || !(optJSONArray == null || optJSONArray2 == null || optJSONArray.length() != optJSONArray2.length())) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < optJSONArray.length()) {
                                    if (!optJSONArray.optString(i7, "").equals(optJSONArray2.optString(i7, ""))) {
                                        break;
                                    }
                                    i7++;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    JSONArray optJSONArray3 = jSONObject.optJSONArray("childViews");
                    JSONArray optJSONArray4 = jSONObject2.optJSONArray("childViews");
                    if (optJSONArray3 == null && optJSONArray4 == null) {
                        return true;
                    }
                    if ((optJSONArray3 == null && optJSONArray4 == null) || !(optJSONArray3 == null || optJSONArray4 == null || optJSONArray3.length() != optJSONArray4.length())) {
                        int i8 = 0;
                        while (i8 < optJSONArray3.length()) {
                            if (e(optJSONArray3.optJSONObject(i8), optJSONArray4.optJSONObject(i8))) {
                                i8++;
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
