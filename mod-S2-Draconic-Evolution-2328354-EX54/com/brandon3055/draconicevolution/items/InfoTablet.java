// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import codechicken.lib.reflect.ReflectionManager;
import java.net.URI;
import codechicken.lib.reflect.ObfMapping;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.projectintelligence.api.PiAPI;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.items.ItemBCore;

public class InfoTablet extends ItemBCore
{
    public static boolean nagShown;
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (worldIn.field_72995_K && !openPIGui()) {
            this.openGui();
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, hand);
    }
    
    public static boolean openPIGui() {
        return Loader.isModLoaded("projectintelligence") && doOpenPiGui();
    }
    
    @Optional.Method(modid = "projectintelligence")
    public static boolean doOpenPiGui() {
        if (PiAPI.isAPIAvalible()) {
            PiAPI.openModPage((GuiScreen)null, "draconicevolution");
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    private void openGui() {
        final GuiModWiki guiModWiki = new GuiModWiki();
        Minecraft.func_71410_x().func_147108_a((GuiScreen)guiModWiki);
        if (!InfoTablet.nagShown) {
            InfoTablet.nagShown = true;
            try {
                final ObfMapping mapping = new ObfMapping("net/minecraft/client/gui/GuiScreen", "field_175286_t");
                ReflectionManager.setField(mapping, (Object)guiModWiki, (Object)new URI("https://minecraft.curseforge.com/projects/project-intelligence"));
                final GuiConfirmOpenLink guiConfirm = new GuiConfirmOpenLink(guiModWiki, "https://minecraft.curseforge.com/projects/project-intelligence", 31102009, true) {
                    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
                        super.func_73863_a(mouseX, mouseY, partialTicks);
                        GuiHelper.drawCenteredSplitString(this.field_146289_q, "The documentation built into DE is now obsolete and will be removed in the next update. To access the new and improved in game documentation for DE please install Project Intelligence. (You will only see this message once per game session)", this.field_146294_l / 2, 105, this.field_146294_l - 50, 16764108, false);
                    }
                };
                guiConfirm.func_146358_g();
                Minecraft.func_71410_x().func_147108_a((GuiScreen)guiConfirm);
            }
            catch (final Throwable e) {
                e.printStackTrace();
                Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentString("Please install Project Intelligence. https://minecraft.curseforge.com/projects/project-intelligence"));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_77624_a(stack, world, (List)tooltip, advanced);
    }
    
    static {
        InfoTablet.nagShown = false;
    }
}
