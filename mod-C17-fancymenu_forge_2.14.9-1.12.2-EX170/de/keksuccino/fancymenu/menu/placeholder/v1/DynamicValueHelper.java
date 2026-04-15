// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v1;

import java.util.HashMap;
import de.keksuccino.konkrete.Konkrete;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraft.client.multiplayer.ServerData;
import de.keksuccino.fancymenu.menu.servers.ServerCache;
import net.minecraft.client.resources.I18n;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import de.keksuccino.fancymenu.menu.button.ButtonMimeHandler;
import java.util.List;
import de.keksuccino.konkrete.file.FileUtils;
import de.keksuccino.konkrete.math.MathUtils;
import java.io.File;
import java.util.Iterator;
import de.keksuccino.fancymenu.api.placeholder.PlaceholderTextContainer;
import de.keksuccino.fancymenu.api.placeholder.PlaceholderTextRegistry;
import java.util.Calendar;
import de.keksuccino.konkrete.input.StringUtils;
import net.minecraft.client.Minecraft;
import java.util.Map;

@Deprecated
public class DynamicValueHelper
{
    public static Map<String, RandomTextPackage> randomTextIntervals;
    
    @Deprecated
    public static String convertFromRaw(String in) {
        int width = 0;
        int height = 0;
        final String playername = Minecraft.func_71410_x().func_110432_I().func_111285_a();
        final String playeruuid = Minecraft.func_71410_x().func_110432_I().func_148255_b();
        final String mcversion = "1.12.2";
        if (Minecraft.func_71410_x().field_71462_r != null) {
            width = Minecraft.func_71410_x().field_71462_r.field_146294_l;
            height = Minecraft.func_71410_x().field_71462_r.field_146295_m;
        }
        in = StringUtils.convertFormatCodes(in, "&", "§");
        in = in.replace("%guiwidth%", "" + width);
        in = in.replace("%guiheight%", "" + height);
        in = in.replace("%playername%", playername);
        in = in.replace("%playeruuid%", playeruuid);
        in = in.replace("%mcversion%", mcversion);
        in = replaceModVersionPlaceolder(in);
        final int loaded = getLoadedMods();
        in = in.replace("%loadedmods%", "" + loaded);
        int total = getTotalMods();
        if (total < loaded) {
            total = loaded;
        }
        in = in.replace("%totalmods%", "" + total);
        in = replaceLocalsPlaceolder(in);
        in = replaceServerMOTD(in);
        in = replaceServerMotdFirstLine(in);
        in = replaceServerMotdSecondLine(in);
        in = replaceServerPing(in);
        in = replaceServerVersion(in);
        in = replaceServerPlayerCount(in);
        in = replaceServerStatus(in);
        if (in.contains("ram%")) {
            final long i = Runtime.getRuntime().maxMemory();
            final long j = Runtime.getRuntime().totalMemory();
            final long k = Runtime.getRuntime().freeMemory();
            final long l = j - k;
            in = in.replace("%percentram%", l * 100L / i + "%");
            in = in.replace("%usedram%", "" + bytesToMb(l));
            in = in.replace("%maxram%", "" + bytesToMb(i));
        }
        if (in.contains("%realtime")) {
            final Calendar c = Calendar.getInstance();
            in = in.replace("%realtimeyear%", "" + c.get(1));
            in = in.replace("%realtimemonth%", formatToFancyDateTime(c.get(2) + 1));
            in = in.replace("%realtimeday%", formatToFancyDateTime(c.get(5)));
            in = in.replace("%realtimehour%", formatToFancyDateTime(c.get(11)));
            in = in.replace("%realtimeminute%", formatToFancyDateTime(c.get(12)));
            in = in.replace("%realtimesecond%", formatToFancyDateTime(c.get(13)));
        }
        in = replaceVanillaButtonLabelPlaceolder(in);
        in = replaceRandomTextValue(in);
        for (final PlaceholderTextContainer p : PlaceholderTextRegistry.getPlaceholders()) {
            in = p.replacePlaceholders(in);
        }
        return in;
    }
    
