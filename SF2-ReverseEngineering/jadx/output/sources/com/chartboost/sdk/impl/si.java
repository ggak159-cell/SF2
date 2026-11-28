package com.chartboost.sdk.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public interface si {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f4779a = c.f4780a;

    String getValue();

    public enum a implements si {
        IGNORED("cache_ignored"),
        START("cache_start"),
        FINISH_SUCCESS("cache_finish_success"),
        FINISH_FAILURE("cache_finish_failure"),
        GET_RESPONSE_PARSING_ERROR("cache_get_response_parsing_error"),
        BID_RESPONSE_PARSING_ERROR("cache_bid_response_parsing_error"),
        ASSET_DOWNLOAD_ERROR("cache_asset_download_error"),
        REQUEST_ERROR("cache_request_error"),
        SERVER_ERROR("cache_server_error");

        public static final /* synthetic */ EnumEntries m = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return m;
        }

        a(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum i implements si {
        START("show_start"),
        FINISH_SUCCESS("show_finish_success"),
        FINISH_FAILURE("show_finish_failure"),
        UNAVAILABLE_ASSET_ERROR("show_unavailable_asset_error"),
        TIMEOUT_EVENT("show_timeout_error"),
        HTML_MISSING_MUSTACHE_ERROR("show_html_missing_mustache_error"),
        WEBVIEW_SSL_ERROR("show_webview_ssl_error"),
        WEBVIEW_ERROR("show_webview_error"),
        WEBVIEW_CRASH("show_webview_crash"),
        UNEXPECTED_DISMISS_ERROR("show_unexpected_dismiss_error"),
        REQUEST_ERROR("show_request_error"),
        CLOSE_BEFORE_TEMPLATE_SHOW_ERROR("show_close_before_template_show_error"),
        DISMISS_MISSING("dismiss_missing");

        public static final /* synthetic */ EnumEntries q = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return q;
        }

        i(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum b implements si {
        SUCCESS("click_success"),
        FAILURE("click_failure"),
        INVALID_URL_ERROR("click_invalid_url_error");

        public static final /* synthetic */ EnumEntries g = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return g;
        }

        b(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum d implements si {
        SUBCLASSING_ERROR("consent_subclassing_error"),
        DECODING_ERROR("consent_decoding_error"),
        CREATION_ERROR("consent_creation_error"),
        PERSISTED_DATA_READING_ERROR("consent_persisted_data_reading_error"),
        PERSISTENCE_ERROR("consent_persistence_error");

        public static final /* synthetic */ EnumEntries i = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return i;
        }

        d(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum g implements si {
        SUCCESS("navigation_success"),
        FAILURE("navigation_failure");

        public static final /* synthetic */ EnumEntries f = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return f;
        }

        g(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum h implements si {
        REQUEST_JSON_SERIALIZATION_ERROR("request_json_serialization_error"),
        RESPONSE_JSON_SERIALIZATION_ERROR("response_json_serialization_error"),
        RESPONSE_DATA_WRITE_ERROR("response_data_write_error"),
        DISPATCHER_EXCEPTION("network_failure_dispatcher_exception");

        public static final /* synthetic */ EnumEntries h = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return h;
        }

        h(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum j implements si {
        FINISH_SUCCESS("video_finish_success"),
        FINISH_FAILURE("video_finish_failure");

        public static final /* synthetic */ EnumEntries f = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return f;
        }

        j(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum f implements si {
        USER_AGENT_UPDATE_ERROR("user_agent_update_error"),
        PREFETCH_REQUEST_ERROR("prefetch_request_error"),
        CONFIG_REQUEST_ERROR("config_request_error"),
        INSTALL_REQUEST_ERROR("install_request_error"),
        IMPRESSION_RECORDED("impression_recorded"),
        UNSUPPORTED_OS_VERSION("unsupported_os_version"),
        TOO_MANY_EVENTS("too_many_events");

        public static final /* synthetic */ EnumEntries k = EnumEntriesKt.enumEntries(a());
        public final String b;

        public static EnumEntries b() {
            return k;
        }

        f(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public enum e implements si {
        IMPRESSION_TRACKER_FAILURE("imptracker_failure");

        public static final /* synthetic */ EnumEntries e = EnumEntriesKt.enumEntries(a());
        public final String b;

        e(String str) {
            this.b = str;
        }

        @Override // com.chartboost.sdk.impl.si
        public String getValue() {
            return this.b;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ c f4780a = new c();
        public static final Lazy b = LazyKt.lazy(a.b);

        public static final class a extends Lambda implements Function0 {
            public static final a b = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                return ArraysKt.flatten(new Object[][]{a.b().toArray(new a[0]), i.b().toArray(new i[0]), b.b().toArray(new b[0]), d.b().toArray(new d[0]), g.b().toArray(new g[0]), h.b().toArray(new h[0]), j.b().toArray(new j[0]), f.b().toArray(new f[0])});
            }
        }

        public final List a(List values) {
            Intrinsics.checkNotNullParameter(values, "values");
            List listA = a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (values.contains(((si) obj).getValue())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final List a() {
            return (List) b.getValue();
        }
    }
}
