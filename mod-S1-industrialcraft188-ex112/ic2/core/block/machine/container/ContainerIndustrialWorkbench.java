// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.machine.container;

import java.util.ListIterator;
import gnu.trove.iterator.TIntIterator;
import ic2.core.util.Tuple;
import java.util.List;
import gnu.trove.TIntCollection;
import ic2.core.util.StackUtil;
import ic2.core.block.invslot.InvSlot;
import ic2.core.slot.SlotInvSlot;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraftforge.common.ForgeHooks;
import ic2.core.ContainerBase;
import ic2.core.network.NetworkManager;
import ic2.core.IC2;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.item.ItemStack;
import ic2.core.util.InventorySlotCrafting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import ic2.core.block.machine.tileentity.TileEntityIndustrialWorkbench;
import ic2.core.ContainerFullInv;

public class ContainerIndustrialWorkbench extends ContainerFullInv<TileEntityIndustrialWorkbench>
{
    protected final InventoryCrafting craftMatrix;
    protected final IInventory craftResult;
    protected final Slot[] outputs;
    public final EntityPlayer player;
    public final int indexOutput;
    public final int indexGridStart;
    public final int indexGridEnd;
    public final int indexBufferStart;
    public final int indexBufferEnd;
    public final int indexOutputHammer;
    public final int indexOutputCutter;
    public static final int WIDTH = 194;
    public static final int HEIGHT = 228;
    
