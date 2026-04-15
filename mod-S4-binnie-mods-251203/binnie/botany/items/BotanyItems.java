// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraft.item.Item;
import binnie.botany.modules.ModuleGardening;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.util.I18N;
import java.util.List;
import java.util.Locale;
import binnie.core.item.IItemMiscProvider;

public enum BotanyItems implements IItemMiscProvider
{
    POWDER_ASH, 
    POWDER_PULP, 
    POWDER_MULCH, 
    POWDER_SULPHUR, 
    POWDER_FERTILISER, 
    POWDER_COMPOST, 
    MORTAR, 
    WEEDKILLER;
    
    private final String name;
    
    private BotanyItems() {
        this.name = this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final List<String> tooltip) {
        if (this == BotanyItems.MORTAR) {
            tooltip.add(I18N.localise("item.botany.mortar.tooltip"));
        }
    }
    
    @Override
    public String getDisplayName(final ItemStack stack) {
        return I18N.localise("item.botany." + this.name + ".name");
    }
    
    @Override
    public String getModelPath() {
        return this.name;
    }
    
    @Override
    public ItemStack get(final int size) {
        return new ItemStack((Item)ModuleGardening.misc, size, this.ordinal());
    }
    
    @Override
    public boolean isActive() {
        return true;
    }
}
