package io.flutter.plugins.firebase.firestore;

import A.d;
import N3.A;
import N3.C;
import N3.C0235h;
import N3.C0238k;
import N3.C0243p;
import N3.C0244q;
import N3.C0247u;
import N3.C0248v;
import N3.C0249w;
import N3.C0251y;
import N3.K;
import N3.M;
import N3.T;
import N3.b0;
import N3.c0;
import N3.e0;
import N3.h0;
import N3.m0;
import N3.r;
import Q3.C0366d;
import Q3.C0372j;
import Q3.D;
import T3.h;
import T3.m;
import Y0.P;
import android.util.Log;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.C2201l;
import f3.C2274g;
import f3.n;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import v.C2717e;

class FlutterFirebaseFirestoreMessageCodec extends StandardMessageCodec {
    private static final byte DATA_TYPE_ARRAY_REMOVE = -71;
    private static final byte DATA_TYPE_ARRAY_UNION = -72;
    private static final byte DATA_TYPE_BLOB = -73;
    private static final byte DATA_TYPE_DATE_TIME = -76;
    private static final byte DATA_TYPE_DELETE = -70;
    private static final byte DATA_TYPE_DOCUMENT_ID = -65;
    private static final byte DATA_TYPE_DOCUMENT_REFERENCE = -74;
    private static final byte DATA_TYPE_FIELD_PATH = -64;
    private static final byte DATA_TYPE_FIRESTORE_INSTANCE = -60;
    private static final byte DATA_TYPE_FIRESTORE_QUERY = -59;
    private static final byte DATA_TYPE_FIRESTORE_SETTINGS = -58;
    private static final byte DATA_TYPE_GEO_POINT = -75;
    private static final byte DATA_TYPE_INCREMENT_DOUBLE = -67;
    private static final byte DATA_TYPE_INCREMENT_INTEGER = -66;
    private static final byte DATA_TYPE_INFINITY = -62;
    private static final byte DATA_TYPE_NAN = -63;
    private static final byte DATA_TYPE_NEGATIVE_INFINITY = -61;
    private static final byte DATA_TYPE_SERVER_TIMESTAMP = -69;
    private static final byte DATA_TYPE_TIMESTAMP = -68;
    private static final byte DATA_TYPE_VECTOR_VALUE = -57;
    public static final FlutterFirebaseFirestoreMessageCodec INSTANCE = new FlutterFirebaseFirestoreMessageCodec();

