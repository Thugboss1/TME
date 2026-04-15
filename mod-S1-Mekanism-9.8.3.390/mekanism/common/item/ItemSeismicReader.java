// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.Entity;
import mekanism.api.Chunk3D;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collection;
import mekanism.common.util.MekanismUtils;
import net.minecraft.client.settings.GameSettings;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSeismicReader extends ItemEnergized
{
    public static final double ENERGY_USAGE = 250.0;
    
    public ItemSeismicReader() {
        super(12000.0);
    }
    
    @Override
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    @Override
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.INDIGO + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.and") + " " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.modeSwitchKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDesc") + ".");
        }
        else if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.modeSwitchKey)) {
            super.func_77624_a(itemstack, world, list, flag);
        }
        else {
            list.addAll(MekanismUtils.splitTooltip(LangUtils.localize("tooltip.mekanism.SeismicReader"), itemstack));
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer entityplayer, @Nonnull final EnumHand hand) {
        final Chunk3D chunk = new Chunk3D((Entity)entityplayer);
        final ItemStack itemstack = entityplayer.func_184586_b(hand);
        if (this.getEnergy(itemstack) < 250.0 && !entityplayer.field_71075_bZ.field_75098_d) {
            if (!world.field_72995_K) {
                entityplayer.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.RED + LangUtils.localize("tooltip.seismicReader.needsEnergy")));
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
        }
        if (!MekanismUtils.isChunkVibrated(chunk)) {
            if (!world.field_72995_K) {
                entityplayer.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.RED + LangUtils.localize("tooltip.seismicReader.noVibrations")));
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
        }
        if (!entityplayer.field_71075_bZ.field_75098_d) {
            this.setEnergy(itemstack, this.getEnergy(itemstack) - 250.0);
        }
        MekanismUtils.openItemGui(entityplayer, hand, 38);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
    }
}
