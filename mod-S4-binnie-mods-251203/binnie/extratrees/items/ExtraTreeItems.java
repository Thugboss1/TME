// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import net.minecraft.item.Item;
import binnie.extratrees.modules.ModuleCore;
import binnie.core.util.I18N;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import binnie.core.item.IItemMiscProvider;

public enum ExtraTreeItems implements IItemMiscProvider
{
    SAWDUST("sawdust"), 
    Bark("bark"), 
    PROVEN_GEAR("proven_gear"), 
    WOOD_WAX("wood_wax"), 
    YEAST("yeast"), 
    LAGER_YEAST("yeast_lager"), 
    GRAIN_WHEAT("grain_wheat"), 
    GRAIN_BARLEY("grain_barley"), 
    GRAIN_RYE("grain_rye"), 
    GRAIN_CORN("grain_corn"), 
    GRAIN_ROASTED("grain_roasted"), 
    GLASS_FITTING("glass_fitting");
    
    private final String name;
    
    private ExtraTreeItems(final String name) {
        this.name = name;
    }
    
    @Override
    public String getModelPath() {
        return this.name;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final List<String> tooltip) {
    }
    
    @Override
    public String getDisplayName(final ItemStack stack) {
        return I18N.localise("extratrees.item." + this.name + ".name");
    }
    
    @Override
    public boolean isActive() {
        return true;
    }
    
    @Override
    public ItemStack get(final int i) {
        return new ItemStack((Item)ModuleCore.itemMisc, i, this.ordinal());
    }
}
