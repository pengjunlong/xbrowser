package p000;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class qc {

    /* renamed from: a */
    public static Pattern f2714a = Pattern.compile("([^/\\\\]+)_([0-9]{1,3})(\\.\\w{1,5})?$");

    /* renamed from: b */
    public static final HashMap<String, String> f2715b;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        f2715b = hashMap;
        hashMap.put("FFD8FFE0", "image/jpeg");
        f2715b.put("89504E47", "image/png");
        f2715b.put("47494638", "image/gif");
        f2715b.put("49492A00", "image/tif");
        f2715b.put("424D", "image/bmp");
        f2715b.put("255044462D312E", "application/pdf");
        f2715b.put("52617221", "application/x-rar-compressed");
        f2715b.put("57415645", "audio/x-wav");
        f2715b.put("41564920", "video/x-msvideo");
        f2715b.put("1F8B08", "application/x-gzip");
        f2715b.put("", "");
    }

    /* renamed from: a */
    public static String m2774a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String upperCase = Integer.toHexString(b & 255).toUpperCase();
            if (upperCase.length() < 2) {
                sb.append(0);
            }
            sb.append(upperCase);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static void m2775b(String str) {
        File file = new File(str);
        if (file.isDirectory() || file.getParentFile().isDirectory()) {
            return;
        }
        file.getParentFile().mkdirs();
    }

    /* renamed from: c */
    public static boolean m2776c(File file, File file2) {
        if (file.isDirectory() || file2.isDirectory()) {
            return false;
        }
        return m2777d(new FileInputStream(file), new FileOutputStream(file2));
    }

    /* renamed from: d */
    public static boolean m2777d(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                outputStream.flush();
                outputStream.close();
                inputStream.close();
                return true;
            }
            outputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: e */
    public static boolean m2778e(File file, File file2) {
        if (!file.isDirectory()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File[] listFiles = file.listFiles();
        for (int i = 0; i < listFiles.length; i++) {
            if (listFiles[i].isFile()) {
                m2776c(listFiles[i], new File(file2.getPath() + "//" + listFiles[i].getName()));
            } else if (listFiles[i].isDirectory()) {
                m2778e(listFiles[i], new File(file2.getPath() + "//" + listFiles[i].getName()));
            }
        }
        return true;
    }

    /* renamed from: f */
    public static Intent m2779f(Context context, String str) {
        Uri fromFile;
        File file = new File(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        String m2994k = sc.m2994k(str);
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setFlags(1);
            fromFile = FileProvider.m187e(context, context.getPackageName() + ".fileProvider", file);
        } else {
            intent.addFlags(268435456);
            fromFile = Uri.fromFile(file);
        }
        intent.setDataAndType(fromFile, m2994k);
        return intent;
    }

    /* renamed from: g */
    public static Intent m2780g(Context context, String str) {
        Uri parse;
        Intent intent = new Intent("android.intent.action.SEND");
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("android.intent.extra.SUBJECT", str);
            intent.setType(sc.m2994k(str));
            File file = new File(str);
            if (Build.VERSION.SDK_INT >= 24) {
                intent.setFlags(1);
                parse = FileProvider.m187e(context, context.getPackageName() + ".fileProvider", file);
            } else {
                intent.addFlags(268435456);
                parse = Uri.parse("file://" + str);
            }
            intent.putExtra("android.intent.extra.STREAM", parse);
        }
        return intent;
    }

    /* renamed from: h */
    public static boolean m2781h(File file) {
        File[] listFiles;
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory()) {
                    m2781h(listFiles[i]);
                } else {
                    listFiles[i].delete();
                }
            }
        }
        return file.delete();
    }

    /* renamed from: i */
    public static void m2782i(String str) {
        new File(str).delete();
    }

    /* renamed from: j */
    public static String m2783j(String str) {
        return str.indexOf(47) >= 0 ? str.substring(0, str.lastIndexOf("/")) : "";
    }

    /* renamed from: k */
    public static String m2784k(String str) {
        return str.indexOf(47) >= 0 ? str.substring(str.lastIndexOf("/") + 1) : str;
    }

    /* renamed from: l */
    public static boolean m2785l(String str) {
        if (str != null) {
            return new File(str).getAbsoluteFile().exists();
        }
        return false;
    }

    /* renamed from: m */
    public static int m2786m(String str) {
        int lastIndexOf = str.lastIndexOf(".");
        if (TextUtils.isEmpty(str) || lastIndexOf <= 0) {
            return 0;
        }
        String substring = str.substring(lastIndexOf);
        if (substring.equals(".apk")) {
            return 6;
        }
        if (substring.equals(".mht")) {
            return 4;
        }
        if (substring.equals(".html") || substring.equals(".htm")) {
            return 5;
        }
        if (substring.equals(".flv") || substring.equals(".mp4") || substring.equals(".rmvb") || substring.equals(".rm") || substring.equals(".avi") || substring.equals(".webm") || substring.equals(".mov") || substring.equals(".3gp")) {
            return 2;
        }
        if (substring.equals(".mp3") || substring.equals(".ogg") || substring.equals(".wav") || substring.equals(".aac") || substring.equals(".wma") || substring.equals(".m4a")) {
            return 3;
        }
        if (substring.equals(".png") || substring.equals(".gif") || substring.equals(".jpg") || substring.equals(".jpeg") || substring.equals(".bmp") || substring.equals(".webp")) {
            return 7;
        }
        if (substring.equals(".pdf")) {
            return 9;
        }
        if (substring.equals(".zip") || substring.equals(".gz") || substring.equals(".rar")) {
            return 10;
        }
        return (substring.equals(".txt") || substring.equals(".word") || substring.equals(".js") || substring.equals(".css")) ? 8 : 0;
    }

    /* renamed from: n */
    public static String m2787n(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf >= 0 ? str.substring(0, lastIndexOf) : str;
    }

    /* renamed from: o */
    public static boolean m2788o(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        return file.renameTo(file2);
    }

    /* renamed from: p */
    public static long m2789p(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return new File(str).length();
    }

    /* renamed from: q */
    public static String m2790q(String str) {
        Matcher matcher = f2714a.matcher(str);
        if (!matcher.find()) {
            String m2792s = m2792s(str, "1");
            return !m2785l(m2792s) ? m2792s : m2790q(m2792s);
        }
        String group = matcher.group(1);
        int parseInt = Integer.parseInt(matcher.group(2)) + 1;
        String group2 = matcher.group(3);
        if (group2 == null) {
            group2 = "";
        }
        String str2 = m2783j(str) + "/" + group + "_" + parseInt + group2;
        return !m2785l(str2) ? str2 : m2790q(str2);
    }

    /* renamed from: r */
    public static String m2791r(byte[] bArr) {
        return f2715b.get(m2774a(bArr));
    }

    /* renamed from: s */
    public static String m2792s(String str, String str2) {
        StringBuilder sb;
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf > 0) {
            String substring = str.substring(0, lastIndexOf);
            String substring2 = str.substring(lastIndexOf);
            sb = new StringBuilder();
            sb.append(substring);
            sb.append("_");
            sb.append(str2);
            sb.append(substring2);
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append("_");
            sb.append(str2);
        }
        return sb.toString();
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x004e: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:47:0x004e */
    /* renamed from: t */
    public static String m2793t(File file) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3 = null;
        try {
        } catch (Throwable th) {
            th = th;
            bufferedReader3 = bufferedReader;
        }
        try {
            try {
                bufferedReader2 = new BufferedReader(new FileReader(file));
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    stringBuffer.append(readLine);
                    stringBuffer.append("\r\n");
                }
                String stringBuffer2 = stringBuffer.toString();
                try {
                    bufferedReader2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return stringBuffer2;
            } catch (FileNotFoundException e3) {
                e = e3;
                e.printStackTrace();
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return null;
            } catch (IOException e4) {
                e = e4;
                e.printStackTrace();
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return null;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            bufferedReader2 = null;
        } catch (IOException e6) {
            e = e6;
            bufferedReader2 = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader3 != null) {
                try {
                    bufferedReader3.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: u */
    public static String m2794u(String str) {
        return m2793t(new File(str));
    }

    /* renamed from: v */
    public static byte[] m2795v(String str) {
        BufferedInputStream bufferedInputStream;
        File file = new File(str);
        if (!file.exists()) {
            throw new FileNotFoundException(str);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = bufferedInputStream.read(bArr, 0, 1024);
                if (-1 == read) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                bufferedInputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e3) {
            e = e3;
            bufferedInputStream2 = bufferedInputStream;
            e.printStackTrace();
            throw e;
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream2 = bufferedInputStream;
            try {
                bufferedInputStream2.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            byteArrayOutputStream.close();
            throw th;
        }
    }

    /* renamed from: w */
    public static boolean m2796w(byte[] bArr, File file) {
        boolean z;
        FileOutputStream fileOutputStream;
        if (file.exists()) {
            file.delete();
        }
        boolean z2 = false;
        try {
            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }
            file.createNewFile();
            z = true;
        } catch (IOException e) {
            e.printStackTrace();
            z = false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArr);
            try {
                fileOutputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            z2 = z;
        } catch (FileNotFoundException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return z2;
        } catch (IOException e7) {
            e = e7;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return z2;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            throw th;
        }
        return z2;
    }

    /* renamed from: x */
    public static boolean m2797x(byte[] bArr, String str) {
        return m2796w(bArr, new File(str));
    }

    /* renamed from: y */
    public static String m2798y(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String replaceAll = str.replaceAll(" ", "_").replaceAll("/", "_").replaceAll("\\*", "_").replaceAll("\\?", "_");
        if (replaceAll.length() <= 0) {
            return replaceAll;
        }
        char charAt = replaceAll.charAt(0);
        return replaceAll.length() > 0 ? (charAt == '+' || charAt == '.' || charAt == '-') ? replaceAll.length() > 1 ? replaceAll.substring(1) : "" : replaceAll : replaceAll;
    }
}
