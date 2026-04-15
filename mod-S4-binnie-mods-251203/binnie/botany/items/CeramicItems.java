// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraft.item.Item;
import binnie.botany.modules.ModuleCeramic;
import binnie.core.util.I18N;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import java.util.Locale;
import binnie.core.item.IItemMiscProvider;

public enum CeramicItems implements IItemMiscProvider
{
    MORTAR;
    
    private final String name;
    
    private CeramicItems() {
        this.name = this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final List<String> tooltip) {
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
        return new ItemStack((Item)ModuleCeramic.misc, size, this.ordinal());
    }
    
    @Override
    public boolean isActive() {
        return true;
    }
}
