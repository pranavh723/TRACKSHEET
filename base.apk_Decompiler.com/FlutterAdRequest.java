package io.flutter.plugins.googlemobileads;

import F1.C0116a;
import F1.h;
import F1.i;
import Q1.j;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.ads.mediation.admob.AdMobAdapter;
import i2.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class FlutterAdRequest {
    private final Map<String, String> adMobExtras;
    private final String contentUrl;
    private final Integer httpTimeoutMillis;
    private final List<String> keywords;
    private final List<FlutterMediationExtras> mediationExtras;
    private final String mediationExtrasIdentifier;
    private final MediationNetworkExtrasProvider mediationNetworkExtrasProvider;
    private final List<String> neighboringContentUrls;
    private final Boolean nonPersonalizedAds;
    private final String requestAgent;

    public static class Builder {
        private Map<String, String> adMobExtras;
        private String contentUrl;
        private Integer httpTimeoutMillis;
        private List<String> keywords;
        private List<FlutterMediationExtras> mediationExtras;
        private String mediationExtrasIdentifier;
        private MediationNetworkExtrasProvider mediationNetworkExtrasProvider;
        private List<String> neighboringContentUrls;
        private Boolean nonPersonalizedAds;
        private String requestAgent;

        public FlutterAdRequest build() {
            return new FlutterAdRequest(this.keywords, this.contentUrl, this.nonPersonalizedAds, this.neighboringContentUrls, this.httpTimeoutMillis, this.mediationExtrasIdentifier, this.mediationNetworkExtrasProvider, this.adMobExtras, this.requestAgent, this.mediationExtras);
        }

        public Map<String, String> getAdMobExtras() {
            return this.adMobExtras;
        }

        public String getContentUrl() {
            return this.contentUrl;
        }

        public Integer getHttpTimeoutMillis() {
            return this.httpTimeoutMillis;
        }

        public List<String> getKeywords() {
            return this.keywords;
        }

        public List<FlutterMediationExtras> getMediationExtras() {
            return this.mediationExtras;
        }

        public String getMediationExtrasIdentifier() {
            return this.mediationExtrasIdentifier;
        }

        public MediationNetworkExtrasProvider getMediationNetworkExtrasProvider() {
            return this.mediationNetworkExtrasProvider;
        }

        public List<String> getNeighboringContentUrls() {
            return this.neighboringContentUrls;
        }

        public Boolean getNonPersonalizedAds() {
            return this.nonPersonalizedAds;
        }

        public String getRequestAgent() {
            return this.requestAgent;
        }

        public Builder setAdMobExtras(Map<String, String> map) {
            this.adMobExtras = map;
            return this;
        }

        public Builder setContentUrl(String str) {
            this.contentUrl = str;
            return this;
        }

        public Builder setHttpTimeoutMillis(Integer num) {
            this.httpTimeoutMillis = num;
            return this;
        }

        public Builder setKeywords(List<String> list) {
            this.keywords = list;
            return this;
        }

        public Builder setMediationExtras(List<FlutterMediationExtras> list) {
            this.mediationExtras = list;
            return this;
        }

        public Builder setMediationNetworkExtrasIdentifier(String str) {
            this.mediationExtrasIdentifier = str;
            return this;
        }

        public Builder setMediationNetworkExtrasProvider(MediationNetworkExtrasProvider mediationNetworkExtrasProvider2) {
            this.mediationNetworkExtrasProvider = mediationNetworkExtrasProvider2;
            return this;
        }

        public Builder setNeighboringContentUrls(List<String> list) {
            this.neighboringContentUrls = list;
            return this;
        }

        public Builder setNonPersonalizedAds(Boolean bool) {
            this.nonPersonalizedAds = bool;
            return this;
        }

        public Builder setRequestAgent(String str) {
            this.requestAgent = str;
            return this;
        }
    }

    public FlutterAdRequest(List<String> list, String str, Boolean bool, List<String> list2, Integer num, String str2, MediationNetworkExtrasProvider mediationNetworkExtrasProvider2, Map<String, String> map, String str3, List<FlutterMediationExtras> list3) {
        this.keywords = list;
        this.contentUrl = str;
        this.nonPersonalizedAds = bool;
        this.neighboringContentUrls = list2;
        this.httpTimeoutMillis = num;
        this.mediationExtrasIdentifier = str2;
        this.mediationNetworkExtrasProvider = mediationNetworkExtrasProvider2;
        this.adMobExtras = map;
        this.requestAgent = str3;
        this.mediationExtras = list3;
    }

    private <T extends C0116a> void addNetworkExtras(C0116a aVar, String str) {
        HashMap hashMap = new HashMap();
        List<FlutterMediationExtras> list = this.mediationExtras;
        if (list != null) {
            for (FlutterMediationExtras mediationExtras2 : list) {
                Pair<Class<Object>, Bundle> mediationExtras3 = mediationExtras2.getMediationExtras();
                hashMap.put((Class) mediationExtras3.first, (Bundle) mediationExtras3.second);
            }
        } else {
            MediationNetworkExtrasProvider mediationNetworkExtrasProvider2 = this.mediationNetworkExtrasProvider;
            if (mediationNetworkExtrasProvider2 != null) {
                hashMap.putAll(mediationNetworkExtrasProvider2.getMediationExtras(str, this.mediationExtrasIdentifier));
            }
        }
        Map<String, String> map = this.adMobExtras;
        Class<AdMobAdapter> cls = AdMobAdapter.class;
        if (map != null && !map.isEmpty()) {
            Bundle bundle = new Bundle();
            for (Map.Entry next : this.adMobExtras.entrySet()) {
                bundle.putString((String) next.getKey(), (String) next.getValue());
            }
            hashMap.put(cls, bundle);
        }
        Boolean bool = this.nonPersonalizedAds;
        if (bool != null && bool.booleanValue()) {
            Bundle bundle2 = (Bundle) hashMap.get(cls);
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putString("npa", "1");
            hashMap.put(cls, bundle2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            aVar.a((Bundle) entry.getValue(), (Class) entry.getKey());
        }
    }

    public i asAdRequest(String str) {
        h hVar = (h) updateAdRequestBuilder(new C0116a(), str);
        hVar.getClass();
        return new i(hVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlutterAdRequest)) {
            return false;
        }
        FlutterAdRequest flutterAdRequest = (FlutterAdRequest) obj;
        if (!Objects.equals(this.keywords, flutterAdRequest.keywords) || !Objects.equals(this.contentUrl, flutterAdRequest.contentUrl) || !Objects.equals(this.nonPersonalizedAds, flutterAdRequest.nonPersonalizedAds) || !Objects.equals(this.neighboringContentUrls, flutterAdRequest.neighboringContentUrls) || !Objects.equals(this.httpTimeoutMillis, flutterAdRequest.httpTimeoutMillis) || !Objects.equals(this.mediationExtrasIdentifier, flutterAdRequest.mediationExtrasIdentifier) || !Objects.equals(this.mediationNetworkExtrasProvider, flutterAdRequest.mediationNetworkExtrasProvider) || !Objects.equals(this.adMobExtras, flutterAdRequest.adMobExtras) || !Objects.equals(this.mediationExtras, flutterAdRequest.mediationExtras)) {
            return false;
        }
        return true;
    }

    public Map<String, String> getAdMobExtras() {
        return this.adMobExtras;
    }

    public String getContentUrl() {
        return this.contentUrl;
    }

    public Integer getHttpTimeoutMillis() {
        return this.httpTimeoutMillis;
    }

    public List<String> getKeywords() {
        return this.keywords;
    }

    public List<FlutterMediationExtras> getMediationExtras() {
        return this.mediationExtras;
    }

    public String getMediationExtrasIdentifier() {
        return this.mediationExtrasIdentifier;
    }

    public List<String> getNeighboringContentUrls() {
        return this.neighboringContentUrls;
    }

    public Boolean getNonPersonalizedAds() {
        return this.nonPersonalizedAds;
    }

    public String getRequestAgent() {
        return this.requestAgent;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.keywords, this.contentUrl, this.nonPersonalizedAds, this.neighboringContentUrls, this.httpTimeoutMillis, this.mediationExtrasIdentifier, this.mediationNetworkExtrasProvider, this.mediationExtras});
    }

    public <T extends C0116a> C0116a updateAdRequestBuilder(C0116a aVar, String str) {
        List<String> list = this.keywords;
        if (list != null) {
            for (String add : list) {
                ((HashSet) aVar.f1912a.f2849d).add(add);
            }
        }
        String str2 = this.contentUrl;
        if (str2 != null) {
            aVar.getClass();
            y.f(str2, "Content URL must be non-empty.");
            int length = str2.length();
            Object[] objArr = {512, Integer.valueOf(str2.length())};
            if (length <= 512) {
                aVar.f1912a.j = str2;
            } else {
                throw new IllegalArgumentException(String.format("Content URL must not exceed %d in length.  Provided length was %d.", objArr));
            }
        }
        addNetworkExtras(aVar, str);
        List<String> list2 = this.neighboringContentUrls;
        if (list2 != null) {
            ArrayList arrayList = (ArrayList) aVar.f1912a.f2857m;
            arrayList.clear();
            for (String next : list2) {
                if (TextUtils.isEmpty(next)) {
                    j.i("neighboring content URL should not be null or empty");
                } else {
                    arrayList.add(next);
                }
            }
        }
        Integer num = this.httpTimeoutMillis;
        if (num != null) {
            aVar.f1912a.f2847b = num.intValue();
        }
        aVar.f1912a.f2856l = this.requestAgent;
        return aVar;
    }
}
