// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.interblock.FlatTransferNodeHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.EnumActionResult;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumHand;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fml.common.Optional;
import com.rwtema.extrautils2.backend.ILeftClickHandler;
import buildcraft.api.tools.IToolWrench;
import crazypants.enderio.api.tool.ITool;
import com.rwtema.extrautils2.api.tools.IWrench;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

@Optional.InterfaceList({ @Optional.Interface(iface = "crazypants.enderio.api.tool.ITool", modid = "EnderIOAPI|Tools"), @Optional.Interface(iface = "crazypants.enderio.api.tool.IHideFacades", modid = "EnderIOAPI|Tools"), @Optional.Interface(iface = "buildcraft.api.tools.IToolWrench", modid = "BuildCraftAPI|tools"), @Optional.Interface(iface = "cofh.api.item.IToolHammer", modid = "cofhapi|item") })
public class ItemWrench extends XUItemFlatMetadata implements IWrench, ITool, IToolWrench, ILeftClickHandler
{
    public ICapabilityProvider wrenchProvider;
    
    public ItemWrench() {
        super(new String[] { "pipe_wrench" });
        this.wrenchProvider = (ICapabilityProvider)new ICapabilityProvider() {
            public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
                return this.getCapability(capability, facing) != null;
            }
            
            public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
                if (capability == IWrench.CAPABILITY) {
                    return (T)ItemWrench.this;
                }
                return null;
            }
        };
        this.func_77625_d(1);
    }
    
    public boolean renderAsTool() {
        return true;
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    @Nonnull
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return this.wrenchProvider;
    }
    
    public boolean shouldHideFacades(final ItemStack stack, final EntityPlayer player) {
        return false;
    }
    
    public boolean canUse(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
        return true;
    }
    
    public void used(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
    }
    
    public boolean canWrench(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
        return true;
    }
    
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
    }
    
    public boolean leftClick(final World world, final EntityPlayer player, final ItemStack stack) {
        return XU2Entries.flatTransferNode.isActive() && XU2Entries.flatTransferNode.value.leftClick(world, player, stack);
    }
    
    public EnumActionResult onItemUseFirstBase(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (XU2Entries.flatTransferNode.isActive()) {
            final FlatTransferNodeHandler.FlatTransferNode node = ItemFlatTransferNode.getCurrentFlatTransferNode(player);
            if (node != null) {
                if (world.field_72995_K) {
                    ExtraUtils2.proxy.run(new ClientRunnable() {
                        @SideOnly(Side.CLIENT)
                        @Override
                        public void run() {
                            final NetHandlerPlayClient connection = Minecraft.func_71410_x().func_147114_u();
                            if (connection != null) {
                                connection.func_147297_a((Packet)new CPacketPlayerTryUseItemOnBlock(pos, side, hand, hitX, hitY, hitZ));
                            }
                        }
                    });
                }
                else if (player.func_70093_af()) {
                    XU2Entries.flatTransferNode.value.leftClick(world, player, stack);
                }
                else {
                    player.openGui((Object)ExtraUtils2.instance, FlatTransferNodeHandler.guiIdSides[node.side.ordinal()], world, node.pos.func_177958_n(), node.pos.func_177956_o(), node.pos.func_177952_p());
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return super.onItemUseFirstBase(stack, player, world, pos, side, hitX, hitY, hitZ, hand);
    }
}
