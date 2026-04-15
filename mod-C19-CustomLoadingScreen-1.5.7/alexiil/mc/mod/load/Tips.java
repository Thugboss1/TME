// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
import java.util.List;

public class Tips
{
    private static final List<String> tips;
    private static boolean anyTips;
    
    public static void load() {
        final File f = new File("config/customloadingscreen_tips.txt");
        if (!f.exists()) {
            try {
                f.createNewFile();
            }
            catch (final IOException io) {
                io.printStackTrace();
            }
        }
        try (final BufferedReader br = new BufferedReader(new FileReader(f))) {
            load(parseTips(br));
        }
        catch (final FileNotFoundException e) {
            CLSLog.info("No tip file found at " + f);
        }
        catch (final IOException e2) {
            CLSLog.warn("Failed to load the tips file: " + f, e2);
        }
    }
    
    public static void load(final List<String> from) {
        Tips.tips.clear();
        Tips.tips.addAll(from);
        Collections.shuffle(Tips.tips);
        if (Tips.tips.isEmpty()) {
            Tips.tips.add("Tips file was empty!");
            Tips.anyTips = false;
        }
        else {
            Tips.anyTips = true;
        }
    }
    
    public static void parseTips(final BufferedReader from, final List<String> to) throws IOException {
        String line;
        while ((line = from.readLine()) != null) {
            if (!line.isEmpty()) {
                if (line.startsWith("#")) {
                    continue;
                }
                to.add(line);
            }
        }
    }
    
    public static List<String> parseTips(final BufferedReader from) throws IOException {
        final List<String> list = new ArrayList<String>();
        parseTips(from, list);
        return list;
    }
    
    public static String getFirstTip() {
        return Tips.tips.get(0);
    }
    
    public static boolean hasAnyTips() {
        return Tips.anyTips;
    }
    
    public static int getTipCount() {
        return Tips.tips.size();
    }
    
    @Nullable
    public static String getTipAt(final int index) {
        if (index < 0 || index >= Tips.tips.size()) {
            return null;
        }
        return Tips.tips.get(index);
    }
    
    public static String getTip(int index) {
        final int count = Tips.tips.size();
        if (index < 0) {
            index = index % count + count;
        }
        if (index >= count) {
            index %= count;
        }
        return Tips.tips.get(index);
    }
    
    public static String getTip(final long index) {
        return getTip((int)index);
    }
    
    static {
        tips = new ArrayList<String>();
        Tips.anyTips = false;
        Tips.tips.add("Tips haven't been loaded yet!");
    }
}
