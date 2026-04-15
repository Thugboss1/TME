// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import java.util.regex.Matcher;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.Arrays;
import it.unimi.dsi.fastutil.ints.IntCollection;
import mezz.jei.util.ErrorUtil;
import com.google.common.collect.ImmutableList;
import mezz.jei.startup.PlayerJoinedWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mezz.jei.config.EditModeToggleEvent;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntSet;
import mezz.jei.api.ingredients.IIngredientHelper;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import mezz.jei.util.Translator;
import java.util.Objects;
import net.minecraftforge.fml.common.ProgressManager;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Collection;
import mezz.jei.suffixtree.ISearchTree;
import mezz.jei.config.Config;
import java.util.ArrayList;
import java.util.Collections;
import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import java.util.List;
import javax.annotation.Nullable;
import mezz.jei.suffixtree.CombinedSearchTrees;
import it.unimi.dsi.fastutil.chars.Char2ObjectMap;
import mezz.jei.suffixtree.GeneralizedSuffixTree;
import mezz.jei.gui.ingredients.IIngredientListElement;
import net.minecraft.util.NonNullList;
import java.util.regex.Pattern;
import mezz.jei.gui.overlay.IIngredientGridSource;
import mezz.jei.api.IIngredientFilter;

public class IngredientFilter implements IIngredientFilter, IIngredientGridSource
{
    private static final Pattern QUOTE_PATTERN;
    private static final Pattern FILTER_SPLIT_PATTERN;
    private final IngredientBlacklistInternal blacklist;
    private final NonNullList<IIngredientListElement> elementList;
    private final GeneralizedSuffixTree searchTree;
    private final Char2ObjectMap<PrefixedSearchTree> prefixedSearchTrees;
    private final IngredientFilterBackgroundBuilder backgroundBuilder;
    private CombinedSearchTrees combinedSearchTrees;
    @Nullable
    private String filterCached;
    private List<IIngredientListElement> ingredientListCached;
    private final List<Listener> listeners;
    
    public IngredientFilter(final IngredientBlacklistInternal blacklist) {
        this.prefixedSearchTrees = (Char2ObjectMap<PrefixedSearchTree>)new Char2ObjectOpenHashMap();
        this.ingredientListCached = (List<IIngredientListElement>)Collections.emptyList();
        this.listeners = new ArrayList<Listener>();
        this.blacklist = blacklist;
        this.elementList = (NonNullList<IIngredientListElement>)NonNullList.func_191196_a();
        this.searchTree = new GeneralizedSuffixTree();
        this.createPrefixedSearchTree('@', Config::getModNameSearchMode, IIngredientListElement::getModNameStrings);
        this.createPrefixedSearchTree('#', Config::getTooltipSearchMode, IIngredientListElement::getTooltipStrings);
        this.createPrefixedSearchTree('$', Config::getOreDictSearchMode, IIngredientListElement::getOreDictStrings);
        this.createPrefixedSearchTree('%', Config::getCreativeTabSearchMode, IIngredientListElement::getCreativeTabsStrings);
        this.createPrefixedSearchTree('^', Config::getColorSearchMode, IIngredientListElement::getColorStrings);
        this.createPrefixedSearchTree('&', Config::getResourceIdSearchMode, element -> Collections.singleton(element.getResourceId()));
        this.combinedSearchTrees = buildCombinedSearchTrees(this.searchTree, (Collection<PrefixedSearchTree>)this.prefixedSearchTrees.values());
        this.backgroundBuilder = new IngredientFilterBackgroundBuilder(this.prefixedSearchTrees, this.elementList);
    }
    
    private static CombinedSearchTrees buildCombinedSearchTrees(final ISearchTree searchTree, final Collection<PrefixedSearchTree> prefixedSearchTrees) {
        final CombinedSearchTrees combinedSearchTrees = new CombinedSearchTrees();
        combinedSearchTrees.addSearchTree(searchTree);
        for (final PrefixedSearchTree prefixedTree : prefixedSearchTrees) {
            if (prefixedTree.getMode() == Config.SearchMode.ENABLED) {
                combinedSearchTrees.addSearchTree(prefixedTree.getTree());
            }
        }
        return combinedSearchTrees;
    }
    