    public ContainerIndustrialWorkbench(final EntityPlayer player, final TileEntityIndustrialWorkbench tileEntity) {
        super(player, (IInventory)tileEntity, 228);
        this.craftMatrix = new InventorySlotCrafting(3, 3) {
            @Override
            protected ItemStack get(final int index) {
                return ((TileEntityIndustrialWorkbench)ContainerIndustrialWorkbench.this.base).craftingGrid.get(index);
            }
            
            @Override
            protected void put(final int index, final ItemStack stack) {
                ((TileEntityIndustrialWorkbench)ContainerIndustrialWorkbench.this.base).craftingGrid.put(index, stack);
                ContainerIndustrialWorkbench.this.func_75130_a((IInventory)this);
            }
            
            @Override
            public boolean func_191420_l() {
                return ((TileEntityIndustrialWorkbench)ContainerIndustrialWorkbench.this.base).craftingGrid.isEmpty();
            }
            
            @Override
            public void func_174888_l() {
                ((TileEntityIndustrialWorkbench)ContainerIndustrialWorkbench.this.base).craftingGrid.clear();
            }
        };
        this.craftResult = (IInventory)new InventoryCraftResult();
        this.outputs = new Slot[3];
        this.player = player;
        this.indexOutput = this.field_75151_b.size();
        this.outputs[0] = this.func_75146_a((Slot)new SlotCrafting(player, this.craftMatrix, this.craftResult, 0, 124, 61) {
            protected void func_75208_c(final ItemStack stack) {
                if (IC2.platform.isRendering()) {
                    IC2.network.get(false).sendContainerEvent(ContainerIndustrialWorkbench.this, "craft");
                }
                else {
                    ContainerIndustrialWorkbench.this.onContainerEvent("craft");
                }
                super.func_75208_c(stack);
            }
            
            public ItemStack func_190901_a(final EntityPlayer thePlayer, ItemStack stack) {
                ForgeHooks.setCraftingPlayer(thePlayer);
                if (CraftingManager.func_192413_b(ContainerIndustrialWorkbench.this.craftMatrix, thePlayer.field_70170_p) != null) {
                    stack = super.func_190901_a(thePlayer, stack);
                }
                ForgeHooks.setCraftingPlayer((EntityPlayer)null);
                return stack;
            }
        });
        this.indexGridStart = this.field_75151_b.size();
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                this.func_75146_a((Slot)new SlotInvSlot(tileEntity.craftingGrid, x + y * 3, 30 + x * 18, 43 + y * 18) {
                    public void func_75218_e() {
                        super.func_75218_e();
                        ContainerIndustrialWorkbench.this.func_75130_a((IInventory)ContainerIndustrialWorkbench.this.craftMatrix);
                    }
                });
            }
        }
        this.indexGridEnd = this.field_75151_b.size();
        this.indexBufferStart = this.field_75151_b.size();
        for (int y = 0; y < 2; ++y) {
            for (int x = 0; x < 9; ++x) {
                this.func_75146_a((Slot)new SlotInvSlot(tileEntity.craftingStorage, x + y * 9, 8 + x * 18, 106 + y * 18));
            }
        }
        this.indexBufferEnd = this.field_75151_b.size();
        this.func_75146_a((Slot)new SlotInvSlot(tileEntity.leftCrafting.tool, 0, 7, 17));
        this.func_75146_a((Slot)new SlotInvSlot(tileEntity.leftCrafting.input, 0, 25, 17));
        this.indexOutputHammer = this.field_75151_b.size();
        this.outputs[1] = this.func_75146_a((Slot)new SlotCrafting(player, tileEntity.leftCrafting.crafting, (IInventory)tileEntity.leftCrafting.resultInv, 0, 69, 17));
        this.func_75146_a((Slot)new SlotInvSlot(tileEntity.rightCrafting.tool, 0, 91, 17));
        this.func_75146_a((Slot)new SlotInvSlot(tileEntity.rightCrafting.input, 0, 109, 17));
        this.indexOutputCutter = this.field_75151_b.size();
        this.outputs[2] = this.func_75146_a((Slot)new SlotCrafting(player, tileEntity.rightCrafting.crafting, (IInventory)tileEntity.rightCrafting.resultInv, 0, 153, 17));
        this.func_75130_a((IInventory)this.craftMatrix);
    }
    
    @Override
    public void onContainerEvent(final String event) {
        if ("craft".equals(event)) {
            this.func_75142_b();
            ((TileEntityIndustrialWorkbench)this.base).rebalance();
            this.func_75142_b();
        }
        else if ("clear".equals(event)) {
            this.func_75142_b();
            ((TileEntityIndustrialWorkbench)this.base).clear(this.player);
            this.func_75142_b();
        }
        super.onContainerEvent(event);
    }
    
    public void func_75130_a(final IInventory inventory) {
        this.craftResult.func_70299_a(0, CraftingManager.func_82787_a(this.craftMatrix, ((TileEntityIndustrialWorkbench)this.base).func_145831_w()));
    }
    
    public boolean func_94530_a(final ItemStack stack, final Slot slot) {
        for (final Slot output : this.outputs) {
            if (slot.field_75224_c == output.field_75224_c) {
                return false;
            }
        }
        return super.func_94530_a(stack, slot);
    }
    
    @Override
    protected ItemStack handlePlayerSlotShiftClick(final EntityPlayer player, final ItemStack sourceItemStack) {
        final Tuple.T2<List<ItemStack>, ? extends TIntCollection> changes = StackUtil.balanceStacks((IInventory)this.craftMatrix, sourceItemStack);
        for (final int currentSlot : (TIntCollection)changes.b) {
            this.field_75151_b.get(currentSlot + 37).func_75218_e();
        }
        if (!changes.a.isEmpty()) {
            return super.handlePlayerSlotShiftClick(player, changes.a.get(0));
        }
        return StackUtil.emptyStack;
    }
    
    @Override
    protected ItemStack handleGUISlotShiftClick(final EntityPlayer player, ItemStack sourceItemStack) {
        ItemStack start = sourceItemStack.func_77946_l();
        Slot craftingSlot = null;
        for (final Slot slot : this.outputs) {
            if (slot.func_75211_c() == sourceItemStack) {
                craftingSlot = slot;
                break;
            }
        }
        final boolean isOutput = craftingSlot != null;
        boolean isBuffer = false;
        for (int i = this.indexBufferStart; i < this.indexBufferEnd; ++i) {
            final Slot slot = this.field_75151_b.get(i);
            if (slot.func_75211_c() == sourceItemStack) {
                isBuffer = true;
                break;
            }
        }
        for (int run = 0; run < 2 && !StackUtil.isEmpty(sourceItemStack); ++run) {
            final ListIterator<Slot> it = this.field_75151_b.listIterator(this.field_75151_b.size());
            while (it.hasPrevious()) {
                final Slot targetSlot = it.previous();
                if ((targetSlot.field_75224_c == player.field_71071_by || (!isBuffer && targetSlot.field_75222_d >= this.indexBufferStart && targetSlot.field_75222_d < this.indexBufferEnd)) && ContainerBase.isValidTargetSlot(targetSlot, sourceItemStack, run == 1, false)) {
                    sourceItemStack = this.transfer(sourceItemStack, targetSlot);
                    if (!StackUtil.isEmpty(sourceItemStack)) {
                        continue;
                    }
                    if (!isOutput) {
                        break;
                    }
                    craftingSlot.func_75220_a(sourceItemStack, start);
                    craftingSlot.func_190901_a(player, start);
                    if (!craftingSlot.func_75216_d() || !StackUtil.checkItemEquality(craftingSlot.func_75211_c(), start)) {
                        break;
                    }
                    sourceItemStack = craftingSlot.func_75211_c();
                    start = sourceItemStack.func_77946_l();
                    assert it.hasNext();
                    it.next();
                }
            }
        }
        return sourceItemStack;
    }
}
