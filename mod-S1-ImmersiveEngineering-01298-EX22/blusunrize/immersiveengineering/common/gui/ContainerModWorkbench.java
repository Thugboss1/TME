// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.block.state.IBlockState;
import net.minecraft.inventory.ClickType;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import java.util.Iterator;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import blusunrize.immersiveengineering.api.tool.IUpgradeableTool;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityModWorkbench;

public class ContainerModWorkbench extends ContainerIEBase<TileEntityModWorkbench>
{
    private final World world;
    public InventoryPlayer inventoryPlayer;
    private InventoryBlueprint inventoryBPoutput;
    public InventoryShader shaderInv;
    
    public ContainerModWorkbench(final InventoryPlayer inventoryPlayer, final World world, final TileEntityModWorkbench tile) {
        super(inventoryPlayer, tile);
        this.world = world;
        this.inventoryPlayer = inventoryPlayer;
        this.rebindSlots();
    }
    
    private void bindPlayerInv(final InventoryPlayer inventoryPlayer) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 87 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 145));
        }
    }
    
    public void rebindSlots() {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            for (final Slot slot : this.field_75151_b) {
                if (slot instanceof IESlot.Upgrades && ItemStack.func_179545_c(((IESlot.Upgrades)slot).upgradeableTool, this.inv.func_70301_a(0))) {
                    return;
                }
            }
        }
        this.field_75151_b.clear();
        this.field_75153_a.clear();
        this.func_75146_a((Slot)new IESlot.ModWorkbench(this, this.inv, 0, 24, 22, 1));
        this.slotCount = 1;
        final ItemStack tool = this.func_75139_a(0).func_75211_c();
        if (tool.func_77973_b() instanceof IUpgradeableTool) {
            final IItemHandler handler = (IItemHandler)tool.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            if (handler instanceof IEItemStackHandler) {
                ((IEItemStackHandler)handler).setTile(this.tile);
            }
            final Slot[] slots = ((IUpgradeableTool)tool.func_77973_b()).getWorkbenchSlots(this, tool);
            if (slots != null) {
                for (final Slot s : slots) {
                    this.func_75146_a(s);
                    ++this.slotCount;
                }
            }
            if (tool.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
                final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)tool.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
                if (wrapper != null) {
                    this.shaderInv = new InventoryShader(this, wrapper);
                    this.func_75146_a((Slot)new IESlot.Shader(this, (IInventory)this.shaderInv, 0, 130, 32, tool));
                    ++this.slotCount;
                    this.shaderInv.shader = wrapper.getShaderItem();
                }
            }
        }
        else if (!(tool.func_77973_b() instanceof IConfigurableTool)) {
            boolean blueprint = false;
            if (tool.func_77973_b() instanceof ItemEngineersBlueprint) {
                blueprint = true;
                final BlueprintCraftingRecipe[] recipes = ((ItemEngineersBlueprint)tool.func_77973_b()).getRecipes(tool);
                this.inventoryBPoutput = new InventoryBlueprint(this, recipes);
                for (int i = 0; i < recipes.length; ++i) {
                    final int y = 21 + ((i < 9) ? (i / 3) : (-(i - 6) / 3)) * 18;
                    this.func_75146_a((Slot)new IESlot.BlueprintOutput(this, this.inventoryBPoutput, this.inv, i, 118 + i % 3 * 18, y, recipes[i]));
                    ++this.slotCount;
                }
            }
            for (int j = 0; j < 6; ++j) {
                if (blueprint) {
                    this.func_75146_a((Slot)new IESlot.BlueprintInput(this, this.inv, this.inventoryBPoutput, j + 1, (j % 2 == 0) ? 74 : 92, 21 + j / 2 * 18));
                }
                else {
                    this.func_75146_a(new Slot(this.inv, j + 1, (j % 2 == 0) ? 74 : 92, 21 + j / 2 * 18));
                }
                ++this.slotCount;
            }
        }
        this.bindPlayerInv(this.inventoryPlayer);
        ImmersiveEngineering.proxy.reInitGui();
    }
    
    @Nonnull
    @Override
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slot);
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack stackInSlot = slotObject.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (slot < this.slotCount) {
                if (!this.func_75135_a(stackInSlot, this.slotCount, this.slotCount + 36, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!stackInSlot.func_190926_b()) {
                if (stackInSlot.func_77973_b() instanceof ItemEngineersBlueprint) {
                    if (!this.func_75135_a(stackInSlot, 0, 1, true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (stackInSlot.func_77973_b() instanceof IUpgradeableTool && ((IUpgradeableTool)stackInSlot.func_77973_b()).canModify(stackInSlot)) {
                    if (!this.func_75135_a(stackInSlot, 0, 1, true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (stackInSlot.func_77973_b() instanceof IConfigurableTool && ((IConfigurableTool)stackInSlot.func_77973_b()).canConfigure(stackInSlot)) {
                    if (!this.func_75135_a(stackInSlot, 0, 1, true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (this.slotCount > 1) {
                    boolean b = true;
                    for (int i = 1; i < this.slotCount; ++i) {
                        final Slot s = this.field_75151_b.get(i);
                        if (s != null && s.func_75214_a(stackInSlot) && this.func_75135_a(stackInSlot, i, i + 1, true)) {
                            b = false;
                            break;
                        }
                    }
                    if (b) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
            if (stackInSlot.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slotObject.func_190901_a(player, stack);
        }
        return stack;
    }
    
    @Nonnull
    @Override
    public ItemStack func_184996_a(final int id, final int button, final ClickType clickType, final EntityPlayer player) {
        final ItemStack ret = super.func_184996_a(id, button, clickType, player);
        ((TileEntityModWorkbench)this.tile).markContainingBlockForUpdate(null);
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            this.func_75142_b();
        }
        return ret;
    }
}
