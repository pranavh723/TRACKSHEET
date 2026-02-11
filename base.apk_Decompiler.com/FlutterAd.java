package io.flutter.plugins.googlemobileads;

import F1.C0117b;
import F1.m;
import F1.p;
import F1.w;
import M1.g1;
import io.flutter.plugin.platform.PlatformView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

abstract class FlutterAd {
    protected final int adId;

    public static abstract class FlutterOverlayAd extends FlutterAd {
        public FlutterOverlayAd(int i6) {
            super(i6);
        }

        public abstract void setImmersiveMode(boolean z3);

        public abstract void show();
    }

    public FlutterAd(int i6) {
        this.adId = i6;
    }

    public abstract void dispose();

    public PlatformView getPlatformView() {
        return null;
    }

    public abstract void load();

    public static class FlutterAdError {
        final int code;
        final String domain;
        final String message;

        public FlutterAdError(C0117b bVar) {
            this.code = bVar.a();
            this.domain = bVar.f1915c;
            this.message = bVar.f1914b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlutterAdError)) {
                return false;
            }
            FlutterAdError flutterAdError = (FlutterAdError) obj;
            if (this.code == flutterAdError.code && this.domain.equals(flutterAdError.domain)) {
                return this.message.equals(flutterAdError.message);
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{Integer.valueOf(this.code), this.domain, this.message});
        }

        public FlutterAdError(int i6, String str, String str2) {
            this.code = i6;
            this.domain = str;
            this.message = str2;
        }
    }

    public static class FlutterLoadAdError {
        final int code;
        final String domain;
        final String message;
        FlutterResponseInfo responseInfo;

        public FlutterLoadAdError(p pVar) {
            this.code = pVar.f1913a;
            this.domain = pVar.f1915c;
            this.message = pVar.f1914b;
            w wVar = pVar.f1947e;
            if (wVar != null) {
                this.responseInfo = new FlutterResponseInfo(wVar);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlutterLoadAdError)) {
                return false;
            }
            FlutterLoadAdError flutterLoadAdError = (FlutterLoadAdError) obj;
            if (this.code == flutterLoadAdError.code && this.domain.equals(flutterLoadAdError.domain) && Objects.equals(this.responseInfo, flutterLoadAdError.responseInfo)) {
                return this.message.equals(flutterLoadAdError.message);
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{Integer.valueOf(this.code), this.domain, this.message, this.responseInfo});
        }

        public FlutterLoadAdError(int i6, String str, String str2, FlutterResponseInfo flutterResponseInfo) {
            this.code = i6;
            this.domain = str;
            this.message = str2;
            this.responseInfo = flutterResponseInfo;
        }
    }

    public static class FlutterResponseInfo {
        private final List<FlutterAdapterResponseInfo> adapterResponses;
        private final FlutterAdapterResponseInfo loadedAdapterResponseInfo;
        private final String mediationAdapterClassName;
        private final Map<String, String> responseExtras;
        private final String responseId;

        /* JADX WARNING: Removed duplicated region for block: B:17:0x003a A[LOOP:0: B:15:0x0034->B:17:0x003a, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0057  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0064  */
        /* JADX WARNING: Removed duplicated region for block: B:9:0x001b A[SYNTHETIC, Splitter:B:9:0x001b] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public FlutterResponseInfo(F1.w r6) {
            /*
                r5 = this;
                r5.<init>()
                r6.getClass()
                M1.t0 r0 = r6.f1959a
                r1 = 0
                if (r0 == 0) goto L_0x0016
                java.lang.String r2 = r0.d()     // Catch:{ RemoteException -> 0x0010 }
                goto L_0x0017
            L_0x0010:
                r2 = move-exception
                java.lang.String r3 = "Could not forward getResponseId to ResponseInfo."
                Q1.j.g(r3, r2)
            L_0x0016:
                r2 = r1
            L_0x0017:
                r5.responseId = r2
                if (r0 == 0) goto L_0x0026
                java.lang.String r0 = r0.f()     // Catch:{ RemoteException -> 0x0020 }
                goto L_0x0027
            L_0x0020:
                r0 = move-exception
                java.lang.String r2 = "Could not forward getMediationAdapterClassName to ResponseInfo."
                Q1.j.g(r2, r0)
            L_0x0026:
                r0 = r1
            L_0x0027:
                r5.mediationAdapterClassName = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.ArrayList r2 = r6.f1960b
                java.util.Iterator r2 = r2.iterator()
            L_0x0034:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L_0x0049
                java.lang.Object r3 = r2.next()
                F1.m r3 = (F1.m) r3
                io.flutter.plugins.googlemobileads.FlutterAd$FlutterAdapterResponseInfo r4 = new io.flutter.plugins.googlemobileads.FlutterAd$FlutterAdapterResponseInfo
                r4.<init>(r3)
                r0.add(r4)
                goto L_0x0034
            L_0x0049:
                r5.adapterResponses = r0
                F1.m r0 = r6.f1961c
                if (r0 == 0) goto L_0x0057
                io.flutter.plugins.googlemobileads.FlutterAd$FlutterAdapterResponseInfo r1 = new io.flutter.plugins.googlemobileads.FlutterAd$FlutterAdapterResponseInfo
                r1.<init>(r0)
                r5.loadedAdapterResponseInfo = r1
                goto L_0x0059
            L_0x0057:
                r5.loadedAdapterResponseInfo = r1
            L_0x0059:
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                android.os.Bundle r1 = r6.a()
                if (r1 == 0) goto L_0x0088
                android.os.Bundle r1 = r6.a()
                java.util.Set r1 = r1.keySet()
                java.util.Iterator r1 = r1.iterator()
            L_0x0070:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x0088
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                android.os.Bundle r3 = r6.a()
                java.lang.String r3 = r3.getString(r2)
                r0.put(r2, r3)
                goto L_0x0070
            L_0x0088:
                r5.responseExtras = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemobileads.FlutterAd.FlutterResponseInfo.<init>(F1.w):void");
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FlutterResponseInfo)) {
                return false;
            }
            FlutterResponseInfo flutterResponseInfo = (FlutterResponseInfo) obj;
            if (!Objects.equals(this.responseId, flutterResponseInfo.responseId) || !Objects.equals(this.mediationAdapterClassName, flutterResponseInfo.mediationAdapterClassName) || !Objects.equals(this.adapterResponses, flutterResponseInfo.adapterResponses) || !Objects.equals(this.loadedAdapterResponseInfo, flutterResponseInfo.loadedAdapterResponseInfo)) {
                return false;
            }
            return true;
        }

        public List<FlutterAdapterResponseInfo> getAdapterResponses() {
            return this.adapterResponses;
        }

        public FlutterAdapterResponseInfo getLoadedAdapterResponseInfo() {
            return this.loadedAdapterResponseInfo;
        }

        public String getMediationAdapterClassName() {
            return this.mediationAdapterClassName;
        }

        public Map<String, String> getResponseExtras() {
            return this.responseExtras;
        }

        public String getResponseId() {
            return this.responseId;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.responseId, this.mediationAdapterClassName, this.adapterResponses, this.loadedAdapterResponseInfo});
        }

        public FlutterResponseInfo(String str, String str2, List<FlutterAdapterResponseInfo> list, FlutterAdapterResponseInfo flutterAdapterResponseInfo, Map<String, String> map) {
            this.responseId = str;
            this.mediationAdapterClassName = str2;
            this.adapterResponses = list;
            this.loadedAdapterResponseInfo = flutterAdapterResponseInfo;
            this.responseExtras = map;
        }
    }

    public static class FlutterAdapterResponseInfo {
        private final String adSourceId;
        private final String adSourceInstanceId;
        private final String adSourceInstanceName;
        private final String adSourceName;
        private final Map<String, String> adUnitMapping;
        private final String adapterClassName;
        private final String description;
        private FlutterAdError error;
        private final long latencyMillis;

        public FlutterAdapterResponseInfo(m mVar) {
            g1 g1Var = mVar.f1944a;
            this.adapterClassName = g1Var.f2988r;
            this.latencyMillis = g1Var.f2989s;
            this.description = mVar.toString();
            g1 g1Var2 = mVar.f1944a;
            if (g1Var2.f2991u != null) {
                this.adUnitMapping = new HashMap();
                for (String next : g1Var2.f2991u.keySet()) {
                    this.adUnitMapping.put(next, g1Var2.f2991u.getString(next));
                }
            } else {
                this.adUnitMapping = new HashMap();
            }
            C0117b bVar = mVar.f1945b;
            if (bVar != null) {
                this.error = new FlutterAdError(bVar);
            }
            this.adSourceName = g1Var2.f2992v;
            this.adSourceId = g1Var2.f2993w;
            this.adSourceInstanceName = g1Var2.f2994x;
            this.adSourceInstanceId = g1Var2.f2995y;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FlutterAdapterResponseInfo)) {
                return false;
            }
            FlutterAdapterResponseInfo flutterAdapterResponseInfo = (FlutterAdapterResponseInfo) obj;
            if (!Objects.equals(this.adapterClassName, flutterAdapterResponseInfo.adapterClassName) || this.latencyMillis != flutterAdapterResponseInfo.latencyMillis || !Objects.equals(this.description, flutterAdapterResponseInfo.description) || !Objects.equals(this.error, flutterAdapterResponseInfo.error) || !Objects.equals(this.adUnitMapping, flutterAdapterResponseInfo.adUnitMapping) || !Objects.equals(this.adSourceName, flutterAdapterResponseInfo.adSourceName) || !Objects.equals(this.adSourceId, flutterAdapterResponseInfo.adSourceId) || !Objects.equals(this.adSourceInstanceName, flutterAdapterResponseInfo.adSourceInstanceName) || !Objects.equals(this.adSourceInstanceId, flutterAdapterResponseInfo.adSourceInstanceId)) {
                return false;
            }
            return true;
        }

        public String getAdSourceId() {
            return this.adSourceId;
        }

        public String getAdSourceInstanceId() {
            return this.adSourceInstanceId;
        }

        public String getAdSourceInstanceName() {
            return this.adSourceInstanceName;
        }

        public String getAdSourceName() {
            return this.adSourceName;
        }

        public Map<String, String> getAdUnitMapping() {
            return this.adUnitMapping;
        }

        public String getAdapterClassName() {
            return this.adapterClassName;
        }

        public String getDescription() {
            return this.description;
        }

        public FlutterAdError getError() {
            return this.error;
        }

        public long getLatencyMillis() {
            return this.latencyMillis;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.adapterClassName, Long.valueOf(this.latencyMillis), this.description, this.error, this.adSourceName, this.adSourceId, this.adSourceInstanceName, this.adSourceInstanceId});
        }

        public FlutterAdapterResponseInfo(String str, long j, String str2, Map<String, String> map, FlutterAdError flutterAdError, String str3, String str4, String str5, String str6) {
            this.adapterClassName = str;
            this.latencyMillis = j;
            this.description = str2;
            this.adUnitMapping = map;
            this.error = flutterAdError;
            this.adSourceName = str3;
            this.adSourceId = str4;
            this.adSourceInstanceName = str5;
            this.adSourceInstanceId = str6;
        }
    }
}
