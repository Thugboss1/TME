// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.mods;

import java.util.Objects;
import java.util.Iterator;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import crafttweaker.mc1120.brackets.BracketHandlerItem;
import net.minecraft.item.Item;
import java.util.List;
import java.util.ArrayList;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.fml.common.ModContainer;
import crafttweaker.api.mods.IMod;

public class MCMod implements IMod
{
    private final ModContainer mod;
    
    public MCMod(final ModContainer mod) {
        this.mod = mod;
    }
    
    @Override
    public String getId() {
        return this.mod.getModId();
    }
    
    @Override
    public String getName() {
        return this.mod.getName();
    }
    
    @Override
    public String getVersion() {
        return this.mod.getVersion();
    }
    
    @Override
    public String getDescription() {
        return this.mod.getMetadata().description;
    }
    
    @Override
    public IItemStack[] getItems() {
        final List<IItemStack> stacks = new ArrayList<IItemStack>();
        Item item = null;
        final List<Item> items = BracketHandlerItem.getItemNames().values().stream().filter(item -> item.getRegistryName().func_110624_b().equals(this.mod.getModId())).collect((Collector<? super Item, ?, List<Item>>)Collectors.toList());
        final Iterator<Item> iterator = items.iterator();
        while (iterator.hasNext()) {
            item = iterator.next();
            if (item == null) {
                continue;
            }
            final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)list);
            for (final ItemStack stack : list) {
                stacks.add(CraftTweakerMC.getIItemStack(stack));
            }
        }
        return stacks.toArray(new IItemStack[0]);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCMod mcMod = (MCMod)o;
        return Objects.equals(this.mod, mcMod.mod);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mod);
    }
}