    private void createPrefixedSearchTree(final char prefix, final PrefixedSearchTree.IModeGetter modeGetter, final PrefixedSearchTree.IStringsGetter stringsGetter) {
        final GeneralizedSuffixTree tree = new GeneralizedSuffixTree();
        final PrefixedSearchTree prefixedTree = new PrefixedSearchTree(tree, stringsGetter, modeGetter);
        this.prefixedSearchTrees.put(prefix, (Object)prefixedTree);
    }
    
    public void addIngredients(final NonNullList<IIngredientListElement> ingredients) {
        ingredients.sort((Comparator)IngredientListElementComparator.INSTANCE);
        final long modNameCount = ingredients.stream().map(IIngredientListElement::getModNameForSorting).distinct().count();
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Indexing ingredients", (int)modNameCount);
        String currentModName = null;
        for (final IIngredientListElement<?> element : ingredients) {
            final String modname = element.getModNameForSorting();
            if (!Objects.equals(currentModName, modname)) {
                currentModName = modname;
                progressBar.step(modname);
            }
            this.addIngredient(element);
        }
        ProgressManager.pop(progressBar);
    }
    
    public <V> void addIngredient(final IIngredientListElement<V> element) {
        this.updateHiddenState((IIngredientListElement<Object>)element);
        final int index = this.elementList.size();
        this.elementList.add((Object)element);
        this.searchTree.put(Translator.toLowercaseWithLocale(element.getDisplayName()), index);
        for (final PrefixedSearchTree prefixedSearchTree : this.prefixedSearchTrees.values()) {
            final Config.SearchMode searchMode = prefixedSearchTree.getMode();
            if (searchMode != Config.SearchMode.DISABLED) {
                final Collection<String> strings = prefixedSearchTree.getStringsGetter().getStrings(element);
                for (final String string : strings) {
                    prefixedSearchTree.getTree().put(string, index);
                }
            }
        }
        this.filterCached = null;
    }
    
    public void invalidateCache() {
        this.filterCached = null;
    }
    
    public <V> List<IIngredientListElement<V>> findMatchingElements(final IIngredientListElement<V> element) {
        final IIngredientHelper<V> ingredientHelper = element.getIngredientHelper();
        final V ingredient = element.getIngredient();
        final String ingredientUid = ingredientHelper.getUniqueId(ingredient);
        final Class<? extends V> ingredientClass = (Class<? extends V>)ingredient.getClass();
        final List<IIngredientListElement<V>> matchingElements = new ArrayList<IIngredientListElement<V>>();
        final IntSet matchingIndexes = this.searchTree.search(Translator.toLowercaseWithLocale(element.getDisplayName()));
        final IntIterator iterator = matchingIndexes.iterator();
        while (iterator.hasNext()) {
            final int index = iterator.nextInt();
            final IIngredientListElement matchingElement = (IIngredientListElement)this.elementList.get(index);
            final Object matchingIngredient = matchingElement.getIngredient();
            if (ingredientClass.isInstance(matchingIngredient)) {
                final V castMatchingIngredient = (V)ingredientClass.cast(matchingIngredient);
                final String matchingUid = ingredientHelper.getUniqueId(castMatchingIngredient);
                if (!ingredientUid.equals(matchingUid)) {
                    continue;
                }
                final IIngredientListElement<V> matchingElementCast = matchingElement;
                matchingElements.add(matchingElementCast);
            }
        }
        return matchingElements;
    }
    
    public void modesChanged() {
        this.combinedSearchTrees = buildCombinedSearchTrees(this.searchTree, (Collection<PrefixedSearchTree>)this.prefixedSearchTrees.values());
        this.backgroundBuilder.start();
        this.filterCached = null;
    }
    
