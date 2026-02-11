package io.flutter.plugins.googlemobileads;

import F1.C0116a;
import F1.i;
import G1.b;
import M1.A0;
import Q1.j;
import android.os.Bundle;
import android.text.TextUtils;
import io.flutter.plugins.googlemobileads.FlutterAdRequest;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class FlutterAdManagerAdRequest extends FlutterAdRequest {
    private final Map<String, String> customTargeting;
    private final Map<String, List<String>> customTargetingLists;
    private final String publisherProvidedId;

    public static class Builder extends FlutterAdRequest.Builder {
        private Map<String, String> customTargeting;
        private Map<String, List<String>> customTargetingLists;
        private String publisherProvidedId;

        public Builder setCustomTargeting(Map<String, String> map) {
            this.customTargeting = map;
            return this;
        }

        public Builder setCustomTargetingLists(Map<String, List<String>> map) {
            this.customTargetingLists = map;
            return this;
        }

        public Builder setPublisherProvidedId(String str) {
            this.publisherProvidedId = str;
            return this;
        }

        public FlutterAdManagerAdRequest build() {
            return new FlutterAdManagerAdRequest(getKeywords(), getContentUrl(), this.customTargeting, this.customTargetingLists, getNonPersonalizedAds(), getNeighboringContentUrls(), getHttpTimeoutMillis(), this.publisherProvidedId, getMediationExtrasIdentifier(), getMediationNetworkExtrasProvider(), getAdMobExtras(), getRequestAgent(), getMediationExtras());
        }
    }

    /* JADX WARNING: type inference failed for: r11v4, types: [F1.i, G1.b] */
    public b asAdManagerAdRequest(String str) {
        C0116a aVar = new C0116a();
        updateAdRequestBuilder(aVar, str);
        Map<String, String> map = this.customTargeting;
        A0 a02 = aVar.f1912a;
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                String str2 = (String) next.getKey();
                String str3 = (String) next.getValue();
                if (!TextUtils.isEmpty(str3) && str3.contains(",")) {
                    j.i("Value " + str3 + " contains invalid character ',' (comma). The server will parse it as a list of comma-separated values.");
                }
                ((Bundle) a02.f2853h).putString(str2, str3);
            }
        }
        Map<String, List<String>> map2 = this.customTargetingLists;
        if (map2 != null) {
            for (Map.Entry next2 : map2.entrySet()) {
                String str4 = (String) next2.getKey();
                List<String> list = (List) next2.getValue();
                if (list != null) {
                    for (String str5 : list) {
                        if (!TextUtils.isEmpty(str5) && str5.contains(",")) {
                            j.i("Value " + str5 + " contains invalid character ',' (comma). The server will parse it as a list of comma-separated values.");
                        }
                    }
                    ((Bundle) a02.f2853h).putString(str4, TextUtils.join(",", list));
                }
            }
        }
        String str6 = this.publisherProvidedId;
        if (str6 != null) {
            a02.f2855k = str6;
        }
        return new i(aVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlutterAdManagerAdRequest)) {
            return false;
        }
        FlutterAdManagerAdRequest flutterAdManagerAdRequest = (FlutterAdManagerAdRequest) obj;
        if (!super.equals(obj) || !Objects.equals(this.customTargeting, flutterAdManagerAdRequest.customTargeting) || !Objects.equals(this.customTargetingLists, flutterAdManagerAdRequest.customTargetingLists)) {
            return false;
        }
        return true;
    }

    public Map<String, String> getCustomTargeting() {
        return this.customTargeting;
    }

    public Map<String, List<String>> getCustomTargetingLists() {
        return this.customTargetingLists;
    }

    public String getPublisherProvidedId() {
        return this.publisherProvidedId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(super.hashCode()), this.customTargeting, this.customTargetingLists});
    }

    private FlutterAdManagerAdRequest(List<String> list, String str, Map<String, String> map, Map<String, List<String>> map2, Boolean bool, List<String> list2, Integer num, String str2, String str3, MediationNetworkExtrasProvider mediationNetworkExtrasProvider, Map<String, String> map3, String str4, List<FlutterMediationExtras> list3) {
        super(list, str, bool, list2, num, str3, mediationNetworkExtrasProvider, map3, str4, list3);
        this.customTargeting = map;
        this.customTargetingLists = map2;
        this.publisherProvidedId = str2;
    }
}
