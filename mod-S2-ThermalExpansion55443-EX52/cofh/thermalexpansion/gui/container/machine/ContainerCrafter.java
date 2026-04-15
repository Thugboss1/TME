// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import net.minecraft.world.World;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSetSlot;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.ItemStack;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.inventory.SlotCrafting;
import cofh.core.gui.slot.SlotFalseCopy;
import cofh.core.gui.slot.SlotEnergy;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;
import cofh.thermalexpansion.block.machine.TileCrafter;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerCrafter extends ContainerTileAugmentable
{
    TileCrafter myTile;
    public InventoryCrafting craftMatrix;
    public InventoryCraftResult craftResult;
    EntityPlayer player;
    boolean initialized;
    
    public ContainerCrafter(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.craftMatrix = new InventoryCrafting((Container)this, 3, 3);
        this.craftResult = new InventoryCraftResult();
        this.initialized = false;
        this.myTile = (TileCrafter)tile;
        this.player = inventory.field_70458_d;
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)this.myTile, j + i * 9, 8 + j * 18, 77 + i * 18));
            }
        }
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 18, 125, 21));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a((Slot)new SlotFalseCopy((IInventory)this.craftMatrix, j + i * 3, 35 + j * 18, 17 + i * 18));
            }
        }
        this.func_75146_a((Slot)new SlotCrafting(this.player, this.craftMatrix, this.craftResult, 0, 125, 48) {
            public boolean func_82869_a(final EntityPlayer player) {
                return false;
            }
        });
        if (ServerHelper.isServerWorld(this.myTile.func_145831_w())) {
            for (int i = 0; i < 9; ++i) {
                this.craftMatrix.func_70299_a(i, this.myTile.inventory[20 + i]);
            }
            ItemStack stack = ItemStack.field_190927_a;
            final IRecipe recipe = CraftingManager.func_192413_b(this.craftMatrix, this.myTile.func_145831_w());
            if (recipe != null) {
                this.craftResult.func_193056_a(recipe);
                stack = recipe.func_77572_b(this.craftMatrix);
            }
            this.craftResult.func_70299_a(0, stack);
        }
        this.initialized = true;
    }
    
    protected int getPlayerInventoryVerticalOffset() {
        return 126;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        this.myTile.clearRecipeChanges();
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        super.func_75130_a(inventoryIn);
        this.slotChangedCraftingGrid();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190896_a(final List<ItemStack> stacks) {
        for (int i = 0; i < stacks.size(); ++i) {
            this.func_75141_a(i, (ItemStack)stacks.get(i));
        }
        this.calcCraftingGridClient();
    }
    
    public void slotChangedCraftingGrid() {
        if (!this.initialized) {
            return;
        }
        final World world = this.myTile.func_145831_w();
        if (ServerHelper.isServerWorld(world)) {
            final EntityPlayerMP playerMP = (EntityPlayerMP)this.player;
            ItemStack stack = ItemStack.field_190927_a;
            final IRecipe recipe = CraftingManager.func_192413_b(this.craftMatrix, world);
            if (recipe != null && TileCrafter.CrafterRecipe.validRecipe(recipe)) {
                this.craftResult.func_193056_a(recipe);
                stack = recipe.func_77572_b(this.craftMatrix);
            }
            this.myTile.markRecipeChanges();
            this.craftResult.func_70299_a(0, stack);
            playerMP.field_71135_a.func_147359_a((Packet)new SPacketSetSlot(this.field_75152_c, this.field_75151_b.size() - 1, stack));
        }
        else {
            this.calcCraftingGridClient();
        }
    }
    
    public void setRecipe() {
        for (int i = 0; i < this.craftMatrix.func_70302_i_(); ++i) {
            this.myTile.func_70299_a(20 + i, this.craftMatrix.func_70301_a(i));
        }
        this.myTile.sendModePacket();
    }
    
    public void calcCraftingGridClient() {
        ItemStack stack = ItemStack.field_190927_a;
        final IRecipe recipe = CraftingManager.func_192413_b(this.craftMatrix, this.myTile.func_145831_w());
        if (recipe != null && TileCrafter.CrafterRecipe.validRecipe(recipe)) {
            this.craftResult.func_193056_a(recipe);
            stack = recipe.func_77572_b(this.craftMatrix);
        }
        this.craftResult.func_70299_a(0, stack);
    }
}
