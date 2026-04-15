// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.handlers;

import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.vec.Cuboid6;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.draconicevolution.api.ICrystalLink;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import codechicken.lib.render.CCModel;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Map;

public class BinderHandler
{
    public static Map<AxisAlignedBB, CCModel> modelCache;
    
    public static boolean onBinderUse(final EntityPlayer player, final EnumHand hand, final World world, final BlockPos blockClicked, @Nonnull final ItemStack binder, final EnumFacing sideClicked) {
        final TileEntity tile = world.func_175625_s(blockClicked);
        final boolean isBound = isBound(binder);
        if (tile instanceof ICrystalLink && player.func_70093_af()) {
            bind(binder, blockClicked);
            if (world.field_72995_K) {
                ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.posSavedToTool.info", TextFormatting.GREEN, new Object[] { -442611624 });
                player.func_184609_a(hand);
            }
            return true;
        }
        if (tile instanceof ICrystalLink && !isBound) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.toolNotBound.info", TextFormatting.RED, new Object[] { -442611624 });
            return true;
        }
        if (!isBound) {
            return false;
        }
        final BlockPos boundLinkable = getBound(binder);
        if (boundLinkable.equals((Object)blockClicked)) {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.linkToSelf.info", TextFormatting.RED, new Object[] { -442611624 });
            return true;
        }
        final TileEntity boundTile = world.func_175625_s(boundLinkable);
        if (boundTile instanceof ICrystalLink) {
            if (((ICrystalLink)boundTile).binderUsed(player, blockClicked, sideClicked)) {
                player.func_184609_a(hand);
            }
        }
        else {
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.boundToInvalid.info", TextFormatting.RED, new Object[] { -442611624 });
        }
        return true;
    }
    
    private static boolean isBound(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_150297_b("draconicevolution:binder", 11);
    }
    
    private static void bind(final ItemStack stack, final BlockPos pos) {
        ItemNBTHelper.getCompound(stack).func_74783_a("draconicevolution:binder", new int[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() });
    }
    
    private static BlockPos getBound(final ItemStack stack) {
        final int[] intArray = stack.func_77978_p().func_74759_k("draconicevolution:binder");
        return new BlockPos(intArray[0], intArray[1], intArray[2]);
    }
    
    public static boolean clearBinder(final EntityPlayer player, @Nonnull final ItemStack stack) {
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("draconicevolution:binder")) {
            stack.func_77978_p().func_82580_o("draconicevolution:binder");
            ChatHelper.indexedTrans((ICommandSender)player, "eNet.de.posCleared.info", TextFormatting.GREEN, new Object[] { -442611624 });
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderWorldOverlay(final EntityPlayerSP player, final World world, final ItemStack stack, final Minecraft mc, final float partialTicks) {
        if (!isBound(stack)) {
            return;
        }
        final BlockPos pos = getBound(stack);
        final boolean valid = world.func_175625_s(pos) instanceof ICrystalLink;
        final double offsetX = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTicks;
        final double offsetY = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTicks;
        final double offsetZ = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTicks;
        final IBlockState state = world.func_180495_p(pos);
        final Cuboid6 cuboid6 = new Cuboid6(state.func_177230_c().func_185496_a(state, (IBlockAccess)world, pos));
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179137_b(pos.func_177958_n() - offsetX, pos.func_177956_o() - offsetY, pos.func_177952_p() - offsetZ);
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(valid ? 0.0f : 1.0f, valid ? 1.0f : 0.0f, 0.0f, 0.5f);
        GlStateManager.func_179097_i();
        RenderUtils.drawCuboidOutline(cuboid6);
        GlStateManager.func_179126_j();
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    private static CCModel modelForAABB(final AxisAlignedBB aabb) {
        if (!BinderHandler.modelCache.containsKey(aabb)) {
            BinderHandler.modelCache.put(aabb, CCModel.newModel(7, 24).generateBlock(0, new Cuboid6(aabb)));
        }
        return BinderHandler.modelCache.get(aabb);
    }
    
    static {
        BinderHandler.modelCache = new HashMap<AxisAlignedBB, CCModel>();
    }
}
