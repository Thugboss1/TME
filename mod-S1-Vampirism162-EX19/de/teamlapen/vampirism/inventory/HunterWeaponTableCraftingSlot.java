// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import net.minecraft.util.NonNullList;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockWeaponTable;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;

public class HunterWeaponTableCraftingSlot extends Slot
{
    private final EntityPlayer player;
    private final World world;
    private final BlockPos pos;
    private final InventoryCrafting craftMatrix;
    private int amountCrafted;
    
    public HunterWeaponTableCraftingSlot(final EntityPlayer player, final World world, final BlockPos pos, final InventoryCrafting craftingInventory, final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.amountCrafted = 0;
        this.player = player;
        this.craftMatrix = craftingInventory;
        this.world = world;
        this.pos = pos;
    }
    
    public ItemStack func_75209_a(final int amount) {
        if (this.func_75216_d()) {
            this.amountCrafted += Math.min(amount, this.func_75211_c().func_190916_E());
        }
        return super.func_75209_a(amount);
    }
    
    public boolean func_75214_a(@Nullable final ItemStack stack) {
        return false;
    }
    
    public ItemStack func_190901_a(final EntityPlayer playerIn, final ItemStack stack) {
        this.func_75208_c(stack);
        int lava = 0;
        final IBlockState blockState = this.world.func_180495_p(this.pos);
        if (blockState.func_177230_c() instanceof BlockWeaponTable) {
            lava = (int)blockState.func_177229_b((IProperty)BlockWeaponTable.LAVA);
        }
        final HunterPlayer hunterPlayer = HunterPlayer.get(playerIn);
        final IHunterWeaponRecipe recipe = HunterWeaponCraftingManager.getInstance().findMatchingRecipe(this.craftMatrix, playerIn.func_130014_f_(), hunterPlayer.getLevel(), hunterPlayer.getSkillHandler(), lava);
        if (recipe != null && recipe.getRequiredLavaUnits() > 0) {
            lava = Math.max(0, lava - recipe.getRequiredLavaUnits());
            if (blockState.func_177230_c() instanceof BlockWeaponTable) {
                this.world.func_175656_a(this.pos, blockState.func_177226_a((IProperty)BlockWeaponTable.LAVA, (Comparable)lava));
            }
        }
        final NonNullList<ItemStack> remaining = (recipe == null) ? HunterWeaponCraftingManager.getInstance().getRemainingItems(this.craftMatrix, playerIn.func_130014_f_(), hunterPlayer.getLevel(), hunterPlayer.getSkillHandler(), lava) : recipe.getRemainingItems(this.craftMatrix);
        for (int i = 0; i < remaining.size(); ++i) {
            ItemStack itemstack = this.craftMatrix.func_70301_a(i);
            final ItemStack itemstack2 = (ItemStack)remaining.get(i);
            if (!itemstack.func_190926_b()) {
                this.craftMatrix.func_70298_a(i, 1);
                itemstack = this.craftMatrix.func_70301_a(i);
            }
            if (!itemstack2.func_190926_b()) {
                if (itemstack.func_190926_b()) {
                    this.craftMatrix.func_70299_a(i, itemstack2);
                }
                else if (ItemStack.func_179545_c(itemstack, itemstack2) && ItemStack.func_77970_a(itemstack, itemstack2)) {
                    itemstack2.func_190917_f(itemstack.func_190916_E());
                    this.craftMatrix.func_70299_a(i, itemstack2);
                }
                else if (!this.player.field_71071_by.func_70441_a(itemstack2)) {
                    this.player.func_71019_a(itemstack2, false);
                }
            }
        }
        if (recipe != null && !this.world.field_72995_K) {
            this.world.func_175718_b(1030, this.pos, 0);
        }
        return stack;
    }
    
    protected void func_75208_c(final ItemStack stack) {
        if (this.amountCrafted > 0) {
            stack.func_77980_a(this.player.func_130014_f_(), this.player, this.amountCrafted);
        }
        this.amountCrafted = 0;
    }
    
    protected void func_75210_a(final ItemStack stack, final int amount) {
        this.amountCrafted += amount;
        this.func_75208_c(stack);
    }
}
