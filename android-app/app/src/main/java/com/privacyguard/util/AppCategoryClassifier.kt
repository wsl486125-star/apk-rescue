package com.privacyguard.util

import java.util.Locale

/** 应用类别。 */
enum class AppCategory(val label: String, val emoji: String) {
    SOCIAL("社交通讯", "💬"),
    SHOPPING("购物电商", "🛒"),
    ENTERTAINMENT("影音娱乐", "🎬"),
    NAVIGATION("地图导航", "🗺️"),
    FINANCE("金融支付", "💰"),
    TOOLS("系统工具", "🔧"),
    NEWS("新闻资讯", "📰"),
    HEALTH("运动健康", "❤️"),
    GAME("游戏", "🎮"),
    OTHER("其他应用", "📱"),
}

/**
 * 应用类别分类器：按包名/应用名关键词归类。
 * 与原反编译实现一致的规则表。
 */
object AppCategoryClassifier {

    private val packageRules = mapOf(
        AppCategory.SOCIAL to listOf(
            "wechat", "weixin", "qq", "tencent.im", "weibo", "douyin", "tiktok",
            "instagram", "facebook", "twitter", "discord", "telegram", "whatsapp",
            "line", "dingtalk", "feishu"
        ),
        AppCategory.SHOPPING to listOf(
            "taobao", "tmall", "jd", "pinduoduo", "meituan", "eleme", "amazon",
            "suning", "kaola", "xiaohongshu", "dewu"
        ),
        AppCategory.ENTERTAINMENT to listOf(
            "youku", "iqiyi", "bilibili", "mango", "netflix", "youtube",
            "tencent.qqlive", "kugou", "kuwo", "netease.cloudmusic", "spotify",
            "douyu", "huya"
        ),
        AppCategory.NAVIGATION to listOf(
            "amap", "gaode", "baidu.mapapp", "maps", "didi", "ctrip", "qunar", "meituan.travel"
        ),
        AppCategory.FINANCE to listOf(
            "alipay", "wechat.pay", "yinhang", "bank", "zhifubao", "unionpay", "licai", "fund"
        ),
        AppCategory.TOOLS to listOf(
            "cleanmaster", "360", "baidu.input", "sogou", "iflytek", "filemanager", "browser"
        ),
        AppCategory.NEWS to listOf(
            "toutiao", "sohu", "sina", "netease.news", "baidu.news", "jinritoutiao", "pengpai"
        ),
        AppCategory.HEALTH to listOf(
            "keep", "codoon", "ledongli", "health", "meiyou", "bohe", "dayima"
        ),
        AppCategory.GAME to listOf(
            "game", "games", "tencent.tmgp", "mihoyo", "netease.fantasywestward"
        ),
    )

    fun classify(packageName: String, appName: String): AppCategory {
        val lowerPkg = packageName.lowercase(Locale.ROOT)
        val lowerName = appName.lowercase(Locale.ROOT)
        for ((category, keywords) in packageRules) {
            if (keywords.any { lowerPkg.contains(it) || lowerName.contains(it) }) {
                return category
            }
        }
        return AppCategory.OTHER
    }
}
