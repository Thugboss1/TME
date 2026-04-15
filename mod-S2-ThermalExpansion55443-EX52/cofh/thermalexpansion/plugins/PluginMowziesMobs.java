// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Collections;
import cofh.thermalexpansion.item.ItemMorb;

public class PluginMowziesMobs extends PluginTEBase
{
    public static final String MOD_ID = "mowziesmobs";
    public static final String MOD_NAME = "Mowzie's Mobs";
    
    public PluginMowziesMobs() {
        super("mowziesmobs", "Mowzie's Mobs");
    }
    
    @Override
    public void initializeDelegate() {
        ItemMorb.addMorb("mowziesmobs:foliaath");
        ItemMorb.addMorb("mowziesmobs:ferrous_wroughtnaut");
        ItemMorb.addMorb("mowziesmobs:barako");
        ItemMorb.addMorb("mowziesmobs:frostmaw");
        CentrifugeManager.addDefaultMobRecipe("mowziesmobs:foliaath", Collections.singletonList(this.getItemStack("foliaath_seed")), Collections.singletonList(50), 10);
        CentrifugeManager.addDefaultMobRecipe("mowziesmobs:ferrous_wroughtnaut", Arrays.asList(this.getItemStack("wrought_axe"), this.getItemStack("wrought_helmet")), Arrays.asList(100, 100), 30);
        CentrifugeManager.addDefaultMobRecipe("mowziesmobs:barako", Collections.singletonList(this.getItemStack("barako_mask")), Collections.singletonList(100), 45);
        CentrifugeManager.addDefaultMobRecipe("mowziesmobs:frostmaw", Collections.singletonList(this.getItemStack("ice_crystal")), Collections.singletonList(100), 60);
    }
}
