// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.inventorytweaks;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Loader;
import invtweaks.api.InvTweaksAPI;
import appeng.integration.abstraction.IInvTweaks;

public class InventoryTweaksModule implements IInvTweaks
{
    InvTweaksAPI api;
    
    public InventoryTweaksModule() {
        this.api = null;
        try {
            this.api = (InvTweaksAPI)Class.forName("invtweaks.forge.InvTweaksMod", true, (ClassLoader)Loader.instance().getModClassLoader()).getField("instance").get(null);
        }
        catch (final Exception ex) {}
    }
    
    @Override
    public boolean isEnabled() {
        return this.api != null;
    }
    
    @Override
    public int compareItems(final ItemStack i, final ItemStack j) {
        return this.api.compareItems(i, j);
    }
}
