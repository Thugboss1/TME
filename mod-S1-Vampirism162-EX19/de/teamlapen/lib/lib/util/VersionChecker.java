// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.net.URLConnection;
import java.net.HttpURLConnection;
import java.io.UnsupportedEncodingException;
import net.minecraftforge.fml.common.Loader;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.io.InputStream;
import java.util.Collections;
import java.util.ArrayList;
import com.google.gson.Gson;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import com.google.common.io.ByteStreams;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.URL;
import de.teamlapen.lib.VampLib;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.FMLCommonHandler;

public class VersionChecker implements Runnable
{
    private static final String TAG = "VersionChecker";
    private static final int MAX_HTTP_REDIRECTS;
    private final boolean stats;
    private final String UPDATE_FILE_URL;
    private final VersionInfo versionInfo;
    private final String currentVersion;
    
    protected VersionChecker(final String update_file_url, final String currentVersion, final boolean stats) {
        this.UPDATE_FILE_URL = update_file_url;
        this.currentVersion = currentVersion;
        this.versionInfo = new VersionInfo(currentVersion);
        if (stats) {
            this.stats = (FMLCommonHandler.instance().getEffectiveSide().isClient() ? Minecraft.func_71410_x().func_70002_Q() : FMLCommonHandler.instance().getMinecraftServerInstance().func_70002_Q());
        }
        else {
            this.stats = false;
        }
    }
    
    @Deprecated
    public static VersionInfo executeVersionCheck(final String updateUrl, final String currentVersion) {
        final VersionChecker checker = new VersionChecker(updateUrl, currentVersion, false);
        new Thread(checker).start();
        return checker.versionInfo;
    }
    
    public static VersionInfo executeVersionCheck(final String updateUrl, final String currentVersion, final boolean stats) {
        final VersionChecker checker = new VersionChecker(updateUrl, currentVersion, stats);
        new Thread(checker).start();
        return checker.versionInfo;
    }
    
    @Override
    public void run() {
        VampLib.log.i("VersionChecker", "Starting version check at %s", this.UPDATE_FILE_URL);
        final String fullUrl = this.stats ? (this.UPDATE_FILE_URL + this.getStatsString()) : this.UPDATE_FILE_URL;
        try {
            final URL url = new URL(fullUrl);
            this.check(url);
        }
        catch (final MalformedURLException e) {
            VampLib.log.e("VersionChecker", e, "Failed to parse update file url (%s)", fullUrl);
        }
        catch (final IOException e2) {
            if (e2 instanceof ConnectException) {
                VampLib.log.e("VersionChecker", "Failed to connect to version check url %s", this.UPDATE_FILE_URL);
            }
            else {
                VampLib.log.e("VersionChecker", e2, "Failed to perform version check", new Object[0]);
            }
        }
        catch (final JsonSyntaxException e3) {
            VampLib.log.e("VersionChecker", (Throwable)e3, "Failed to parse update file. It seems not well formatted", new Object[0]);
        }
        this.versionInfo.checked = true;
    }
    
