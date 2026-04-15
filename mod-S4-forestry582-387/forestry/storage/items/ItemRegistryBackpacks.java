// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.items;

import forestry.api.storage.IBackpackInterface;
import forestry.api.storage.EnumBackpackType;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.core.Tabs;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.apiculture.BeeManager;
import forestry.modules.ModuleHelper;
import forestry.api.storage.BackpackManager;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import forestry.core.items.ItemRegistry;

public class ItemRegistryBackpacks extends ItemRegistry
{
    @Nullable
    public final Item apiaristBackpack;
    @Nullable
    public final Item lepidopteristBackpack;
    public final Item minerBackpack;
    public final Item minerBackpackT2;
    public final Item diggerBackpack;
    public final Item diggerBackpackT2;
    public final Item foresterBackpack;
    public final Item foresterBackpackT2;
    public final Item hunterBackpack;
    public final Item hunterBackpackT2;
    public final Item adventurerBackpack;
    public final Item adventurerBackpackT2;
    public final Item builderBackpack;
    public final Item builderBackpackT2;
    
    public ItemRegistryBackpacks() {
        final IBackpackInterface backpackInterface = BackpackManager.backpackInterface;
        if (ModuleHelper.isEnabled("apiculture")) {
            (this.apiaristBackpack = ItemRegistry.registerItem(backpackInterface.createNaturalistBackpack("apiarist", BeeManager.beeRoot), "apiarist_bag")).func_77637_a(Tabs.tabApiculture);
        }
        else {
            this.apiaristBackpack = null;
        }
        if (ModuleHelper.isEnabled("lepidopterology")) {
            (this.lepidopteristBackpack = ItemRegistry.registerItem(backpackInterface.createNaturalistBackpack("lepidopterist", ButterflyManager.butterflyRoot), "lepidopterist_bag")).func_77637_a(Tabs.tabLepidopterology);
        }
        else {
            this.lepidopteristBackpack = null;
        }
        this.minerBackpack = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.miner", EnumBackpackType.NORMAL), "miner_bag");
        this.minerBackpackT2 = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.miner", EnumBackpackType.WOVEN), "miner_bag_t2");
        this.diggerBackpack = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.digger", EnumBackpackType.NORMAL), "digger_bag");
        this.diggerBackpackT2 = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.digger", EnumBackpackType.WOVEN), "digger_bag_t2");
        this.foresterBackpack = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.forester", EnumBackpackType.NORMAL), "forester_bag");
        this.foresterBackpackT2 = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.forester", EnumBackpackType.WOVEN), "forester_bag_t2");
        this.hunterBackpack = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.hunter", EnumBackpackType.NORMAL), "hunter_bag");
        this.hunterBackpackT2 = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.hunter", EnumBackpackType.WOVEN), "hunter_bag_t2");
        this.adventurerBackpack = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.adventurer", EnumBackpackType.NORMAL), "adventurer_bag");
        this.adventurerBackpackT2 = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.adventurer", EnumBackpackType.WOVEN), "adventurer_bag_t2");
        this.builderBackpack = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.builder", EnumBackpackType.NORMAL), "builder_bag");
        this.builderBackpackT2 = ItemRegistry.registerItem(backpackInterface.createBackpack("forestry.builder", EnumBackpackType.WOVEN), "builder_bag_t2");
    }
}
