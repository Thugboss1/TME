// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme;

import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.theme.selector.IDSelector;
import com.feed_the_beast.ftbquests.quest.theme.selector.TagSelector;
import com.feed_the_beast.ftbquests.quest.theme.selector.TypeSelector;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.theme.selector.NotSelector;
import java.util.function.Function;
import java.util.regex.Pattern;
import com.feed_the_beast.ftbquests.quest.theme.selector.AndSelector;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestShape;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import java.util.LinkedHashSet;
import java.util.Map;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftblib.FTBLibConfig;
import java.util.Comparator;
import java.util.Collection;
import com.feed_the_beast.ftbquests.quest.theme.selector.AllSelector;
import java.util.List;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftbquests.quest.theme.selector.ThemeSelector;
import java.util.HashMap;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.resource.IResourceType;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;

public class ThemeLoader implements ISelectiveResourceReloadListener
{
    public static final IResourceType TYPE;
    
    public void onResourceManagerReload(final IResourceManager resourceManager, final Predicate<IResourceType> resourcePredicate) {
        if (resourcePredicate.test(ThemeLoader.TYPE)) {
            loadTheme(resourceManager);
        }
    }
    
    public static void loadTheme(final IResourceManager resourceManager) {
        final Map<ThemeSelector, SelectorProperties> map = new HashMap<ThemeSelector, SelectorProperties>();
        try {
            for (final IResource resource : resourceManager.func_135056_b(new ResourceLocation("ftbquests", "ftb_quests_theme.txt"))) {
                parse(map, DataReader.get(resource).safeStringList());
            }
        }
        catch (final Exception ex) {}
        final QuestTheme theme = new QuestTheme();
        theme.defaults = map.remove(AllSelector.INSTANCE);
        if (theme.defaults == null) {
            theme.defaults = new SelectorProperties(AllSelector.INSTANCE);
        }
        theme.selectors.addAll(map.values());
        theme.selectors.sort(null);
        QuestTheme.instance = theme;
        if (FTBLibConfig.debugging.print_more_info) {
            FTBQuests.LOGGER.info("Theme:");
            FTBQuests.LOGGER.info("");
            FTBQuests.LOGGER.info("[*]");
            for (final Map.Entry<String, String> entry : theme.defaults.properties.entrySet()) {
                FTBQuests.LOGGER.info(entry.getKey() + ": " + theme.replaceVariables(entry.getValue(), 0));
            }
            for (final SelectorProperties selectorProperties : theme.selectors) {
                FTBQuests.LOGGER.info("");
                FTBQuests.LOGGER.info("[" + selectorProperties.selector + "]");
                for (final Map.Entry<String, String> entry2 : selectorProperties.properties.entrySet()) {
                    FTBQuests.LOGGER.info(entry2.getKey() + ": " + theme.replaceVariables(entry2.getValue(), 0));
                }
            }
        }
        final LinkedHashSet<String> list = new LinkedHashSet<String>();
        list.add("circle");
        list.add("square");
        list.add("rsquare");
        for (final String s : ThemeProperties.EXTRA_QUEST_SHAPES.get().split(",")) {
            list.add(s.trim());
        }
        QuestShape.reload(new ArrayList<String>(list));
    }
    
    private static void parse(final Map<ThemeSelector, SelectorProperties> selectorPropertyMap, final List<String> lines) {
        final List<SelectorProperties> current = new ArrayList<SelectorProperties>();
        for (String line : lines) {
            line = line.trim();
            if (!line.isEmpty()) {
                if (line.startsWith("//")) {
                    continue;
                }
                final int si;
                final int ei;
                if (line.length() > 2 && (si = line.indexOf(91)) < (ei = line.indexOf(93))) {
                    current.clear();
                    for (final String sel : line.substring(si + 1, ei).split("\\|")) {
                        final AndSelector andSelector = new AndSelector();
                        for (final String sel2 : sel.trim().split("\\&")) {
                            final ThemeSelector themeSelector = parse(Pattern.compile("\\s").matcher(sel2).replaceAll(""));
                            if (themeSelector != null) {
                                andSelector.selectors.add(themeSelector);
                            }
                        }
                        if (!andSelector.selectors.isEmpty()) {
                            final ThemeSelector selector = (andSelector.selectors.size() == 1) ? andSelector.selectors.get(0) : andSelector;
                            current.add(selectorPropertyMap.computeIfAbsent(selector, SelectorProperties::new));
                        }
                    }
                }
                else {
                    if (current.isEmpty()) {
                        continue;
                    }
                    final String[] s1 = line.split(":", 2);
                    if (s1.length != 2) {
                        continue;
                    }
                    final String k = s1[0].trim();
                    final String v = s1[1].trim();
                    if (k.isEmpty() || v.isEmpty()) {
                        continue;
                    }
                    for (final SelectorProperties selectorProperties : current) {
                        selectorProperties.properties.put(k, v);
                    }
                }
            }
        }
    }
    
    @Nullable
    private static ThemeSelector parse(final String sel) {
        if (sel.isEmpty()) {
            return null;
        }
        if (sel.equals("*")) {
            return AllSelector.INSTANCE;
        }
        if (sel.startsWith("!")) {
            final ThemeSelector s = parse(sel.substring(1));
            return (s == null) ? null : new NotSelector(s);
        }
        if (QuestObjectType.NAME_MAP.map.containsKey(sel)) {
            return new TypeSelector((QuestObjectType)QuestObjectType.NAME_MAP.get(sel));
        }
        if (sel.startsWith("#")) {
            final String s2 = sel.substring(1);
            return s2.isEmpty() ? null : new TagSelector(s2);
        }
        try {
            return new IDSelector(Long.valueOf(sel, 16).intValue());
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    static {
        TYPE = (IResourceType)new IResourceType() {};
    }
}