    private void check(final URL url) throws IOException, JsonSyntaxException {
        final InputStream con = this.openUrlStream(url);
        final String data = new String(ByteStreams.toByteArray(con), StandardCharsets.UTF_8);
        con.close();
        final Map<String, Object> json = (Map<String, Object>)new Gson().fromJson(data, (Class)Map.class);
        final Map<String, String> promos = json.get("promos");
        this.versionInfo.homePage = json.get("homepage");
        final String rec = promos.get("1.12.2-recommended");
        final String lat = promos.get("1.12.2-latest");
        final Version current = Version.parse(this.currentVersion);
        if (current == null) {
            VampLib.log.w("VersionChecker", "Failed to parse current version (%s), aborting version check", this.currentVersion);
            return;
        }
        this.versionInfo.currentVersion = current;
        Version possibleTarget = null;
        if (current.type == Version.TYPE.RELEASE) {
            if (rec != null) {
                possibleTarget = Version.parse(rec);
            }
        }
        else if (lat != null) {
            possibleTarget = Version.parse(lat);
        }
        if (possibleTarget == null) {
            VampLib.log.i("VersionChecker", "Did not find a version of type %s for %s (%s)", current.type, "1.12.2", (current.type == Version.TYPE.RELEASE) ? rec : lat);
            return;
        }
        final int res = possibleTarget.compareTo(current);
        if (res <= 0) {
            return;
        }
        final List<String> changes = new ArrayList<String>();
        final Map<String, String> tmp = json.get("1.12.2");
        if (tmp != null) {
            final List<Version> ordered = new ArrayList<Version>();
            for (final String key : tmp.keySet()) {
                final Version ver = Version.parse(key);
                if (ver != null && ver.compareTo(current) > 0 && ver.compareTo(possibleTarget) < 1) {
                    ordered.add(ver);
                }
            }
            Collections.sort(ordered);
            for (final Version ver2 : ordered) {
                if (ver2.type == Version.TYPE.RELEASE || current.type != Version.TYPE.RELEASE) {
                    changes.add(ver2.name + ":\n" + tmp.get(ver2.name));
                }
            }
        }
        else {
            VampLib.log.i("VersionChecker", "No changelog provided for new version %s", possibleTarget.name);
        }
        possibleTarget.setChanges(changes);
        final Map<String, Object> downloads = json.get("downloads");
        if (downloads != null) {
            final Map<String, String> tmp2 = downloads.get("1.12.2");
            if (tmp2 != null) {
                final String download = tmp2.get(possibleTarget.name);
                if (download != null) {
                    possibleTarget.setUrl(download);
                }
            }
        }
        if (possibleTarget.getUrl() == null) {
            VampLib.log.i("VersionChecker", "No download link provided for new version %s", possibleTarget.name);
        }
        if (VampLib.inDev) {
            VampLib.log.d("VersionChecker", "Found new version %s, but in dev", possibleTarget);
        }
        else {
            VampLib.log.i("VersionChecker", "Found new version %s", possibleTarget);
            this.versionInfo.newVersion = possibleTarget;
        }
    }
    
    private String getStatsString() {
        try {
            final String b = "?current=" + URLEncoder.encode(this.currentVersion.trim(), "UTF-8") + '&' + "mc=" + URLEncoder.encode("1.12.2", "UTF-8") + '&' + "count=" + URLEncoder.encode("" + Loader.instance().getActiveModList().size(), "UTF-8") + '&' + "side=" + (FMLCommonHandler.instance().getEffectiveSide().isClient() ? "client" : "server");
            return b;
        }
        catch (final UnsupportedEncodingException e) {
            return "";
        }
    }
    
    private InputStream openUrlStream(final URL url) throws IOException {
        URL currentUrl = url;
        int redirects = 0;
        while (redirects < VersionChecker.MAX_HTTP_REDIRECTS) {
            final URLConnection c = currentUrl.openConnection();
            if (c instanceof HttpURLConnection) {
                final HttpURLConnection huc = (HttpURLConnection)c;
                huc.setInstanceFollowRedirects(false);
                final int responseCode = huc.getResponseCode();
                if (responseCode >= 300 && responseCode <= 399) {
                    Label_0106: {
                        try {
                            final String loc = huc.getHeaderField("Location");
                            currentUrl = new URL(currentUrl, loc);
                            break Label_0106;
                        }
                        finally {
                            huc.disconnect();
                        }
                        return c.getInputStream();
                    }
                    ++redirects;
                    continue;
                }
            }
            return c.getInputStream();
        }
        throw new IOException("Too many redirects while trying to fetch " + url);
    }
    
    static {
        MAX_HTTP_REDIRECTS = Integer.getInteger("http.maxRedirects", 20);
    }
    
    public static class VersionInfo
    {
        private Version newVersion;
        private Version currentVersion;
        private boolean checked;
        private String homePage;
        
        public VersionInfo(final String current) {
            this.checked = false;
            this.currentVersion = Version.parse(current);
            if (this.currentVersion == null) {
                this.currentVersion = new Version("current", 0, 0, 0, Version.TYPE.TEST, null);
            }
        }
        
        @Nonnull
        public Version getCurrentVersion() {
            return this.currentVersion;
        }
        
        @Nullable
        public String getHomePage() {
            return this.homePage;
        }
        
        @Nullable
        public Version getNewVersion() {
            return this.newVersion;
        }
        
        public boolean isChecked() {
            return this.checked;
        }
        
        public boolean isNewVersionAvailable() {
            return this.newVersion != null;
        }
    }
    
    public static class Version implements Comparable<Version>
    {
        public final String name;
        @Nullable
        public final String extra;
        private final TYPE type;
        private final int main;
        private final int major;
        private final int minor;
        private String url;
        private List<String> changes;
        
