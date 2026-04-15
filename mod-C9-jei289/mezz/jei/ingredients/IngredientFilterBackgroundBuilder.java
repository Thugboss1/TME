// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import java.util.Iterator;
import java.util.Collection;
import mezz.jei.suffixtree.GeneralizedSuffixTree;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import mezz.jei.config.Config;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import mezz.jei.gui.ingredients.IIngredientListElement;
import net.minecraft.util.NonNullList;
import it.unimi.dsi.fastutil.chars.Char2ObjectMap;

public class IngredientFilterBackgroundBuilder
{
    private final Char2ObjectMap<PrefixedSearchTree> prefixedSearchTrees;
    private final NonNullList<IIngredientListElement> elementList;
    
    public IngredientFilterBackgroundBuilder(final Char2ObjectMap<PrefixedSearchTree> prefixedSearchTrees, final NonNullList<IIngredientListElement> elementList) {
        this.prefixedSearchTrees = prefixedSearchTrees;
        this.elementList = elementList;
    }
    
    public void start() {
        final boolean finished = this.run(10000);
        if (!finished) {
            MinecraftForge.EVENT_BUS.register((Object)this);
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.side == Side.CLIENT && Minecraft.func_71410_x().field_71439_g != null) {
            final boolean finished = this.run(20);
            if (!finished) {
                return;
            }
        }
        MinecraftForge.EVENT_BUS.unregister((Object)this);
    }
    
    private boolean run(final int timeoutMs) {
        final long startTime = System.currentTimeMillis();
        for (final PrefixedSearchTree prefixedTree : this.prefixedSearchTrees.values()) {
            final Config.SearchMode mode = prefixedTree.getMode();
            if (mode != Config.SearchMode.DISABLED) {
                final PrefixedSearchTree.IStringsGetter stringsGetter = prefixedTree.getStringsGetter();
                final GeneralizedSuffixTree tree = prefixedTree.getTree();
                for (int i = tree.getHighestIndex() + 1; i < this.elementList.size(); ++i) {
                    final IIngredientListElement element = (IIngredientListElement)this.elementList.get(i);
                    final Collection<String> strings = stringsGetter.getStrings(element);
                    if (strings.isEmpty()) {
                        tree.put("", i);
                    }
                    else {
                        for (final String string : strings) {
                            tree.put(string, i);
                        }
                    }
                    if (System.currentTimeMillis() - startTime >= timeoutMs) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
