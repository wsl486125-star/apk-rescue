package com.privacyguard.util;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AppCategoryClassifier.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bR \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/privacyguard/util/AppCategoryClassifier;", "", "<init>", "()V", "packageRules", "", "Lcom/privacyguard/util/AppCategoryClassifier$AppCategory;", "", "", "classify", "packageName", "appName", "AppCategory", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final class AppCategoryClassifier {
    public static final AppCategoryClassifier INSTANCE = new AppCategoryClassifier();
    private static final Map<AppCategory, List<String>> packageRules = MapsKt.mapOf(TuplesKt.to(AppCategory.SOCIAL, CollectionsKt.listOf((Object[]) new String[]{"wechat", "weixin", "qq", "tencent.im", "weibo", "douyin", "tiktok", "instagram", "facebook", "twitter", "discord", "telegram", "whatsapp", "line", "dingtalk", "feishu"})), TuplesKt.to(AppCategory.SHOPPING, CollectionsKt.listOf((Object[]) new String[]{"taobao", "tmall", "jd", "pinduoduo", "meituan", "eleme", "amazon", "suning", "kaola", "xiaohongshu", "dewu"})), TuplesKt.to(AppCategory.ENTERTAINMENT, CollectionsKt.listOf((Object[]) new String[]{"youku", "iqiyi", "bilibili", "mango", "netflix", "youtube", "tencent.qqlive", "kugou", "kuwo", "netease.cloudmusic", "spotify", "douyu", "huya"})), TuplesKt.to(AppCategory.NAVIGATION, CollectionsKt.listOf((Object[]) new String[]{"amap", "gaode", "baidu.mapapp", "maps", "didi", "ctrip", "qunar", "meituan.travel"})), TuplesKt.to(AppCategory.FINANCE, CollectionsKt.listOf((Object[]) new String[]{"alipay", "wechat.pay", "yinhang", "bank", "zhifubao", "unionpay", "licai", "fund"})), TuplesKt.to(AppCategory.TOOLS, CollectionsKt.listOf((Object[]) new String[]{"cleanmaster", "360", "baidu.input", "sogou", "iflytek", "filemanager", "browser"})), TuplesKt.to(AppCategory.NEWS, CollectionsKt.listOf((Object[]) new String[]{"toutiao", "sohu", "sina", "netease.news", "baidu.news", "jinritoutiao", "pengpai"})), TuplesKt.to(AppCategory.HEALTH, CollectionsKt.listOf((Object[]) new String[]{"keep", "codoon", "ledongli", "health", "meiyou", "bohe", "dayima"})), TuplesKt.to(AppCategory.GAME, CollectionsKt.listOf((Object[]) new String[]{"game", "games", "tencent.tmgp", "mihoyo", "netease.fantasywestward"})));
    public static final int $stable = 8;

    private AppCategoryClassifier() {
    }

    /* compiled from: AppCategoryClassifier.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/privacyguard/util/AppCategoryClassifier$AppCategory;", "", "label", "", "emoji", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getEmoji", "SOCIAL", "SHOPPING", "ENTERTAINMENT", "NAVIGATION", "FINANCE", "TOOLS", "NEWS", "HEALTH", "GAME", "OTHER", "app"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public enum AppCategory {
        SOCIAL("社交通讯", "💬"),
        SHOPPING("购物电商", "🛒"),
        ENTERTAINMENT("影音娱乐", "🎬"),
        NAVIGATION("地图导航", "🗺️"),
        FINANCE("金融支付", "💰"),
        TOOLS("系统工具", "🔧"),
        NEWS("新闻资讯", "📰"),
        HEALTH("运动健康", "❤️"),
        GAME("游戏", "🎮"),
        OTHER("其他应用", "📱");

        private final String emoji;
        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<AppCategory> getEntries() {
            return $ENTRIES;
        }

        AppCategory(String label, String emoji) {
            this.label = label;
            this.emoji = emoji;
        }

        public final String getEmoji() {
            return this.emoji;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    public final AppCategory classify(String packageName, String appName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        String lowerPkg = packageName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerPkg, "toLowerCase(...)");
        String lowerName = appName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerName, "toLowerCase(...)");
        for (Map.Entry<AppCategory, List<String>> entry : packageRules.entrySet()) {
            AppCategory category = entry.getKey();
            Iterable keywords = (List) entry.getValue();
            Iterable iterable = keywords;
            boolean z = false;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    if (StringsKt.contains$default((CharSequence) lowerPkg, (CharSequence) str, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerName, (CharSequence) str, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return category;
            }
        }
        return AppCategory.OTHER;
    }
}
