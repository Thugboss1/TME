// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.item;

import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import crafttweaker.mc1120.creativetabs.MCCreativeTab;
import crafttweaker.api.creativetabs.ICreativeTab;
import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import crafttweaker.api.oredict.IOreDictEntry;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.Optional;
import net.minecraft.item.Item;
import crafttweaker.api.item.IItemDefinition;

public class MCItemDefinition implements IItemDefinition
{
    private final String id;
    private final Item item;
    
    public MCItemDefinition(final String id, final Item item) {
        this.id = id;
        this.item = item;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public String getName() {
        return this.item.func_77658_a();
    }
    
    @Override
    public String getOwner() {
        return this.getId().split(":")[0];
    }
    
    @Override
    public IItemStack makeStack(@Optional final int meta) {
        return CraftTweakerMC.getIItemStackWildcardSize(new ItemStack(this.item, 1, meta));
    }
    
    @Override
    public List<IOreDictEntry> getOres() {
        final List<IOreDictEntry> result = new ArrayList<IOreDictEntry>();
        for (final String key : OreDictionary.getOreNames()) {
            for (final ItemStack is : OreDictionary.getOres(key)) {
                if (is.func_77973_b() == this.item) {
                    result.add(CraftTweakerAPI.oreDict.get(key));
                    break;
                }
            }
        }
        return result;
    }
    
    @Override
    public IItemStack getDefaultInstance() {
        return new MCItemStack(this.item.func_190903_i());
    }
    
    @Override
    public void setHarvestLevel(final String type, final int level) {
        this.item.setHarvestLevel(type, level);
    }
    
    @Override
    public ICreativeTab getCreativeTab() {
        return MCCreativeTab.getICreativeTab(this.item.func_77640_w());
    }
    
    @Override
    public void setCreativeTab(final ICreativeTab tab) {
        this.item.func_77637_a(CraftTweakerMC.getCreativeTabs(tab));
    }
    
    @Override
    public ICreativeTab[] getCreativeTabs() {
        final CreativeTabs[] mcTabs = this.item.getCreativeTabs();
        final ICreativeTab[] output = new ICreativeTab[mcTabs.length];
        for (int i = 0; i < output.length; ++i) {
            output[i] = MCCreativeTab.getICreativeTab(mcTabs[i]);
        }
        return output;
    }
    
    @Override
    public void setNoRepair() {
        this.item.setNoRepair();
    }
    
    @Override
    public boolean canItemEditBlocks() {
        return this.item.func_82788_x();
    }
    
    @Override
    public int getItemEnchantability() {
        return this.item.func_77619_b();
    }
    
    @Override
    public void setContainerItem(final IItemDefinition itemDef) {
        this.item.func_77642_a((Item)itemDef.getInternal());
    }
    
    @Override
    public List<IItemStack> getSubItems() {
        return this.getSubItems(this.getCreativeTab());
    }
    
    @Override
    public List<IItemStack> getSubItems(final ICreativeTab tab) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.item.func_150895_a((tab == null) ? CreativeTabs.field_78027_g : ((CreativeTabs)tab.getInternal()), (NonNullList)list);
        return list.stream().map(MCItemStack::new).collect((Collector<? super Object, ?, List<IItemStack>>)Collectors.toList());
    }
    
    @Override
    public int getItemBurnTime(final IItemStack itemStack) {
        return this.item.getItemBurnTime(CraftTweakerMC.getItemStack(itemStack));
    }
    
    @Override
    public Object getInternal() {
        return this.item;
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + ((this.item != null) ? this.item.hashCode() : 0);
        return hash;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final MCItemDefinition other = (MCItemDefinition)obj;
        return Objects.equals(this.item, other.item);
    }
}
