// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import net.minecraft.item.Item;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.potion.blood.BloodPotions;
import java.util.List;
import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.lib.lib.inventory.InventoryContainer;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.inventory.Slot;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.inventory.Container;

public class BloodPotionTableContainer extends Container
{
    private static final InventorySlot.IItemSelector bloodfilter;
    private final BlockPos pos;
    private final HunterPlayer hunterPlayer;
    private final World world;
    private final int max_crafting_time;
    private final boolean portable;
    private final IInventory inventory;
    private int craftingTimer;
    private int prevCraftingTimer;
    
    public BloodPotionTableContainer(final InventoryPlayer playerInventory, final BlockPos pos, final World world) {
        this.inventory = (IInventory)new InventoryBasic("vampirism.blood_potion_table", false, 4);
        this.craftingTimer = 0;
        this.prevCraftingTimer = 0;
        this.pos = pos;
        this.hunterPlayer = HunterPlayer.get(playerInventory.field_70458_d);
        this.world = world;
        this.portable = !ModBlocks.blood_potion_table.equals(world.func_180495_p(pos).func_177230_c());
        int crafting_time = this.portable ? 500 : 250;
        if (this.hunterPlayer.getSkillHandler().isSkillEnabled(HunterSkills.blood_potion_faster_crafting)) {
            crafting_time /= 2;
        }
        this.max_crafting_time = crafting_time;
        this.func_75146_a((Slot)new PotionSlot(this.inventory, 0, 115, 55));
        this.func_75146_a((Slot)new PotionSlot(this.inventory, 1, 137, 55));
        this.func_75146_a((Slot)new InventoryContainer.FilterSlot(this.inventory, 2, 126, 14, item -> ModItems.item_garlic.equals(item.func_77973_b())));
        this.func_75146_a(new Slot(this.inventory, 3, 101, 22));
        for (int k = 0; k < 3; ++k) {
            for (int i1 = 0; i1 < 9; ++i1) {
                this.func_75146_a(new Slot((IInventory)playerInventory, i1 + k * 9 + 9, 8 + i1 * 18, 84 + k * 18));
            }
        }
        for (int l = 0; l < 9; ++l) {
            this.func_75146_a(new Slot((IInventory)playerInventory, l, 8 + l * 18, 142));
        }
    }
    