        @Nullable
        public static Version parse(String version) {
            final String name = version;
            try {
                int i = version.indexOf(43);
                String extra = null;
                if (i != -1) {
                    extra = version.substring(i);
                    version = version.substring(0, i);
                }
                i = version.indexOf(46);
                final int main = Integer.parseInt(version.substring(0, i));
                version = version.substring(i + 1);
                i = version.indexOf(46);
                final int major = Integer.parseInt(version.substring(0, i));
                version = version.substring(i + 1);
                i = version.indexOf(45);
                if (i == -1) {
                    i = version.length();
                }
                final int minor = Integer.parseInt(version.substring(0, i));
                TYPE type = TYPE.RELEASE;
                if (version.contains("alpha")) {
                    type = TYPE.ALPHA;
                }
                else if (version.contains("beta")) {
                    type = TYPE.BETA;
                    i = version.indexOf(46, version.indexOf("beta"));
                    extra = version.substring(i + 1);
                }
                else if (version.contains("test")) {
                    type = TYPE.TEST;
                }
                return new Version(name, main, major, minor, type, extra);
            }
            catch (final NumberFormatException | StringIndexOutOfBoundsException e) {
                VampLib.log.e("VersionChecker", e, "Failed to parse version %s", name);
                return null;
            }
        }
        
        public Version(final String name, final int main, final int major, final int minor, final TYPE type, @Nullable final String extra) {
            this.name = name;
            this.main = main;
            this.major = major;
            this.minor = minor;
            this.type = type;
            this.extra = extra;
        }
        
        @Override
        public int compareTo(@Nonnull final Version version) {
            if (version.main > this.main) {
                return -1;
            }
            if (version.main < this.main) {
                return 1;
            }
            if (version.major > this.major) {
                return -1;
            }
            if (version.major < this.major) {
                return 1;
            }
            if (version.minor > this.minor) {
                return -1;
            }
            if (version.minor < this.minor) {
                return 1;
            }
            final int i = this.type.compare(version.type);
            if (i != 0) {
                return i;
            }
            if (this.type == TYPE.BETA) {
                try {
                    final int cb = Integer.parseInt(this.extra);
                    final int nb = Integer.parseInt(version.extra);
                    if (nb > cb) {
                        return -1;
                    }
                    if (nb < cb) {
                        return 1;
                    }
                }
                catch (final NumberFormatException e) {
                    VampLib.log.e("VersionChecker", e, "Failed to parse beta number (%s)", this.extra);
                }
                return 0;
            }
            if (this.type == TYPE.ALPHA && this.extra != null && version.extra != null) {
                return this.compareDate(this.extra, version.extra);
            }
            return 0;
        }
        
        public List<String> getChanges() {
            return this.changes;
        }
        
        public void setChanges(final List<String> changes) {
            this.changes = changes;
        }
        
        @Nullable
        public String getUrl() {
            return this.url;
        }
        
        public void setUrl(final String url) {
            this.url = url;
        }
        
        public boolean isTestVersion() {
            return this.type == TYPE.ALPHA || this.type == TYPE.TEST;
        }
        
        @Override
        public String toString() {
            return "Version{main=" + this.main + ", major=" + this.major + ", minor=" + this.minor + ", type=" + this.type + ", name='" + this.name + '\'' + ", url='" + this.url + '\'' + '}';
        }
        
        private int compareDate(final String one, final String two) {
            try {
                final String[] ones = one.split("-");
                final String[] twos = two.split("-");
                for (int i = 0; i < ones.length && i < twos.length; ++i) {
                    final int o = Integer.parseInt(ones[i]);
                    final int t = Integer.parseInt(twos[i]);
                    if (t > o) {
                        return -1;
                    }
                    if (t < o) {
                        return 1;
                    }
                }
            }
            catch (final Exception e) {
                VampLib.log.e("VersionChecker", e, "Failed to parse date %s/%s", one, two);
            }
            return 0;
        }
        
        enum TYPE
        {
            RELEASE(0), 
            BETA(1), 
            ALPHA(2), 
            TEST(3);
            
            public final int ORDER;
            
            private TYPE(final int pos) {
                this.ORDER = pos;
            }
            
            public int compare(final TYPE type) {
                if (type.ORDER < this.ORDER) {
                    return -1;
                }
                if (type.ORDER > this.ORDER) {
                    return 1;
                }
                return 0;
            }
        }
    }
}
