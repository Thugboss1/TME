// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.item.ItemStack;

public class PluginTropicraft extends PluginTEBase
{
    public static final String MOD_ID = "tropicraft";
    public static final String MOD_NAME = "Tropicraft";
    
    public PluginTropicraft() {
        super("tropicraft", "Tropicraft");
    }
    
    @Override
    public void preInitDelegate() {
    }
    
    @Override
    public void initializeDelegate() {
        String plant = "flower";
        for (int i = 0; i < 15; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 3, i), ItemStack.field_190927_a, 0);
        }
        plant = "coral";
        for (int i = 0; i < 7; ++i) {
            InsolatorManager.addDefaultRecipe(this.getItemStack(plant, 1, i), this.getItemStack(plant, 2, i), ItemStack.field_190927_a, 0);
        }
    }
}
