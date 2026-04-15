// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.init.Blocks;
import java.util.Collections;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;

public class PluginMysticalWildlife extends PluginTEBase
{
    public static final String MOD_ID = "mysticalwildlife";
    public static final String MOD_NAME = "Mystical Wildlife";
    
    public PluginMysticalWildlife() {
        super("mysticalwildlife", "Mystical Wildlife");
    }
    
    @Override
    public void initializeDelegate() {
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:cicaptera_azure", Arrays.asList(this.getItemStack("cicaptera_husk", 2, 0), this.getItemStack("cicaptera_meat_raw", 1)), Arrays.asList(50, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:cicaptera_crimson", Arrays.asList(this.getItemStack("cicaptera_husk", 2, 2), this.getItemStack("cicaptera_meat_raw", 1)), Arrays.asList(50, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:cicaptera_sandy", Arrays.asList(this.getItemStack("cicaptera_husk", 2, 3), this.getItemStack("cicaptera_meat_raw", 1)), Arrays.asList(50, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:cicaptera_verdant", Arrays.asList(this.getItemStack("cicaptera_husk", 2, 1), this.getItemStack("cicaptera_meat_raw", 1)), Arrays.asList(50, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:cicaptera_wintry", Arrays.asList(this.getItemStack("cicaptera_husk", 2, 4), this.getItemStack("cicaptera_meat_raw", 1)), Arrays.asList(50, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:dusk_lurker", Arrays.asList(this.getItemStack("dusk_ash", 2), this.getItemStack("dusk_lurker_fur", 2), this.getItemStack("dusk_lurker_meat_raw", 2)), Arrays.asList(50, 50, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:krill", Collections.singletonList(this.getItemStack("krill_meat_raw", 2)), Collections.singletonList(50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:plumper", Arrays.asList(this.getItemStack("plumper_blubber", 3), this.getItemStack("plumper_meat_raw", 2)), Arrays.asList(70, 50), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:vrontausaurus", Arrays.asList(this.getItemStack("vrontausaurus_fur", 3), this.getItemStack("vrontausaurus_meat_raw", 4)), Arrays.asList(70, 75), 2);
        CentrifugeManager.addDefaultMobRecipe("mysticalwildlife:yaga_hog", Arrays.asList(new ItemStack(Blocks.field_150346_d, 2), this.getItemStack("yaga_hog_meat_raw", 2)), Arrays.asList(50, 50), 2);
    }
}
