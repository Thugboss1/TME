// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import javax.annotation.Nonnull;
import java.util.Set;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import mekanism.api.transmitters.TransmitterNetworkRegistry;
import mekanism.api.MekanismAPI;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import mekanism.api.transmitters.DynamicNetwork;
import java.util.HashSet;
import mekanism.api.IHeatTransfer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.api.EnumColor;
import mekanism.api.transmitters.IGridTransmitter;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemNetworkReader extends ItemEnergized
{
    public static double ENERGY_PER_USE;
    
    public ItemNetworkReader() {
        super(60000.0);
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            final boolean drain = !player.field_71075_bZ.field_75098_d;
            if (this.getEnergy(stack) >= ItemNetworkReader.ENERGY_PER_USE && tileEntity != null) {
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d())) {
                    if (drain) {
                        this.setEnergy(stack, this.getEnergy(stack) - ItemNetworkReader.ENERGY_PER_USE);
                    }
                    final IGridTransmitter transmitter = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d());
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "------------- " + EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " -------------"));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Transmitters: " + EnumColor.DARK_GREY + transmitter.getTransmitterNetworkSize()));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Acceptors: " + EnumColor.DARK_GREY + transmitter.getTransmitterNetworkAcceptorSize()));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Needed: " + EnumColor.DARK_GREY + transmitter.getTransmitterNetworkNeeded()));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Buffer: " + EnumColor.DARK_GREY + transmitter.getTransmitterNetworkBuffer()));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Throughput: " + EnumColor.DARK_GREY + transmitter.getTransmitterNetworkFlow()));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Capacity: " + EnumColor.DARK_GREY + transmitter.getTransmitterNetworkCapacity()));
                    if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
                        final IHeatTransfer transfer = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
                        player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Temperature: " + EnumColor.DARK_GREY + transfer.getTemp() + "K above ambient"));
                    }
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "------------- " + EnumColor.DARK_BLUE + "[=======]" + EnumColor.GREY + " -------------"));
                    return EnumActionResult.SUCCESS;
                }
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
                    if (drain) {
                        this.setEnergy(stack, this.getEnergy(stack) - ItemNetworkReader.ENERGY_PER_USE);
                    }
                    final IHeatTransfer transfer2 = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "------------- " + EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " -------------"));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Temperature: " + EnumColor.DARK_GREY + transfer2.getTemp() + "K above ambient"));
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "------------- " + EnumColor.DARK_BLUE + "[=======]" + EnumColor.GREY + " -------------"));
                    return EnumActionResult.SUCCESS;
                }
                if (drain) {
                    this.setEnergy(stack, this.getEnergy(stack) - ItemNetworkReader.ENERGY_PER_USE);
                }
                final Set<DynamicNetwork> iteratedNetworks = new HashSet<DynamicNetwork>();
                for (final EnumFacing iterSide : EnumFacing.field_82609_l) {
                    final Coord4D coord = Coord4D.get(tileEntity).offset(iterSide);
                    final TileEntity tile = coord.getTileEntity((IBlockAccess)world);
                    if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, iterSide.func_176734_d())) {
                        final IGridTransmitter transmitter2 = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, iterSide.func_176734_d());
                        if (transmitter2.getTransmitterNetwork().getPossibleAcceptors().contains(coord.offset(iterSide.func_176734_d())) && !iteratedNetworks.contains(transmitter2.getTransmitterNetwork())) {
                            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "------------- " + EnumColor.DARK_BLUE + "[" + transmitter2.getTransmissionType().getName() + "]" + EnumColor.GREY + " -------------"));
                            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + " *Connected sides: " + EnumColor.DARK_GREY + transmitter2.getTransmitterNetwork().getAcceptorDirections().get(coord.offset(iterSide.func_176734_d()))));
                            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "------------- " + EnumColor.DARK_BLUE + "[=======]" + EnumColor.GREY + " -------------"));
                            iteratedNetworks.add(transmitter2.getTransmitterNetwork());
                        }
                    }
                }
                return EnumActionResult.SUCCESS;
            }
            else if (player.func_70093_af() && MekanismAPI.debug) {
                final String[] strings = TransmitterNetworkRegistry.getInstance().toStrings();
                player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "---------- " + EnumColor.DARK_BLUE + "[Mekanism Debug]" + EnumColor.GREY + " ----------"));
                for (final String s : strings) {
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_GREY + s));
                }
                player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.GREY + "------------- " + EnumColor.DARK_BLUE + "[=======]" + EnumColor.GREY + " -------------"));
            }
        }
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean canSend(final ItemStack itemstack) {
        return false;
    }
    
    static {
        ItemNetworkReader.ENERGY_PER_USE = 400.0;
    }
}
