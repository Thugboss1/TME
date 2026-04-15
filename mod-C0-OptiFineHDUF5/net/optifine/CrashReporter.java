// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import net.optifine.shaders.Shaders;
import java.util.Map;
import net.optifine.http.FileUploadThread;
import java.util.HashMap;
import net.optifine.http.IFileUploadListener;

public class CrashReporter
{
    public static void onCrashReport(final b crashReport, final c category) {
        try {
            final Throwable cause = crashReport.b();
            if (cause == null) {
                return;
            }
            if (cause.getClass().getName().contains(".fml.client.SplashProgress")) {
                return;
            }
            extendCrashReport(category);
            if (cause.getClass() == Throwable.class) {
                return;
            }
            final bid settings = Config.getGameSettings();
            if (settings == null) {
                return;
            }
            if (!settings.t) {
                return;
            }
            final String url = "http://optifine.net/crashReport";
            final String reportStr = makeReport(crashReport);
            final byte[] content = reportStr.getBytes("ASCII");
            final IFileUploadListener listener = new IFileUploadListener() {
                @Override
                public void fileUploadFinished(final String url, final byte[] content, final Throwable exception) {
                }
            };
            final Map headers = new HashMap();
            headers.put("OF-Version", Config.getVersion());
            headers.put("OF-Summary", makeSummary(crashReport));
            final FileUploadThread fut = new FileUploadThread(url, headers, content, listener);
            fut.setPriority(10);
            fut.start();
            Thread.sleep(1000L);
        }
        catch (final Exception e) {
            Config.dbg(e.getClass().getName() + ": " + e.getMessage());
        }
    }
    
    private static String makeReport(final b crashReport) {
        final StringBuffer sb = new StringBuffer();
        sb.append("OptiFineVersion: " + Config.getVersion() + "\n");
        sb.append("Summary: " + makeSummary(crashReport) + "\n");
        sb.append("\n");
        sb.append(crashReport.e());
        sb.append("\n");
        return sb.toString();
    }
    
    private static String makeSummary(final b crashReport) {
        final Throwable t = crashReport.b();
        if (t == null) {
            return "Unknown";
        }
        final StackTraceElement[] traces = t.getStackTrace();
        String firstTrace = "unknown";
        if (traces.length > 0) {
            firstTrace = traces[0].toString().trim();
        }
        final String sum = t.getClass().getName() + ": " + t.getMessage() + " (" + crashReport.a() + ") [" + firstTrace + "]";
        return sum;
    }
    
    public static void extendCrashReport(final c cat) {
        cat.a("OptiFine Version", (Object)Config.getVersion());
        cat.a("OptiFine Build", (Object)Config.getBuild());
        if (Config.getGameSettings() != null) {
            cat.a("Render Distance Chunks", (Object)("" + Config.getChunkViewDistance()));
            cat.a("Mipmaps", (Object)("" + Config.getMipmapLevels()));
            cat.a("Anisotropic Filtering", (Object)("" + Config.getAnisotropicFilterLevel()));
            cat.a("Antialiasing", (Object)("" + Config.getAntialiasingLevel()));
            cat.a("Multitexture", (Object)("" + Config.isMultiTexture()));
        }
        cat.a("Shaders", (Object)("" + Shaders.getShaderPackName()));
        cat.a("OpenGlVersion", (Object)("" + Config.openGlVersion));
        cat.a("OpenGlRenderer", (Object)("" + Config.openGlRenderer));
        cat.a("OpenGlVendor", (Object)("" + Config.openGlVendor));
        cat.a("CpuCount", (Object)("" + Config.getAvailableProcessors()));
    }
}
