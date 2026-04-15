// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.CustomItems;
import noppes.npcs.controllers.data.RecipeCarpentry;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSetSlot;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import noppes.npcs.controllers.RecipeController;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Container;

public class ContainerCarpentryBench extends Container
{
    public InventoryCrafting craftMatrix;
    public IInventory craftResult;
    private EntityPlayer player;
    private World worldObj;
    private BlockPos pos;
    
    public ContainerCarpentryBench(final InventoryPlayer par1InventoryPlayer, final World par2World, final BlockPos pos) {
        this.craftMatrix = new InventoryCrafting((Container)this, 4, 4);
        this.craftResult = (IInventory)new InventoryCraftResult();
        this.worldObj = par2World;
        this.pos = pos;
        this.player = par1InventoryPlayer.field_70458_d;
        this.func_75146_a((Slot)new SlotNpcCrafting(par1InventoryPlayer.field_70458_d, this.craftMatrix, this.craftResult, 0, 133, 41));
        for (int var6 = 0; var6 < 4; ++var6) {
            for (int var7 = 0; var7 < 4; ++var7) {
                this.func_75146_a(new Slot((IInventory)this.craftMatrix, var7 + var6 * 4, 17 + var7 * 18, 14 + var6 * 18));
            }
        }
        for (int var6 = 0; var6 < 3; ++var6) {
            for (int var7 = 0; var7 < 9; ++var7) {
                this.func_75146_a(new Slot((IInventory)par1InventoryPlayer, var7 + var6 * 9 + 9, 8 + var7 * 18, 98 + var6 * 18));
            }
        }
        for (int var6 = 0; var6 < 9; ++var6) {
            this.func_75146_a(new Slot((IInventory)par1InventoryPlayer, var6, 8 + var6 * 18, 156));
        }
        this.func_75130_a((IInventory)this.craftMatrix);
    }
    
    public void func_75130_a(final IInventory par1IInventory) {
        if (!this.worldObj.field_72995_K) {
            final RecipeCarpentry recipe = RecipeController.instance.findMatchingRecipe(this.craftMatrix);
            ItemStack item = ItemStack.field_190927_a;
            if (recipe != null && recipe.availability.isAvailable(this.player)) {
                item = recipe.func_77572_b(this.craftMatrix);
            }
            this.craftResult.func_70299_a(0, item);
            final EntityPlayerMP plmp = (EntityPlayerMP)this.player;
            plmp.field_71135_a.func_147359_a((Packet)new SPacketSetSlot(this.field_75152_c, 0, item));
        }
    }
    
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        super.func_75134_a(par1EntityPlayer);
        if (!this.worldObj.field_72995_K) {
            for (int var2 = 0; var2 < 16; ++var2) {
                final ItemStack var3 = this.craftMatrix.func_70304_b(var2);
                if (var3 != null) {
                    par1EntityPlayer.func_71019_a(var3, false);
                }
            }
        }
    }
    
    public boolean func_75145_c(final EntityPlayer par1EntityPlayer) {
        return this.worldObj.func_180495_p(this.pos).func_177230_c() == CustomItems.carpentyBench && par1EntityPlayer.func_70092_e(this.pos.func_177958_n() + 0.5, this.pos.func_177956_o() + 0.5, this.pos.func_177952_p() + 0.5) <= 64.0;
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int par1) {
        ItemStack var2 = ItemStack.field_190927_a;
        final Slot var3 = this.field_75151_b.get(par1);
        if (var3 != null && var3.func_75216_d()) {
            final ItemStack var4 = var3.func_75211_c();
            var2 = var4.func_77946_l();
            if (par1 == 0) {
                if (!this.func_75135_a(var4, 17, 53, true)) {
                    return ItemStack.field_190927_a;
                }
                var3.func_75220_a(var4, var2);
            }
            else if (par1 >= 17 && par1 < 44) {
                if (!this.func_75135_a(var4, 44, 53, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (par1 >= 44 && par1 < 53) {
                if (!this.func_75135_a(var4, 17, 44, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(var4, 17, 53, false)) {
                return ItemStack.field_190927_a;
            }
            if (var4.func_190916_E() == 0) {
                var3.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                var3.func_75218_e();
            }
            if (var4.func_190916_E() == var2.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            var3.func_190901_a(par1EntityPlayer, var4);
        }
        return var2;
    }
    
    public boolean func_94530_a(final ItemStack stack, final Slot slotIn) {
        return slotIn.field_75224_c != this.craftResult && super.func_94530_a(stack, slotIn);
    }
}
