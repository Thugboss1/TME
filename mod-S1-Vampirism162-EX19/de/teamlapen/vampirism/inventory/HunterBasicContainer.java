// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import net.minecraft.item.Item;
import de.teamlapen.lib.lib.inventory.SimpleInventory;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModItems;
import de.teamlapen.vampirism.player.hunter.HunterLevelingConf;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.entity.player.InventoryPlayer;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.lib.lib.inventory.InventoryContainer;

public class HunterBasicContainer extends InventoryContainer
{
    private final IHunterPlayer player;
    
    public HunterBasicContainer(final InventoryPlayer invPlayer) {
        super(invPlayer, new HunterBasicInventory());
        this.player = HunterPlayer.get(invPlayer.field_70458_d);
    }
    
    public boolean canLevelUp() {
        return this.getMissingCount() == 0;
    }
    
    public int getMissingCount() {
        final int targetLevel = this.player.getLevel() + 1;
        final ItemStack blood = this.tile.func_70301_a(0);
        final HunterLevelingConf conf = HunterLevelingConf.instance();
        if (!conf.isLevelValidForBasicHunter(targetLevel)) {
            return -1;
        }
        final int required = conf.getVampireBloodCountForBasicHunter(targetLevel);
        return (blood.func_190926_b() || !blood.func_77973_b().equals(ModItems.vampire_blood_bottle)) ? required : Math.max(0, required - blood.func_190916_E());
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
    
    public void onLevelUpClicked() {
        if (!this.canLevelUp()) {
            return;
        }
        final int target = this.player.getLevel() + 1;
        this.tile.func_70298_a(0, HunterLevelingConf.instance().getVampireBloodCountForBasicHunter(target));
        FactionPlayerHandler.get(this.player.getRepresentingPlayer()).setFactionLevel(VReference.HUNTER_FACTION, target);
        this.player.getRepresentingPlayer().func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.basic_hunter.levelup", new Object[0]));
        this.player.getRepresentingPlayer().func_71053_j();
    }
    
    private static class HunterBasicInventory extends SimpleInventory
    {
        public HunterBasicInventory() {
            super(new InventorySlot[] { new InventorySlot(ModItems.vampire_blood_bottle, 27, 32) });
        }
        
        public String func_70005_c_() {
            return "entity.vampirism.vampire_hunter.name";
        }
    }
}
