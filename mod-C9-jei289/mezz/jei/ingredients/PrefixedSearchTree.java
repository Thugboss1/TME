// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import java.util.Collection;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.config.Config;
import mezz.jei.suffixtree.GeneralizedSuffixTree;

class PrefixedSearchTree
{
    private final GeneralizedSuffixTree tree;
    private final IStringsGetter stringsGetter;
    private final IModeGetter modeGetter;
    
    public PrefixedSearchTree(final GeneralizedSuffixTree tree, final IStringsGetter stringsGetter, final IModeGetter modeGetter) {
        this.tree = tree;
        this.stringsGetter = stringsGetter;
        this.modeGetter = modeGetter;
    }
    
    public GeneralizedSuffixTree getTree() {
        return this.tree;
    }
    
    public IStringsGetter getStringsGetter() {
        return this.stringsGetter;
    }
    
    public Config.SearchMode getMode() {
        return this.modeGetter.getMode();
    }
    
    @FunctionalInterface
    interface IModeGetter
    {
        Config.SearchMode getMode();
    }
    
    @FunctionalInterface
    interface IStringsGetter
    {
        Collection<String> getStrings(final IIngredientListElement<?> p0);
    }
}