    @SubscribeEvent
    public void onEditModeToggleEvent(final EditModeToggleEvent event) {
        this.filterCached = null;
        this.updateHidden();
    }
    
    @SubscribeEvent
    public void onPlayerJoinedWorldEvent(final PlayerJoinedWorldEvent event) {
        this.filterCached = null;
        this.updateHidden();
    }
    
    public void updateHidden() {
        for (final IIngredientListElement<?> element : this.elementList) {
            this.updateHiddenState(element);
        }
    }
    
    public <V> void updateHiddenState(final IIngredientListElement<V> element) {
        final V ingredient = element.getIngredient();
        final IIngredientHelper<V> ingredientHelper = element.getIngredientHelper();
        final boolean visible = !this.blacklist.isIngredientBlacklistedByApi(ingredient, ingredientHelper) && ingredientHelper.isIngredientOnServer(ingredient) && (Config.isEditModeEnabled() || !Config.isIngredientOnConfigBlacklist(ingredient, ingredientHelper));
        if (element.isVisible() != visible) {
            element.setVisible(visible);
            this.filterCached = null;
        }
    }
    
    @Override
    public List<IIngredientListElement> getIngredientList() {
        final String filterText = Translator.toLowercaseWithLocale(Config.getFilterText());
        if (!filterText.equals(this.filterCached)) {
            final List<IIngredientListElement> ingredientList = this.getIngredientListUncached(filterText);
            ingredientList.sort(IngredientListElementComparator.INSTANCE);
            this.ingredientListCached = (List<IIngredientListElement>)Collections.unmodifiableList((List<? extends IIngredientListElement>)ingredientList);
            this.filterCached = filterText;
        }
        return this.ingredientListCached;
    }
    
    @Override
    public ImmutableList<Object> getFilteredIngredients() {
        final List<IIngredientListElement> elements = this.getIngredientList();
        final ImmutableList.Builder<Object> builder = (ImmutableList.Builder<Object>)ImmutableList.builder();
        for (final IIngredientListElement element : elements) {
            final Object ingredient = element.getIngredient();
            builder.add(ingredient);
        }
        return (ImmutableList<Object>)builder.build();
    }
    
    @Override
    public String getFilterText() {
        return Config.getFilterText();
    }
    
    @Override
    public void setFilterText(final String filterText) {
        ErrorUtil.checkNotNull(filterText, "filterText");
        if (Config.setFilterText(filterText)) {
            this.notifyListenersOfChange();
        }
    }
    
    private List<IIngredientListElement> getIngredientListUncached(final String filterText) {
        final String[] filters = filterText.split("\\|");
        IntSet matches = null;
        for (final String filter : filters) {
            final IntSet elements = this.getElements(filter);
            if (elements != null) {
                if (matches == null) {
                    matches = elements;
                }
                else {
                    matches.addAll((IntCollection)elements);
                }
            }
        }
        final List<IIngredientListElement> matchingIngredients = new ArrayList<IIngredientListElement>();
        if (matches == null) {
            for (final IIngredientListElement element : this.elementList) {
                if (element.isVisible()) {
                    matchingIngredients.add(element);
                }
            }
        }
        else {
            final int[] matchesList = matches.toIntArray();
            Arrays.sort(matchesList);
            for (final int match : matchesList) {
                final IIngredientListElement<?> element2 = (IIngredientListElement<?>)this.elementList.get(match);
                if (element2.isVisible()) {
                    matchingIngredients.add(element2);
                }
            }
        }
        return matchingIngredients;
    }
    
