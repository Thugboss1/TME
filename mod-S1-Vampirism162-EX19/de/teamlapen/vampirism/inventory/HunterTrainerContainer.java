// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import de.teamlapen.lib.lib.inventory.SimpleInventory;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.init.Items;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.lib.lib.inventory.InventoryHelper;
import de.teamlapen.vampirism.player.hunter.HunterLevelingConf;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import de.teamlapen.lib.lib.inventory.InventoryContainer;

public class HunterTrainerContainer extends InventoryContainer
{
    private static final Item[] items;
    private final EntityPlayer player;
    private boolean changed;
    private ItemStack missing;
    
    public HunterTrainerContainer(final EntityPlayer player) {
        super(player.field_71071_by, new HunterTrainerInventory());
        this.changed = false;
        this.missing = ItemStack.field_190927_a;
        ((HunterTrainerInventory)this.tile).setChangeListener(this);
        this.player = player;
        this.onInventoryChanged();
    }
    
    public boolean canLevelup() {
        final int targetLevel = FactionPlayerHandler.get(this.player).getCurrentLevel(VReference.HUNTER_FACTION) + 1;
        final HunterLevelingConf levelingConf = HunterLevelingConf.instance();
        if (!levelingConf.isLevelValidForTrainer(targetLevel)) {
            return false;
        }
        final int[] req = levelingConf.getItemRequirementsForTrainer(targetLevel);
        this.missing = InventoryHelper.checkItems(this.tile, HunterTrainerContainer.items, new int[] { req[0], req[1], 1 }, new int[] { 32767, 32767, (levelingConf.getHunterIntelMetaForLevel(targetLevel) == 0) ? 32767 : (-levelingConf.getHunterIntelMetaForLevel(targetLevel)) });
        return this.missing.func_190926_b();
    }
    
    public HunterTrainerInventory getHunterTrainerInventory() {
        return (HunterTrainerInventory)this.tile;
    }
    
    public ItemStack getMissingItems() {
        return this.missing;
    }
    
    public boolean hasChanged() {
        if (this.changed) {
            this.changed = false;
            return true;
        }
        return false;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (!playerIn.func_130014_f_().field_72995_K) {
            for (int i = 0; i < this.tile.func_70302_i_(); ++i) {
                final ItemStack itemstack = this.tile.func_70304_b(i);
                if (!itemstack.func_190926_b()) {
                    playerIn.func_71019_a(itemstack, false);
                }
            }
        }
    }
    
    @Override
    public void onInventoryChanged() {
        this.changed = true;
    }
    
    public void onLevelupClicked() {
        if (this.canLevelup()) {
            final int old = FactionPlayerHandler.get(this.player).getCurrentLevel(VReference.HUNTER_FACTION);
            FactionPlayerHandler.get(this.player).setFactionLevel(VReference.HUNTER_FACTION, old + 1);
            final int[] req = HunterLevelingConf.instance().getItemRequirementsForTrainer(old + 1);
            InventoryHelper.removeItems(this.tile, new int[] { req[0], req[1], 1 });
            this.player.func_70690_d(new PotionEffect(ModPotions.saturation, 400, 2));
        }
    }
    
    static {
        items = new Item[] { Items.field_151042_j, Items.field_151043_k, ModItems.hunter_intel };
    }
    
    public static class HunterTrainerInventory extends SimpleInventory
    {
        public HunterTrainerInventory() {
            super(new InventorySlot[] { new InventorySlot(Items.field_151042_j, 27, 26), new InventorySlot(Items.field_151043_k, 57, 26), new InventorySlot(ModItems.hunter_intel, 86, 26) });
        }
        
        public String func_70005_c_() {
            return "entity.vampirism.hunter_trainer.name";
        }
        
        @Override
        public boolean func_191420_l() {
            return false;
        }
    }
}