    public boolean canCurrentlyStartCrafting() {
        return this.craftingTimer <= 0 && this.areRequirementsMet();
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return playerIn.func_70092_e(this.pos.func_177958_n() + 0.5, this.pos.func_177956_o() + 0.5, this.pos.func_177952_p() + 0.5) <= 64.0;
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener icontainerlistener : this.field_75149_d) {
            if (this.prevCraftingTimer != this.craftingTimer) {
                icontainerlistener.func_71112_a((Container)this, 0, this.craftingTimer);
            }
        }
        this.prevCraftingTimer = this.craftingTimer;
    }
    
    public BlockPos getBlockPos() {
        return this.pos;
    }
    
    public float getCraftingPercentage() {
        return (this.craftingTimer == 0) ? 0.0f : (1.0f - this.craftingTimer / (float)this.max_crafting_time);
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public List<String> getLocalizedCraftingHint() {
        final ItemStack extra = this.inventory.func_70301_a(3);
        if (extra.func_190926_b()) {
            return null;
        }
        if (!this.hunterPlayer.getSkillHandler().isSkillEnabled(HunterSkills.blood_potion_category_hint)) {
            return null;
        }
        final List<String> hints = BloodPotions.getLocalizedCategoryHint(extra);
        if (hints.isEmpty()) {
            hints.add(UtilLib.translate("text.vampirism.blood_potion.any_effect"));
        }
        else {
            hints.add(0, UtilLib.translate("text.vampirism.blood_potion.might_cause"));
        }
        return hints;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (!this.world.field_72995_K) {
            for (int i = 0; i < this.inventory.func_70302_i_(); ++i) {
                final ItemStack itemstack = this.inventory.func_70304_b(i);
                if (!itemstack.func_190926_b()) {
                    playerIn.func_71019_a(itemstack, false);
                }
            }
        }
    }
    
    public void onCraftingClicked() {
        if (this.canCurrentlyStartCrafting()) {
            this.craftingTimer = this.max_crafting_time;
        }
    }
    
    public void tick() {
        if (this.craftingTimer > 0) {
            --this.craftingTimer;
            if (this.craftingTimer == 0) {
                this.onCraftingTimerFinished();
            }
            else if (this.craftingTimer % 5 == 0 && !this.areRequirementsMet()) {
                this.craftingTimer = 0;
            }
        }
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstackCopy = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack1 = slot.func_75211_c();
            itemstackCopy = itemstack1.func_77946_l();
            if (index >= 0 && index < 4) {
                if (!this.func_75135_a(itemstack1, 4, 40, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index >= 3 && index < 31) {
                if (!this.func_75135_a(itemstack1, 31, 40, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index >= 31 && index < 40) {
                if (!this.func_75135_a(itemstack1, 4, 31, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack1, 4, 40, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack1.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstackCopy.func_190916_E() == itemstack1.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack1);
        }
        return itemstackCopy;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int id, final int data) {
        if (id == 0 && data >= 0 && data <= this.max_crafting_time) {
            this.craftingTimer = data;
        }
    }
    
    private boolean areRequirementsMet() {
        final ItemStack garlic = this.inventory.func_70301_a(2);
        if (garlic.func_190926_b() || !ModItems.item_garlic.equals(garlic.func_77973_b())) {
            return false;
        }
        boolean bottle = false;
        final ItemStack bottle2 = this.inventory.func_70301_a(0);
        final ItemStack bottle3 = this.inventory.func_70301_a(1);
        if (!bottle2.func_190926_b() && bottle2.func_77973_b().equals(ModItems.vampire_blood_bottle)) {
            bottle = true;
        }
        if (!bottle3.func_190926_b() && bottle3.func_77973_b().equals(ModItems.vampire_blood_bottle)) {
            bottle = true;
        }
        return bottle;
    }
    
    private void onCraftingTimerFinished() {
        if (!this.areRequirementsMet()) {
            return;
        }
        ItemStack extraItem = this.inventory.func_70301_a(3);
        if (!extraItem.func_190926_b()) {
            extraItem = extraItem.func_77946_l();
            extraItem.func_190920_e(1);
            this.inventory.func_70298_a(3, 1);
        }
        this.inventory.func_70298_a(2, 1);
        ItemStack bottle1 = this.inventory.func_70301_a(0);
        ItemStack bottle2 = this.inventory.func_70301_a(1);
        if (!bottle1.func_190926_b() && bottle1.func_77973_b().equals(ModItems.vampire_blood_bottle)) {
            bottle1 = new ItemStack((Item)ModItems.blood_potion);
            BloodPotions.chooseAndAddEffects(bottle1, this.hunterPlayer, extraItem);
        }
        if (!bottle2.func_190926_b() && bottle2.func_77973_b().equals(ModItems.vampire_blood_bottle)) {
            bottle2 = new ItemStack((Item)ModItems.blood_potion);
            BloodPotions.chooseAndAddEffects(bottle2, this.hunterPlayer, extraItem);
        }
        this.inventory.func_70299_a(0, bottle1);
        this.inventory.func_70299_a(1, bottle2);
    }
    
    static {
        bloodfilter = (item -> ModItems.vampire_blood_bottle.equals(item.func_77973_b()));
    }
    
    private class PotionSlot extends InventoryContainer.FilterSlot
    {
        private PotionSlot(final IInventory inventory, final int index, final int xPosition, final int yPosition) {
            super(inventory, index, xPosition, yPosition, BloodPotionTableContainer.bloodfilter);
        }
        
        public int func_75219_a() {
            return 1;
        }
    }
}
