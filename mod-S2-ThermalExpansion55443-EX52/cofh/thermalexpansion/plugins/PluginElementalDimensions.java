// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import java.util.Collections;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class PluginElementalDimensions extends PluginTEBase
{
    public static final String MOD_ID = "elementaldimensions";
    public static final String MOD_NAME = "Elemental Dimensions";
    
    public PluginElementalDimensions() {
        super("elementaldimensions", "Elemental Dimensions");
    }
    
    @Override
    public void initializeDelegate() {
        CentrifugeManager.addDefaultMobRecipe(this.modId + ":ed_blaster", Arrays.asList(new ItemStack(Items.field_151072_bj), ItemHelper.cloneStack(ItemMaterial.dustSulfur)), Arrays.asList(50, 25), 10);
        CentrifugeManager.addDefaultMobRecipe(this.modId + ":ed_dirtzombie", Arrays.asList(new ItemStack(Items.field_151078_bh, 2), this.getItemStack("waterrune_part1")), Arrays.asList(50, 5), 5);
        CentrifugeManager.addDefaultMobRecipe(this.modId + ":ed_ghost", Collections.singletonList(this.getItemStack("spiritrune_part1")), Collections.singletonList(25), 5);
        CentrifugeManager.addDefaultMobRecipe(this.modId + ":ed_guard", Collections.singletonList(this.getItemStack("earthrune")), Collections.singletonList(5), 5);
        CentrifugeManager.addDefaultMobRecipe(this.modId + ":ed_spirit", Arrays.asList(new ItemStack(Items.field_151078_bh, 2), this.getItemStack("firerune_part1"), this.getItemStack("firerune_part3")), Arrays.asList(50, 5, 5), 5);
        CentrifugeManager.addDefaultMobRecipe(this.modId + ":ed_watercreep", Collections.singletonList(this.getItemStack("airrune_part1")), Collections.singletonList(5), 5);
    }
}
