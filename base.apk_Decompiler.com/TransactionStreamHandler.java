package io.flutter.plugins.firebase.firestore.streamhandler;

import B1.f;
import G2.i;
import G2.j;
import G2.r;
import N3.C0243p;
import N3.G;
import N3.I;
import N3.J;
import N3.g0;
import N3.k0;
import N3.l0;
import Q3.C0364b;
import Q3.K;
import Q3.M;
import Q3.u;
import T3.h;
import U3.l;
import U3.m;
import X3.d;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.firestore.FirebaseFirestore;
import f3.C2274g;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreTransactionResult;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import io.flutter.plugins.firebase.firestore.utils.ExceptionConverter;
import io.flutter.plugins.firebase.firestore.utils.PigeonParser;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import s2.e;
import x3.u0;

public class TransactionStreamHandler implements OnTransactionResultListener, EventChannel.StreamHandler {
    private List<GeneratedAndroidFirebaseFirestore.PigeonTransactionCommand> commands;
    final FirebaseFirestore firestore;
    final Handler mainLooper = new Handler(Looper.getMainLooper());
    final Long maxAttempts;
    final OnTransactionStartedListener onTransactionStartedListener;
    private GeneratedAndroidFirebaseFirestore.PigeonTransactionResult resultType;
    final Semaphore semaphore = new Semaphore(0);
    final Long timeout;
    final String transactionId;

