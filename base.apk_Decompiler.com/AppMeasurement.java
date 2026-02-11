package com.google.android.gms.measurement;

import B2.C0036h1;
import B2.C0088z0;
import B2.Q0;
import android.os.Bundle;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import z2.C2953a;
import z2.C2954b;
import z2.C2955c;

@Deprecated
public class AppMeasurement {

    /* renamed from: b  reason: collision with root package name */
    public static volatile AppMeasurement f18642b;

    /* renamed from: a  reason: collision with root package name */
    public final C2955c f18643a;

    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;
    }

    public AppMeasurement(C0088z0 z0Var) {
        this.f18643a = new C2953a(z0Var);
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.measurement.AppMeasurement getInstance(android.content.Context r10) {
        /*
            com.google.android.gms.measurement.AppMeasurement r0 = f18642b
            if (r0 != 0) goto L_0x0050
            java.lang.Class<com.google.android.gms.measurement.AppMeasurement> r1 = com.google.android.gms.measurement.AppMeasurement.class
            monitor-enter(r1)
            com.google.android.gms.measurement.AppMeasurement r0 = f18642b     // Catch:{ all -> 0x0027 }
            if (r0 != 0) goto L_0x004c
            r0 = 0
            java.lang.Class<com.google.firebase.analytics.FirebaseAnalytics> r2 = com.google.firebase.analytics.FirebaseAnalytics.class
            java.lang.String r3 = "getScionFrontendApiImplementation"
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Class<android.os.Bundle> r5 = android.os.Bundle.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4, r5}     // Catch:{  }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r4)     // Catch:{  }
            java.lang.Object[] r3 = new java.lang.Object[]{r10, r0}     // Catch:{  }
            java.lang.Object r2 = r2.invoke(r0, r3)     // Catch:{  }
            B2.h1 r2 = (B2.C0036h1) r2     // Catch:{  }
            goto L_0x002b
        L_0x0027:
            r0 = move-exception
            r10 = r0
            goto L_0x004e
        L_0x002a:
            r2 = r0
        L_0x002b:
            if (r2 == 0) goto L_0x0035
            com.google.android.gms.measurement.AppMeasurement r10 = new com.google.android.gms.measurement.AppMeasurement     // Catch:{ all -> 0x0027 }
            r10.<init>((B2.C0036h1) r2)     // Catch:{ all -> 0x0027 }
            f18642b = r10     // Catch:{ all -> 0x0027 }
            goto L_0x004c
        L_0x0035:
            com.google.android.gms.internal.measurement.U r2 = new com.google.android.gms.internal.measurement.U     // Catch:{ all -> 0x0027 }
            r5 = 0
            r7 = 1
            r8 = 0
            r9 = 0
            r3 = 0
            r2.<init>(r3, r5, r7, r8, r9)     // Catch:{ all -> 0x0027 }
            B2.z0 r10 = B2.C0088z0.r(r10, r2, r0)     // Catch:{ all -> 0x0027 }
            com.google.android.gms.measurement.AppMeasurement r0 = new com.google.android.gms.measurement.AppMeasurement     // Catch:{ all -> 0x0027 }
            r0.<init>((B2.C0088z0) r10)     // Catch:{ all -> 0x0027 }
            f18642b = r0     // Catch:{ all -> 0x0027 }
        L_0x004c:
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            goto L_0x0050
        L_0x004e:
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            throw r10
        L_0x0050:
            com.google.android.gms.measurement.AppMeasurement r10 = f18642b
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.AppMeasurement.getInstance(android.content.Context):com.google.android.gms.measurement.AppMeasurement");
    }

    public void beginAdUnitExposure(String str) {
        this.f18643a.Y(str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f18643a.Z(str, str2, bundle);
    }

    public void endAdUnitExposure(String str) {
        this.f18643a.b0(str);
    }

    public long generateEventId() {
        return this.f18643a.l();
    }

    public String getAppInstanceId() {
        return this.f18643a.i();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty, java.lang.Object] */
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        int i6;
        List<Bundle> T6 = this.f18643a.T(str, str2);
        if (T6 == null) {
            i6 = 0;
        } else {
            i6 = T6.size();
        }
        ArrayList arrayList = new ArrayList(i6);
        for (Bundle bundle : T6) {
            ? obj = new Object();
            y.h(bundle);
            Class<String> cls = String.class;
            obj.mAppId = (String) Q0.e(bundle, "app_id", cls, (Object) null);
            obj.mOrigin = (String) Q0.e(bundle, "origin", cls, (Object) null);
            obj.mName = (String) Q0.e(bundle, Constants.NAME, cls, (Object) null);
            obj.mValue = Q0.e(bundle, "value", Object.class, (Object) null);
            obj.mTriggerEventName = (String) Q0.e(bundle, "trigger_event_name", cls, (Object) null);
            Class<Long> cls2 = Long.class;
            obj.mTriggerTimeout = ((Long) Q0.e(bundle, "trigger_timeout", cls2, 0L)).longValue();
            obj.mTimedOutEventName = (String) Q0.e(bundle, "timed_out_event_name", cls, (Object) null);
            Class<Bundle> cls3 = Bundle.class;
            obj.mTimedOutEventParams = (Bundle) Q0.e(bundle, "timed_out_event_params", cls3, (Object) null);
            obj.mTriggeredEventName = (String) Q0.e(bundle, "triggered_event_name", cls, (Object) null);
            obj.mTriggeredEventParams = (Bundle) Q0.e(bundle, "triggered_event_params", cls3, (Object) null);
            obj.mTimeToLive = ((Long) Q0.e(bundle, "time_to_live", cls2, 0L)).longValue();
            obj.mExpiredEventName = (String) Q0.e(bundle, "expired_event_name", cls, (Object) null);
            obj.mExpiredEventParams = (Bundle) Q0.e(bundle, "expired_event_params", cls3, (Object) null);
            obj.mActive = ((Boolean) Q0.e(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            obj.mCreationTimestamp = ((Long) Q0.e(bundle, "creation_timestamp", cls2, 0L)).longValue();
            obj.mTriggeredTimestamp = ((Long) Q0.e(bundle, "triggered_timestamp", cls2, 0L)).longValue();
            arrayList.add(obj);
        }
        return arrayList;
    }

    public String getCurrentScreenClass() {
        return this.f18643a.d();
    }

    public String getCurrentScreenName() {
        return this.f18643a.g();
    }

    public String getGmpAppId() {
        return this.f18643a.k();
    }

    public int getMaxUserProperties(String str) {
        return this.f18643a.W(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z3) {
        return this.f18643a.c0(str, str2, z3);
    }

    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f18643a.X(str, str2, bundle);
    }

    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        y.h(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString(Constants.NAME, str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            Q0.d(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        this.f18643a.a0(bundle);
    }

    public AppMeasurement(C0036h1 h1Var) {
        this.f18643a = new C2954b(h1Var);
    }
}
