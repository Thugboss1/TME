// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.Iterator;
import net.minecraft.potion.Potion;
import net.minecraft.util.Tuple;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import java.util.Map;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextFormatting;
import com.google.common.collect.Lists;
import net.minecraft.potion.PotionUtils;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.FluidRegistry;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.IOException;
import java.io.OutputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;

public class FluidHelper
{
    public static final int BUCKET_VOLUME = 1000;
    public static final Fluid WATER_FLUID;
    public static final Fluid LAVA_FLUID;
    public static final FluidStack WATER;
    public static final FluidStack LAVA;
    @CapabilityInject(IFluidHandler.class)
    public static final Capability<IFluidHandler> FLUID_HANDLER;
    @CapabilityInject(IFluidHandlerItem.class)
    public static final Capability<IFluidHandler> FLUID_HANDLER_ITEM;
    public static final FluidTankInfo[] NULL_TANK_INFO;
    
    private FluidHelper() {
    }
    
    public static boolean isPlayerHoldingFluidHandler(final EntityPlayer player) {
        return isFluidHandler(player.func_184614_ca());
    }
    
    public static FluidStack getFluidStackFromHandler(final ItemStack container) {
        if (isFluidHandler(container)) {
            final IFluidTankProperties[] tank = ((IFluidHandler)container.getCapability((Capability)FluidHelper.FLUID_HANDLER_ITEM, (EnumFacing)null)).getTankProperties();
            return (tank.length <= 0) ? null : tank[0].getContents();
        }
        return null;
    }
    
    public static boolean isFluidHandler(final ItemStack stack) {
        return !stack.func_190926_b() && stack.hasCapability((Capability)FluidHelper.FLUID_HANDLER_ITEM, (EnumFacing)null);
    }
    
    public static boolean isFillableEmptyContainer(final ItemStack empty) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(empty);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (!properties.canFill()) {
                return false;
            }
            final FluidStack contents = properties.getContents();
            if (contents != null && contents.amount > 0) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isDrainableFilledContainer(final ItemStack container) {
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties2;
        final IFluidTankProperties[] tankProperties = tankProperties2 = fluidHandler.getTankProperties();
        for (final IFluidTankProperties properties : tankProperties2) {
            if (!properties.canDrain()) {
                return false;
            }
            final FluidStack contents = properties.getContents();
            if (contents == null || contents.amount < properties.getCapacity()) {
                return false;
            }
        }
        return true;
    }
    
    public static ItemStack setDefaultFluidTag(final ItemStack container, final FluidStack resource) {
        container.func_77982_d(new NBTTagCompound());
        final NBTTagCompound fluidTag = resource.writeToNBT(new NBTTagCompound());
        container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
        return container;
    }
    
