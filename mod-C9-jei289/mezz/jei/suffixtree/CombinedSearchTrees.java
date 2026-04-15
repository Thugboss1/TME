// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.suffixtree;

import it.unimi.dsi.fastutil.ints.IntCollection;
import java.util.Iterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.ArrayList;
import java.util.List;

public class CombinedSearchTrees implements ISearchTree
{
    private final List<ISearchTree> searchTrees;
    
    public CombinedSearchTrees() {
        this.searchTrees = new ArrayList<ISearchTree>();
    }
    
    @Override
    public IntSet search(final String word) {
        IntSet searchResults = (IntSet)new IntOpenHashSet(0);
        for (final ISearchTree searchTree : this.searchTrees) {
            final IntSet search = searchTree.search(word);
            searchResults = union(searchResults, search);
        }
        return searchResults;
    }
    
    public void addSearchTree(final ISearchTree searchTree) {
        this.searchTrees.add(searchTree);
    }
    
    private static IntSet union(final IntSet set1, final IntSet set2) {
        if (set1.size() > set2.size()) {
            set1.addAll((IntCollection)set2);
            return set1;
        }
        set2.addAll((IntCollection)set1);
        return set2;
    }
}
