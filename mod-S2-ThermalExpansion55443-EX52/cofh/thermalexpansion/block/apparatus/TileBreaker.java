// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.apparatus;

import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.core.gui.container.ContainerTileAugmentable;
import cofh.thermalexpansion.gui.client.apparatus.GuiBreaker;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.entity.FakePlayerCore;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.util.ITickable;
import cofh.api.tileentity.IInventoryConnection;

public class TileBreaker extends TileApparatusBase implements IInventoryConnection, ITickable
{
    private static final int TYPE;
    protected boolean augmentFluid;
    
    public static void initialize() {
        TileBreaker.SIDE_CONFIGS[TileBreaker.TYPE] = new SideConfig();
        TileBreaker.SIDE_CONFIGS[TileBreaker.TYPE].numConfig = 2;
        TileBreaker.SIDE_CONFIGS[TileBreaker.TYPE].slotGroups = new int[][] { new int[0], new int[0] };
        TileBreaker.SIDE_CONFIGS[TileBreaker.TYPE].sideTypes = new int[] { 0, 4 };
        TileBreaker.SIDE_CONFIGS[TileBreaker.TYPE].defaultSides = new byte[] { 0, 0, 0, 0, 0, 0 };
        TileBreaker.SLOT_CONFIGS[TileBreaker.TYPE] = new SlotConfig();
        TileBreaker.SLOT_CONFIGS[TileBreaker.TYPE].allowInsertionSlot = new boolean[0];
        TileBreaker.SLOT_CONFIGS[TileBreaker.TYPE].allowExtractionSlot = new boolean[0];
        GameRegistry.registerTileEntity((Class)TileBreaker.class, "thermalexpansion:apparatus_breaker");
    }
    
    public static void config() {
        final String category = "Apparatus.Breaker";
        BlockApparatus.enable[TileBreaker.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileBreaker() {
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
        this.radius = 0;
        this.depth = 0;
    }
    
    public int getType() {
        return TileBreaker.TYPE;
    }
    
    @Override
    protected void activate() {
        this.breakBlocksInArea();
    }
    
    private void breakBlocksInArea() {
        Iterable<BlockPos> area = null;
        switch (this.facing) {
            case 0: {
                area = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-this.radius, -1 - this.depth, -this.radius), this.field_174879_c.func_177982_a(this.radius, -1, this.radius));
                break;
            }
            case 1: {
                area = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-this.radius, 1, -this.radius), this.field_174879_c.func_177982_a(this.radius, 1 + this.depth, this.radius));
                break;
            }
            case 2: {
                area = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-this.radius, -this.radius, -1 - this.depth), this.field_174879_c.func_177982_a(this.radius, this.radius, -1));
                break;
            }
            case 3: {
                area = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-this.radius, -this.radius, 1), this.field_174879_c.func_177982_a(this.radius, this.radius, 1 + this.depth));
                break;
            }
            case 4: {
                area = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1 - this.depth, -this.radius, -this.radius), this.field_174879_c.func_177982_a(-1, this.radius, this.radius));
                break;
            }
            default: {
                area = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(1, -this.radius, -this.radius), this.field_174879_c.func_177982_a(1 + this.depth, this.radius, this.radius));
                break;
            }
        }
        for (final BlockPos target : area) {
            if (this.augmentFluid) {
                final FluidStack stack = this.augmentFluid ? FluidHelper.getFluidFromWorld(this.field_145850_b, target, true) : null;
                if (stack != null) {
                    for (int i = 0; i < 6 && stack.amount > 0; ++i) {
                        if (this.sideCache[i] == 1) {
                            final FluidStack fluidStack = stack;
                            fluidStack.amount -= FluidHelper.insertFluidIntoAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[i], stack, true);
                        }
                    }
                    this.field_145850_b.func_175698_g(target);
                    continue;
                }
            }
            if (FakePlayerCore.isBlockBreakable(this.fakePlayer, this.field_145850_b, target)) {
                final IBlockState state = this.field_145850_b.func_180495_p(target);
                this.stuffedItems.addAll(BlockHelper.breakBlock(this.field_145850_b, (EntityPlayer)this.fakePlayer, target, state, 0, true, false));
            }
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiBreaker(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerTileAugmentable(inventory, (TileEntity)this);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)EmptyFluidHandler.INSTANCE);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        TYPE = BlockApparatus.Type.BREAKER.getMetadata();
    }
}
