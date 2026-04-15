// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.api.shader.IShaderItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import blusunrize.immersiveengineering.api.tool.IUpgradeableTool;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.tool.IUpgrade;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.api.tool.IDrillHead;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.items.ItemBullet;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;

public abstract class IESlot extends Slot
{
    final Container container;
    
    public IESlot(final Container container, final IInventory inv, final int id, final int x, final int y) {
        super(inv, id, x, y);
        this.container = container;
    }
    
    public boolean func_75214_a(final ItemStack itemStack) {
        return true;
    }
    
    public static class Output extends IESlot
    {
        public Output(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return false;
        }
    }
    
    public static class FluidContainer extends IESlot
    {
        int filter;
        
        public FluidContainer(final Container container, final IInventory inv, final int id, final int x, final int y, final int filter) {
            super(container, inv, id, x, y);
            this.filter = filter;
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(itemStack);
            if (handler == null || handler.getTankProperties() == null) {
                return false;
            }
            final IFluidTankProperties[] tank = handler.getTankProperties();
            if (tank == null || tank.length < 1 || tank[0] == null) {
                return false;
            }
            if (this.filter == 1) {
                return tank[0].getContents() == null;
            }
            return this.filter != 2 || tank[0].getContents() != null;
        }
    }
    
    public static class BlastFuel extends IESlot
    {
        public BlastFuel(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return BlastFurnaceRecipe.isValidBlastFuel(itemStack);
        }
    }
    
    public static class Bullet extends SlotItemHandler
    {
        int limit;
        
        public Bullet(final IItemHandler inv, final int id, final int x, final int y, final int limit) {
            super(inv, id, x, y);
            this.limit = limit;
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemBullet;
        }
        
        public int func_75219_a() {
            return this.limit;
        }
        
        public int func_178170_b(@Nonnull final ItemStack stack) {
            return this.limit;
        }
    }
    
    public static class DrillHead extends SlotItemHandler
    {
        public DrillHead(final IItemHandler inv, final int id, final int x, final int y) {
            super(inv, id, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IDrillHead;
        }
        
        public int func_75219_a() {
            return 1;
        }
    }
    
    public static class Upgrades extends SlotItemHandler
    {
        ItemStack upgradeableTool;
        String type;
        boolean preventDoubles;
        Container container;
        
        public Upgrades(final Container container, final IItemHandler inv, final int id, final int x, final int y, final String type, final ItemStack upgradeableTool, final boolean preventDoubles) {
            super(inv, id, x, y);
            this.container = container;
            this.type = type;
            this.upgradeableTool = upgradeableTool;
            this.preventDoubles = preventDoubles;
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            if (this.preventDoubles) {
                for (final Slot slot : this.container.field_75151_b) {
                    if (slot instanceof Upgrades && ((Upgrades)slot).preventDoubles && OreDictionary.itemMatches(slot.func_75211_c(), itemStack, true)) {
                        return false;
                    }
                }
            }
            return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IUpgrade && ((IUpgrade)itemStack.func_77973_b()).getUpgradeTypes(itemStack).contains(this.type) && ((IUpgrade)itemStack.func_77973_b()).canApplyUpgrades(this.upgradeableTool, itemStack);
        }
        
        public int func_75219_a() {
            return 64;
        }
        
        public void func_75218_e() {
            ((IUpgradeableTool)this.upgradeableTool.func_77973_b()).recalculateUpgrades(this.upgradeableTool);
        }
    }
    
    public static class Shader extends IESlot
    {
        ItemStack tool;
        
        public Shader(final Container container, final IInventory inv, final int id, final int x, final int y, final ItemStack tool) {
            super(container, inv, id, x, y);
            this.tool = tool;
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
                this.setBackgroundName("immersiveengineering:items/shader_slot");
            }
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            if (itemStack.func_190926_b() || !(itemStack.func_77973_b() instanceof IShaderItem) || this.tool.func_190926_b() || !this.tool.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
                return false;
            }
            final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)this.tool.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            return wrapper != null && ((IShaderItem)itemStack.func_77973_b()).getShaderCase(itemStack, this.tool, wrapper.getShaderType()) != null;
        }
        
