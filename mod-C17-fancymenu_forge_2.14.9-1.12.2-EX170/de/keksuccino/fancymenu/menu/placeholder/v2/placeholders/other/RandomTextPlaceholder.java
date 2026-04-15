// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.other;

import java.util.HashMap;
import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.konkrete.file.FileUtils;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.FancyMenu;
import java.io.File;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import java.util.Map;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class RandomTextPlaceholder extends Placeholder
{
    public static Map<String, RandomTextPackage> randomTextIntervals;
    
    public RandomTextPlaceholder() {
        super("randomtext");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final String pathString = dps.values.get("path");
        final String intervalString = dps.values.get("interval");
        if (pathString != null && intervalString != null) {
            File path = new File(pathString);
            if (!path.exists() || !path.getAbsolutePath().replace("\\", "/").startsWith(FancyMenu.getGameDirectory().getAbsolutePath().replace("\\", "/"))) {
                path = new File(FancyMenu.getGameDirectory(), pathString);
            }
            if (MathUtils.isLong(intervalString) && path.isFile() && path.getPath().toLowerCase().endsWith(".txt")) {
                long interval = Long.parseLong(intervalString) * 1000L;
                if (interval < 0L) {
                    interval = 0L;
                }
                final long currentTime = System.currentTimeMillis();
                RandomTextPackage p;
                if (RandomTextPlaceholder.randomTextIntervals.containsKey(path.getPath())) {
                    p = RandomTextPlaceholder.randomTextIntervals.get(path.getPath());
                }
                else {
                    p = new RandomTextPackage();
                    RandomTextPlaceholder.randomTextIntervals.put(path.getPath(), p);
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
                    return p.currentText;
                }
                return "";
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("path");
        l.add("interval");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.variables.randomtext", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.variables.randomtext.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        dps.values.put("path", "randomtexts.txt");
        dps.values.put("interval", "10");
        return dps;
    }
    
    static {
        RandomTextPlaceholder.randomTextIntervals = new HashMap<String, RandomTextPackage>();
    }
    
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
