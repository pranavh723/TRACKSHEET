package com.google.android.gms.internal.measurement;

import B2.J0;
import H5.n;
import I5.b;
import P5.m;
import Q1.j;
import Z4.f;
import android.database.SQLException;
import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.JsonWriter;
import android.util.Log;
import android.view.View;
import com.google.android.gms.internal.ads.C1876wq;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n5.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u0.q;
import u0.r;
import u0.y;
import v5.e;
import w4.H0;

/* renamed from: com.google.android.gms.internal.measurement.g2  reason: case insensitive filesystem */
public abstract class C2051g2 {

    /* renamed from: a  reason: collision with root package name */
    public static Field f18439a = null;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f18440b = false;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f18441c = true;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f18442d = false;

    /* renamed from: e  reason: collision with root package name */
    public static Method f18443e;

    public static JSONArray A(JsonReader jsonReader) {
        JSONArray jSONArray = new JSONArray();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            JsonToken peek = jsonReader.peek();
            if (JsonToken.BEGIN_ARRAY.equals(peek)) {
                jSONArray.put(A(jsonReader));
            } else if (JsonToken.BEGIN_OBJECT.equals(peek)) {
                jSONArray.put(C(jsonReader));
            } else if (JsonToken.BOOLEAN.equals(peek)) {
                jSONArray.put(jsonReader.nextBoolean());
            } else if (JsonToken.NUMBER.equals(peek)) {
                jSONArray.put(jsonReader.nextDouble());
            } else if (JsonToken.STRING.equals(peek)) {
                jSONArray.put(jsonReader.nextString());
            } else {
                throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(peek)));
            }
        }
        jsonReader.endArray();
        return jSONArray;
    }

    public static JSONObject B(String str, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject(str);
        } catch (JSONException unused) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            return jSONObject2;
        }
    }

    public static JSONObject C(JsonReader jsonReader) {
        JSONObject jSONObject = new JSONObject();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            JsonToken peek = jsonReader.peek();
            if (JsonToken.BEGIN_ARRAY.equals(peek)) {
                jSONObject.put(nextName, A(jsonReader));
            } else if (JsonToken.BEGIN_OBJECT.equals(peek)) {
                jSONObject.put(nextName, C(jsonReader));
            } else if (JsonToken.BOOLEAN.equals(peek)) {
                jSONObject.put(nextName, jsonReader.nextBoolean());
            } else if (JsonToken.NUMBER.equals(peek)) {
                jSONObject.put(nextName, jsonReader.nextDouble());
            } else if (JsonToken.STRING.equals(peek)) {
                jSONObject.put(nextName, jsonReader.nextString());
            } else {
                throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(peek)));
            }
        }
        jsonReader.endObject();
        return jSONObject;
    }

    public static void D(JsonWriter jsonWriter, JSONArray jSONArray) {
        try {
            jsonWriter.beginArray();
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                Object obj = jSONArray.get(i6);
                if (obj instanceof String) {
                    jsonWriter.value((String) obj);
                } else if (obj instanceof Number) {
                    jsonWriter.value((Number) obj);
                } else if (obj instanceof Boolean) {
                    jsonWriter.value(((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    E(jsonWriter, (JSONObject) obj);
                } else if (obj instanceof JSONArray) {
                    D(jsonWriter, (JSONArray) obj);
                } else {
                    String valueOf = String.valueOf(obj);
                    throw new JSONException("unable to write field: " + valueOf);
                }
            }
            jsonWriter.endArray();
        } catch (JSONException e4) {
            throw new IOException(e4);
        }
    }

    public static void E(JsonWriter jsonWriter, JSONObject jSONObject) {
        try {
            jsonWriter.beginObject();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    jsonWriter.name(next).value((String) obj);
                } else if (obj instanceof Number) {
                    jsonWriter.name(next).value((Number) obj);
                } else if (obj instanceof Boolean) {
                    jsonWriter.name(next).value(((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    E(jsonWriter.name(next), (JSONObject) obj);
                } else if (obj instanceof JSONArray) {
                    D(jsonWriter.name(next), (JSONArray) obj);
                } else {
                    String valueOf = String.valueOf(obj);
                    throw new JSONException("unable to write field: " + valueOf);
                }
            }
            jsonWriter.endObject();
        } catch (JSONException e4) {
            throw new IOException(e4);
        }
    }

    public static String F(C1876wq wqVar) {
        if (wqVar == null) {
            return null;
        }
        StringWriter stringWriter = new StringWriter();
        try {
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            H(jsonWriter, wqVar);
            jsonWriter.close();
            return stringWriter.toString();
        } catch (IOException e4) {
            j.g("Error when writing JSON.", e4);
            return null;
        }
    }

    public static JSONObject G(JSONObject jSONObject, String[] strArr) {
        for (int i6 = 0; i6 < strArr.length - 1; i6 = 1) {
            if (jSONObject == null) {
                return null;
            }
            jSONObject = jSONObject.optJSONObject(strArr[0]);
        }
        return jSONObject;
    }

    public static void H(JsonWriter jsonWriter, Object obj) {
        if (obj == null) {
            jsonWriter.nullValue();
        } else if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
        } else if (obj instanceof Boolean) {
            jsonWriter.value(((Boolean) obj).booleanValue());
        } else if (obj instanceof String) {
            jsonWriter.value((String) obj);
        } else if (obj instanceof C1876wq) {
            E(jsonWriter, ((C1876wq) obj).f17437d);
        } else if (obj instanceof Map) {
            jsonWriter.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (key instanceof String) {
                    H(jsonWriter.name((String) key), entry.getValue());
                }
            }
            jsonWriter.endObject();
        } else if (obj instanceof List) {
            jsonWriter.beginArray();
            for (Object H3 : (List) obj) {
                H(jsonWriter, H3);
            }
            jsonWriter.endArray();
        } else {
            jsonWriter.nullValue();
        }
    }

    public static final boolean a(Object[] objArr, int i6, int i7, List list) {
        if (i7 == list.size()) {
            int i8 = 0;
            while (i8 < i7) {
                if (h.a(objArr[i6 + i8], list.get(i8))) {
                    i8++;
                }
            }
            return true;
        }
        return false;
    }

    public static final String b(Object[] objArr, int i6, int i7, f fVar) {
        StringBuilder sb = new StringBuilder((i7 * 3) + 2);
        sb.append("[");
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            f fVar2 = objArr[i6 + i8];
            if (fVar2 == fVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(fVar2);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        h.d("toString(...)", sb2);
        return sb2;
    }

    public static void c(String str) {
        if (str.length() > 0) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if ('!' > charAt || charAt >= 127) {
                    throw new IllegalArgumentException(b.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i6), str).toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException("name is empty");
    }

    public static void d(String str, String str2) {
        String str3;
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt == 9 || (' ' <= charAt && charAt < 127)) {
                i6++;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(b.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i6), str2));
                if (b.p(str2)) {
                    str3 = "";
                } else {
                    str3 = ": ".concat(str);
                }
                sb.append(str3);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static int e(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static int f(y yVar, J0 j02, View view, View view2, q qVar, boolean z3) {
        if (qVar.p() == 0 || yVar.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z3) {
            return Math.min(j02.l(), j02.h(view2) - j02.i(view));
        }
        ((r) view.getLayoutParams()).getClass();
        throw null;
    }

    public static int g(y yVar, J0 j02, View view, View view2, q qVar, boolean z3) {
        if (qVar.p() == 0 || yVar.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return yVar.a();
        }
        j02.h(view2);
        j02.i(view);
        ((r) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [X.g, X.q] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static X.q h(android.content.Context r13) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L_0x000e
            X.c r0 = new X.c
            r1 = 20
            r0.<init>(r1)
            goto L_0x0015
        L_0x000e:
            B2.C r0 = new B2.C
            r1 = 20
            r0.<init>(r1)
        L_0x0015:
            android.content.pm.PackageManager r1 = r13.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            android.support.v4.media.session.b.c(r2, r1)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L_0x002e:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L_0x004a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L_0x002e
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L_0x002e
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L_0x002e
            goto L_0x004b
        L_0x004a:
            r4 = r5
        L_0x004b:
            if (r4 != 0) goto L_0x004f
        L_0x004d:
            r6 = r5
            goto L_0x0080
        L_0x004f:
            java.lang.String r7 = r4.authority     // Catch:{ NameNotFoundException -> 0x0079 }
            java.lang.String r8 = r4.packageName     // Catch:{ NameNotFoundException -> 0x0079 }
            android.content.pm.Signature[] r0 = r0.l(r1, r8)     // Catch:{ NameNotFoundException -> 0x0079 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ NameNotFoundException -> 0x0079 }
            r1.<init>()     // Catch:{ NameNotFoundException -> 0x0079 }
            int r2 = r0.length     // Catch:{ NameNotFoundException -> 0x0079 }
        L_0x005d:
            if (r3 >= r2) goto L_0x006b
            r4 = r0[r3]     // Catch:{ NameNotFoundException -> 0x0079 }
            byte[] r4 = r4.toByteArray()     // Catch:{ NameNotFoundException -> 0x0079 }
            r1.add(r4)     // Catch:{ NameNotFoundException -> 0x0079 }
            int r3 = r3 + 1
            goto L_0x005d
        L_0x006b:
            java.util.List r10 = java.util.Collections.singletonList(r1)     // Catch:{ NameNotFoundException -> 0x0079 }
            K.c r6 = new K.c     // Catch:{ NameNotFoundException -> 0x0079 }
            java.lang.String r9 = "emojicompat-emoji-font"
            r11 = 0
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch:{ NameNotFoundException -> 0x0079 }
            goto L_0x0080
        L_0x0079:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L_0x004d
        L_0x0080:
            if (r6 != 0) goto L_0x0083
            goto L_0x008d
        L_0x0083:
            X.q r5 = new X.q
            X.p r0 = new X.p
            r0.<init>(r13, r6)
            r5.<init>(r0)
        L_0x008d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2051g2.h(android.content.Context):X.q");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.ref.WeakReference} */
    /* JADX WARNING: type inference failed for: r1v5, types: [N.G, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean i(android.view.View r3, android.view.KeyEvent r4) {
        /*
            java.lang.reflect.Field r0 = N.H.f3262a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L_0x000a
            goto L_0x009d
        L_0x000a:
            java.util.ArrayList r0 = N.G.f3258d
            r0 = 2131231667(0x7f0803b3, float:1.8079421E38)
            java.lang.Object r1 = r3.getTag(r0)
            N.G r1 = (N.G) r1
            r2 = 0
            if (r1 != 0) goto L_0x0026
            N.G r1 = new N.G
            r1.<init>()
            r1.f3259a = r2
            r1.f3260b = r2
            r1.f3261c = r2
            r3.setTag(r0, r1)
        L_0x0026:
            java.lang.ref.WeakReference r3 = r1.f3261c
            if (r3 == 0) goto L_0x0031
            java.lang.Object r3 = r3.get()
            if (r3 != r4) goto L_0x0031
            goto L_0x009d
        L_0x0031:
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r4)
            r1.f3261c = r3
            android.util.SparseArray r3 = r1.f3260b
            if (r3 != 0) goto L_0x0043
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            r1.f3260b = r3
        L_0x0043:
            android.util.SparseArray r3 = r1.f3260b
            int r0 = r4.getAction()
            r1 = 1
            if (r0 != r1) goto L_0x005f
            int r0 = r4.getKeyCode()
            int r0 = r3.indexOfKey(r0)
            if (r0 < 0) goto L_0x005f
            java.lang.Object r2 = r3.valueAt(r0)
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            r3.removeAt(r0)
        L_0x005f:
            if (r2 != 0) goto L_0x006c
            int r4 = r4.getKeyCode()
            java.lang.Object r3 = r3.get(r4)
            r2 = r3
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
        L_0x006c:
            if (r2 == 0) goto L_0x009d
            java.lang.Object r3 = r2.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L_0x009c
            boolean r4 = r3.isAttachedToWindow()
            if (r4 == 0) goto L_0x009c
            r4 = 2131231668(0x7f0803b4, float:1.8079424E38)
            java.lang.Object r3 = r3.getTag(r4)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto L_0x009c
            int r4 = r3.size()
            int r4 = r4 - r1
            if (r4 >= 0) goto L_0x008f
            goto L_0x009c
        L_0x008f:
            java.lang.Object r3 = r3.get(r4)
            r3.getClass()
            java.lang.ClassCastException r3 = new java.lang.ClassCastException
            r3.<init>()
            throw r3
        L_0x009c:
            return r1
        L_0x009d:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2051g2.i(android.view.View, android.view.KeyEvent):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001b, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        com.google.android.gms.internal.measurement.M1.d(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void j(D0.a r1, java.lang.String r2) {
        /*
            java.lang.String r0 = "<this>"
            n5.h.e(r0, r1)
            java.lang.String r0 = "sql"
            n5.h.e(r0, r2)
            D0.c r1 = r1.V(r2)
            r1.O()     // Catch:{ all -> 0x0015 }
            r1.close()
            return
        L_0x0015:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0017 }
        L_0x0017:
            r0 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2051g2.j(D0.a, java.lang.String):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0088 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Class k(t5.C2667b r2) {
        /*
            java.lang.String r0 = "<this>"
            n5.h.e(r0, r2)
            n5.c r2 = (n5.C2496c) r2
            java.lang.Class r2 = r2.a()
            boolean r0 = r2.isPrimitive()
            if (r0 != 0) goto L_0x0013
            goto L_0x0088
        L_0x0013:
            java.lang.String r0 = r2.getName()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1325958191: goto L_0x0080;
                case 104431: goto L_0x0074;
                case 3039496: goto L_0x0068;
                case 3052374: goto L_0x005c;
                case 3327612: goto L_0x0050;
                case 3625364: goto L_0x0044;
                case 64711720: goto L_0x0038;
                case 97526364: goto L_0x002c;
                case 109413500: goto L_0x0020;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x0088
        L_0x0020:
            java.lang.String r1 = "short"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0029
            goto L_0x0088
        L_0x0029:
            java.lang.Class<java.lang.Short> r2 = java.lang.Short.class
            return r2
        L_0x002c:
            java.lang.String r1 = "float"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0035
            goto L_0x0088
        L_0x0035:
            java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
            return r2
        L_0x0038:
            java.lang.String r1 = "boolean"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0041
            goto L_0x0088
        L_0x0041:
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            return r2
        L_0x0044:
            java.lang.String r1 = "void"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x004d
            goto L_0x0088
        L_0x004d:
            java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
            return r2
        L_0x0050:
            java.lang.String r1 = "long"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0059
            goto L_0x0088
        L_0x0059:
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            return r2
        L_0x005c:
            java.lang.String r1 = "char"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0065
            goto L_0x0088
        L_0x0065:
            java.lang.Class<java.lang.Character> r2 = java.lang.Character.class
            return r2
        L_0x0068:
            java.lang.String r1 = "byte"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0071
            goto L_0x0088
        L_0x0071:
            java.lang.Class<java.lang.Byte> r2 = java.lang.Byte.class
            return r2
        L_0x0074:
            java.lang.String r1 = "int"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x007d
            goto L_0x0088
        L_0x007d:
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            return r2
        L_0x0080:
            java.lang.String r1 = "double"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0089
        L_0x0088:
            return r2
        L_0x0089:
            java.lang.Class<java.lang.Double> r2 = java.lang.Double.class
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2051g2.k(t5.b):java.lang.Class");
    }

    public static z0 l(H0 h02) {
        return h02.L().y("__local_write_time__").O();
    }

    public static H0 m(H0 h02) {
        H0 x6 = h02.L().x("__previous_value__");
        if (p(x6)) {
            return m(x6);
        }
        return x6;
    }

    public static boolean o(byte b6) {
        if (b6 > -65) {
            return true;
        }
        return false;
    }

    public static boolean p(H0 h02) {
        H0 h03;
        if (h02 == null) {
            h03 = null;
        } else {
            h03 = h02.L().x("__type__");
        }
        if (h03 == null || !"server_timestamp".equals(h03.N())) {
            return false;
        }
        return true;
    }

    public static n q(String... strArr) {
        if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i6 = 0;
            int i7 = 0;
            while (i7 < length) {
                String str = strArr2[i7];
                if (str != null) {
                    strArr2[i7] = e.j0(str).toString();
                    i7++;
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            int w6 = m.w(0, strArr2.length - 1, 2);
            if (w6 >= 0) {
                while (true) {
                    String str2 = strArr2[i6];
                    String str3 = strArr2[i6 + 1];
                    c(str2);
                    d(str3, str2);
                    if (i6 == w6) {
                        break;
                    }
                    i6 += 2;
                }
            }
            return new n(strArr2);
        }
        throw new IllegalArgumentException("Expected alternating header names and values");
    }

    public static final void r(Object[] objArr, int i6, int i7) {
        h.e("<this>", objArr);
        while (i6 < i7) {
            objArr[i6] = null;
            i6++;
        }
    }

    public static final void u(int i6, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i6);
        if (str != null) {
            sb.append(", message: ".concat(str));
        }
        throw new SQLException(sb.toString());
    }

    public static int v(int i6) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        int i7 = 0;
        while (i7 < 6) {
            int i8 = iArr[i7];
            int i9 = i8 - 1;
            if (i8 == 0) {
                throw null;
            } else if (i9 == i6) {
                return i8;
            } else {
                i7++;
            }
        }
        return 1;
    }

    public static Bundle w(JSONObject jSONObject) {
        String str;
        Bundle bundle;
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> keys = jSONObject.keys();
        Bundle bundle2 = new Bundle();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt != null) {
                if (opt instanceof Boolean) {
                    bundle2.putBoolean(next, ((Boolean) opt).booleanValue());
                } else if (opt instanceof Double) {
                    bundle2.putDouble(next, ((Double) opt).doubleValue());
                } else if (opt instanceof Integer) {
                    bundle2.putInt(next, ((Integer) opt).intValue());
                } else if (opt instanceof Long) {
                    bundle2.putLong(next, ((Long) opt).longValue());
                } else if (opt instanceof String) {
                    bundle2.putString(next, (String) opt);
                } else if (opt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) opt;
                    if (jSONArray.length() != 0) {
                        int length = jSONArray.length();
                        int i6 = 0;
                        Object obj = null;
                        int i7 = 0;
                        while (obj == null && i7 < length) {
                            if (!jSONArray.isNull(i7)) {
                                obj = jSONArray.opt(i7);
                            } else {
                                obj = null;
                            }
                            i7++;
                        }
                        if (obj == null) {
                            j.i("Expected JSONArray with at least 1 non-null element for key:".concat(String.valueOf(next)));
                        } else if (obj instanceof JSONObject) {
                            Bundle[] bundleArr = new Bundle[length];
                            while (i6 < length) {
                                if (!jSONArray.isNull(i6)) {
                                    bundle = w(jSONArray.optJSONObject(i6));
                                } else {
                                    bundle = null;
                                }
                                bundleArr[i6] = bundle;
                                i6++;
                            }
                            bundle2.putParcelableArray(next, bundleArr);
                        } else if (obj instanceof Number) {
                            double[] dArr = new double[jSONArray.length()];
                            while (i6 < length) {
                                dArr[i6] = jSONArray.optDouble(i6);
                                i6++;
                            }
                            bundle2.putDoubleArray(next, dArr);
                        } else if (obj instanceof CharSequence) {
                            String[] strArr = new String[length];
                            while (i6 < length) {
                                if (!jSONArray.isNull(i6)) {
                                    str = jSONArray.optString(i6);
                                } else {
                                    str = null;
                                }
                                strArr[i6] = str;
                                i6++;
                            }
                            bundle2.putStringArray(next, strArr);
                        } else if (obj instanceof Boolean) {
                            boolean[] zArr = new boolean[length];
                            while (i6 < length) {
                                zArr[i6] = jSONArray.optBoolean(i6);
                                i6++;
                            }
                            bundle2.putBooleanArray(next, zArr);
                        } else {
                            j.i("JSONArray with unsupported type " + obj.getClass().getCanonicalName() + " for key:" + next);
                        }
                    }
                } else if (opt instanceof JSONObject) {
                    bundle2.putBundle(next, w((JSONObject) opt));
                } else {
                    j.i("Unsupported type for key:".concat(String.valueOf(next)));
                }
            }
        }
        return bundle2;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0085 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.C2031c2 x() {
        /*
            java.lang.Class<com.google.android.gms.internal.measurement.g2> r0 = com.google.android.gms.internal.measurement.C2051g2.class
            java.lang.ClassLoader r1 = r0.getClassLoader()
            java.lang.Class<com.google.android.gms.internal.measurement.c2> r2 = com.google.android.gms.internal.measurement.C2031c2.class
            boolean r3 = r2.equals(r2)
            if (r3 != 0) goto L_0x004c
            java.lang.Package r3 = r2.getPackage()
            java.lang.Package r0 = r0.getPackage()
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0026
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r2.getName()
            r0.<init>(r1)
            throw r0
        L_0x0026:
            java.lang.Package r0 = r2.getPackage()
            java.lang.String r0 = r0.getName()
            java.lang.String r3 = r2.getSimpleName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r0 = ".BlazeGenerated"
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = "Loader"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            goto L_0x004e
        L_0x004c:
            java.lang.String r0 = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader"
        L_0x004e:
            r3 = 0
            r4 = 1
            r5 = 0
            java.lang.Class r0 = java.lang.Class.forName(r0, r4, r1)     // Catch:{ ClassNotFoundException -> 0x0085 }
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            A.d.o(r0)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            throw r5
        L_0x0065:
            r0 = move-exception
            goto L_0x006d
        L_0x0067:
            r0 = move-exception
            goto L_0x0073
        L_0x0069:
            r0 = move-exception
            goto L_0x0079
        L_0x006b:
            r0 = move-exception
            goto L_0x007f
        L_0x006d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0073:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0079:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x007f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0085:
            com.google.android.gms.internal.measurement.g2[] r0 = new com.google.android.gms.internal.measurement.C2051g2[r3]     // Catch:{ all -> 0x0109 }
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch:{ all -> 0x0109 }
            java.util.Iterator r1 = r0.iterator()     // Catch:{ all -> 0x0109 }
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0094:
            boolean r0 = r1.hasNext()
            if (r0 != 0) goto L_0x00da
            int r0 = r6.size()
            if (r0 != r4) goto L_0x00a7
            java.lang.Object r0 = r6.get(r3)
            com.google.android.gms.internal.measurement.c2 r0 = (com.google.android.gms.internal.measurement.C2031c2) r0
            return r0
        L_0x00a7:
            int r0 = r6.size()
            if (r0 != 0) goto L_0x00ae
            return r5
        L_0x00ae:
            java.lang.String r0 = "combine"
            java.lang.Class<java.util.Collection> r1 = java.util.Collection.class
            java.lang.Class[] r1 = new java.lang.Class[]{r1}     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            java.lang.reflect.Method r0 = r2.getMethod(r0, r1)     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            java.lang.Object[] r1 = new java.lang.Object[]{r6}     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            java.lang.Object r0 = r0.invoke(r5, r1)     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            com.google.android.gms.internal.measurement.c2 r0 = (com.google.android.gms.internal.measurement.C2031c2) r0     // Catch:{ NoSuchMethodException -> 0x00d3, IllegalAccessException -> 0x00cc, InvocationTargetException -> 0x00c5 }
            return r0
        L_0x00c5:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00cc:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00d3:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00da:
            java.lang.Object r0 = r1.next()     // Catch:{ ServiceConfigurationError -> 0x00e9 }
            if (r0 != 0) goto L_0x00e1
            throw r5
        L_0x00e1:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException     // Catch:{ ServiceConfigurationError -> 0x00e9 }
            r0.<init>()     // Catch:{ ServiceConfigurationError -> 0x00e9 }
            throw r0     // Catch:{ ServiceConfigurationError -> 0x00e9 }
        L_0x00e7:
            r12 = r0
            goto L_0x00eb
        L_0x00e9:
            r0 = move-exception
            goto L_0x00e7
        L_0x00eb:
            java.lang.Class<com.google.android.gms.internal.measurement.b2> r0 = com.google.android.gms.internal.measurement.C2026b2.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r7 = java.util.logging.Logger.getLogger(r0)
            java.util.logging.Level r8 = java.util.logging.Level.SEVERE
            java.lang.String r0 = r2.getSimpleName()
            java.lang.String r9 = "Unable to load "
            java.lang.String r11 = r9.concat(r0)
            java.lang.String r9 = "com.google.protobuf.GeneratedExtensionRegistryLoader"
            java.lang.String r10 = "load"
            r7.logp(r8, r9, r10, r11, r12)
            goto L_0x0094
        L_0x0109:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2051g2.x():com.google.android.gms.internal.measurement.c2");
    }

    public static List y(JSONArray jSONArray, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (jSONArray != null) {
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                arrayList.add(jSONArray.getString(i6));
            }
        }
        return arrayList;
    }

    public static ArrayList z(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(jsonReader.nextString());
        }
        jsonReader.endArray();
        return arrayList;
    }

    public float n(View view) {
        if (f18441c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f18441c = false;
            }
        }
        return view.getAlpha();
    }

    public void s(View view, float f6) {
        if (f18441c) {
            try {
                view.setTransitionAlpha(f6);
                return;
            } catch (NoSuchMethodError unused) {
                f18441c = false;
            }
        }
        view.setAlpha(f6);
    }

    public void t(View view, int i6) {
        if (!f18440b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f18439a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f18440b = true;
        }
        Field field = f18439a;
        if (field != null) {
            try {
                f18439a.setInt(view, i6 | (field.getInt(view) & -13));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