        public int func_75219_a() {
            return 1;
        }
    }
    
    public static class ModWorkbench extends IESlot
    {
        int size;
        
        public ModWorkbench(final ContainerModWorkbench container, final IInventory inv, final int id, final int x, final int y, final int size) {
            super(container, inv, id, x, y);
            this.size = size;
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            if (itemStack.func_190926_b()) {
                return false;
            }
            if (itemStack.func_77973_b() instanceof ItemEngineersBlueprint) {
                return true;
            }
            if (itemStack.func_77973_b() instanceof IUpgradeableTool) {
                return ((IUpgradeableTool)itemStack.func_77973_b()).canModify(itemStack);
            }
            return itemStack.func_77973_b() instanceof IConfigurableTool && ((IConfigurableTool)itemStack.func_77973_b()).canConfigure(itemStack);
        }
        
        public int func_75219_a() {
            return this.size;
        }
        
        public void func_75218_e() {
            super.func_75218_e();
            if (this.container instanceof ContainerModWorkbench) {
                ((ContainerModWorkbench)this.container).rebindSlots();
            }
        }
        
        public boolean func_82869_a(final EntityPlayer player) {
            return this.func_75211_c().func_190926_b() || !(this.func_75211_c().func_77973_b() instanceof IUpgradeableTool) || ((IUpgradeableTool)this.func_75211_c().func_77973_b()).canTakeFromWorkbench(this.func_75211_c());
        }
        
        public ItemStack func_190901_a(final EntityPlayer player, final ItemStack stack) {
            final ItemStack result = super.func_190901_a(player, stack);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IUpgradeableTool) {
                ((IUpgradeableTool)stack.func_77973_b()).removeFromWorkbench(player, stack);
            }
            final IItemHandler handler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            if (handler instanceof IEItemStackHandler) {
                ((IEItemStackHandler)handler).setTile(null);
            }
            return result;
        }
    }
    
    public static class Maintenance extends IESlot
    {
        public Maintenance(final ContainerMaintenanceKit container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            if (itemStack.func_190926_b()) {
                return false;
            }
            if (itemStack.func_77973_b() instanceof IUpgradeableTool) {
                return ((IUpgradeableTool)itemStack.func_77973_b()).canModify(itemStack);
            }
            return itemStack.func_77973_b() instanceof IConfigurableTool && ((IConfigurableTool)itemStack.func_77973_b()).canConfigure(itemStack);
        }
        
        public void func_75218_e() {
            super.func_75218_e();
            if (this.container instanceof ContainerMaintenanceKit) {
                ((ContainerMaintenanceKit)this.container).updateSlots();
            }
        }
        
        public boolean func_82869_a(final EntityPlayer player) {
            return this.func_75211_c().func_190926_b() || !(this.func_75211_c().func_77973_b() instanceof IUpgradeableTool) || ((IUpgradeableTool)this.func_75211_c().func_77973_b()).canTakeFromWorkbench(this.func_75211_c());
        }
        
        public ItemStack func_190901_a(final EntityPlayer player, final ItemStack stack) {
            final ItemStack result = super.func_190901_a(player, stack);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IUpgradeableTool) {
                ((IUpgradeableTool)stack.func_77973_b()).removeFromWorkbench(player, stack);
            }
            return result;
        }
    }
    
    public static class AutoBlueprint extends IESlot
    {
        public AutoBlueprint(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemEngineersBlueprint;
        }
        
        public int func_75219_a() {
            return 1;
        }
        
        public void func_75218_e() {
            super.func_75218_e();
            if (this.container instanceof ContainerAutoWorkbench) {
                ImmersiveEngineering.proxy.reInitGui();
            }
        }
    }
    
    public static class Ghost extends IESlot
    {
        public Ghost(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        public void func_75215_d(final ItemStack itemStack) {
            super.func_75215_d(itemStack);
        }
        
        public boolean func_82869_a(final EntityPlayer player) {
            return false;
        }
        
        public int func_75219_a() {
            return 1;
        }
    }
    
    public static class ItemDisplay extends IESlot
    {
        public ItemDisplay(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return false;
        }
        
        public boolean func_82869_a(final EntityPlayer player) {
            return false;
        }
    }
    
    public static class BlueprintInput extends IESlot
    {
        private final InventoryBlueprint outputInventory;
        
        public BlueprintInput(final Container container, final IInventory inv, final InventoryBlueprint outputInventory, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
            this.outputInventory = outputInventory;
        }
        
        public void func_75218_e() {
            this.outputInventory.updateOutputs(this.field_75224_c);
            super.func_75218_e();
        }
    }
    
    public static class BlueprintOutput extends IESlot
    {
        private final IInventory inputInventory;
        public final BlueprintCraftingRecipe recipe;
        
        public BlueprintOutput(final Container container, final InventoryBlueprint inv, final IInventory inputInventory, final int id, final int x, final int y, final BlueprintCraftingRecipe recipe) {
            super(container, (IInventory)inv, id, x, y);
            this.inputInventory = inputInventory;
            this.recipe = recipe;
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return false;
        }
        
        @SideOnly(Side.CLIENT)
        public boolean func_111238_b() {
            return this.func_75216_d();
        }
        
        public ItemStack func_190901_a(final EntityPlayer player, final ItemStack stack) {
            ((InventoryBlueprint)this.field_75224_c).reduceIputs(this.inputInventory, this.recipe, stack);
            return super.func_190901_a(player, stack);
        }
    }
    
    public static class ArcInput extends IESlot
    {
        public ArcInput(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return !itemStack.func_190926_b() && ArcFurnaceRecipe.isValidRecipeInput(itemStack);
        }
    }
    
    public static class ArcAdditive extends IESlot
    {
        public ArcAdditive(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return !itemStack.func_190926_b() && ArcFurnaceRecipe.isValidRecipeAdditive(itemStack);
        }
    }
    
    public static class ArcElectrode extends IESlot
    {
        public ArcElectrode(final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
        }
        
        public int func_75219_a() {
            return 1;
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            return !itemStack.func_190926_b() && IEContent.itemGraphiteElectrode.equals(itemStack.func_77973_b());
        }
    }
    
    public static class Belljar extends IESlot
    {
        int type;
        
        public Belljar(final int type, final Container container, final IInventory inv, final int id, final int x, final int y) {
            super(container, inv, id, x, y);
            this.type = 0;
            this.type = type;
        }
        
        public int func_75219_a() {
            return (this.type < 2) ? 1 : 64;
        }
        
        @Override
        public boolean func_75214_a(final ItemStack itemStack) {
            if (itemStack.func_190926_b()) {
                return false;
            }
            if (this.type == 1) {
                return BelljarHandler.getHandler(itemStack) != null;
            }
            return this.type == 0 || BelljarHandler.getItemFertilizerHandler(itemStack) != null;
        }
    }
    
    public static class ContainerCallback extends SlotItemHandler
    {
        Container container;
        
        public ContainerCallback(final Container container, final IItemHandler inv, final int id, final int x, final int y) {
            super(inv, id, x, y);
            this.container = container;
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return !(this.container instanceof ICallbackContainer) || ((ICallbackContainer)this.container).canInsert(itemStack, this.field_75222_d, (Slot)this);
        }
        
        public boolean func_82869_a(final EntityPlayer player) {
            return !(this.container instanceof ICallbackContainer) || ((ICallbackContainer)this.container).canTake(this.func_75211_c(), this.field_75222_d, (Slot)this);
        }
    }
    
    public interface ICallbackContainer
    {
        boolean canInsert(final ItemStack p0, final int p1, final Slot p2);
        
        boolean canTake(final ItemStack p0, final int p1, final Slot p2);
    }
}
