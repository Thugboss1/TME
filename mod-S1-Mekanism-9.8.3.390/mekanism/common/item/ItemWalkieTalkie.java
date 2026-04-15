// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import java.util.HashMap;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import mekanism.common.base.IItemNetwork;

public class ItemWalkieTalkie extends ItemMekanism implements IItemNetwork
{
    public static ModelResourceLocation OFF_MODEL;
    public static Map<Integer, ModelResourceLocation> CHANNEL_MODELS;
    
    public ItemWalkieTalkie() {
        this.func_77625_d(1);
    }
    
    public static ModelResourceLocation getModel(final int channel) {
        ItemWalkieTalkie.CHANNEL_MODELS.computeIfAbsent(Integer.valueOf(channel), c -> {
            new(net.minecraft.client.renderer.block.model.ModelResourceLocation.class)();
            new ResourceLocation("mekanism", "WalkieTalkie_ch" + c);
            final ResourceLocation resourceLocation;
            new ModelResourceLocation(resourceLocation, "inventory");
            return;
        });
        return ItemWalkieTalkie.CHANNEL_MODELS.get(channel);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, (List)list, flag);
        list.add((this.getOn(itemstack) ? EnumColor.DARK_GREEN : EnumColor.DARK_RED) + LangUtils.localize("gui." + (this.getOn(itemstack) ? "on" : "off")));
        list.add(EnumColor.DARK_AQUA + LangUtils.localize("tooltip.channel") + ": " + EnumColor.GREY + this.getChannel(itemstack));
        if (!MekanismConfig.current().general.voiceServerEnabled.val()) {
            list.add(EnumColor.DARK_RED + LangUtils.localize("tooltip.walkie_disabled"));
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack itemStack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            this.setOn(itemStack, !this.getOn(itemStack));
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemStack);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, @Nonnull final ItemStack newStack, final boolean slotChanged) {
        return !ItemStack.func_179545_c(oldStack, newStack);
    }
    
    public void setOn(final ItemStack itemStack, final boolean on) {
        ItemDataUtils.setBoolean(itemStack, "on", on);
    }
    
    public boolean getOn(final ItemStack itemStack) {
        return ItemDataUtils.getBoolean(itemStack, "on");
    }
    
    public void setChannel(final ItemStack itemStack, final int channel) {
        ItemDataUtils.setInt(itemStack, "channel", channel);
    }
    
    public int getChannel(final ItemStack itemStack) {
        int channel = ItemDataUtils.getInt(itemStack, "channel");
        if (channel == 0) {
            this.setChannel(itemStack, 1);
            channel = 1;
        }
        return channel;
    }
    
    @Override
    public void handlePacketData(final ItemStack stack, final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int channel = dataStream.readInt();
            this.setChannel(stack, channel);
        }
    }
    
    static {
        ItemWalkieTalkie.OFF_MODEL = new ModelResourceLocation(new ResourceLocation("mekanism", "WalkieTalkie"), "inventory");
        ItemWalkieTalkie.CHANNEL_MODELS = new HashMap<Integer, ModelResourceLocation>();
    }
}
