package io.flutter.plugins.firebase.firestore;

import B2.C0035h0;
import G2.i;
import G2.j;
import G2.r;
import N3.C0231d;
import N3.C0232e;
import N3.C0233f;
import N3.C0243p;
import N3.C0244q;
import N3.C0247u;
import N3.K;
import N3.U;
import N3.W;
import N3.Y;
import N3.b0;
import N3.e0;
import N3.g0;
import N3.i0;
import N3.k0;
import P5.m;
import Q3.C0364b;
import Q3.C0376n;
import Q3.C0377o;
import Q3.M;
import Q3.q;
import Q3.u;
import T3.h;
import U3.l;
import W5.b;
import Y0.P;
import android.app.Activity;
import android.util.Log;
import com.google.firebase.firestore.FirebaseFirestore;
import f3.C2274g;
import i4.c;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import io.flutter.plugins.firebase.firestore.streamhandler.DocumentSnapshotsStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.LoadBundleStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.OnTransactionResultListener;
import io.flutter.plugins.firebase.firestore.streamhandler.QuerySnapshotsStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.SnapshotsInSyncStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler;
import io.flutter.plugins.firebase.firestore.utils.ExceptionConverter;
import io.flutter.plugins.firebase.firestore.utils.PigeonParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import n.C2477s;
import s2.e;

