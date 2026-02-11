package io.flutter.plugins.firebase.firestore.utils;

import N3.C;
import N3.C0234g;
import N3.C0237j;
import N3.C0238k;
import N3.C0244q;
import N3.C0247u;
import N3.O;
import N3.b0;
import N3.e0;
import N3.h0;
import N3.i0;
import N3.r;
import Q3.C0366d;
import Q3.C0372j;
import Q3.D;
import T3.h;
import android.util.Log;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PigeonParser {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* renamed from: io.flutter.plugins.firebase.firestore.utils.PigeonParser$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$DocumentChange$Type;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateSource;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ListenSource;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$Source;

        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|1|2|3|5|6|7|(2:9|10)|11|13|14|15|16|17|19|20|21|23|24|25|26|27|28|29|31|32|33|34|35|36|38) */
        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|19|20|21|23|24|25|26|27|28|29|31|32|33|34|35|36|38) */
        /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0079 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0083 */
        static {
            /*
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$AggregateSource[] r0 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.AggregateSource.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateSource = r0
                r1 = 1
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$AggregateSource r2 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.AggregateSource.SERVER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$ListenSource[] r0 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.ListenSource.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ListenSource = r0
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$ListenSource r2 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.ListenSource.DEFAULT_SOURCE     // Catch:{ NoSuchFieldError -> 0x0023 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0023 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0023 }
            L_0x0023:
                r0 = 2
                int[] r2 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ListenSource     // Catch:{ NoSuchFieldError -> 0x002e }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$ListenSource r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.ListenSource.CACHE     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                N3.j[] r2 = N3.C0237j.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                $SwitchMap$com$google$firebase$firestore$DocumentChange$Type = r2
                r3 = 0
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x003a }
            L_0x003a:
                int[] r2 = $SwitchMap$com$google$firebase$firestore$DocumentChange$Type     // Catch:{ NoSuchFieldError -> 0x003e }
                r2[r1] = r0     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r2 = 3
                int[] r3 = $SwitchMap$com$google$firebase$firestore$DocumentChange$Type     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r0] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior[] r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior = r3
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.NONE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r3 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior     // Catch:{ NoSuchFieldError -> 0x005e }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.ESTIMATE     // Catch:{ NoSuchFieldError -> 0x005e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                int[] r3 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior     // Catch:{ NoSuchFieldError -> 0x0068 }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.PREVIOUS     // Catch:{ NoSuchFieldError -> 0x0068 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0068 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0068 }
            L_0x0068:
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$Source[] r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Source.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$Source = r3
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$Source r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Source.CACHE     // Catch:{ NoSuchFieldError -> 0x0079 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0079 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0079 }
            L_0x0079:
                int[] r1 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$Source     // Catch:{ NoSuchFieldError -> 0x0083 }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$Source r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Source.SERVER_AND_CACHE     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                int[] r0 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$Source     // Catch:{ NoSuchFieldError -> 0x008d }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$Source r1 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Source.SERVER     // Catch:{ NoSuchFieldError -> 0x008d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008d }
            L_0x008d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.utils.PigeonParser.AnonymousClass1.<clinit>():void");
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0086, code lost:
        if (r4.equals(">") == false) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static N3.D filterFromJson(java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            r0 = 2
            r1 = 1
            r2 = 0
            java.lang.String r3 = "fieldPath"
            boolean r4 = r8.containsKey(r3)
            java.lang.String r5 = "Invalid operator"
            java.lang.String r6 = "op"
            if (r4 == 0) goto L_0x00fd
            java.lang.Object r4 = r8.get(r6)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r8.get(r3)
            N3.u r3 = (N3.C0247u) r3
            java.lang.String r6 = "value"
            java.lang.Object r8 = r8.get(r6)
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
            java.lang.Error r8 = new java.lang.Error
            r8.<init>(r5)
            throw r8
        L_0x00a7:
            java.util.List r8 = (java.util.List) r8
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.ARRAY_CONTAINS_ANY
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00b1:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.ARRAY_CONTAINS
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00b9:
            java.util.List r8 = (java.util.List) r8
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.IN
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00c3:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.GREATER_THAN_OR_EQUAL
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00cb:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.EQUAL
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00d3:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.LESS_THAN_OR_EQUAL
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00db:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.NOT_EQUAL
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00e3:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.GREATER_THAN
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00eb:
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.LESS_THAN
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00f3:
            java.util.List r8 = (java.util.List) r8
            N3.C r0 = new N3.C
            Q3.j r1 = Q3.C0372j.NOT_IN
            r0.<init>(r3, r1, r8)
            return r0
        L_0x00fd:
            java.lang.Object r3 = r8.get(r6)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "queries"
            java.lang.Object r8 = r8.get(r4)
            java.util.List r8 = (java.util.List) r8
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x0114:
            boolean r6 = r8.hasNext()
            if (r6 == 0) goto L_0x0128
            java.lang.Object r6 = r8.next()
            java.util.Map r6 = (java.util.Map) r6
            N3.D r6 = filterFromJson(r6)
            r4.add(r6)
            goto L_0x0114
        L_0x0128:
            java.lang.String r8 = "OR"
            boolean r8 = r3.equals(r8)
            if (r8 == 0) goto L_0x0142
            N3.D[] r8 = new N3.D[r2]
            java.lang.Object[] r8 = r4.toArray(r8)
            N3.D[] r8 = (N3.D[]) r8
            N3.B r1 = new N3.B
            java.util.List r8 = java.util.Arrays.asList(r8)
            r1.<init>(r0, r8)
            return r1
        L_0x0142:
            java.lang.String r8 = "AND"
            boolean r8 = r3.equals(r8)
            if (r8 == 0) goto L_0x015c
            N3.D[] r8 = new N3.D[r2]
            java.lang.Object[] r8 = r4.toArray(r8)
            N3.D[] r8 = (N3.D[]) r8
            N3.B r0 = new N3.B
            java.util.List r8 = java.util.Arrays.asList(r8)
            r0.<init>(r1, r8)
            return r0
        L_0x015c:
            java.lang.Error r8 = new java.lang.Error
            r8.<init>(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.utils.PigeonParser.filterFromJson(java.util.Map):N3.D");
    }

    public static C0234g parseAggregateSource(GeneratedAndroidFirebaseFirestore.AggregateSource aggregateSource) {
        if (AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateSource[aggregateSource.ordinal()] == 1) {
            return C0234g.f3488r;
        }
        throw new IllegalArgumentException("Unknown AggregateSource value: " + aggregateSource);
    }

    public static List<C0247u> parseFieldPath(List<List<String>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (List<String> array : list) {
            arrayList.add(C0247u.b((String[]) array.toArray(new String[0])));
        }
        return arrayList;
    }

    public static O parseListenSource(GeneratedAndroidFirebaseFirestore.ListenSource listenSource) {
        int i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ListenSource[listenSource.ordinal()];
        if (i6 == 1) {
            return O.f3421r;
        }
        if (i6 == 2) {
            return O.f3422s;
        }
        throw new IllegalArgumentException("Unknown ListenSource value: " + listenSource);
    }

    public static C0244q parsePigeonServerTimestampBehavior(GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior serverTimestampBehavior) {
        int i6;
        C0244q qVar = C0244q.f3526r;
        if (serverTimestampBehavior == null || (i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior[serverTimestampBehavior.ordinal()]) == 1) {
            return qVar;
        }
        if (i6 == 2) {
            return C0244q.f3527s;
        }
        if (i6 == 3) {
            return C0244q.f3528t;
        }
        throw new IllegalArgumentException("Unknown server timestamp behavior: " + serverTimestampBehavior);
    }

    public static i0 parsePigeonSource(GeneratedAndroidFirebaseFirestore.Source source) {
        int i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$Source[source.ordinal()];
        if (i6 == 1) {
            return i0.f3499t;
        }
        if (i6 == 2) {
            return i0.f3497r;
        }
        if (i6 == 3) {
            return i0.f3498s;
        }
        throw new IllegalArgumentException("Unknown source: " + source);
    }

    public static b0 parseQuery(FirebaseFirestore firebaseFirestore, String str, boolean z3, GeneratedAndroidFirebaseFirestore.PigeonQueryParameters pigeonQueryParameters) {
        b0 b0Var;
        int i6;
        if (z3) {
            try {
                b0Var = firebaseFirestore.c(str);
            } catch (Exception e4) {
                Log.e("FLTFirestoreMsgCodec", "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e4);
                return null;
            }
        } else {
            b0Var = firebaseFirestore.b(str);
        }
        if (pigeonQueryParameters == null) {
            return b0Var;
        }
        if (pigeonQueryParameters.getFilters() != null) {
            b0Var = b0Var.j(filterFromJson(pigeonQueryParameters.getFilters()));
        }
        List<List<Object>> where = pigeonQueryParameters.getWhere();
        Objects.requireNonNull(where);
        for (List next : where) {
            C0247u uVar = (C0247u) next.get(0);
            String str2 = (String) next.get(1);
            Object obj = next.get(2);
            if ("==".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.EQUAL, obj));
            } else if ("!=".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.NOT_EQUAL, obj));
            } else if ("<".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.LESS_THAN, obj));
            } else if ("<=".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.LESS_THAN_OR_EQUAL, obj));
            } else if (">".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.GREATER_THAN, obj));
            } else if (">=".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.GREATER_THAN_OR_EQUAL, obj));
            } else if ("array-contains".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.ARRAY_CONTAINS, obj));
            } else if ("array-contains-any".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.ARRAY_CONTAINS_ANY, (List) obj));
            } else if ("in".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.IN, (List) obj));
            } else if ("not-in".equals(str2)) {
                b0Var.getClass();
                b0Var = b0Var.j(new C(uVar, C0372j.NOT_IN, (List) obj));
            } else {
                Log.w("FLTFirestoreMsgCodec", "An invalid query operator " + str2 + " was received but not handled.");
            }
        }
        Long limit = pigeonQueryParameters.getLimit();
        if (limit != null) {
            b0Var = b0Var.d(limit.longValue());
        }
        Long limitToLast = pigeonQueryParameters.getLimitToLast();
        if (limitToLast != null) {
            b0Var = b0Var.e(limitToLast.longValue());
        }
        List<List<Object>> orderBy = pigeonQueryParameters.getOrderBy();
        if (orderBy == null) {
            return b0Var;
        }
        for (List next2 : orderBy) {
            C0247u uVar2 = (C0247u) next2.get(0);
            if (((Boolean) next2.get(1)).booleanValue()) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            b0Var = b0Var.f(uVar2, i6);
        }
        List<Object> startAt = pigeonQueryParameters.getStartAt();
        if (startAt != null) {
            Object[] array = startAt.toArray();
            Objects.requireNonNull(array);
            C0366d b6 = b0Var.b("startAt", true, array);
            D d6 = b0Var.f3470a;
            b0Var = new b0(new D(d6.f5125f, d6.f5126g, d6.f5124e, d6.f5120a, d6.f5127h, d6.f5128i, b6, d6.f5129k), b0Var.f3471b);
        }
        List<Object> startAfter = pigeonQueryParameters.getStartAfter();
        if (startAfter != null) {
            Object[] array2 = startAfter.toArray();
            Objects.requireNonNull(array2);
            C0366d b7 = b0Var.b("startAfter", false, array2);
            D d7 = b0Var.f3470a;
            b0Var = new b0(new D(d7.f5125f, d7.f5126g, d7.f5124e, d7.f5120a, d7.f5127h, d7.f5128i, b7, d7.f5129k), b0Var.f3471b);
        }
        List<Object> endAt = pigeonQueryParameters.getEndAt();
        if (endAt != null) {
            Object[] array3 = endAt.toArray();
            Objects.requireNonNull(array3);
            C0366d b8 = b0Var.b("endAt", true, array3);
            D d8 = b0Var.f3470a;
            b0Var = new b0(new D(d8.f5125f, d8.f5126g, d8.f5124e, d8.f5120a, d8.f5127h, d8.f5128i, d8.j, b8), b0Var.f3471b);
        }
        List<Object> endBefore = pigeonQueryParameters.getEndBefore();
        if (endBefore == null) {
            return b0Var;
        }
        Object[] array4 = endBefore.toArray();
        Objects.requireNonNull(array4);
        C0366d b9 = b0Var.b("endBefore", false, array4);
        D d9 = b0Var.f3470a;
        return new b0(new D(d9.f5125f, d9.f5126g, d9.f5124e, d9.f5120a, d9.f5127h, d9.f5128i, d9.j, b9), b0Var.f3471b);
    }

    public static GeneratedAndroidFirebaseFirestore.PigeonDocumentChange toPigeonDocumentChange(C0238k kVar, C0244q qVar) {
        GeneratedAndroidFirebaseFirestore.PigeonDocumentChange.Builder builder = new GeneratedAndroidFirebaseFirestore.PigeonDocumentChange.Builder();
        builder.setType(toPigeonDocumentChangeType(kVar.f3505a));
        builder.setOldIndex(Long.valueOf((long) kVar.f3507c));
        builder.setNewIndex(Long.valueOf((long) kVar.f3508d));
        builder.setDocument(toPigeonDocumentSnapshot(kVar.f3506b, qVar));
        return builder.build();
    }

    public static GeneratedAndroidFirebaseFirestore.DocumentChangeType toPigeonDocumentChangeType(C0237j jVar) {
        int i6 = AnonymousClass1.$SwitchMap$com$google$firebase$firestore$DocumentChange$Type[jVar.ordinal()];
        if (i6 == 1) {
            return GeneratedAndroidFirebaseFirestore.DocumentChangeType.ADDED;
        }
        if (i6 == 2) {
            return GeneratedAndroidFirebaseFirestore.DocumentChangeType.MODIFIED;
        }
        if (i6 == 3) {
            return GeneratedAndroidFirebaseFirestore.DocumentChangeType.REMOVED;
        }
        throw new IllegalArgumentException("Unknown change type: " + jVar);
    }

    public static List<GeneratedAndroidFirebaseFirestore.PigeonDocumentChange> toPigeonDocumentChanges(List<C0238k> list, C0244q qVar) {
        ArrayList arrayList = new ArrayList(list.size());
        for (C0238k pigeonDocumentChange : list) {
            arrayList.add(toPigeonDocumentChange(pigeonDocumentChange, qVar));
        }
        return arrayList;
    }

    public static GeneratedAndroidFirebaseFirestore.PigeonDocumentSnapshot toPigeonDocumentSnapshot(r rVar, C0244q qVar) {
        GeneratedAndroidFirebaseFirestore.PigeonDocumentSnapshot.Builder builder = new GeneratedAndroidFirebaseFirestore.PigeonDocumentSnapshot.Builder();
        builder.setMetadata(toPigeonSnapshotMetadata(rVar.f3534d));
        builder.setData(rVar.a(qVar));
        h hVar = rVar.f3532b;
        hVar.getClass();
        builder.setPath(hVar.f5905r.c());
        return builder.build();
    }

    public static List<GeneratedAndroidFirebaseFirestore.PigeonDocumentSnapshot> toPigeonDocumentSnapshots(List<r> list, C0244q qVar) {
        ArrayList arrayList = new ArrayList(list.size());
        for (r pigeonDocumentSnapshot : list) {
            arrayList.add(toPigeonDocumentSnapshot(pigeonDocumentSnapshot, qVar));
        }
        return arrayList;
    }

    public static GeneratedAndroidFirebaseFirestore.PigeonQuerySnapshot toPigeonQuerySnapshot(e0 e0Var, C0244q qVar) {
        GeneratedAndroidFirebaseFirestore.PigeonQuerySnapshot.Builder builder = new GeneratedAndroidFirebaseFirestore.PigeonQuerySnapshot.Builder();
        builder.setMetadata(toPigeonSnapshotMetadata(e0Var.f3485w));
        builder.setDocumentChanges(toPigeonDocumentChanges(e0Var.b(), qVar));
        builder.setDocuments(toPigeonDocumentSnapshots(e0Var.c(), qVar));
        return builder.build();
    }

    public static GeneratedAndroidFirebaseFirestore.PigeonSnapshotMetadata toPigeonSnapshotMetadata(h0 h0Var) {
        GeneratedAndroidFirebaseFirestore.PigeonSnapshotMetadata.Builder builder = new GeneratedAndroidFirebaseFirestore.PigeonSnapshotMetadata.Builder();
        builder.setHasPendingWrites(Boolean.valueOf(h0Var.f3495a));
        builder.setIsFromCache(Boolean.valueOf(h0Var.f3496b));
        return builder.build();
    }
}
