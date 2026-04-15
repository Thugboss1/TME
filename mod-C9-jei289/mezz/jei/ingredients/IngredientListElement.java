// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import mezz.jei.util.Translator;
import java.util.Locale;
import java.util.HashSet;
import java.util.Set;
import mezz.jei.util.LegacyUtil;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.ArrayList;
import javax.annotation.Nullable;
import mezz.jei.util.Log;
import mezz.jei.startup.IModIdHelper;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.regex.Pattern;
import mezz.jei.gui.ingredients.IIngredientListElement;

public class IngredientListElement<V> implements IIngredientListElement<V>
{
    private static final Pattern SPACE_PATTERN;
    private final V ingredient;
    private final int orderIndex;
    private final IIngredientHelper<V> ingredientHelper;
    private final IIngredientRenderer<V> ingredientRenderer;
    private final String displayName;
    private final List<String> modIds;
    private final List<String> modNames;
    private final String resourceId;
    private boolean visible;
    
    @Nullable
    public static <V> IngredientListElement<V> create(final V ingredient, final IIngredientHelper<V> ingredientHelper, final IIngredientRenderer<V> ingredientRenderer, final IModIdHelper modIdHelper, final int orderIndex) {
        try {
            return new IngredientListElement<V>(ingredient, orderIndex, ingredientHelper, ingredientRenderer, modIdHelper);
        }
        catch (final RuntimeException e) {
            try {
                final String ingredientInfo = ingredientHelper.getErrorInfo(ingredient);
                Log.get().warn("Found a broken ingredient {}", (Object)ingredientInfo, (Object)e);
            }
            catch (final RuntimeException e2) {
                Log.get().warn("Found a broken ingredient.", (Throwable)e2);
            }
            return null;
        }
    }
    
    protected IngredientListElement(final V ingredient, final int orderIndex, final IIngredientHelper<V> ingredientHelper, final IIngredientRenderer<V> ingredientRenderer, final IModIdHelper modIdHelper) {
        this.visible = true;
        this.ingredient = ingredient;
        this.orderIndex = orderIndex;
        this.ingredientHelper = ingredientHelper;
        this.ingredientRenderer = ingredientRenderer;
        final String displayModId = ingredientHelper.getDisplayModId(ingredient);
        final String modId = ingredientHelper.getModId(ingredient);
        (this.modIds = new ArrayList<String>()).add(displayModId);
        if (!modId.equals(displayModId)) {
            this.modIds.add(modId);
        }
        this.modNames = this.modIds.stream().map((Function<? super Object, ?>)modIdHelper::getModNameForModId).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        this.displayName = IngredientInformation.getDisplayName(ingredient, ingredientHelper);
        this.resourceId = LegacyUtil.getResourceId(ingredient, ingredientHelper);
    }
    
    @Override
    public final V getIngredient() {
        return this.ingredient;
    }
    
    @Override
    public int getOrderIndex() {
        return this.orderIndex;
    }
    
    @Override
    public IIngredientHelper<V> getIngredientHelper() {
        return this.ingredientHelper;
    }
    
    @Override
    public IIngredientRenderer<V> getIngredientRenderer() {
        return this.ingredientRenderer;
    }
    
    @Override
    public final String getDisplayName() {
        return this.displayName;
    }
    
    @Override
    public String getModNameForSorting() {
        return this.modNames.get(0);
    }
    
    @Override
    public Set<String> getModNameStrings() {
        final Set<String> modNameStrings = new HashSet<String>();
        for (int i = 0; i < this.modIds.size(); ++i) {
            final String modId = this.modIds.get(i);
            final String modName = this.modNames.get(i);
            addModNameStrings(modNameStrings, modId, modName);
        }
        return modNameStrings;
    }
    
    private static void addModNameStrings(final Set<String> modNames, final String modId, final String modName) {
        final String modNameLowercase = modName.toLowerCase(Locale.ENGLISH);
        final String modNameNoSpaces = IngredientListElement.SPACE_PATTERN.matcher(modNameLowercase).replaceAll("");
        final String modIdNoSpaces = IngredientListElement.SPACE_PATTERN.matcher(modId).replaceAll("");
        modNames.add(modId);
        modNames.add(modNameNoSpaces);
        modNames.add(modIdNoSpaces);
    }
    
    @Override
    public final List<String> getTooltipStrings() {
        final String modName = this.modNames.get(0);
        final String modId = this.modIds.get(0);
        final String modNameLowercase = modName.toLowerCase(Locale.ENGLISH);
        final String displayNameLowercase = Translator.toLowercaseWithLocale(this.displayName);
        return IngredientInformation.getTooltipStrings(this.ingredient, this.ingredientRenderer, (Set<String>)ImmutableSet.of((Object)modId, (Object)modNameLowercase, (Object)displayNameLowercase, (Object)this.resourceId));
    }
    
    @Override
    public Collection<String> getOreDictStrings() {
        final Collection<String> oreDictNames = this.ingredientHelper.getOreDictNames(this.ingredient);
        return oreDictNames.stream().map(s -> s.toLowerCase(Locale.ENGLISH)).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
    }
    
    @Override
    public Collection<String> getCreativeTabsStrings() {
        final Collection<String> creativeTabsStrings = this.ingredientHelper.getCreativeTabNames(this.ingredient);
        return creativeTabsStrings.stream().map((Function<? super String, ?>)Translator::toLowercaseWithLocale).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
    }
    
    @Override
    public Collection<String> getColorStrings() {
        return IngredientInformation.getColorStrings(this.ingredient, this.ingredientHelper);
    }
    
    @Override
    public String getResourceId() {
        return this.resourceId;
    }
    
    @Override
    public boolean isVisible() {
        return this.visible;
    }
    
    @Override
    public void setVisible(final boolean visible) {
        this.visible = visible;
    }
    
    static {
        SPACE_PATTERN = Pattern.compile("\\s");
    }
}
