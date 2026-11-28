package com.chartboost.sdk.impl;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o5 {

    public static final class a extends o5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4705a;
        public final String b;
        public final Integer c;
        public final List d;
        public final b5 e;
        public final List f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Integer num, List universalAdIds, b5 companionAds, List list) {
            super(null);
            Intrinsics.checkNotNullParameter(universalAdIds, "universalAdIds");
            Intrinsics.checkNotNullParameter(companionAds, "companionAds");
            this.f4705a = str;
            this.b = str2;
            this.c = num;
            this.d = universalAdIds;
            this.e = companionAds;
            this.f = list;
        }

        public final a a(String str, String str2, Integer num, List universalAdIds, b5 companionAds, List list) {
            Intrinsics.checkNotNullParameter(universalAdIds, "universalAdIds");
            Intrinsics.checkNotNullParameter(companionAds, "companionAds");
            return new a(str, str2, num, universalAdIds, companionAds, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f4705a, aVar.f4705a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f);
        }

        public int hashCode() {
            String str = this.f4705a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.c;
            int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
            List list = this.f;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "CompanionCreative(id=" + this.f4705a + ", adId=" + this.b + ", sequence=" + this.c + ", universalAdIds=" + this.d + ", companionAds=" + this.e + ", creativeExtensions=" + this.f + ")";
        }

        public static /* synthetic */ a a(a aVar, String str, String str2, Integer num, List list, b5 b5Var, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.f4705a;
            }
            if ((i & 2) != 0) {
                str2 = aVar.b;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                num = aVar.c;
            }
            Integer num2 = num;
            if ((i & 8) != 0) {
                list = aVar.d;
            }
            List list3 = list;
            if ((i & 16) != 0) {
                b5Var = aVar.e;
            }
            b5 b5Var2 = b5Var;
            if ((i & 32) != 0) {
                list2 = aVar.f;
            }
            return aVar.a(str, str3, num2, list3, b5Var2, list2);
        }

        public final b5 a() {
            return this.e;
        }

        public /* synthetic */ a(String str, String str2, Integer num, List list, b5 b5Var, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, num, list, b5Var, (i & 32) != 0 ? null : list2);
        }
    }

    public static final class b extends o5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4706a;
        public final String b;
        public final Integer c;
        public final List d;
        public final pb e;
        public final List f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Integer num, List universalAdIds, pb linear, List list) {
            super(null);
            Intrinsics.checkNotNullParameter(universalAdIds, "universalAdIds");
            Intrinsics.checkNotNullParameter(linear, "linear");
            this.f4706a = str;
            this.b = str2;
            this.c = num;
            this.d = universalAdIds;
            this.e = linear;
            this.f = list;
        }

        public final b a(String str, String str2, Integer num, List universalAdIds, pb linear, List list) {
            Intrinsics.checkNotNullParameter(universalAdIds, "universalAdIds");
            Intrinsics.checkNotNullParameter(linear, "linear");
            return new b(str, str2, num, universalAdIds, linear, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f4706a, bVar.f4706a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f);
        }

        public int hashCode() {
            String str = this.f4706a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.c;
            int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
            List list = this.f;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "LinearCreative(id=" + this.f4706a + ", adId=" + this.b + ", sequence=" + this.c + ", universalAdIds=" + this.d + ", linear=" + this.e + ", creativeExtensions=" + this.f + ")";
        }

        public static /* synthetic */ b a(b bVar, String str, String str2, Integer num, List list, pb pbVar, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.f4706a;
            }
            if ((i & 2) != 0) {
                str2 = bVar.b;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                num = bVar.c;
            }
            Integer num2 = num;
            if ((i & 8) != 0) {
                list = bVar.d;
            }
            List list3 = list;
            if ((i & 16) != 0) {
                pbVar = bVar.e;
            }
            pb pbVar2 = pbVar;
            if ((i & 32) != 0) {
                list2 = bVar.f;
            }
            return bVar.a(str, str3, num2, list3, pbVar2, list2);
        }

        public final pb a() {
            return this.e;
        }
    }

    public o5() {
    }

    public /* synthetic */ o5(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
