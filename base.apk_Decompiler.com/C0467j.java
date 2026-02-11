package Y0;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import n5.C2497d;
import n5.h;
import n5.q;
import z0.C2950a;

/* renamed from: Y0.j  reason: case insensitive filesystem */
public final class C0467j {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f6835a;

    public C0467j(int i6) {
        switch (i6) {
            case 1:
                this.f6835a = new LinkedHashMap();
                return;
            default:
                this.f6835a = new LinkedHashMap();
                return;
        }
    }

    public void a(C2950a aVar) {
        h.e("migration", aVar);
        LinkedHashMap linkedHashMap = this.f6835a;
        Integer valueOf = Integer.valueOf(aVar.f23142a);
        Object obj = linkedHashMap.get(valueOf);
        if (obj == null) {
            obj = new TreeMap();
            linkedHashMap.put(valueOf, obj);
        }
        TreeMap treeMap = (TreeMap) obj;
        int i6 = aVar.f23143b;
        if (treeMap.containsKey(Integer.valueOf(i6))) {
            Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i6)) + " with " + aVar);
        }
        treeMap.put(Integer.valueOf(i6), aVar);
    }

    public void b(HashMap hashMap) {
        Object[] objArr;
        h.e("values", hashMap);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            h.e(Constants.KEY, str);
            LinkedHashMap linkedHashMap = this.f6835a;
            if (value == null) {
                value = null;
            } else {
                C2497d a6 = q.a(value.getClass());
                if (!a6.equals(q.a(Boolean.TYPE)) && !a6.equals(q.a(Byte.TYPE)) && !a6.equals(q.a(Integer.TYPE)) && !a6.equals(q.a(Long.TYPE)) && !a6.equals(q.a(Float.TYPE)) && !a6.equals(q.a(Double.TYPE)) && !a6.equals(q.a(String.class)) && !a6.equals(q.a(Boolean[].class)) && !a6.equals(q.a(Byte[].class)) && !a6.equals(q.a(Integer[].class)) && !a6.equals(q.a(Long[].class)) && !a6.equals(q.a(Float[].class)) && !a6.equals(q.a(Double[].class)) && !a6.equals(q.a(String[].class))) {
                    int i6 = 0;
                    if (a6.equals(q.a(boolean[].class))) {
                        boolean[] zArr = (boolean[]) value;
                        String str2 = C0469l.f6838a;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i6 < length) {
                            objArr[i6] = Boolean.valueOf(zArr[i6]);
                            i6++;
                        }
                    } else if (a6.equals(q.a(byte[].class))) {
                        byte[] bArr = (byte[]) value;
                        String str3 = C0469l.f6838a;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i6 < length2) {
                            objArr[i6] = Byte.valueOf(bArr[i6]);
                            i6++;
                        }
                    } else if (a6.equals(q.a(int[].class))) {
                        int[] iArr = (int[]) value;
                        String str4 = C0469l.f6838a;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i6 < length3) {
                            objArr[i6] = Integer.valueOf(iArr[i6]);
                            i6++;
                        }
                    } else if (a6.equals(q.a(long[].class))) {
                        long[] jArr = (long[]) value;
                        String str5 = C0469l.f6838a;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i6 < length4) {
                            objArr[i6] = Long.valueOf(jArr[i6]);
                            i6++;
                        }
                    } else if (a6.equals(q.a(float[].class))) {
                        float[] fArr = (float[]) value;
                        String str6 = C0469l.f6838a;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i6 < length5) {
                            objArr[i6] = Float.valueOf(fArr[i6]);
                            i6++;
                        }
                    } else if (a6.equals(q.a(double[].class))) {
                        double[] dArr = (double[]) value;
                        String str7 = C0469l.f6838a;
                        int length6 = dArr.length;
                        objArr = new Double[length6];
                        while (i6 < length6) {
                            objArr[i6] = Double.valueOf(dArr[i6]);
                            i6++;
                        }
                    } else {
                        throw new IllegalArgumentException("Key " + str + " has invalid type " + a6);
                    }
                    value = objArr;
                }
            }
            linkedHashMap.put(str, value);
        }
    }
}
