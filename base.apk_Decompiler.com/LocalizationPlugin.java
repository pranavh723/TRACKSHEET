package io.flutter.plugin.localization;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import com.google.firebase.messaging.C2175d;
import io.flutter.embedding.engine.systemchannels.LocalizationChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class LocalizationPlugin {
    /* access modifiers changed from: private */
    public final Context context;
    private final LocalizationChannel localizationChannel;
    final LocalizationChannel.LocalizationMessageHandler localizationMessageHandler;

    public LocalizationPlugin(Context context2, LocalizationChannel localizationChannel2) {
        AnonymousClass1 r02 = new LocalizationChannel.LocalizationMessageHandler() {
            public String getStringResource(String str, String str2) {
                Context access$000 = LocalizationPlugin.this.context;
                if (str2 != null) {
                    Locale localeFromString = LocalizationPlugin.localeFromString(str2);
                    Configuration configuration = new Configuration(LocalizationPlugin.this.context.getResources().getConfiguration());
                    configuration.setLocale(localeFromString);
                    access$000 = LocalizationPlugin.this.context.createConfigurationContext(configuration);
                }
                int identifier = access$000.getResources().getIdentifier(str, "string", LocalizationPlugin.this.context.getPackageName());
                if (identifier != 0) {
                    return access$000.getResources().getString(identifier);
                }
                return null;
            }
        };
        this.localizationMessageHandler = r02;
        this.context = context2;
        this.localizationChannel = localizationChannel2;
        localizationChannel2.setLocalizationMessageHandler(r02);
    }

    public static Locale localeFromString(String str) {
        Locale.Builder builder = new Locale.Builder();
        String[] split = str.replace('_', '-').split("-");
        builder.setLanguage(split[0]);
        int i6 = 1;
        if (split.length > 1 && split[1].length() == 4) {
            builder.setScript(split[1]);
            i6 = 2;
        }
        if (split.length > i6 && split[i6].length() >= 2 && split[i6].length() <= 3) {
            builder.setRegion(split[i6]);
        }
        return builder.build();
    }

    public Locale resolveNativeLocale(List<Locale> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList = new ArrayList();
            LocaleList locales = this.context.getResources().getConfiguration().getLocales();
            int size = locales.size();
            for (int i6 = 0; i6 < size; i6++) {
                Locale locale = locales.get(i6);
                String language = locale.getLanguage();
                if (!locale.getScript().isEmpty()) {
                    language = language + "-" + locale.getScript();
                }
                if (!locale.getCountry().isEmpty()) {
                    language = language + "-" + locale.getCountry();
                }
                arrayList.add(C2175d.m(language));
                a.h();
                arrayList.add(C2175d.m(locale.getLanguage()));
                a.h();
                arrayList.add(C2175d.m(locale.getLanguage() + "-*"));
            }
            Locale n6 = Locale.lookup(arrayList, list);
            if (n6 != null) {
                return n6;
            }
            return list.get(0);
        }
        LocaleList locales2 = this.context.getResources().getConfiguration().getLocales();
        for (int i7 = 0; i7 < locales2.size(); i7++) {
            Locale locale2 = locales2.get(i7);
            for (Locale next : list) {
                if (locale2.equals(next)) {
                    return next;
                }
            }
            for (Locale next2 : list) {
                if (locale2.getLanguage().equals(next2.toLanguageTag())) {
                    return next2;
                }
            }
            for (Locale next3 : list) {
                if (locale2.getLanguage().equals(next3.getLanguage())) {
                    return next3;
                }
            }
        }
        return list.get(0);
    }

    public void sendLocalesToFlutter(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        int size = locales.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(locales.get(i6));
        }
        this.localizationChannel.sendLocales(arrayList);
    }
}
