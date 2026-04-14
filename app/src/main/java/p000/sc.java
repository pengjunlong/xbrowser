package p000;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URLDecoder;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class sc {

    /* renamed from: a */
    public static final Pattern f2949a;

    /* renamed from: b */
    public static final Pattern f2950b;

    /* renamed from: c */
    public static Pattern f2951c;

    /* renamed from: d */
    public static Pattern f2952d;

    /* renamed from: e */
    public static Pattern f2953e;

    /* renamed from: f */
    public static Pattern f2954f;

    /* renamed from: g */
    public static Pattern f2955g;

    /* renamed from: h */
    public static Pattern f2956h;

    /* renamed from: i */
    public static final Pattern f2957i;

    static {
        Pattern.compile("(?i)((?:http|https|file|m|content|rl|ftp|tel):\\/\\/|(?:inline|data|about|magnet|javascript|x|rl|app|[0-9]{1,20}):|(?:.*:.*@))(.*)");
        f2949a = Pattern.compile("(https?)://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]");
        f2950b = Pattern.compile("^[0-9a-zA-Z]+[0-9a-zA-Z\\.-]*\\.[0-9a-zA-Z]{2,4}$");
        Pattern.compile("[0-9a-zA-Z]+[0-9a-zA-Z\\.-]*\\.[0-9a-zA-Z]{2,4}");
        f2951c = Pattern.compile("filename=\"?([^\"';]*)\"?");
        f2952d = Pattern.compile("from=([a-z0-9]{1,20})");
        f2953e = Pattern.compile("(sogou-mobb-[a-z0-9]{1,20})");
        f2954f = Pattern.compile("traffic_source=([A-Za-z0-9]{1,8})");
        f2955g = Pattern.compile("[?&](word=|q=|p=|keyword=|text=)([^&]*)");
        f2956h = Pattern.compile("//[ \\t]{1,4}@([a-zA-Z\\-:]{1,20})[\\t ]{1,10}(.*)");
        f2957i = Pattern.compile("// ==UserScript==[\\s\\S]*// ==/UserScript==");
    }

    /* renamed from: a */
    public static String m2984a(String str, String str2) {
        StringBuilder sb;
        String str3;
        if (str.indexOf(63) > 0) {
            sb = new StringBuilder();
            sb.append(str);
            str3 = "&";
        } else {
            sb = new StringBuilder();
            sb.append(str);
            str3 = "?";
        }
        sb.append(str3);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: b */
    public static String[] m2985b(String str) {
        int indexOf;
        String[] strArr = new String[3];
        if (str.startsWith("data:") && (indexOf = str.indexOf(",")) > 0) {
            int indexOf2 = str.indexOf(";");
            if (indexOf2 > 0) {
                strArr[0] = str.substring(5, indexOf2);
                strArr[1] = str.substring(indexOf2 + 1, indexOf);
                strArr[2] = str.substring(indexOf + 1);
            } else {
                strArr[0] = str.substring(5, indexOf);
                strArr[1] = "";
                strArr[2] = str.substring(indexOf + 1);
            }
        }
        return strArr;
    }

    /* renamed from: c */
    public static String m2986c(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: d */
    public static String m2987d(String str) {
        Matcher matcher = f2951c.matcher(str.toLowerCase());
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: e */
    public static String m2988e(String str) {
        Matcher matcher = f2955g.matcher(str);
        if (matcher.find()) {
            return matcher.group(2);
        }
        return null;
    }

    /* renamed from: f */
    public static void m2989f(String str, Dictionary<String, String> dictionary) {
        if (str == null) {
            return;
        }
        try {
            StringTokenizer stringTokenizer = new StringTokenizer(str.replace('+', ' '), "&");
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                if (indexOf < 0) {
                    dictionary.put(URLDecoder.decode(nextToken), "");
                } else {
                    dictionary.put(URLDecoder.decode(nextToken.substring(0, indexOf)), URLDecoder.decode(nextToken.substring(indexOf + 1)));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static String m2990g(String str) {
        Matcher matcher = f2957i.matcher(str);
        return matcher.find() ? matcher.group(0) : "";
    }

    /* renamed from: h */
    public static String[] m2991h(String str) {
        String[] strArr = new String[2];
        Matcher matcher = f2956h.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        strArr[0] = matcher.group(1);
        strArr[1] = matcher.group(2);
        return strArr;
    }

    /* renamed from: i */
    public static String m2992i(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf >= 0) {
            Matcher matcher = Pattern.compile("(\\.[a-z0-9A-Z]{1,8})[^a-z]*").matcher(str.substring(lastIndexOf));
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return "";
    }

    /* renamed from: j */
    public static String m2993j(String str) {
        if (!TextUtils.isEmpty(str)) {
            Matcher matcher = f2949a.matcher(str);
            if (matcher.find()) {
                return matcher.group(0);
            }
        }
        return null;
    }

    /* renamed from: k */
    public static String m2994k(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0) {
            return "application/octet-stream";
        }
        String lowerCase = str.substring(lastIndexOf).toLowerCase();
        int indexOf = lowerCase.indexOf("?");
        if (indexOf > 0) {
            lowerCase = lowerCase.substring(0, indexOf);
        }
        return lowerCase.equals(".png") ? "image/png" : (lowerCase.equals(".jpg") || lowerCase.equals(".jpeg")) ? "image/jpeg" : lowerCase.equals(".js") ? "text/js" : lowerCase.equals(".json") ? "text/json" : lowerCase.equals(".xml") ? "text/xml" : lowerCase.equals(".apk") ? "application/vnd.android.package-archive" : lowerCase.equals(".pdf") ? "application/pdf" : lowerCase.equals(".mid") ? "audio/mid" : lowerCase.equals(".mp3") ? "audio/mpeg" : lowerCase.equals(".zip") ? "application/zip" : lowerCase.equals(".tgz") ? "application/x-compressed" : lowerCase.equals(".flv") ? "video/x-flv" : lowerCase.equals(".gz") ? "application/x-gzip" : lowerCase.equals(".css") ? "text/css" : lowerCase.equals(".bmp") ? "image/bmp" : lowerCase.equals(".gif") ? "image/gif" : lowerCase.equals(".svg") ? "image/svg+xml" : lowerCase.equals(".mp4") ? "video/mp4" : lowerCase.equals(".m4a") ? "audio/mp4a-latm" : lowerCase.equals(".webp") ? "image/webp" : lowerCase.equals(".txt") ? "text/plain" : (lowerCase.equals(".oga") || lowerCase.equals(".ogg")) ? "audio/ogg" : lowerCase.indexOf(".m3u") >= 0 ? "audio/x-mpegurl" : lowerCase.indexOf(".htm") >= 0 ? "text/html" : lowerCase.indexOf(".mht") >= 0 ? "message/rfc822" : lowerCase.indexOf(".webm") >= 0 ? "video/webm" : "application/octet-stream";
    }

    /* renamed from: l */
    public static String m2995l(String str, String str2) {
        return str.replaceAll("[/\\?\\- ]", "_").replaceAll("[\\uFF00-\\uFFFF,\"]", "").trim() + "_" + (m3003t(str2) + "_" + Math.abs(str2.hashCode()));
    }

    /* renamed from: m */
    public static String m2996m(String str) {
        if (str == null) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(46);
        int indexOf = str.indexOf(46);
        if (indexOf != lastIndexOf && lastIndexOf > indexOf) {
            return str.substring(indexOf + 1).trim();
        }
        return str.trim();
    }

    /* renamed from: n */
    public static String m2997n(String str) {
        int indexOf = str.indexOf(63);
        return indexOf > 0 ? str.substring(0, indexOf) : str;
    }

    /* renamed from: o */
    public static String m2998o(String str, String str2) {
        Hashtable hashtable = new Hashtable();
        m2989f(Uri.parse(str2).getQuery(), hashtable);
        return (String) hashtable.get(str);
    }

    /* renamed from: p */
    public static boolean m2999p(CharSequence charSequence) {
        return f2949a.matcher(charSequence).matches();
    }

    /* renamed from: q */
    public static String m3000q(String str, String str2, String str3) {
        String str4;
        String str5;
        StringBuilder sb;
        String lastPathSegment;
        int lastIndexOf;
        String str6 = null;
        if (TextUtils.isEmpty(str2)) {
            str4 = null;
            str5 = null;
        } else {
            str4 = m2987d(str2);
            if (str4 == null || str4.matches(".*\\.\\w{1,8}$")) {
                str5 = null;
            } else {
                str5 = str4;
                str4 = null;
            }
        }
        if (TextUtils.isEmpty(str4) && (lastPathSegment = Uri.parse(str).getLastPathSegment()) != null && (lastIndexOf = lastPathSegment.lastIndexOf(46)) > 0) {
            if (str5 == null) {
                str5 = lastPathSegment.substring(0, lastIndexOf);
            }
            String m2992i = m2992i(lastPathSegment);
            if (TextUtils.isEmpty(m2992i) && !TextUtils.isEmpty(str3)) {
                m2992i = m3001r(str3);
            }
            str6 = m2992i;
            if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                str4 = lastPathSegment;
            } else {
                str4 = str5 + str6;
            }
        }
        if (TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str3)) {
            str6 = m3001r(str3);
        }
        if (!TextUtils.isEmpty(str4) || TextUtils.isEmpty(str6)) {
            if (TextUtils.isEmpty(str4)) {
                sb = new StringBuilder();
                sb.append(Math.abs(str.hashCode()));
                sb.append(".bin");
                str4 = sb.toString();
            }
        } else if (str5 != null) {
            str4 = str5 + str6;
        } else {
            sb = new StringBuilder();
            sb.append(Math.abs(str.hashCode()));
            sb.append(str6);
            str4 = sb.toString();
        }
        return str4.length() > 200 ? str4.substring(0, 200) : str4;
    }

    /* renamed from: r */
    public static String m3001r(String str) {
        return str.indexOf("image/png") >= 0 ? ".png" : (str.indexOf("image/jpeg") >= 0 || str.indexOf("image/jpg") >= 0) ? ".jpg" : str.indexOf("image/webp") >= 0 ? ".webp" : str.indexOf("image/gif") >= 0 ? ".gif" : str.indexOf("image/svg+xml") >= 0 ? ".svg" : str.indexOf("/json") >= 0 ? ".json" : str.indexOf("text/html") >= 0 ? ".html" : (str.indexOf("text/javascript") >= 0 || str.indexOf("application/x-javascript") >= 0) ? ".js" : str.indexOf("application/vnd.android.package-archive") >= 0 ? ".apk" : str.indexOf("application/octet-stream") >= 0 ? ".bin" : str.indexOf("video/x-flv") >= 0 ? ".flv" : str.indexOf("video/mp4") >= 0 ? ".mp4" : str.indexOf("video/webm") >= 0 ? ".webm" : str.toLowerCase().indexOf("application/x-mpegurl") >= 0 ? ".m3u8" : str.indexOf("application/vnd.android-package-archive") >= 0 ? ".apk" : str.indexOf("audio/mpeg") > 0 ? ".mp3" : str.indexOf("/mp4a") > 0 ? ".m4a" : str.indexOf("/pdf") >= 0 ? ".pdf" : str.indexOf("/zip") > 0 ? ".zip" : "";
    }

    /* renamed from: s */
    public static String[] m3002s(String str) {
        String[] strArr = new String[3];
        if (str.startsWith("data:")) {
            int indexOf = str.indexOf(":");
            int indexOf2 = str.indexOf(",");
            if (indexOf > 0 && indexOf2 > 0 && indexOf2 > indexOf) {
                String substring = str.substring(indexOf + 1, indexOf2);
                int indexOf3 = substring.indexOf(";");
                if (indexOf3 > 0) {
                    strArr[0] = substring.substring(0, indexOf3);
                    strArr[1] = substring.substring(indexOf3 + 1);
                } else {
                    strArr[0] = substring;
                    strArr[1] = null;
                }
                strArr[2] = str.substring(indexOf2 + 1);
            }
        }
        return strArr;
    }

    /* renamed from: t */
    public static String m3003t(String str) {
        return m2996m(Uri.parse(str).getHost());
    }

    /* renamed from: u */
    public static String m3004u(String str) {
        Matcher matcher = Pattern.compile("<[^>]+>").matcher(str);
        while (matcher.find()) {
            str = str.replace(matcher.group(), "");
        }
        return str.replaceAll("&nbsp;", "");
    }

    /* renamed from: v */
    public static String m3005v(String str, String str2, String str3) {
        return (str.replaceAll("[/ ]", "_").replaceAll("[\\uFF00-\\uFFFF,\"]", "").trim() + "_" + str2 + str3).replaceAll(" ", "_");
    }

    /* renamed from: w */
    public static String m3006w(String str) {
        if (str == null) {
            return null;
        }
        String host = Uri.parse(str).getHost();
        if (host == null) {
            return str;
        }
        return "http://" + m2996m(host) + "/favicon.png";
    }
}