    /* renamed from: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreMessageCodec$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$DocumentChange$Type;
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$LoadBundleTaskProgress$TaskState;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|5|6|7|(2:9|10)|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0026 */
        static {
            /*
                r0 = 3
                int[] r1 = v.C2717e.e(r0)
                int r1 = r1.length
                int[] r1 = new int[r1]
                $SwitchMap$com$google$firebase$firestore$LoadBundleTaskProgress$TaskState = r1
                r2 = 1
                r1[r2] = r2     // Catch:{ NoSuchFieldError -> 0x000d }
            L_0x000d:
                r1 = 2
                int[] r3 = $SwitchMap$com$google$firebase$firestore$LoadBundleTaskProgress$TaskState     // Catch:{ NoSuchFieldError -> 0x0012 }
                r3[r1] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r3 = 0
                int[] r4 = $SwitchMap$com$google$firebase$firestore$LoadBundleTaskProgress$TaskState     // Catch:{ NoSuchFieldError -> 0x0017 }
                r4[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0017 }
            L_0x0017:
                N3.j[] r4 = N3.C0237j.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                $SwitchMap$com$google$firebase$firestore$DocumentChange$Type = r4
                r4[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                int[] r3 = $SwitchMap$com$google$firebase$firestore$DocumentChange$Type     // Catch:{ NoSuchFieldError -> 0x0026 }
                r3[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0026 }
            L_0x0026:
                int[] r2 = $SwitchMap$com$google$firebase$firestore$DocumentChange$Type     // Catch:{ NoSuchFieldError -> 0x002a }
                r2[r1] = r0     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreMessageCodec.AnonymousClass1.<clinit>():void");
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0086, code lost:
        if (r4.equals(">") == false) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private N3.D filterFromJson(java.util.Map<java.lang.String, java.lang.Object> r9) {
        /*
            r8 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            java.lang.String r3 = "fieldPath"
            boolean r4 = r9.containsKey(r3)
            java.lang.String r5 = "Invalid operator"
            java.lang.String r6 = "op"
            if (r4 == 0) goto L_0x00fd
            java.lang.Object r4 = r9.get(r6)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r9.get(r3)
            N3.u r3 = (N3.C0247u) r3
            java.lang.String r6 = "value"
            java.lang.Object r9 = r9.get(r6)
            r4.getClass()
            r6 = -1
            int r7 = r4.hashCode()
            switch(r7) {
                case -1039747489: goto L_0x0094;
                case 60: goto L_0x0089;
                case 62: goto L_0x0080;
                case 1084: goto L_0x0075;
                case 1921: goto L_0x006a;
                case 1952: goto L_0x005f;
                case 1983: goto L_0x0054;
                case 3365: goto L_0x0049;
                case 135338771: goto L_0x003c;
                case 355289138: goto L_0x002f;
                default: goto L_0x002c;
            }
        L_0x002c:
            r0 = r6
            goto L_0x009e
        L_0x002f:
            java.lang.String r0 = "array-contains-any"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0038
            goto L_0x002c
        L_0x0038:
            r0 = 9
            goto L_0x009e
        L_0x003c:
            java.lang.String r0 = "array-contains"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0045
            goto L_0x002c
        L_0x0045:
            r0 = 8
            goto L_0x009e
        L_0x0049:
            java.lang.String r0 = "in"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0052
            goto L_0x002c
        L_0x0052:
            r0 = 7
            goto L_0x009e
        L_0x0054:
            java.lang.String r0 = ">="
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x005d
            goto L_0x002c
        L_0x005d:
            r0 = 6
            goto L_0x009e
        L_0x005f:
            java.lang.String r0 = "=="
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0068
            goto L_0x002c
        L_0x0068:
            r0 = 5
            goto L_0x009e
        L_0x006a:
            java.lang.String r0 = "<="
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0073
            goto L_0x002c
        L_0x0073:
            r0 = 4
            goto L_0x009e
        L_0x0075:
            java.lang.String r0 = "!="
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x007e
            goto L_0x002c
        L_0x007e:
            r0 = 3
            goto L_0x009e
        L_0x0080:
            java.lang.String r1 = ">"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L_0x009e
            goto L_0x002c
        L_0x0089:
            java.lang.String r0 = "<"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0092
            goto L_0x002c
        L_0x0092:
            r0 = r1
            goto L_0x009e
        L_0x0094:
            java.lang.String r0 = "not-in"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x009d
            goto L_0x002c
        L_0x009d:
            r0 = r2
        L_0x009e:
            switch(r0) {
                case 0: goto L_0x00f3;
                case 1: goto L_0x00eb;
                case 2: goto L_0x00e3;
                case 3: goto L_0x00db;
                case 4: goto L_0x00d3;
                case 5: goto L_0x00cb;
                case 6: goto L_0x00c3;
                case 7: goto L_0x00b9;
                case 8: goto L_0x00b1;
                case 9: goto L_0x00a7;
                default: goto L_0x00a1;
            }
        L_0x00a1:
            java.lang.Error r9 = new java.lang.Error
            r9.<init>(r5)
            throw r9
        L_0x00a7:
            java.util.List r9 = (java.util.List) r9
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.ARRAY_CONTAINS_ANY
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00b1:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.ARRAY_CONTAINS
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00b9:
            java.util.List r9 = (java.util.List) r9
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.IN
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00c3:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.GREATER_THAN_OR_EQUAL
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00cb:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.EQUAL
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00d3:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.LESS_THAN_OR_EQUAL
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00db:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.NOT_EQUAL
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00e3:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.GREATER_THAN
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00eb:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.LESS_THAN
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00f3:
            java.util.List r9 = (java.util.List) r9
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.NOT_IN
            r0.<init>(r3, r1, r9)
            return r0
        L_0x00fd:
            java.lang.Object r3 = r9.get(r6)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "queries"
            java.lang.Object r9 = r9.get(r4)
            java.util.List r9 = (java.util.List) r9
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r9 = r9.iterator()
        L_0x0114:
            boolean r6 = r9.hasNext()
            if (r6 == 0) goto L_0x0128
            java.lang.Object r6 = r9.next()
            java.util.Map r6 = (java.util.Map) r6
            N3.D r6 = r8.filterFromJson(r6)
            r4.add(r6)
            goto L_0x0114
        L_0x0128:
            java.lang.String r9 = "OR"
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L_0x0142
            N3.D[] r9 = new N3.D[r2]
            java.lang.Object[] r9 = r4.toArray(r9)
            N3.D[] r9 = (N3.D[]) r9
            N3.B r1 = new N3.B
            java.util.List r9 = java.util.Arrays.asList(r9)
            r1.<init>(r0, r9)
            return r1
        L_0x0142:
            java.lang.String r9 = "AND"
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L_0x015c
            N3.D[] r9 = new N3.D[r2]
            java.lang.Object[] r9 = r4.toArray(r9)
            N3.D[] r9 = (N3.D[]) r9
            N3.B r0 = new N3.B
            java.util.List r9 = java.util.Arrays.asList(r9)
            r0.<init>(r1, r9)
            return r0
        L_0x015c:
            java.lang.Error r9 = new java.lang.Error
            r9.<init>(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreMessageCodec.filterFromJson(java.util.Map):N3.D");
    }

    private FirebaseFirestore readFirestoreInstance(ByteBuffer byteBuffer) {
        String str = (String) readValue(byteBuffer);
        String str2 = (String) readValue(byteBuffer);
        K k5 = (K) readValue(byteBuffer);
        synchronized (FlutterFirebaseFirestorePlugin.firestoreInstanceCache) {
            try {
                FirebaseFirestore firestoreInstanceByNameAndDatabaseUrl = FlutterFirebaseFirestorePlugin.getFirestoreInstanceByNameAndDatabaseUrl(str, str2);
                if (firestoreInstanceByNameAndDatabaseUrl != null) {
                    return firestoreInstanceByNameAndDatabaseUrl;
                }
                FirebaseFirestore e4 = FirebaseFirestore.e(C2274g.f(str), str2);
                e4.h(k5);
                FlutterFirebaseFirestorePlugin.setCachedFirebaseFirestoreInstanceForKey(e4, str2);
                return e4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private b0 readFirestoreQuery(ByteBuffer byteBuffer) {
        b0 b0Var;
        int i6;
        try {
            Map map = (Map) readValue(byteBuffer);
            Object obj = map.get("firestore");
            Objects.requireNonNull(obj);
            FirebaseFirestore firebaseFirestore = (FirebaseFirestore) obj;
            Object obj2 = map.get("path");
            Objects.requireNonNull(obj2);
            String str = (String) obj2;
            boolean booleanValue = ((Boolean) map.get("isCollectionGroup")).booleanValue();
            Map map2 = (Map) map.get(Constants.PARAMETERS);
            if (booleanValue) {
                b0Var = firebaseFirestore.c(str);
            } else {
                b0Var = firebaseFirestore.b(str);
            }
            if (map2 == null) {
                return b0Var;
            }
            if (map2.containsKey("filters")) {
                try {
                    Object obj3 = map2.get("filters");
                    Objects.requireNonNull(obj3);
                    b0Var = b0Var.j(filterFromJson((Map) obj3));
                } catch (Exception e4) {
                    e = e4;
                    Log.e("FLTFirestoreMsgCodec", "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e);
                    return null;
                }
            }
            Object obj4 = map2.get("where");
            Objects.requireNonNull(obj4);
            for (List list : (List) obj4) {
                C0247u uVar = (C0247u) list.get(0);
                String str2 = (String) list.get(1);
                Object obj5 = list.get(2);
                if ("==".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.EQUAL, obj5));
                } else if ("!=".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.NOT_EQUAL, obj5));
                } else if ("<".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.LESS_THAN, obj5));
                } else if ("<=".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.LESS_THAN_OR_EQUAL, obj5));
                } else if (">".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.GREATER_THAN, obj5));
                } else if (">=".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.GREATER_THAN_OR_EQUAL, obj5));
                } else if ("array-contains".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.ARRAY_CONTAINS, obj5));
                } else if ("array-contains-any".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.ARRAY_CONTAINS_ANY, (List) obj5));
                } else if ("in".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.IN, (List) obj5));
                } else if ("not-in".equals(str2)) {
                    b0Var.getClass();
                    b0Var = b0Var.j(new C(uVar, C0372j.NOT_IN, (List) obj5));
                } else {
                    Log.w("FLTFirestoreMsgCodec", "An invalid query operator " + str2 + " was received but not handled.");
                }
            }
            Number number = (Number) map2.get("limit");
            if (number != null) {
                b0Var = b0Var.d(number.longValue());
            }
            Number number2 = (Number) map2.get("limitToLast");
            if (number2 != null) {
                b0Var = b0Var.e(number2.longValue());
            }
            List<List> list2 = (List) map2.get("orderBy");
            if (list2 == null) {
                return b0Var;
            }
            for (List list3 : list2) {
                C0247u uVar2 = (C0247u) list3.get(0);
                if (((Boolean) list3.get(1)).booleanValue()) {
                    i6 = 2;
                } else {
                    i6 = 1;
                }
                b0Var = b0Var.f(uVar2, i6);
            }
            List list4 = (List) map2.get("startAt");
            if (list4 != null) {
                Object[] array = list4.toArray();
                Objects.requireNonNull(array);
                C0366d b6 = b0Var.b("startAt", true, array);
                D d6 = b0Var.f3470a;
                int i7 = d6.f5128i;
                C0366d dVar = d6.f5129k;
                m mVar = d6.f5125f;
                String str3 = d6.f5126g;
                List list5 = d6.f5124e;
                List list6 = list5;
                b0Var = new b0(new D(mVar, str3, list6, d6.f5120a, d6.f5127h, i7, b6, dVar), b0Var.f3471b);
            }
            List list7 = (List) map2.get("startAfter");
            if (list7 != null) {
                Object[] array2 = list7.toArray();
                Objects.requireNonNull(array2);
                C0366d b7 = b0Var.b("startAfter", false, array2);
                D d7 = b0Var.f3470a;
                b0Var = new b0(new D(d7.f5125f, d7.f5126g, d7.f5124e, d7.f5120a, d7.f5127h, d7.f5128i, b7, d7.f5129k), b0Var.f3471b);
            }
            List list8 = (List) map2.get("endAt");
            if (list8 != null) {
                Object[] array3 = list8.toArray();
                Objects.requireNonNull(array3);
                C0366d b8 = b0Var.b("endAt", true, array3);
                D d8 = b0Var.f3470a;
                b0Var = new b0(new D(d8.f5125f, d8.f5126g, d8.f5124e, d8.f5120a, d8.f5127h, d8.f5128i, d8.j, b8), b0Var.f3471b);
            }
            List list9 = (List) map2.get("endBefore");
            if (list9 == null) {
                return b0Var;
            }
            Object[] array4 = list9.toArray();
            Objects.requireNonNull(array4);
            C0366d b9 = b0Var.b("endBefore", false, array4);
            D d9 = b0Var.f3470a;
            return new b0(new D(d9.f5125f, d9.f5126g, d9.f5124e, d9.f5120a, d9.f5127h, d9.f5128i, d9.j, b9), b0Var.f3471b);
        } catch (Exception e6) {
            e = e6;
            Log.e("FLTFirestoreMsgCodec", "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e);
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.Long} */
    /* JADX WARNING: type inference failed for: r2v5, types: [N3.U, N3.V, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private N3.K readFirestoreSettings(java.nio.ByteBuffer r8) {
        /*
            r7 = this;
            java.lang.Object r8 = r7.readValue(r8)
            java.util.Map r8 = (java.util.Map) r8
            B2.h0 r0 = new B2.h0
            r0.<init>()
            java.lang.String r1 = "persistenceEnabled"
            java.lang.Object r2 = r8.get(r1)
            if (r2 == 0) goto L_0x0074
            java.lang.Object r1 = r8.get(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0064
            java.lang.String r1 = "cacheSizeBytes"
            java.lang.Object r2 = r8.get(r1)
            r3 = 104857600(0x6400000, double:5.1806538E-316)
            if (r2 == 0) goto L_0x005b
            java.lang.Long r2 = java.lang.Long.valueOf(r3)
            java.lang.Object r1 = r8.get(r1)
            boolean r3 = r1 instanceof java.lang.Long
            if (r3 == 0) goto L_0x003c
            r2 = r1
            java.lang.Long r2 = (java.lang.Long) r2
            goto L_0x004b
        L_0x003c:
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L_0x004b
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            long r1 = (long) r1
            java.lang.Long r2 = java.lang.Long.valueOf(r1)
        L_0x004b:
            long r3 = r2.longValue()
            r5 = -1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0057
            r3 = r5
            goto L_0x005b
        L_0x0057:
            long r3 = r2.longValue()
        L_0x005b:
            N3.Y r1 = new N3.Y
            r1.<init>(r3)
            r0.b(r1)
            goto L_0x0074
        L_0x0064:
            N3.W r1 = new N3.W
            r2 = 0
            r1.<init>(r2)
            N3.V r2 = new N3.V
            r2.<init>()
            r2.f3438a = r1
            r0.b(r2)
        L_0x0074:
            java.lang.String r1 = "host"
            java.lang.Object r2 = r8.get(r1)
            if (r2 == 0) goto L_0x009e
            java.lang.Object r1 = r8.get(r1)
            java.util.Objects.requireNonNull(r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.f1118a = r1
            java.lang.String r1 = "sslEnabled"
            java.lang.Object r2 = r8.get(r1)
            if (r2 == 0) goto L_0x009e
            java.lang.Object r8 = r8.get(r1)
            java.util.Objects.requireNonNull(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r0.f1119b = r8
        L_0x009e:
            N3.K r8 = r0.a()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreMessageCodec.readFirestoreSettings(java.nio.ByteBuffer):N3.K");
    }

    private Object[] toArray(Object obj) {
        if (obj instanceof List) {
            return ((List) obj).toArray();
        }
        if (obj == null) {
            return new ArrayList().toArray();
        }
        throw new IllegalArgumentException(d.k("java.util.List was expected, unable to convert '", obj.getClass().getCanonicalName(), "' to an object array"));
    }

    private void writeDocumentChange(ByteArrayOutputStream byteArrayOutputStream, C0238k kVar) {
        String str;
        HashMap hashMap = new HashMap();
        int ordinal = kVar.f3505a.ordinal();
        if (ordinal == 0) {
            str = "DocumentChangeType.added";
        } else if (ordinal == 1) {
            str = "DocumentChangeType.modified";
        } else if (ordinal != 2) {
            str = null;
        } else {
            str = "DocumentChangeType.removed";
        }
        hashMap.put("type", str);
        c0 c0Var = kVar.f3506b;
        hashMap.put("data", c0Var.b());
        h hVar = c0Var.f3532b;
        hVar.getClass();
        hashMap.put("path", hVar.f5905r.c());
        hashMap.put("oldIndex", Integer.valueOf(kVar.f3507c));
        hashMap.put("newIndex", Integer.valueOf(kVar.f3508d));
        hashMap.put("metadata", c0Var.f3534d);
        writeValue(byteArrayOutputStream, hashMap);
    }

    private void writeDocumentSnapshot(ByteArrayOutputStream byteArrayOutputStream, r rVar) {
        boolean z3;
        HashMap hashMap = new HashMap();
        h hVar = rVar.f3532b;
        hVar.getClass();
        hashMap.put("path", hVar.f5905r.c());
        if (rVar.f3533c != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            C0244q qVar = FlutterFirebaseFirestorePlugin.serverTimestampBehaviorHashMap.get(Integer.valueOf(rVar.hashCode()));
            if (qVar != null) {
                hashMap.put("data", rVar.a(qVar));
            } else {
                hashMap.put("data", rVar.b());
            }
        } else {
            hashMap.put("data", (Object) null);
        }
        hashMap.put("metadata", rVar.f3534d);
        FlutterFirebaseFirestorePlugin.serverTimestampBehaviorHashMap.remove(Integer.valueOf(rVar.hashCode()));
        writeValue(byteArrayOutputStream, hashMap);
    }

    private void writeLoadBundleTaskProgress(ByteArrayOutputStream byteArrayOutputStream, T t4) {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("bytesLoaded", Long.valueOf(t4.f3434c));
        hashMap.put("documentsLoaded", Integer.valueOf(t4.f3432a));
        hashMap.put("totalBytes", Long.valueOf(t4.f3435d));
        hashMap.put("totalDocuments", Integer.valueOf(t4.f3433b));
        int d6 = C2717e.d(t4.f3436e);
        if (d6 != 0) {
            str = "running";
            if (d6 != 1 && d6 == 2) {
                str = "success";
            }
        } else {
            str = "error";
        }
        hashMap.put("taskState", str);
        writeValue(byteArrayOutputStream, hashMap);
    }

    private void writeQuerySnapshot(ByteArrayOutputStream byteArrayOutputStream, e0 e0Var) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C0244q qVar = FlutterFirebaseFirestorePlugin.serverTimestampBehaviorHashMap.get(Integer.valueOf(e0Var.hashCode()));
        Iterator it = e0Var.c().iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            h hVar = rVar.f3532b;
            hVar.getClass();
            arrayList.add(hVar.f5905r.c());
            if (qVar != null) {
                arrayList2.add(rVar.a(qVar));
            } else {
                arrayList2.add(rVar.b());
            }
            arrayList3.add(rVar.f3534d);
        }
        hashMap.put("paths", arrayList);
        hashMap.put("documents", arrayList2);
        hashMap.put("metadatas", arrayList3);
        hashMap.put("documentChanges", e0Var.b());
        hashMap.put("metadata", e0Var.f3485w);
        FlutterFirebaseFirestorePlugin.serverTimestampBehaviorHashMap.remove(Integer.valueOf(e0Var.hashCode()));
        writeValue(byteArrayOutputStream, hashMap);
    }

    private void writeSnapshotMetadata(ByteArrayOutputStream byteArrayOutputStream, h0 h0Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("hasPendingWrites", Boolean.valueOf(h0Var.f3495a));
        hashMap.put("isFromCache", Boolean.valueOf(h0Var.f3496b));
        writeValue(byteArrayOutputStream, hashMap);
    }

    public Object readValueOfType(byte b6, ByteBuffer byteBuffer) {
        switch (b6) {
            case -76:
                return new Date(byteBuffer.getLong());
            case -75:
                StandardMessageCodec.readAlignment(byteBuffer, 8);
                return new M(byteBuffer.getDouble(), byteBuffer.getDouble());
            case -74:
                return ((FirebaseFirestore) readValue(byteBuffer)).d((String) readValue(byteBuffer));
            case -73:
                byte[] readBytes = StandardMessageCodec.readBytes(byteBuffer);
                P.d("Provided bytes array must not be null.", readBytes);
                return new C0235h(C2201l.j(readBytes, 0, readBytes.length));
            case -72:
                return new C0249w(Arrays.asList(toArray(readValue(byteBuffer))));
            case -71:
                return new C0248v(Arrays.asList(toArray(readValue(byteBuffer))));
            case -70:
                return A.f3379a;
            case -69:
                return A.f3380b;
            case -68:
                return new n(byteBuffer.getLong(), byteBuffer.getInt());
            case -67:
                return new C0251y(Double.valueOf(((Number) readValue(byteBuffer)).doubleValue()));
            case -66:
                return new C0251y(Long.valueOf((long) ((Number) readValue(byteBuffer)).intValue()));
            case -65:
                return C0247u.f3536c;
            case -64:
                int readSize = StandardMessageCodec.readSize(byteBuffer);
                ArrayList arrayList = new ArrayList(readSize);
                for (int i6 = 0; i6 < readSize; i6++) {
                    arrayList.add(readValue(byteBuffer));
                }
                return C0247u.b((String[]) arrayList.toArray(new String[0]));
            case -63:
                return Double.valueOf(Double.NaN);
            case -62:
                return Double.valueOf(Double.POSITIVE_INFINITY);
            case -61:
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            case -60:
                return readFirestoreInstance(byteBuffer);
            case -59:
                return readFirestoreQuery(byteBuffer);
            case -58:
                return readFirestoreSettings(byteBuffer);
            case -57:
                ArrayList arrayList2 = (ArrayList) readValue(byteBuffer);
                double[] dArr = new double[arrayList2.size()];
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    Double d6 = (Double) arrayList2.get(i7);
                    Objects.requireNonNull(d6, "Null value at index " + i7);
                    dArr[i7] = d6.doubleValue();
                }
                return new m0(dArr);
            default:
                return super.readValueOfType(b6, byteBuffer);
        }
    }

    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        String databaseURL;
        if (obj instanceof Date) {
            byteArrayOutputStream.write(-76);
            StandardMessageCodec.writeLong(byteArrayOutputStream, ((Date) obj).getTime());
        } else if (obj instanceof n) {
            byteArrayOutputStream.write(-68);
            n nVar = (n) obj;
            StandardMessageCodec.writeLong(byteArrayOutputStream, nVar.f19486r);
            StandardMessageCodec.writeInt(byteArrayOutputStream, nVar.f19487s);
        } else if (obj instanceof M) {
            byteArrayOutputStream.write(-75);
            StandardMessageCodec.writeAlignment(byteArrayOutputStream, 8);
            M m6 = (M) obj;
            StandardMessageCodec.writeDouble(byteArrayOutputStream, m6.f3419r);
            StandardMessageCodec.writeDouble(byteArrayOutputStream, m6.f3420s);
        } else if (obj instanceof m0) {
            byteArrayOutputStream.write(-57);
            writeValue(byteArrayOutputStream, (double[]) ((m0) obj).f3515a.clone());
        } else if (obj instanceof C0243p) {
            byteArrayOutputStream.write(-74);
            C0243p pVar = (C0243p) obj;
            FirebaseFirestore firebaseFirestore = pVar.f3525b;
            C2274g gVar = firebaseFirestore.f18788g;
            gVar.a();
            writeValue(byteArrayOutputStream, gVar.f19464b);
            writeValue(byteArrayOutputStream, pVar.d());
            synchronized (FlutterFirebaseFirestorePlugin.firestoreInstanceCache) {
                databaseURL = FlutterFirebaseFirestorePlugin.getCachedFirebaseFirestoreInstanceForKey(firebaseFirestore).getDatabaseURL();
            }
            writeValue(byteArrayOutputStream, databaseURL);
        } else if (obj instanceof r) {
            writeDocumentSnapshot(byteArrayOutputStream, (r) obj);
        } else if (obj instanceof e0) {
            writeQuerySnapshot(byteArrayOutputStream, (e0) obj);
        } else if (obj instanceof C0238k) {
            writeDocumentChange(byteArrayOutputStream, (C0238k) obj);
        } else if (obj instanceof T) {
            writeLoadBundleTaskProgress(byteArrayOutputStream, (T) obj);
        } else if (obj instanceof h0) {
            writeSnapshotMetadata(byteArrayOutputStream, (h0) obj);
        } else if (obj instanceof C0235h) {
            byteArrayOutputStream.write(-73);
            StandardMessageCodec.writeBytes(byteArrayOutputStream, ((C0235h) obj).f3494r.v());
        } else if (obj instanceof Double) {
            Double d6 = (Double) obj;
            if (Double.isNaN(d6.doubleValue())) {
                byteArrayOutputStream.write(-63);
            } else if (d6.equals(Double.valueOf(Double.NEGATIVE_INFINITY))) {
                byteArrayOutputStream.write(-61);
            } else if (d6.equals(Double.valueOf(Double.POSITIVE_INFINITY))) {
                byteArrayOutputStream.write(-62);
            } else {
                super.writeValue(byteArrayOutputStream, obj);
            }
        } else {
            super.writeValue(byteArrayOutputStream, obj);
        }
    }
}