    public <T> List<IIngredientListElement<T>> getMatches(final IIngredientListElement<T> ingredientListElement, final Function<IIngredientListElement<?>, String> uidFunction) {
        final String uid = uidFunction.apply(ingredientListElement);
        final List<IIngredientListElement<T>> matchingElements = this.findMatchingElements(ingredientListElement);
        final IntSet matchingIndexes = (IntSet)new IntOpenHashSet(50);
        final IntSet startingIndexes = (IntSet)new IntOpenHashSet(matchingElements.size());
        for (final IIngredientListElement matchingElement : matchingElements) {
            final int index = this.elementList.indexOf((Object)matchingElement);
            startingIndexes.add(index);
            matchingIndexes.add(index);
        }
        final IntIterator iterator = startingIndexes.iterator();
        while (iterator.hasNext()) {
            final int startingIndex = iterator.nextInt();
            for (int i = startingIndex - 1; i >= 0 && !matchingIndexes.contains(i); --i) {
                final IIngredientListElement<?> element = (IIngredientListElement<?>)this.elementList.get(i);
                final String elementWildcardId = uidFunction.apply(element);
                if (!uid.equals(elementWildcardId)) {
                    break;
                }
                matchingIndexes.add(i);
                final IIngredientListElement<T> castElement = (IIngredientListElement<T>)element;
                matchingElements.add(castElement);
            }
            for (int i = startingIndex + 1; i < this.elementList.size() && !matchingIndexes.contains(i); ++i) {
                final IIngredientListElement<?> element = (IIngredientListElement<?>)this.elementList.get(i);
                final String elementWildcardId = uidFunction.apply(element);
                if (!uid.equals(elementWildcardId)) {
                    break;
                }
                matchingIndexes.add(i);
                final IIngredientListElement<T> castElement = (IIngredientListElement<T>)element;
                matchingElements.add(castElement);
            }
        }
        return matchingElements;
    }
    
    @Nullable
    private IntSet getElements(final String filterText) {
        final Matcher filterMatcher = IngredientFilter.FILTER_SPLIT_PATTERN.matcher(filterText);
        IntSet matches = null;
        IntSet removeMatches = null;
        while (filterMatcher.find()) {
            String token = filterMatcher.group(1);
            final boolean remove = token.startsWith("-");
            if (remove) {
                token = token.substring(1);
            }
            token = IngredientFilter.QUOTE_PATTERN.matcher(token).replaceAll("");
            final IntSet searchResults = this.getSearchResults(token);
            if (searchResults != null) {
                if (remove) {
                    if (removeMatches == null) {
                        removeMatches = searchResults;
                    }
                    else {
                        removeMatches.addAll((IntCollection)searchResults);
                    }
                }
                else {
                    if (matches == null) {
                        matches = searchResults;
                    }
                    else {
                        matches = intersection(matches, searchResults);
                    }
                    if (matches.isEmpty()) {
                        break;
                    }
                    continue;
                }
            }
        }
        if (matches != null && removeMatches != null) {
            matches.removeAll((IntCollection)removeMatches);
        }
        return matches;
    }
    
    @Nullable
    private IntSet getSearchResults(String token) {
        if (token.isEmpty()) {
            return null;
        }
        final char firstChar = token.charAt(0);
        final PrefixedSearchTree prefixedSearchTree = (PrefixedSearchTree)this.prefixedSearchTrees.get(firstChar);
        if (prefixedSearchTree == null || prefixedSearchTree.getMode() == Config.SearchMode.DISABLED) {
            return this.combinedSearchTrees.search(token);
        }
        token = token.substring(1);
        if (token.isEmpty()) {
            return null;
        }
        final GeneralizedSuffixTree tree = prefixedSearchTree.getTree();
        return tree.search(token);
    }
    
    private static IntSet intersection(final IntSet set1, final IntSet set2) {
        if (set1.size() > set2.size()) {
            set2.retainAll((IntCollection)set1);
            return set2;
        }
        set1.retainAll((IntCollection)set2);
        return set1;
    }
    
    @Override
    public int size() {
        return this.getIngredientList().size();
    }
    
    @Override
    public void addListener(final Listener listener) {
        this.listeners.add(listener);
    }
    
    private void notifyListenersOfChange() {
        for (final Listener listener : this.listeners) {
            listener.onChange();
        }
    }
    
    static {
        QUOTE_PATTERN = Pattern.compile("\"");
        FILTER_SPLIT_PATTERN = Pattern.compile("(-?\".*?(?:\"|$)|\\S+)");
    }
}