    @Deprecated
    public static boolean containsDynamicValues(final String in) {
        final String s = convertFromRaw(in);
        return !s.equals(in);
    }
    
    private static String replaceRandomTextValue(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%randomtext:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String value = blank.split(":", 2)[1];
                    if (!value.contains(":")) {
                        continue;
                    }
                    final String pathString = value.split(":", 2)[0];
                    File path = new File(pathString);
                    if (!path.exists() || !path.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        path = new File(Minecraft.func_71410_x().field_71412_D, pathString);
                    }
                    final String intervalString = value.split(":", 2)[1];
                    if (!MathUtils.isLong(intervalString) || !path.isFile() || !path.getPath().toLowerCase().endsWith(".txt")) {
                        continue;
                    }
                    long interval = Long.parseLong(intervalString) * 1000L;
                    if (interval < 0L) {
                        interval = 0L;
                    }
                    final long currentTime = System.currentTimeMillis();
                    RandomTextPackage p;
                    if (DynamicValueHelper.randomTextIntervals.containsKey(path.getPath())) {
                        p = DynamicValueHelper.randomTextIntervals.get(path.getPath());
                    }
                    else {
                        p = new RandomTextPackage();
                        DynamicValueHelper.randomTextIntervals.put(path.getPath(), p);
                    }
                    if ((interval > 0L || p.currentText == null) && p.lastChange + interval <= currentTime) {
                        p.lastChange = currentTime;
                        final List<String> txtLines = FileUtils.getFileLines(path);
                        if (!txtLines.isEmpty()) {
                            p.currentText = txtLines.get(MathUtils.getRandomNumberInRange(0, txtLines.size() - 1));
                        }
                        else {
                            p.currentText = null;
                        }
                    }
                    if (p.currentText != null) {
                        in = in.replace(s, p.currentText);
                    }
                    else {
                        in = in.replace(s, "");
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceVanillaButtonLabelPlaceolder(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%vanillabuttonlabel:")) {
                final String blank = s.substring(1, s.length() - 1);
                final String buttonLocator = blank.split(":", 2)[1];
                final ButtonData d = ButtonMimeHandler.getButton(buttonLocator);
                if (d != null) {
                    in = in.replace(s, d.getButton().field_146126_j);
                }
                else {
                    in = in.replace(s, "§c[unable to get button label]");
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceLocalsPlaceolder(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%local:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String localizationKey = blank.split(":", 2)[1];
                    String localized = Locals.localize(localizationKey, new String[0]);
                    if (localized.equals(localizationKey)) {
                        localized = I18n.func_135052_a(localizationKey, new Object[0]);
                        if (localized == null) {
                            localized = localizationKey;
                        }
                    }
                    in = in.replace(s, localized);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceServerVersion(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%serverversion:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String ip = blank.split(":", 2)[1];
                    final ServerData sd = ServerCache.getServer(ip);
                    if (sd == null) {
                        continue;
                    }
                    if (sd.field_82822_g != null) {
                        in = in.replace(s, sd.field_82822_g);
                    }
                    else {
                        in = in.replace(s, "---");
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceServerStatus(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%serverstatus:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String ip = blank.split(":", 2)[1];
                    final ServerData sd = ServerCache.getServer(ip);
                    if (sd == null) {
                        continue;
                    }
                    if (sd.field_78844_e > -1L) {
                        in = in.replace(s, "§aOnline");
                    }
                    else {
                        in = in.replace(s, "§cOffline");
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceServerPlayerCount(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%serverplayercount:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String ip = blank.split(":", 2)[1];
                    final ServerData sd = ServerCache.getServer(ip);
                    if (sd == null) {
                        continue;
                    }
                    if (sd.field_78846_c != null) {
                        in = in.replace(s, "" + sd.field_78846_c);
                    }
                    else {
                        in = in.replace(s, "0/0");
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceServerPing(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%serverping:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String ip = blank.split(":", 2)[1];
                    final ServerData sd = ServerCache.getServer(ip);
                    if (sd == null) {
                        continue;
                    }
                    in = in.replace(s, "" + sd.field_78844_e);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceServerMOTD(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%servermotd:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String ip = blank.split(":", 2)[1];
                    final ServerData sd = ServerCache.getServer(ip);
                    if (sd == null) {
                        continue;
                    }
                    if (sd.field_78843_d != null) {
                        in = in.replace(s, sd.field_78843_d);
                    }
                    else {
                        in = in.replace(s, "");
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceServerMotdFirstLine(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%servermotd_line1:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String ip = blank.split(":", 2)[1];
                    final ServerData sd = ServerCache.getServer(ip);
                    if (sd == null) {
                        continue;
                    }
                    if (sd.field_78843_d != null) {
                        final List<String> lines = splitMotdLines(sd.field_78843_d);
                        if (!lines.isEmpty()) {
                            in = in.replace(s, lines.get(0));
                        }
                        else {
                            in = in.replace(s, "");
                        }
                    }
                    else {
                        in = in.replace(s, "");
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    private static String replaceServerMotdSecondLine(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%servermotd_line2:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String ip = blank.split(":", 2)[1];
                    final ServerData sd = ServerCache.getServer(ip);
                    if (sd == null) {
                        continue;
                    }
                    if (sd.field_78843_d != null) {
                        final List<String> lines = splitMotdLines(sd.field_78843_d);
                        if (lines.size() >= 2) {
                            in = in.replace(s, lines.get(1));
                        }
                        else {
                            in = in.replace(s, "");
                        }
                    }
                    else {
                        in = in.replace(s, "");
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    protected static List<String> splitMotdLines(final String motd) {
        final List<String> l = new ArrayList<String>();
        try {
            if (motd.contains("\n")) {
                l.addAll(Arrays.asList(motd.split("\n")));
            }
            else {
                l.add(motd);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return l;
    }
    
    private static String replaceModVersionPlaceolder(String in) {
        try {
            for (final String s : getReplaceablesWithValue(in, "%version:")) {
                if (s.contains(":")) {
                    final String blank = s.substring(1, s.length() - 1);
                    final String mod = blank.split(":", 2)[1];
                    if (!Loader.isModLoaded(mod)) {
                        continue;
                    }
                    final ModContainer c = getModContainerById(mod);
                    if (c == null) {
                        continue;
                    }
                    final String version = c.getVersion();
                    in = in.replace(s, version);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return in;
    }
    
    protected static List<String> getReplaceablesWithValue(final String in, final String placeholderBase) {
        final List<String> l = new ArrayList<String>();
        try {
            if (in.contains(placeholderBase)) {
                int index = -1;
                for (int i = 0; i < in.length(); ++i) {
                    final String s = "" + in.charAt(i);
                    if (s.equals("%")) {
                        if (index == -1) {
                            index = i;
                        }
                        else {
                            final String sub = in.substring(index, i + 1);
                            if (sub.startsWith(placeholderBase) && sub.endsWith("%")) {
                                l.add(sub);
                            }
                            index = -1;
                        }
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return l;
    }
    
    private static ModContainer getModContainerById(final String modid) {
        try {
            for (final ModContainer c : Loader.instance().getActiveModList()) {
                if (c.getModId().equals(modid)) {
                    return c;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private static int getTotalMods() {
        try {
            int i = 0;
            if (Konkrete.isOptifineLoaded) {
                ++i;
            }
            return Loader.instance().getModList().size() + i;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    private static int getLoadedMods() {
        try {
            int i = 0;
            if (Konkrete.isOptifineLoaded) {
                ++i;
            }
            return Loader.instance().getActiveModList().size() + 1;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    private static String formatToFancyDateTime(final int in) {
        String s = "" + in;
        if (s.length() < 2) {
            s = "0" + s;
        }
        return s;
    }
    
    private static long bytesToMb(final long bytes) {
        return bytes / 1024L / 1024L;
    }
    
    static {
        DynamicValueHelper.randomTextIntervals = new HashMap<String, RandomTextPackage>();
    }
    
    @Deprecated
    public static class RandomTextPackage
    {
        public String currentText;
        public long lastChange;
        
        public RandomTextPackage() {
            this.currentText = null;
            this.lastChange = 0L;
        }
    }
}
