package com.andrerinas.openheadunit.ota;

import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Where update traffic may go. The update is installed as the system user, so every hop of every
 * update request is checked, redirects included: HTTPS on a GitHub host, and the first hop is this
 * repository's release list or one of its release assets. A release JSON that names another host,
 * or a redirect to one, is refused rather than followed.
 */
final class OtaUrls {

    static final String REPO = "andneg7/MG4Link";
    static final String RELEASES_API = "https://api.github.com/repos/" + REPO + "/releases?per_page=20";

    private static final String ASSET_PATH_PREFIX = "/" + REPO + "/releases/download/";

    /** github.com serves the asset URL and redirects it to one of the two file hosts. */
    private static final Set<String> HOSTS = new HashSet<>(Arrays.asList(
            "api.github.com",
            "github.com",
            "objects.githubusercontent.com",
            "release-assets.githubusercontent.com"
    ));

    private static final String USB_VERSION = "[0-9]+\\.[0-9]+\\.[0-9]+-usb\\.[1-9][0-9]*";

    static boolean isUsbVersion(String name) {
        return name != null && name.matches(USB_VERSION);
    }

    static boolean isUsbTag(String tag) {
        return tag != null && tag.startsWith("v") && isUsbVersion(tag.substring(1));
    }

    static String usbApkName(String version) {
        return "MG4Link_" + version + ".apk";
    }

    static String usbAssetUrl(String tag, String filename) {
        return "https://github.com" + ASSET_PATH_PREFIX + tag + "/" + filename;
    }

    private OtaUrls() {
    }

    /** Any hop: HTTPS, default port, no credentials in the URL, on a GitHub host. */
    static boolean isAllowedHop(URL url) {
        if (url == null || !"https".equalsIgnoreCase(url.getProtocol())) return false;
        if (url.getUserInfo() != null) return false;
        if (url.getPort() != -1 && url.getPort() != 443) return false;
        String host = url.getHost();
        return host != null && HOSTS.contains(host.toLowerCase(Locale.US));
    }

    /** The first hop: the release list, or a release asset of this repository. */
    static boolean isAllowedStart(URL url) {
        if (!isAllowedHop(url)) return false;
        if (RELEASES_API.equals(url.toString())) return true;
        String path = url.getPath();
        if (!"github.com".equalsIgnoreCase(url.getHost())
                || url.getQuery() != null || url.getRef() != null
                || path == null || !path.startsWith(ASSET_PATH_PREFIX)) return false;
        String[] parts = path.substring(ASSET_PATH_PREFIX.length()).split("/", -1);
        if (parts.length != 2 || !isUsbTag(parts[0])) return false;
        String expected = usbApkName(parts[0].substring(1));
        return expected.equals(parts[1]) || (expected + ".sha256").equals(parts[1]);
    }
}
