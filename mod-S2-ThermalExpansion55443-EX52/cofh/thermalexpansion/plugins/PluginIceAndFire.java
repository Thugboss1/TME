// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.Blocks;
import java.util.Arrays;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;

public class PluginIceAndFire extends PluginTEBase
{
    public static final String MOD_ID = "iceandfire";
    public static final String MOD_NAME = "Ice and Fire";
    
    public PluginIceAndFire() {
        super("iceandfire", "Ice and Fire");
    }
    
    @Override
    public void initializeDelegate() {
        CentrifugeManager.addDefaultMobRecipe("iceandfire:snowvillager", Collections.singletonList(new ItemStack(Items.field_151166_bC)), Collections.singletonList(2), 0);
        CentrifugeManager.addDefaultMobRecipe("iceandfire:hippogryph", Arrays.asList(new ItemStack(Items.field_151008_G, 5), new ItemStack(Items.field_151116_aA, 5)), Arrays.asList(50, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("iceandfire:if_pixie", Collections.singletonList(this.getItemStack("pixie_dust", 2)), Collections.singletonList(50), 3);
        CentrifugeManager.addDefaultMobRecipe("iceandfire:cyclops", Arrays.asList(new ItemStack(Items.field_151116_aA, 10), new ItemStack(Items.field_179561_bm, 10), new ItemStack(Blocks.field_150325_L, 5)), Arrays.asList(50, 50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("iceandfire:siren", Arrays.asList(new ItemStack(Items.field_179563_cD, 5), new ItemStack(Items.field_179562_cC, 3), this.getItemStack("shiny_scales", 6)), Arrays.asList(50, 50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("iceandfire:hippocampus", Collections.singletonList(this.getItemStack("shiny_scales", 4)), Collections.singletonList(50), 2);
        CentrifugeManager.addDefaultMobRecipe("iceandfire:if_cockatrice", Arrays.asList(new ItemStack(Items.field_151076_bf, 3), new ItemStack(Items.field_151008_G, 3), this.getItemStack("witherbone", 2)), Arrays.asList(60, 50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("iceandfire:stymphalianbird", Arrays.asList(this.getItemStack("stymphalian_bird_feather", 5), ItemHelper.cloneStack(ItemMaterial.ingotIron, 3), ItemHelper.cloneStack(ItemMaterial.ingotBronze, 3)), Arrays.asList(70, 60, 60), 2);
    }
}
