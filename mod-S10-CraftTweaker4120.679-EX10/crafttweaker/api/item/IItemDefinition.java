// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.creativetabs.ICreativeTab;
import crafttweaker.api.oredict.IOreDictEntry;
import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IItemDefinition")
@ZenRegister
public interface IItemDefinition
{
    @ZenGetter("id")
    String getId();
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("owner")
    String getOwner();
    
    @ZenMethod
    IItemStack makeStack(@Optional final int p0);
    
    @ZenGetter("ores")
    List<IOreDictEntry> getOres();
    
    @ZenGetter("defaultInstance")
    IItemStack getDefaultInstance();
    
    @ZenMethod
    void setHarvestLevel(final String p0, final int p1);
    
    @ZenGetter("creativeTab")
    ICreativeTab getCreativeTab();
    
    @ZenSetter("creativeTab")
    void setCreativeTab(final ICreativeTab p0);
    
    @ZenGetter("creativeTabs")
    ICreativeTab[] getCreativeTabs();
    
    @ZenMethod
    void setNoRepair();
    
    @ZenGetter("canItemEditBlocks")
    boolean canItemEditBlocks();
    
    @ZenGetter("itemEnchantability")
    int getItemEnchantability();
    
    @ZenMethod
    void setContainerItem(final IItemDefinition p0);
    
    @ZenGetter("subItems")
    List<IItemStack> getSubItems();
    
    @ZenMethod
    List<IItemStack> getSubItems(final ICreativeTab p0);
    
    @ZenMethod
    int getItemBurnTime(final IItemStack p0);
    
    Object getInternal();
}
