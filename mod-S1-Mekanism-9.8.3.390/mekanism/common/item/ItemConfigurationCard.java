// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.util.ItemDataUtils;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.Mekanism;
import mekanism.common.base.ITileNetwork;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.api.IConfigCardAccess;
import mekanism.common.util.SecurityUtils;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemConfigurationCard extends ItemMekanism
{
    public ItemConfigurationCard() {
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, (List)list, flag);
        list.add(EnumColor.GREY + LangUtils.localize("gui.data") + ": " + EnumColor.INDIGO + LangUtils.localize(this.getDataType(itemstack)));
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.CONFIG_CARD_CAPABILITY, side)) {
                if (SecurityUtils.canAccess(player, tileEntity)) {
                    final ItemStack stack = player.func_184586_b(hand);
                    if (player.func_70093_af()) {
                        NBTTagCompound data = this.getBaseData(tileEntity);
                        if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY, side)) {
                            final IConfigCardAccess.ISpecialConfigData special = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY, side);
                            data = special.getConfigurationData(data);
                        }
                        if (data != null) {
                            data.func_74778_a("dataType", this.getNameFromTile(tileEntity, side));
                            this.setData(stack, data);
                            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.GREY + LangUtils.localize("tooltip.configurationCard.got").replaceAll("%s", EnumColor.INDIGO + LangUtils.localize(data.func_74779_i("dataType")) + EnumColor.GREY)));
                        }
                        return EnumActionResult.SUCCESS;
                    }
                    NBTTagCompound data = this.getData(stack);
                    if (data != null) {
                        if (this.getNameFromTile(tileEntity, side).equals(this.getDataType(stack))) {
                            this.setBaseData(data, tileEntity);
                            if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY, side)) {
                                final IConfigCardAccess.ISpecialConfigData special = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY, side);
                                special.setConfigurationData(data);
                            }
                            this.updateTile(tileEntity);
                            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.DARK_GREEN + LangUtils.localize("tooltip.configurationCard.set").replaceAll("%s", EnumColor.INDIGO + LangUtils.localize(this.getDataType(stack)) + EnumColor.DARK_GREEN)));
                        }
                        else {
                            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.RED + LangUtils.localize("tooltip.configurationCard.unequal") + "."));
                        }
                        return EnumActionResult.SUCCESS;
                    }
                }
                else {
                    SecurityUtils.displayNoAccess(player);
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    private <TILE extends TileEntity & ITileNetwork> void updateTile(final TileEntity tileEntity) {
        final ITileNetwork network = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.TILE_NETWORK_CAPABILITY, null);
        if (network instanceof TileEntity) {
            Mekanism.packetHandler.sendUpdatePacket((TileEntity)network);
        }
    }
    
    private NBTTagCompound getBaseData(final TileEntity tile) {
        final NBTTagCompound nbtTags = new NBTTagCompound();
        if (tile instanceof IRedstoneControl) {
            nbtTags.func_74768_a("controlType", ((IRedstoneControl)tile).getControlType().ordinal());
        }
        if (tile instanceof ISideConfiguration) {
            ((ISideConfiguration)tile).getConfig().write(nbtTags);
            ((ISideConfiguration)tile).getEjector().write(nbtTags);
        }
        return nbtTags;
    }
    
    private void setBaseData(final NBTTagCompound nbtTags, final TileEntity tile) {
        if (tile instanceof IRedstoneControl) {
            ((IRedstoneControl)tile).setControlType(IRedstoneControl.RedstoneControl.values()[nbtTags.func_74762_e("controlType")]);
        }
        if (tile instanceof ISideConfiguration) {
            ((ISideConfiguration)tile).getConfig().read(nbtTags);
            ((ISideConfiguration)tile).getEjector().read(nbtTags);
        }
    }
    
    private String getNameFromTile(final TileEntity tile, final EnumFacing side) {
        String ret = Integer.toString(tile.hashCode());
        if (tile instanceof TileEntityContainerBlock) {
            ret = tile.func_145838_q().func_149739_a() + "." + ((TileEntityContainerBlock)tile).fullName + ".name";
        }
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY, side)) {
            final IConfigCardAccess.ISpecialConfigData special = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY, side);
            ret = special.getDataType();
        }
        return ret;
    }
    
    public void setData(final ItemStack itemstack, final NBTTagCompound data) {
        if (data != null) {
            ItemDataUtils.setCompound(itemstack, "data", data);
        }
        else {
            ItemDataUtils.removeData(itemstack, "data");
        }
    }
    
    public NBTTagCompound getData(final ItemStack itemstack) {
        final NBTTagCompound data = ItemDataUtils.getCompound(itemstack, "data");
        if (data.func_82582_d()) {
            return null;
        }
        return ItemDataUtils.getCompound(itemstack, "data");
    }
    
    public String getDataType(final ItemStack itemstack) {
        final NBTTagCompound data = this.getData(itemstack);
        if (data != null) {
            return data.func_74779_i("dataType");
        }
        return "gui.none";
    }
}
