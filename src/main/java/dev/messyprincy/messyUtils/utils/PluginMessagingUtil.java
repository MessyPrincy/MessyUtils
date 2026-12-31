package dev.messyprincy.messyUtils.utils;

public class PluginMessagingUtil {
    public static final String PROXY_CHANNEL = "messyvelocity:message";
    private static boolean proxyEnabled;
    private static boolean luckPermsEnabled;

    public static void setProxyEnabled(boolean b) {
        proxyEnabled = b;
    }

    public static boolean isProxyEnabled() {
        return proxyEnabled;
    }

    public static void setLuckPermsEnabled(boolean b) {
        luckPermsEnabled = b;
    }

    public static boolean isLuckPermsEnabled() {
        return luckPermsEnabled;
    }
}
