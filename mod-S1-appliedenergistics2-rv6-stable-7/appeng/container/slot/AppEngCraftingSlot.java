// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.inventory.IInventory;
import appeng.util.inv.WrapperInvItemHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;

public class AppEngCraftingSlot extends AppEngSlot
{
    private final IItemHandler craftMatrix;
    private final EntityPlayer thePlayer;
    private int amountCrafted;
    
    public AppEngCraftingSlot(final EntityPlayer par1EntityPlayer, final IItemHandler par2IInventory, final IItemHandler par3IInventory, final int par4, final int par5, final int par6) {
        super(par3IInventory, par4, par5, par6);
        this.thePlayer = par1EntityPlayer;
        this.craftMatrix = par2IInventory;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    protected void func_75210_a(final ItemStack par1ItemStack, final int par2) {
        this.amountCrafted += par2;
        this.func_75208_c(par1ItemStack);
    }
    
    protected void func_75208_c(final ItemStack par1ItemStack) {
        par1ItemStack.func_77980_a(this.thePlayer.field_70170_p, this.thePlayer, this.amountCrafted);
        this.amountCrafted = 0;
    }
    
    public ItemStack func_190901_a(final EntityPlayer playerIn, final ItemStack stack) {
        FMLCommonHandler.instance().firePlayerCraftingEvent(playerIn, stack, (IInventory)new WrapperInvItemHandler(this.craftMatrix));
        this.func_75208_c(stack);
        ForgeHooks.setCraftingPlayer(playerIn);
        final InventoryCrafting ic = new InventoryCrafting((Container)this.getContainer(), 3, 3);
        for (int x = 0; x < this.craftMatrix.getSlots(); ++x) {
            ic.func_70299_a(x, this.craftMatrix.getStackInSlot(x));
        }
        final NonNullList<ItemStack> aitemstack = this.getRemainingItems(ic, playerIn.field_70170_p);
        ItemHandlerUtil.copy(ic, this.craftMatrix, false);
        ForgeHooks.setCraftingPlayer((EntityPlayer)null);
        for (int i = 0; i < aitemstack.size(); ++i) {
            final ItemStack itemstack1 = this.craftMatrix.getStackInSlot(i);
            final ItemStack itemstack2 = (ItemStack)aitemstack.get(i);
            if (!itemstack1.func_190926_b()) {
                this.craftMatrix.extractItem(i, 1, false);
            }
            if (!itemstack2.func_190926_b()) {
                if (this.craftMatrix.getStackInSlot(i).func_190926_b()) {
                    ItemHandlerUtil.setStackInSlot(this.craftMatrix, i, itemstack2);
                }
                else if (!this.thePlayer.field_71071_by.func_70441_a(itemstack2)) {
                    this.thePlayer.func_71019_a(itemstack2, false);
                }
            }
        }
        return stack;
    }
    
    @Override
    public ItemStack func_75209_a(final int par1) {
        if (this.func_75216_d()) {
            this.amountCrafted += Math.min(par1, this.func_75211_c().func_190916_E());
        }
        return super.func_75209_a(par1);
    }
    
    protected NonNullList<ItemStack> getRemainingItems(final InventoryCrafting ic, final World world) {
        return (NonNullList<ItemStack>)CraftingManager.func_180303_b(ic, world);
    }
}