    /* renamed from: io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType[] r0 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType = r0
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType r1 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.DELETE_TYPE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType     // Catch:{ NoSuchFieldError -> 0x001d }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType r1 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.UPDATE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore$PigeonTransactionType r1 = io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.PigeonTransactionType.SET     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler.AnonymousClass1.<clinit>():void");
        }
    }

    public interface OnTransactionStartedListener {
        void onStarted(k0 k0Var);
    }

    public TransactionStreamHandler(OnTransactionStartedListener onTransactionStartedListener2, FirebaseFirestore firebaseFirestore, String str, Long l5, Long l6) {
        this.onTransactionStartedListener = onTransactionStartedListener2;
        this.firestore = firebaseFirestore;
        this.transactionId = str;
        this.timeout = l5;
        this.maxAttempts = l6;
    }

    /* access modifiers changed from: private */
    public FlutterFirebaseFirestoreTransactionResult lambda$onListen$1(EventChannel.EventSink eventSink, k0 k0Var) {
        g0 g0Var;
        this.onTransactionStartedListener.onStarted(k0Var);
        HashMap hashMap = new HashMap();
        C2274g gVar = this.firestore.f18788g;
        gVar.a();
        hashMap.put("appName", gVar.f19464b);
        this.mainLooper.post(new a(eventSink, hashMap, 1));
        try {
            if (!this.semaphore.tryAcquire(this.timeout.longValue(), TimeUnit.MILLISECONDS)) {
                return FlutterFirebaseFirestoreTransactionResult.failed(new J("timed out", I.DEADLINE_EXCEEDED));
            }
            if (this.commands.isEmpty()) {
                return FlutterFirebaseFirestoreTransactionResult.complete();
            }
            if (this.resultType == GeneratedAndroidFirebaseFirestore.PigeonTransactionResult.FAILURE) {
                return FlutterFirebaseFirestoreTransactionResult.complete();
            }
            for (GeneratedAndroidFirebaseFirestore.PigeonTransactionCommand next : this.commands) {
                C0243p d6 = this.firestore.d(next.getPath());
                int i6 = AnonymousClass1.$SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PigeonTransactionType[next.getType().ordinal()];
                h hVar = d6.f3524a;
                if (i6 == 1) {
                    k0Var.f3510b.k(d6);
                    K k5 = k0Var.f3509a;
                    List singletonList = Collections.singletonList(new U3.h(hVar, k5.a(hVar)));
                    u0.l("A transaction object cannot be used after its update callback has been invoked.", !k5.f5165d, new Object[0]);
                    k5.f5164c.addAll(singletonList);
                    k5.f5167f.add(hVar);
                } else if (i6 == 2) {
                    Map<String, Object> data = next.getData();
                    Objects.requireNonNull(data);
                    FirebaseFirestore firebaseFirestore = k0Var.f3510b;
                    M o6 = firebaseFirestore.f18789h.o(data);
                    firebaseFirestore.k(d6);
                    K k6 = k0Var.f3509a;
                    k6.getClass();
                    try {
                        m b6 = k6.b(hVar);
                        List singletonList2 = Collections.singletonList(new l(hVar, o6.f5174a, o6.f5175b, b6, o6.f5176c));
                        u0.l("A transaction object cannot be used after its update callback has been invoked.", !k6.f5165d, new Object[0]);
                        k6.f5164c.addAll(singletonList2);
                    } catch (J e4) {
                        k6.f5166e = e4;
                    }
                    k6.f5167f.add(hVar);
                } else if (i6 == 3) {
                    GeneratedAndroidFirebaseFirestore.PigeonDocumentOption option = next.getOption();
                    Objects.requireNonNull(option);
                    if (option.getMerge() != null && option.getMerge().booleanValue()) {
                        g0Var = g0.f3491d;
                    } else if (option.getMergeFields() != null) {
                        List<List<String>> mergeFields = option.getMergeFields();
                        Objects.requireNonNull(mergeFields);
                        g0Var = g0.a(PigeonParser.parseFieldPath(mergeFields));
                    } else {
                        g0Var = null;
                    }
                    Map<String, Object> data2 = next.getData();
                    Objects.requireNonNull(data2);
                    if (g0Var == null) {
                        k0Var.getClass();
                        k0Var.c(d6, data2, g0.f3490c);
                    } else {
                        k0Var.c(d6, data2, g0Var);
                    }
                }
            }
            return FlutterFirebaseFirestoreTransactionResult.complete();
        } catch (InterruptedException unused) {
            return FlutterFirebaseFirestoreTransactionResult.failed(new J("interrupted", I.DEADLINE_EXCEEDED));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$onListen$2(EventChannel.EventSink eventSink, HashMap hashMap) {
        eventSink.success(hashMap);
        eventSink.endOfStream();
    }

    /* access modifiers changed from: private */
    public void lambda$onListen$3(EventChannel.EventSink eventSink, i iVar) {
        Exception exc;
        HashMap hashMap = new HashMap();
        if (iVar.h() != null || ((FlutterFirebaseFirestoreTransactionResult) iVar.i()).exception != null) {
            if (iVar.h() != null) {
                exc = iVar.h();
            } else {
                exc = ((FlutterFirebaseFirestoreTransactionResult) iVar.i()).exception;
            }
            C2274g gVar = this.firestore.f18788g;
            gVar.a();
            hashMap.put("appName", gVar.f19464b);
            hashMap.put("error", ExceptionConverter.createDetails(exc));
        } else if (iVar.i() != null) {
            hashMap.put("complete", Boolean.TRUE);
        }
        this.mainLooper.post(new a(eventSink, hashMap, 0));
    }

    public void onCancel(Object obj) {
        this.semaphore.release();
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        r rVar;
        FirebaseFirestore firebaseFirestore = this.firestore;
        int intValue = this.maxAttempts.intValue();
        if (intValue >= 1) {
            l0 l0Var = new l0(intValue);
            b bVar = new b(this, eventSink);
            firebaseFirestore.getClass();
            ThreadPoolExecutor threadPoolExecutor = K.f5161g;
            firebaseFirestore.f18791k.S();
            f fVar = new f(firebaseFirestore, threadPoolExecutor, bVar, 3);
            e eVar = firebaseFirestore.f18791k;
            synchronized (eVar) {
                eVar.S();
                u uVar = (u) eVar.f21361t;
                uVar.e();
                d dVar = uVar.f5265d.f6715a;
                G g6 = new G(uVar, l0Var, fVar, 1);
                j jVar = new j();
                dVar.execute(new C0364b(g6, dVar, jVar, 6));
                rVar = jVar.f2110a;
            }
            rVar.b(new b(this, eventSink));
            return;
        }
        throw new IllegalArgumentException("Max attempts must be at least 1");
    }

    public void receiveTransactionResponse(GeneratedAndroidFirebaseFirestore.PigeonTransactionResult pigeonTransactionResult, List<GeneratedAndroidFirebaseFirestore.PigeonTransactionCommand> list) {
        this.resultType = pigeonTransactionResult;
        this.commands = list;
        this.semaphore.release();
    }
}