public class FlutterFirebaseFirestorePlugin implements FlutterFirebasePlugin, FlutterPlugin, ActivityAware, GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String DEFAULT_ERROR_CODE = "firebase_firestore";
    private static final String METHOD_CHANNEL_NAME = "plugins.flutter.io/firebase_firestore";
    public static final String TAG = "FlutterFirestorePlugin";
    protected static final HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> firestoreInstanceCache = new HashMap<>();
    public static final Map<Integer, C0244q> serverTimestampBehaviorHashMap = new HashMap();
    final StandardMethodCodec MESSAGE_CODEC = new StandardMethodCodec(FlutterFirebaseFirestoreMessageCodec.INSTANCE);
    private final AtomicReference<Activity> activity = new AtomicReference<>((Object) null);
    private BinaryMessenger binaryMessenger;
    private final Map<String, EventChannel> eventChannels = new HashMap();
    private final Map<String, EventChannel.StreamHandler> streamHandlers = new HashMap();
    private final Map<String, OnTransactionResultListener> transactionHandlers = new HashMap();
    private final Map<String, k0> transactions = new HashMap();

    /* renamed from: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateType;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|(3:25|26|28)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(21:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|(3:25|26|28)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|28) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0068 */
        static {
            /*
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest[] r0 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest = r0
                r1 = 1
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest r2 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.ENABLE_INDEX_AUTO_CREATION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest     // Catch:{ NoSuchFieldError -> 0x001d }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.DISABLE_INDEX_AUTO_CREATION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.DELETE_ALL_INDEXES     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType[] r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType = r3
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.DELETE_TYPE     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r3 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType     // Catch:{ NoSuchFieldError -> 0x0043 }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.UPDATE     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r3 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType     // Catch:{ NoSuchFieldError -> 0x004d }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.SET     // Catch:{ NoSuchFieldError -> 0x004d }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$AggregateType[] r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.AggregateType.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateType = r3
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$AggregateType r4 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.AggregateType.COUNT     // Catch:{ NoSuchFieldError -> 0x005e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                int[] r1 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateType     // Catch:{ NoSuchFieldError -> 0x0068 }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$AggregateType r3 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.AggregateType.SUM     // Catch:{ NoSuchFieldError -> 0x0068 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0068 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0068 }
            L_0x0068:
                int[] r0 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateType     // Catch:{ NoSuchFieldError -> 0x0072 }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$AggregateType r1 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.AggregateType.AVERAGE     // Catch:{ NoSuchFieldError -> 0x0072 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0072 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0072 }
            L_0x0072:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin.AnonymousClass1.<clinit>():void");
        }
    }

    private void attachToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activity.set(activityPluginBinding.getActivity());
    }

    private static void destroyCachedFirebaseFirestoreInstanceForKey(FirebaseFirestore firebaseFirestore) {
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> hashMap = firestoreInstanceCache;
        synchronized (hashMap) {
            try {
                if (hashMap.get(firebaseFirestore) != null) {
                    hashMap.remove(firebaseFirestore);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void detachToActivity() {
        this.activity.set((Object) null);
    }

    public static FlutterFirebaseFirestoreExtension getCachedFirebaseFirestoreInstanceForKey(FirebaseFirestore firebaseFirestore) {
        FlutterFirebaseFirestoreExtension flutterFirebaseFirestoreExtension;
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> hashMap = firestoreInstanceCache;
        synchronized (hashMap) {
            flutterFirebaseFirestoreExtension = hashMap.get(firebaseFirestore);
        }
        return flutterFirebaseFirestoreExtension;
    }

    public static FirebaseFirestore getFirestoreFromPigeon(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp) {
        synchronized (firestoreInstanceCache) {
            try {
                FirebaseFirestore firestoreInstanceByNameAndDatabaseUrl = getFirestoreInstanceByNameAndDatabaseUrl(firestorePigeonFirebaseApp.getAppName(), firestorePigeonFirebaseApp.getDatabaseURL());
                if (firestoreInstanceByNameAndDatabaseUrl != null) {
                    return firestoreInstanceByNameAndDatabaseUrl;
                }
                FirebaseFirestore e4 = FirebaseFirestore.e(C2274g.f(firestorePigeonFirebaseApp.getAppName()), firestorePigeonFirebaseApp.getDatabaseURL());
                e4.h(getSettingsFromPigeon(firestorePigeonFirebaseApp));
                setCachedFirebaseFirestoreInstanceForKey(e4, firestorePigeonFirebaseApp.getDatabaseURL());
                return e4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseFirestore getFirestoreInstanceByNameAndDatabaseUrl(String str, String str2) {
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> hashMap = firestoreInstanceCache;
        synchronized (hashMap) {
            try {
                for (Map.Entry next : hashMap.entrySet()) {
                    C2274g gVar = ((FlutterFirebaseFirestoreExtension) next.getValue()).getInstance().f18788g;
                    gVar.a();
                    if (gVar.f19464b.equals(str) && ((FlutterFirebaseFirestoreExtension) next.getValue()).getDatabaseURL().equals(str2)) {
                        FirebaseFirestore firebaseFirestore = (FirebaseFirestore) next.getKey();
                        return firebaseFirestore;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v10, types: [N3.U, N3.V, java.lang.Object] */
    public static K getSettingsFromPigeon(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp) {
        long j;
        C0035h0 h0Var = new C0035h0();
        if (firestorePigeonFirebaseApp.getSettings().getHost() != null) {
            String host = firestorePigeonFirebaseApp.getSettings().getHost();
            P.d("Provided host must not be null.", host);
            h0Var.f1118a = host;
        }
        if (firestorePigeonFirebaseApp.getSettings().getSslEnabled() != null) {
            h0Var.f1119b = firestorePigeonFirebaseApp.getSettings().getSslEnabled().booleanValue();
        }
        if (firestorePigeonFirebaseApp.getSettings().getPersistenceEnabled() != null) {
            if (firestorePigeonFirebaseApp.getSettings().getPersistenceEnabled().booleanValue()) {
                Long cacheSizeBytes = firestorePigeonFirebaseApp.getSettings().getCacheSizeBytes();
                if (cacheSizeBytes == null || cacheSizeBytes.longValue() == -1) {
                    j = 104857600;
                } else {
                    j = cacheSizeBytes.longValue();
                }
                h0Var.b(new Y(j));
            } else {
                W w6 = new W(0);
                ? obj = new Object();
                obj.f3438a = w6;
                h0Var.b(obj);
            }
        }
        return h0Var.a();
    }

    private void initInstance(BinaryMessenger binaryMessenger2) {
        this.binaryMessenger = binaryMessenger2;
        FlutterFirebasePluginRegistry.registerPlugin(METHOD_CHANNEL_NAME, this);
        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.setup(this.binaryMessenger, this);
    }

    /* access modifiers changed from: private */
    public static void lambda$aggregateQuery$18(C0232e eVar, GeneratedAndroidFirebaseFirestore.AggregateSource aggregateSource, List list, GeneratedAndroidFirebaseFirestore.Result result) {
        Double d6;
        try {
            C0233f fVar = (C0233f) b.e(eVar.a(PigeonParser.parseAggregateSource(aggregateSource)));
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GeneratedAndroidFirebaseFirestore.AggregateQuery aggregateQuery = (GeneratedAndroidFirebaseFirestore.AggregateQuery) it.next();
                int i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateType[aggregateQuery.getType().ordinal()];
                if (i6 == 1) {
                    GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder builder = new GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder();
                    builder.setType(GeneratedAndroidFirebaseFirestore.AggregateType.COUNT);
                    builder.setValue(Double.valueOf((double) fVar.a()));
                    arrayList.add(builder.build());
                } else if (i6 == 2) {
                    GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder builder2 = new GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder();
                    builder2.setType(GeneratedAndroidFirebaseFirestore.AggregateType.SUM);
                    Object b6 = fVar.b(new C0231d(C0247u.a(aggregateQuery.getField()), "sum"));
                    Objects.requireNonNull(b6);
                    builder2.setValue(Double.valueOf(((Number) b6).doubleValue()));
                    builder2.setField(aggregateQuery.getField());
                    arrayList.add(builder2.build());
                } else if (i6 == 3) {
                    GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder builder3 = new GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder();
                    builder3.setType(GeneratedAndroidFirebaseFirestore.AggregateType.AVERAGE);
                    Number number = (Number) fVar.c(new C0231d(C0247u.a(aggregateQuery.getField()), "average"));
                    if (number != null) {
                        d6 = Double.valueOf(number.doubleValue());
                    } else {
                        d6 = null;
                    }
                    builder3.setValue(d6);
                    builder3.setField(aggregateQuery.getField());
                    arrayList.add(builder3.build());
                }
            }
            result.success(arrayList);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearPersistence$3(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            b.e(getFirestoreFromPigeon(firestorePigeonFirebaseApp).a());
            result.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$didReinitializeFirebaseCore$1(j jVar) {
        try {
            HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> hashMap = firestoreInstanceCache;
            synchronized (hashMap) {
                for (Map.Entry<FirebaseFirestore, FlutterFirebaseFirestoreExtension> key : hashMap.entrySet()) {
                    FirebaseFirestore firebaseFirestore = (FirebaseFirestore) key.getKey();
                    b.e(firebaseFirestore.j());
                    destroyCachedFirebaseFirestoreInstanceForKey(firebaseFirestore);
                }
            }
            removeEventListeners();
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        } catch (Throwable th) {
            while (true) {
            }
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$disableNetwork$4(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result result) {
        r a6;
        try {
            e eVar = getFirestoreFromPigeon(firestorePigeonFirebaseApp).f18791k;
            synchronized (eVar) {
                eVar.S();
                u uVar = (u) eVar.f21361t;
                uVar.e();
                a6 = uVar.f5265d.a(new C0376n(uVar, 2));
            }
            b.e(a6);
            result.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$documentReferenceDelete$16(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            result.success((Void) b.e(getFirestoreFromPigeon(firestorePigeonFirebaseApp).d(documentReferenceRequest.getPath()).b()));
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$documentReferenceGet$15(GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            result.success(PigeonParser.toPigeonDocumentSnapshot((N3.r) b.e(getFirestoreFromPigeon(firestorePigeonFirebaseApp).d(documentReferenceRequest.getPath()).c(PigeonParser.parsePigeonSource(documentReferenceRequest.getSource()))), PigeonParser.parsePigeonServerTimestampBehavior(documentReferenceRequest.getServerTimestampBehavior())));
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$documentReferenceSet$13(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result result) {
        i iVar;
        try {
            C0243p d6 = getFirestoreFromPigeon(firestorePigeonFirebaseApp).d(documentReferenceRequest.getPath());
            Map<Object, Object> data = documentReferenceRequest.getData();
            Objects.requireNonNull(data);
            if (documentReferenceRequest.getOption().getMerge() != null && documentReferenceRequest.getOption().getMerge().booleanValue()) {
                iVar = d6.e(data, g0.f3491d);
            } else if (documentReferenceRequest.getOption().getMergeFields() != null) {
                List<List<String>> mergeFields = documentReferenceRequest.getOption().getMergeFields();
                Objects.requireNonNull(mergeFields);
                iVar = d6.e(data, g0.a(PigeonParser.parseFieldPath(mergeFields)));
            } else {
                iVar = d6.e(data, g0.f3490c);
            }
            result.success((Void) b.e(iVar));
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$documentReferenceUpdate$14(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            C0243p d6 = getFirestoreFromPigeon(firestorePigeonFirebaseApp).d(documentReferenceRequest.getPath());
            Map<Object, Object> data = documentReferenceRequest.getData();
            Objects.requireNonNull(data);
            HashMap hashMap = new HashMap();
            for (Object next : data.keySet()) {
                if (next instanceof String) {
                    hashMap.put(C0247u.b((String) next), data.get(next));
                } else if (next instanceof C0247u) {
                    hashMap.put((C0247u) next, data.get(next));
                } else {
                    throw new IllegalArgumentException("Invalid key type in update data. Supported types are String and FieldPath.");
                }
            }
            C0247u uVar = (C0247u) hashMap.keySet().iterator().next();
            Object obj = hashMap.get(uVar);
            ArrayList arrayList = new ArrayList();
            for (C0247u uVar2 : hashMap.keySet()) {
                if (!uVar2.equals(uVar)) {
                    arrayList.add(uVar2);
                    arrayList.add(hashMap.get(uVar2));
                }
            }
            result.success((Void) b.e(d6.f(uVar, obj, arrayList.toArray())));
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$enableNetwork$5(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result result) {
        r a6;
        try {
            e eVar = getFirestoreFromPigeon(firestorePigeonFirebaseApp).f18791k;
            synchronized (eVar) {
                eVar.S();
                u uVar = (u) eVar.f21361t;
                uVar.e();
                a6 = uVar.f5265d.a(new C0376n(uVar, 0));
            }
            b.e(a6);
            result.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(j jVar) {
        try {
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$namedQueryGet$2(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.Result result, GeneratedAndroidFirebaseFirestore.PigeonGetOptions pigeonGetOptions) {
        try {
            b0 b0Var = (b0) b.e(getFirestoreFromPigeon(firestorePigeonFirebaseApp).f(str));
            if (b0Var == null) {
                result.error(new NullPointerException("Named query has not been found. Please check it has been loaded properly via loadBundle()."));
            } else {
                result.success(PigeonParser.toPigeonQuerySnapshot((e0) b.e(b0Var.c(PigeonParser.parsePigeonSource(pigeonGetOptions.getSource()))), PigeonParser.parsePigeonServerTimestampBehavior(pigeonGetOptions.getServerTimestampBehavior())));
            }
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$persistenceCacheIndexManagerRequest$9(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest persistenceCacheIndexManagerRequest, GeneratedAndroidFirebaseFirestore.Result result) {
        boolean z3;
        FirebaseFirestore firestoreFromPigeon = getFirestoreFromPigeon(firestorePigeonFirebaseApp);
        e eVar = firestoreFromPigeon.f18791k;
        eVar.S();
        if (firestoreFromPigeon.f18793m == null) {
            K k5 = firestoreFromPigeon.j;
            U u6 = k5.f3412e;
            if (u6 != null) {
                z3 = u6 instanceof Y;
            } else {
                z3 = k5.f3410c;
            }
            if (z3 || (u6 instanceof Y)) {
                c cVar = new c(16, false);
                cVar.f19947s = eVar;
                firestoreFromPigeon.f18793m = cVar;
            }
        }
        c cVar2 = firestoreFromPigeon.f18793m;
        if (cVar2 != null) {
            int i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest[persistenceCacheIndexManagerRequest.ordinal()];
            if (i6 == 1) {
                e eVar2 = (e) cVar2.f19947s;
                synchronized (eVar2) {
                    eVar2.S();
                    ((u) eVar2.f21361t).c(true);
                }
            } else if (i6 == 2) {
                e eVar3 = (e) cVar2.f19947s;
                synchronized (eVar3) {
                    eVar3.S();
                    ((u) eVar3.f21361t).c(false);
                }
            } else if (i6 == 3) {
                e eVar4 = (e) cVar2.f19947s;
                synchronized (eVar4) {
                    eVar4.S();
                    u uVar = (u) eVar4.f21361t;
                    uVar.e();
                    uVar.f5265d.a(new C0376n(uVar, 4));
                }
            }
        } else {
            Log.d(TAG, "`PersistentCacheIndexManager` is not available.");
        }
        result.success(null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryGet$17(GeneratedAndroidFirebaseFirestore.PigeonGetOptions pigeonGetOptions, GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, GeneratedAndroidFirebaseFirestore.PigeonQueryParameters pigeonQueryParameters, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            i0 parsePigeonSource = PigeonParser.parsePigeonSource(pigeonGetOptions.getSource());
            b0 parseQuery = PigeonParser.parseQuery(getFirestoreFromPigeon(firestorePigeonFirebaseApp), str, bool.booleanValue(), pigeonQueryParameters);
            if (parseQuery == null) {
                result.error(new GeneratedAndroidFirebaseFirestore.FlutterError("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", (Object) null));
            } else {
                result.success(PigeonParser.toPigeonQuerySnapshot((e0) b.e(parseQuery.c(parsePigeonSource)), PigeonParser.parsePigeonServerTimestampBehavior(pigeonGetOptions.getServerTimestampBehavior())));
            }
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$setIndexConfiguration$8(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            b.e(getFirestoreFromPigeon(firestorePigeonFirebaseApp).i(str));
            result.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$setLoggingEnabled$10(Boolean bool, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            if (bool.booleanValue()) {
                m.f4960a = 1;
            } else {
                m.f4960a = 2;
            }
            result.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$terminate$6(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            FirebaseFirestore firestoreFromPigeon = getFirestoreFromPigeon(firestorePigeonFirebaseApp);
            b.e(firestoreFromPigeon.j());
            destroyCachedFirebaseFirestoreInstanceForKey(firestoreFromPigeon);
            result.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$transactionCreate$11(String str, k0 k0Var) {
        this.transactions.put(str, k0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$transactionGet$12(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, String str2, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            C0243p d6 = getFirestoreFromPigeon(firestorePigeonFirebaseApp).d(str);
            k0 k0Var = this.transactions.get(str2);
            if (k0Var == null) {
                result.error(new Exception("Transaction.getDocument(): No transaction handler exists for ID: " + str2));
                return;
            }
            result.success(PigeonParser.toPigeonDocumentSnapshot(k0Var.a(d6), C0244q.f3526r));
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$waitForPendingWrites$7(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            b.e(getFirestoreFromPigeon(firestorePigeonFirebaseApp).l());
            result.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result, e4);
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, com.google.android.gms.internal.measurement.L1] */
    /* access modifiers changed from: private */
    public static void lambda$writeBatchCommit$19(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List list, GeneratedAndroidFirebaseFirestore.Result result) {
        GeneratedAndroidFirebaseFirestore.Result result2 = result;
        try {
            FirebaseFirestore firestoreFromPigeon = getFirestoreFromPigeon(firestorePigeonFirebaseApp);
            firestoreFromPigeon.f18791k.S();
            ? obj = new Object();
            obj.f18174t = new ArrayList();
            obj.f18172r = false;
            obj.f18173s = firestoreFromPigeon;
            ArrayList arrayList = (ArrayList) obj.f18174t;
            FirebaseFirestore firebaseFirestore = (FirebaseFirestore) obj.f18173s;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GeneratedAndroidFirebaseFirestore.PigeonTransactionCommand pigeonTransactionCommand = (GeneratedAndroidFirebaseFirestore.PigeonTransactionCommand) it.next();
                GeneratedAndroidFirebaseFirestore.PigeonTransactionType type = pigeonTransactionCommand.getType();
                Objects.requireNonNull(type);
                String path = pigeonTransactionCommand.getPath();
                Objects.requireNonNull(path);
                Map<String, Object> data = pigeonTransactionCommand.getData();
                C0243p d6 = firestoreFromPigeon.d(path);
                int i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType[type.ordinal()];
                h hVar = d6.f3524a;
                if (i6 == 1) {
                    firebaseFirestore.k(d6);
                    obj.m();
                    arrayList.add(new U3.h(hVar, U3.m.f6000c));
                } else if (i6 == 2) {
                    Objects.requireNonNull(data);
                    M o6 = firebaseFirestore.f18789h.o(data);
                    firebaseFirestore.k(d6);
                    obj.m();
                    U3.m a6 = U3.m.a(true);
                    arrayList.add(new l(hVar, o6.f5174a, o6.f5175b, a6, o6.f5176c));
                } else if (i6 == 3) {
                    GeneratedAndroidFirebaseFirestore.PigeonDocumentOption option = pigeonTransactionCommand.getOption();
                    Objects.requireNonNull(option);
                    if (option.getMerge() != null && option.getMerge().booleanValue()) {
                        Objects.requireNonNull(data);
                        obj.g(d6, data, g0.f3491d);
                    } else if (option.getMergeFields() != null) {
                        List<List<String>> mergeFields = option.getMergeFields();
                        Objects.requireNonNull(mergeFields);
                        List<C0247u> parseFieldPath = PigeonParser.parseFieldPath(mergeFields);
                        Objects.requireNonNull(data);
                        obj.g(d6, data, g0.a(parseFieldPath));
                    } else {
                        Objects.requireNonNull(data);
                        obj.g(d6, data, g0.f3490c);
                    }
                }
            }
            b.e(obj.d());
            result2.success(null);
        } catch (Exception e4) {
            ExceptionConverter.sendErrorToFlutter(result2, e4);
        }
    }

    private String registerEventChannel(String str, EventChannel.StreamHandler streamHandler) {
        return registerEventChannel(str, UUID.randomUUID().toString().toLowerCase(Locale.US), streamHandler);
    }

    private void removeEventListeners() {
        synchronized (this.eventChannels) {
            try {
                for (String str : this.eventChannels.keySet()) {
                    EventChannel eventChannel = this.eventChannels.get(str);
                    Objects.requireNonNull(eventChannel);
                    eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
                }
                this.eventChannels.clear();
            } finally {
                while (true) {
                }
            }
        }
        synchronized (this.streamHandlers) {
            try {
                for (String str2 : this.streamHandlers.keySet()) {
                    EventChannel.StreamHandler streamHandler = this.streamHandlers.get(str2);
                    Objects.requireNonNull(streamHandler);
                    streamHandler.onCancel((Object) null);
                }
                this.streamHandlers.clear();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.transactionHandlers.clear();
    }

    public static void setCachedFirebaseFirestoreInstanceForKey(FirebaseFirestore firebaseFirestore, String str) {
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> hashMap = firestoreInstanceCache;
        synchronized (hashMap) {
            try {
                if (hashMap.get(firebaseFirestore) == null) {
                    hashMap.put(firebaseFirestore, new FlutterFirebaseFirestoreExtension(firebaseFirestore, str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r9v4, types: [java.util.AbstractCollection, N3.a0, java.util.ArrayList] */
    public void aggregateQuery(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.PigeonQueryParameters pigeonQueryParameters, GeneratedAndroidFirebaseFirestore.AggregateSource aggregateSource, List<GeneratedAndroidFirebaseFirestore.AggregateQuery> list, Boolean bool, GeneratedAndroidFirebaseFirestore.Result<List<GeneratedAndroidFirebaseFirestore.AggregateQueryResponse>> result) {
        b0 parseQuery = PigeonParser.parseQuery(getFirestoreFromPigeon(firestorePigeonFirebaseApp), str, bool.booleanValue(), pigeonQueryParameters);
        ArrayList arrayList = new ArrayList();
        for (GeneratedAndroidFirebaseFirestore.AggregateQuery next : list) {
            int i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateType[next.getType().ordinal()];
            if (i6 == 1) {
                arrayList.add(new C0231d((C0247u) null, "count"));
            } else if (i6 == 2) {
                arrayList.add(new C0231d(C0247u.a(next.getField()), "sum"));
            } else if (i6 == 3) {
                arrayList.add(new C0231d(C0247u.a(next.getField()), "average"));
            }
        }
        parseQuery.getClass();
        ? arrayList2 = new ArrayList();
        arrayList2.add((C0231d) arrayList.get(0));
        arrayList2.addAll(Arrays.asList((C0231d[]) arrayList.subList(1, arrayList.size()).toArray(new C0231d[0])));
        FlutterFirebasePlugin.cachedThreadPool.execute(new q(new C0232e(parseQuery, arrayList2), aggregateSource, list, result, 5));
    }

    public void clearPersistence(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(firestorePigeonFirebaseApp, result, 0));
    }

    public i didReinitializeFirebaseCore() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new io.flutter.plugins.firebase.firebaseremoteconfig.b(2, this, jVar));
        return jVar.f2110a;
    }

    public void disableNetwork(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(firestorePigeonFirebaseApp, result, 1));
    }

    public void documentReferenceDelete(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(firestorePigeonFirebaseApp, documentReferenceRequest, result, 0));
    }

    public void documentReferenceGet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.PigeonDocumentSnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(documentReferenceRequest, firestorePigeonFirebaseApp, result));
    }

    public void documentReferenceSet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(firestorePigeonFirebaseApp, documentReferenceRequest, result, 1));
    }

    public void documentReferenceSnapshot(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, Boolean bool, GeneratedAndroidFirebaseFirestore.ListenSource listenSource, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/document", new DocumentSnapshotsStreamHandler(getFirestoreFromPigeon(firestorePigeonFirebaseApp), getFirestoreFromPigeon(firestorePigeonFirebaseApp).d(documentReferenceRequest.getPath()), bool, PigeonParser.parsePigeonServerTimestampBehavior(documentReferenceRequest.getServerTimestampBehavior()), PigeonParser.parseListenSource(listenSource))));
    }

    public void documentReferenceUpdate(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(firestorePigeonFirebaseApp, documentReferenceRequest, result, 3));
    }

    public void enableNetwork(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(firestorePigeonFirebaseApp, result, 2));
    }

    public i getPluginConstantsForFirebaseApp(C2274g gVar) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new io.flutter.plugins.firebase.analytics.e(jVar, 6));
        return jVar.f2110a;
    }

    public void loadBundle(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, byte[] bArr, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/loadBundle", new LoadBundleStreamHandler(getFirestoreFromPigeon(firestorePigeonFirebaseApp), bArr)));
    }

    public void namedQueryGet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.PigeonGetOptions pigeonGetOptions, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.PigeonQuerySnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new q(firestorePigeonFirebaseApp, str, result, pigeonGetOptions, 4));
    }

    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        attachToActivity(activityPluginBinding);
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        initInstance(flutterPluginBinding.getBinaryMessenger());
    }

    public void onDetachedFromActivity() {
        detachToActivity();
    }

    public void onDetachedFromActivityForConfigChanges() {
        detachToActivity();
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        removeEventListeners();
        this.binaryMessenger = null;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        attachToActivity(activityPluginBinding);
    }

    public void persistenceCacheIndexManagerRequest(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest persistenceCacheIndexManagerRequest, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(firestorePigeonFirebaseApp, persistenceCacheIndexManagerRequest, result, 18));
    }

    public void queryGet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, GeneratedAndroidFirebaseFirestore.PigeonQueryParameters pigeonQueryParameters, GeneratedAndroidFirebaseFirestore.PigeonGetOptions pigeonGetOptions, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.PigeonQuerySnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(pigeonGetOptions, firestorePigeonFirebaseApp, str, bool, pigeonQueryParameters, result));
    }

    public void querySnapshot(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, GeneratedAndroidFirebaseFirestore.PigeonQueryParameters pigeonQueryParameters, GeneratedAndroidFirebaseFirestore.PigeonGetOptions pigeonGetOptions, Boolean bool2, GeneratedAndroidFirebaseFirestore.ListenSource listenSource, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        b0 parseQuery = PigeonParser.parseQuery(getFirestoreFromPigeon(firestorePigeonFirebaseApp), str, bool.booleanValue(), pigeonQueryParameters);
        if (parseQuery == null) {
            result.error(new GeneratedAndroidFirebaseFirestore.FlutterError("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", (Object) null));
        } else {
            result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/query", new QuerySnapshotsStreamHandler(parseQuery, bool2, PigeonParser.parsePigeonServerTimestampBehavior(pigeonGetOptions.getServerTimestampBehavior()), PigeonParser.parseListenSource(listenSource))));
        }
    }

    public void setIndexConfiguration(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(firestorePigeonFirebaseApp, str, result, 19));
    }

    public void setLoggingEnabled(Boolean bool, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new io.flutter.plugins.firebase.firebaseremoteconfig.b(3, bool, result));
    }

    public void snapshotsInSyncSetup(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/snapshotsInSync", new SnapshotsInSyncStreamHandler(getFirestoreFromPigeon(firestorePigeonFirebaseApp))));
    }

    public void terminate(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(firestorePigeonFirebaseApp, result, 4));
    }

    public void transactionCreate(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Long l5, Long l6, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        FirebaseFirestore firestoreFromPigeon = getFirestoreFromPigeon(firestorePigeonFirebaseApp);
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        TransactionStreamHandler transactionStreamHandler = new TransactionStreamHandler(new A1.l(19, this, lowerCase), firestoreFromPigeon, lowerCase, l5, l6);
        registerEventChannel("plugins.flutter.io/firebase_firestore/transaction", lowerCase, transactionStreamHandler);
        this.transactionHandlers.put(lowerCase, transactionStreamHandler);
        result.success(lowerCase);
    }

    public void transactionGet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, String str2, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.PigeonDocumentSnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0377o(this, firestorePigeonFirebaseApp, str2, str, result, 2));
    }

    public void transactionStoreResult(String str, GeneratedAndroidFirebaseFirestore.PigeonTransactionResult pigeonTransactionResult, List<GeneratedAndroidFirebaseFirestore.PigeonTransactionCommand> list, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        OnTransactionResultListener onTransactionResultListener = this.transactionHandlers.get(str);
        Objects.requireNonNull(onTransactionResultListener);
        onTransactionResultListener.receiveTransactionResponse(pigeonTransactionResult, list);
        result.success(null);
    }

    public void waitForPendingWrites(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(firestorePigeonFirebaseApp, result, 3));
    }

    public void writeBatchCommit(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List<GeneratedAndroidFirebaseFirestore.PigeonTransactionCommand> list, GeneratedAndroidFirebaseFirestore.Result<Void> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(firestorePigeonFirebaseApp, list, result, 17));
    }

    private String registerEventChannel(String str, String str2, EventChannel.StreamHandler streamHandler) {
        EventChannel eventChannel = new EventChannel(this.binaryMessenger, C2477s.e(str, "/", str2), this.MESSAGE_CODEC);
        eventChannel.setStreamHandler(streamHandler);
        this.eventChannels.put(str2, eventChannel);
        this.streamHandlers.put(str2, streamHandler);
        return str2;
    }
}
