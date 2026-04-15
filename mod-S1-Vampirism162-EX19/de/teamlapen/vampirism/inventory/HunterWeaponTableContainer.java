// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockWeaponTable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.inventory.Container;

public class HunterWeaponTableContainer extends Container
{
    private final World world;
    private final BlockPos pos;
    private final HunterPlayer hunterPlayer;
    private InventoryCrafting craftMatrix;
    private IInventory craftResult;
    
    public HunterWeaponTableContainer(final InventoryPlayer playerInventory, final World world, final BlockPos pos) {
        this.craftMatrix = new InventoryCrafting((Container)this, 4, 4);
        this.craftResult = (IInventory)new InventoryCraftResult();
        this.world = world;
        this.pos = pos;
        this.hunterPlayer = HunterPlayer.get(playerInventory.field_70458_d);
        this.func_75146_a((Slot)new HunterWeaponTableCraftingSlot(playerInventory.field_70458_d, world, pos, this.craftMatrix, this.craftResult, 0, 144, 46));
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                this.func_75146_a(new Slot((IInventory)this.craftMatrix, j + i * 4, 34 + j * 19, 16 + i * 19));
            }
        }
        for (int k = 0; k < 3; ++k) {
            for (int i2 = 0; i2 < 9; ++i2) {
                this.func_75146_a(new Slot((IInventory)playerInventory, i2 + k * 9 + 9, 18 + i2 * 18, 107 + k * 18));
            }
        }
        for (int l = 0; l < 9; ++l) {
            this.func_75146_a(new Slot((IInventory)playerInventory, l, 18 + l * 18, 165));
        }
        this.func_75130_a((IInventory)this.craftMatrix);
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return playerIn.func_70092_e(this.pos.func_177958_n() + 0.5, this.pos.func_177956_o() + 0.5, this.pos.func_177952_p() + 0.5) <= 64.0;
    }
    
    public boolean func_94530_a(final ItemStack stack, final Slot slotIn) {
        return slotIn.field_75224_c != this.craftResult && super.func_94530_a(stack, slotIn);
    }
    
    public boolean isMissingLava() {
        final IHunterWeaponRecipe recipe = HunterWeaponCraftingManager.getInstance().findMatchingRecipe(this.craftMatrix, this.world, this.hunterPlayer.getLevel(), this.hunterPlayer.getSkillHandler(), 100);
        if (recipe != null) {
            final IBlockState blockState = this.world.func_180495_p(this.pos);
            if (blockState.func_177230_c() instanceof BlockWeaponTable) {
                return (int)blockState.func_177229_b((IProperty)BlockWeaponTable.LAVA) < recipe.getRequiredLavaUnits();
            }
        }
        return false;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (!this.world.field_72995_K) {
            for (int i = 0; i < this.craftMatrix.func_70302_i_(); ++i) {
                final ItemStack itemstack = this.craftMatrix.func_70304_b(i);
                if (!itemstack.func_190926_b()) {
                    playerIn.func_71019_a(itemstack, false);
                }
            }
        }
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        int lava = 0;
        final IBlockState blockState = this.world.func_180495_p(this.pos);
        if (blockState.func_177230_c() instanceof BlockWeaponTable) {
            lava = (int)blockState.func_177229_b((IProperty)BlockWeaponTable.LAVA);
        }
        this.craftResult.func_70299_a(0, HunterWeaponCraftingManager.getInstance().findMatchingRecipeResult(this.craftMatrix, this.world, this.hunterPlayer.getLevel(), this.hunterPlayer.getSkillHandler(), lava));
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemStackCopy = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack1 = slot.func_75211_c();
            itemStackCopy = itemstack1.func_77946_l();
            if (index == 0) {
                if (!this.func_75135_a(itemstack1, 17, 53, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack1, itemStackCopy);
            }
            else if (index >= 17 && index < 44) {
                if (!this.func_75135_a(itemstack1, 44, 53, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (index >= 44 && index < 53) {
                if (!this.func_75135_a(itemstack1, 17, 44, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack1, 17, 53, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack1.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemStackCopy.func_190916_E() == itemstack1.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack1);
        }
        return itemStackCopy;
    }
}