    public static FluidStack extractFluidFromAdjacentFluidHandler(final TileEntity tile, final EnumFacing side, final int maxDrain, final boolean doDrain) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        if (handler != null && handler.hasCapability((Capability)FluidHelper.FLUID_HANDLER, side.func_176734_d())) {
            final IFluidHandler cap = (IFluidHandler)handler.getCapability((Capability)FluidHelper.FLUID_HANDLER, side.func_176734_d());
            return (cap != null) ? cap.drain(maxDrain, doDrain) : null;
        }
        return null;
    }
    
    public static int insertFluidIntoAdjacentFluidHandler(final TileEntity tile, final EnumFacing side, final FluidStack fluid, final boolean doFill) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        if (handler != null && handler.hasCapability((Capability)FluidHelper.FLUID_HANDLER, side.func_176734_d())) {
            final IFluidHandler cap = (IFluidHandler)handler.getCapability((Capability)FluidHelper.FLUID_HANDLER, side.func_176734_d());
            return (cap != null) ? cap.fill(fluid, doFill) : 0;
        }
        return 0;
    }
    
    public static int insertFluidIntoAdjacentFluidHandler(final World world, final BlockPos pos, final EnumFacing side, final FluidStack fluid, final boolean doFill) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(world, pos, side);
        if (handler != null && handler.hasCapability((Capability)FluidHelper.FLUID_HANDLER, side.func_176734_d())) {
            final IFluidHandler cap = (IFluidHandler)handler.getCapability((Capability)FluidHelper.FLUID_HANDLER, side.func_176734_d());
            return (cap != null) ? cap.fill(fluid, doFill) : 0;
        }
        return 0;
    }
    
    public static boolean isAdjacentFluidHandler(final TileEntity tile, final EnumFacing side) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        return handler != null && handler.hasCapability((Capability)FluidHelper.FLUID_HANDLER, side.func_176734_d());
    }
    
    public static boolean isFluidHandler(final TileEntity tile, final EnumFacing face) {
        return tile != null && tile.hasCapability((Capability)FluidHelper.FLUID_HANDLER, face);
    }
    
    public static boolean isFluidHandler(final TileEntity tile) {
        return tile != null && tile.hasCapability((Capability)FluidHelper.FLUID_HANDLER, (EnumFacing)null);
    }
    
    public static boolean drainItemToHandler(final ItemStack stack, final IFluidHandler handler, final EntityPlayer player, final EnumHand hand) {
        if (stack.func_190926_b() || handler == null || player == null) {
            return false;
        }
        final IItemHandler playerInv = (IItemHandler)new InvWrapper((IInventory)player.field_71071_by);
        final FluidActionResult result = FluidUtil.tryEmptyContainerAndStow(stack, handler, playerInv, Integer.MAX_VALUE, player);
        if (result.isSuccess()) {
            player.func_184611_a(hand, result.getResult());
            return true;
        }
        return false;
    }
    
    public static boolean fillItemFromHandler(final ItemStack stack, final IFluidHandler handler, final EntityPlayer player, final EnumHand hand) {
        if (stack.func_190926_b() || handler == null || player == null) {
            return false;
        }
        final IItemHandler playerInv = (IItemHandler)new InvWrapper((IInventory)player.field_71071_by);
        final FluidActionResult result = FluidUtil.tryFillContainerAndStow(stack, handler, playerInv, Integer.MAX_VALUE, player);
        if (result.isSuccess()) {
            player.func_184611_a(hand, result.getResult());
            return true;
        }
        return false;
    }
    
    public static boolean interactWithHandler(final ItemStack stack, final IFluidHandler handler, final EntityPlayer player, final EnumHand hand) {
        return fillItemFromHandler(stack, handler, player, hand) || drainItemToHandler(stack, handler, player, hand);
    }
    
    public static void writeFluidStackToPacket(final FluidStack fluid, final DataOutput data) throws IOException {
        if (!isValidFluidStack(fluid)) {
            data.writeShort(-1);
        }
        else {
            final ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
            CompressedStreamTools.func_74799_a(fluid.writeToNBT(new NBTTagCompound()), (OutputStream)byteStream);
            final byte[] abyte = byteStream.toByteArray();
            data.writeShort((short)abyte.length);
            data.write(abyte);
        }
    }
    
    public static FluidStack readFluidStackFromPacket(final DataInput data) throws IOException {
        final short length = data.readShort();
        if (length < 0) {
            return null;
        }
        final byte[] abyte = new byte[length];
        data.readFully(abyte);
        final ByteArrayInputStream byteStream = new ByteArrayInputStream(abyte);
        return FluidStack.loadFluidStackFromNBT(CompressedStreamTools.func_74796_a((InputStream)byteStream));
    }
    
    public static boolean isValidFluidStack(final FluidStack fluid) {
        return fluid != null && FluidRegistry.getFluidName(fluid) != null;
    }
    
    public static int getFluidLuminosity(final FluidStack fluid) {
        return (fluid == null) ? 0 : getFluidLuminosity(fluid.getFluid());
    }
    
    public static int getFluidLuminosity(final Fluid fluid) {
        return (fluid == null) ? 0 : fluid.getLuminosity();
    }
    
    public static FluidStack getFluidFromWorld(final World world, final BlockPos pos, final boolean doDrain) {
        final IBlockState state = world.func_180495_p(pos);
        final Block bId = state.func_177230_c();
        final int bMeta = bId.func_176201_c(state);
        if (Block.func_149680_a(bId, (Block)Blocks.field_150355_j)) {
            if (bMeta == 0) {
                return FluidHelper.WATER.copy();
            }
            return null;
        }
        else if (Block.func_149680_a(bId, (Block)Blocks.field_150353_l) || Block.func_149680_a(bId, (Block)Blocks.field_150356_k)) {
            if (bMeta == 0) {
                return FluidHelper.LAVA.copy();
            }
            return null;
        }
        else {
            if (bId instanceof IFluidBlock) {
                final IFluidBlock block = (IFluidBlock)bId;
                return block.drain(world, pos, doDrain);
            }
            return null;
        }
    }
    
    public static FluidStack getFluidFromWorld(final World world, final BlockPos pos) {
        return getFluidFromWorld(world, pos, false);
    }
    
    public static Fluid lookupFluidForBlock(final Block block) {
        if (block == Blocks.field_150358_i) {
            return FluidHelper.WATER_FLUID;
        }
        if (block == Blocks.field_150356_k) {
            return FluidHelper.LAVA_FLUID;
        }
        return FluidRegistry.lookupFluidForBlock(block);
    }
    
    public static FluidStack getFluidForFilledItem(final ItemStack container) {
        if (container != null && isFluidHandler(container)) {
            return getFluidStackFromHandler(container);
        }
        return null;
    }
    
    public static boolean isFluidEqualOrNull(final FluidStack resourceA, final FluidStack resourceB) {
        return resourceA == null || resourceB == null || resourceA.isFluidEqual(resourceB);
    }
    
    public static boolean isFluidEqualOrNull(final Fluid fluidA, final FluidStack resourceB) {
        return fluidA == null || resourceB == null || fluidA == resourceB.getFluid();
    }
    
    public static boolean isFluidEqualOrNull(final Fluid fluidA, final Fluid fluidB) {
        return fluidA == null || fluidB == null || fluidA == fluidB;
    }
    
    public static boolean isFluidEqual(final FluidStack resourceA, final FluidStack resourceB) {
        return resourceA != null && resourceA.isFluidEqual(resourceB);
    }
    
    public static boolean isFluidEqual(final Fluid fluidA, final FluidStack resourceB) {
        return fluidA != null && resourceB != null && fluidA == resourceB.getFluid();
    }
    
    public static boolean isFluidEqual(final Fluid fluidA, final Fluid fluidB) {
        return fluidA != null && fluidB != null && fluidA.equals(fluidB);
    }
    
    public static int getFluidHash(final FluidStack stack) {
        return (stack.tag != null) ? (stack.getFluid().getName().hashCode() + 31 * stack.tag.toString().hashCode()) : stack.getFluid().getName().hashCode();
    }
    
    public static boolean isPotionFluid(final FluidStack stack) {
        return stack != null && stack.tag != null && stack.tag.func_74764_b("Potion");
    }
    
    public static void addPotionTooltip(final FluidStack stack, final List<String> list) {
        addPotionTooltip(stack, list, 1.0f);
    }
    
    public static void addPotionTooltip(final FluidStack stack, final List<String> list, final float durationFactor) {
        if (stack == null) {
            return;
        }
        final List<PotionEffect> effects = PotionUtils.func_185185_a(stack.tag);
        final List<Tuple<String, AttributeModifier>> list2 = Lists.newArrayList();
        if (effects.isEmpty()) {
            final String s = StringHelper.localize("effect.none").trim();
            list.add(TextFormatting.GRAY + s);
        }
        else {
            for (final PotionEffect effect : effects) {
                String s2 = StringHelper.localize(effect.func_76453_d()).trim();
                final Potion potion = effect.func_188419_a();
                final Map<IAttribute, AttributeModifier> map = potion.func_111186_k();
                if (!map.isEmpty()) {
                    for (final Map.Entry<IAttribute, AttributeModifier> entry : map.entrySet()) {
                        final AttributeModifier attributemodifier = entry.getValue();
                        final AttributeModifier attributemodifier2 = new AttributeModifier(attributemodifier.func_111166_b(), potion.func_111183_a(effect.func_76458_c(), attributemodifier), attributemodifier.func_111169_c());
                        list2.add((Tuple<String, AttributeModifier>)new Tuple((Object)entry.getKey().func_111108_a(), (Object)attributemodifier2));
                    }
                }
                if (effect.func_76458_c() > 0) {
                    s2 = s2 + " " + StringHelper.localize("potion.potency." + effect.func_76458_c()).trim();
                }
                if (effect.func_76459_b() > 20) {
                    s2 = s2 + " (" + Potion.func_188410_a(effect, durationFactor) + ")";
                }
                if (potion.func_76398_f()) {
                    list.add(TextFormatting.RED + s2);
                }
                else {
                    list.add(TextFormatting.BLUE + s2);
                }
            }
        }
        if (!list2.isEmpty()) {
            list.add("");
            list.add(TextFormatting.DARK_PURPLE + StringHelper.localize("potion.whenDrank"));
            for (final Tuple<String, AttributeModifier> tuple : list2) {
                final AttributeModifier attributemodifier3 = (AttributeModifier)tuple.func_76340_b();
                final double d0 = attributemodifier3.func_111164_d();
                double d2;
                if (attributemodifier3.func_111169_c() != 1 && attributemodifier3.func_111169_c() != 2) {
                    d2 = attributemodifier3.func_111164_d();
                }
                else {
                    d2 = attributemodifier3.func_111164_d() * 100.0;
                }
                if (d0 > 0.0) {
                    list.add(TextFormatting.BLUE + StringHelper.localizeFormat("attribute.modifier.plus." + attributemodifier3.func_111169_c(), ItemStack.field_111284_a.format(d2), StringHelper.localize("attribute.name." + (String)tuple.func_76341_a())));
                }
                else {
                    if (d0 >= 0.0) {
                        continue;
                    }
                    d2 *= -1.0;
                    list.add(TextFormatting.RED + StringHelper.localizeFormat("attribute.modifier.take." + attributemodifier3.func_111169_c(), ItemStack.field_111284_a.format(d2), StringHelper.localize("attribute.name." + (String)tuple.func_76341_a())));
                }
            }
        }
    }
    
    static {
        WATER_FLUID = FluidRegistry.WATER;
        LAVA_FLUID = FluidRegistry.LAVA;
        WATER = new FluidStack(FluidHelper.WATER_FLUID, 1000);
        LAVA = new FluidStack(FluidHelper.LAVA_FLUID, 1000);
        FLUID_HANDLER = null;
        FLUID_HANDLER_ITEM = null;
        NULL_TANK_INFO = new FluidTankInfo[0];
    }
}
