// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraftforge.fml.common.Optional;
import mekanism.common.integration.multipart.MultipartMekanism;
import mcmultipart.api.multipart.IMultipart;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tier.BaseTier;
import net.minecraft.client.settings.GameSettings;
import mekanism.common.tier.ConductorTier;
import mekanism.common.tier.TransporterTier;
import mekanism.common.tier.TubeTier;
import mekanism.common.tier.PipeTier;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tier.CableTier;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.block.states.BlockStateTransmitter;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import mekanism.common.tile.transmitter.TileEntitySidedPipe;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.Block;
import mekanism.common.base.ITierItem;

public class ItemBlockTransmitter extends ItemBlockMultipartAble implements ITierItem
{
    public Block metaBlock;
    
    public ItemBlockTransmitter(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Override
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        final boolean place = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state);
        if (place) {
            final TileEntitySidedPipe tileEntity = (TileEntitySidedPipe)world.func_175625_s(pos);
            tileEntity.setBaseTier(this.getBaseTier(stack));
            if (!world.field_72995_K) {
                Mekanism.packetHandler.sendUpdatePacket(tileEntity);
            }
        }
        return place;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
            final TransmissionType transmission = BlockStateTransmitter.TransmitterType.values()[itemstack.func_77952_i()].getTransmission();
            final BaseTier tier = this.getBaseTier(itemstack);
            if (transmission == TransmissionType.ENERGY) {
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(CableTier.get(tier).getCableCapacity()) + "/t");
            }
            else if (transmission == TransmissionType.FLUID) {
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + PipeTier.get(tier).getPipeCapacity() + "mB/t");
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.pumpRate") + ": " + EnumColor.GREY + PipeTier.get(tier).getPipePullAmount() + "mB/t");
            }
            else if (transmission == TransmissionType.GAS) {
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.capacity") + ": " + EnumColor.GREY + TubeTier.get(tier).getTubeCapacity() + "mB/t");
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.pumpRate") + ": " + EnumColor.GREY + TubeTier.get(tier).getTubePullAmount() + "mB/t");
            }
            else if (transmission == TransmissionType.ITEM) {
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.speed") + ": " + EnumColor.GREY + TransporterTier.get(tier).getSpeed() / 5 + " m/s");
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.pumpRate") + ": " + EnumColor.GREY + TransporterTier.get(tier).getPullAmount() * 2 + "/s");
            }
            else if (transmission == TransmissionType.HEAT) {
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.conduction") + ": " + EnumColor.GREY + ConductorTier.get(tier).getInverseConduction());
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.insulation") + ": " + EnumColor.GREY + ConductorTier.get(tier).getBaseConductionInsulation());
                list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.heatCapacity") + ": " + EnumColor.GREY + ConductorTier.get(tier).getInverseHeatCapacity());
            }
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails"));
        }
        else {
            final BlockStateTransmitter.TransmitterType type = BlockStateTransmitter.TransmitterType.values()[itemstack.func_77952_i()];
            switch (type) {
                case UNIVERSAL_CABLE: {
                    list.add(EnumColor.DARK_GREY + LangUtils.localize("tooltip.capableTrans") + ":");
                    list.add("- " + EnumColor.PURPLE + "RF " + EnumColor.GREY + "(ThermalExpansion)");
                    list.add("- " + EnumColor.PURPLE + "EU " + EnumColor.GREY + "(IndustrialCraft)");
                    list.add("- " + EnumColor.PURPLE + "Joules " + EnumColor.GREY + "(Mekanism)");
                    break;
                }
                case MECHANICAL_PIPE: {
                    list.add(EnumColor.DARK_GREY + LangUtils.localize("tooltip.capableTrans") + ":");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.fluids") + " " + EnumColor.GREY + "(MinecraftForge)");
                    break;
                }
                case PRESSURIZED_TUBE: {
                    list.add(EnumColor.DARK_GREY + LangUtils.localize("tooltip.capableTrans") + ":");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.gasses") + " (Mekanism)");
                    break;
                }
                case LOGISTICAL_TRANSPORTER: {
                    list.add(EnumColor.DARK_GREY + LangUtils.localize("tooltip.capableTrans") + ":");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.items") + " (" + LangUtils.localize("tooltip.universal") + ")");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.blocks") + " (" + LangUtils.localize("tooltip.universal") + ")");
                    break;
                }
                case RESTRICTIVE_TRANSPORTER: {
                    list.add(EnumColor.DARK_GREY + LangUtils.localize("tooltip.capableTrans") + ":");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.items") + " (" + LangUtils.localize("tooltip.universal") + ")");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.blocks") + " (" + LangUtils.localize("tooltip.universal") + ")");
                    list.add("- " + EnumColor.DARK_RED + LangUtils.localize("tooltip.restrictiveDesc"));
                    break;
                }
                case DIVERSION_TRANSPORTER: {
                    list.add(EnumColor.DARK_GREY + LangUtils.localize("tooltip.capableTrans") + ":");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.items") + " (" + LangUtils.localize("tooltip.universal") + ")");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.blocks") + " (" + LangUtils.localize("tooltip.universal") + ")");
                    list.add("- " + EnumColor.DARK_RED + LangUtils.localize("tooltip.diversionDesc"));
                    break;
                }
                case THERMODYNAMIC_CONDUCTOR: {
                    list.add(EnumColor.DARK_GREY + LangUtils.localize("tooltip.capableTrans") + ":");
                    list.add("- " + EnumColor.PURPLE + LangUtils.localize("tooltip.heat") + " (Mekanism)");
                    break;
                }
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        final BlockStateTransmitter.TransmitterType type = BlockStateTransmitter.TransmitterType.get(stack.func_77952_i());
        String name = type.getTranslationKey();
        if (type.hasTiers()) {
            final BaseTier tier = this.getBaseTier(stack);
            name = tier.getSimpleName() + name;
        }
        return this.func_77658_a() + "." + name;
    }
    
    @Override
    public BaseTier getBaseTier(final ItemStack itemstack) {
        if (!itemstack.func_77942_o()) {
            return BaseTier.BASIC;
        }
        return BaseTier.values()[itemstack.func_77978_p().func_74762_e("tier")];
    }
    
    @Override
    public void setBaseTier(final ItemStack itemstack, final BaseTier tier) {
        if (!itemstack.func_77942_o()) {
            itemstack.func_77982_d(new NBTTagCompound());
        }
        itemstack.func_77978_p().func_74768_a("tier", tier.ordinal());
    }
    
    @Optional.Method(modid = "mcmultipart")
    @Override
    protected IMultipart getMultiPart() {
        return (IMultipart)MultipartMekanism.TRANSMITTER_MP;
    }
}
