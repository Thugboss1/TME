// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.handler;

import thaumicperiphery.util.ManaUtil;
import net.minecraft.util.math.MathHelper;
import thaumcraft.client.lib.UtilsFX;
import java.awt.Color;
import thaumcraft.api.aspects.Aspect;
import teamroots.embers.util.EmberInventoryUtil;
import thaumcraft.common.config.ModConfig;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import thaumicperiphery.items.ItemCasterElementium;
import thaumicperiphery.items.ItemCasterEmber;
import thaumicperiphery.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.text.DecimalFormat;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicperiphery", value = { Side.CLIENT })
public class HUDHandler
{
    public static final ResourceLocation TC_HUD;
    private static final DecimalFormat smallFormatter;
    private static final DecimalFormat largeFormatter;
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void renderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            final Minecraft mc = FMLClientHandler.instance().getClient();
            if (mc.func_175606_aa() instanceof EntityPlayer) {
                final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().func_175606_aa();
                final long time = System.currentTimeMillis();
                if (player != null && mc.field_71415_G && Minecraft.func_71382_s()) {
                    ItemStack stack = player.func_184614_ca();
                    for (int i = 0; i < 2; ++i) {
                        if (Config.emberCaster && stack.func_77973_b() != null && stack.func_77973_b() instanceof ItemCasterEmber) {
                            renderEmberCasterHUD(mc, event.renderTickTime, player, time);
                            break;
                        }
                        if (Config.manaCaster && stack.func_77973_b() != null && stack.func_77973_b() instanceof ItemCasterElementium) {
                            renderManaCasterHUD(mc, event.renderTickTime, player, time);
                            break;
                        }
                        stack = player.func_184592_cb();
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void renderEmberCasterHUD(final Minecraft mc, final float renderTickTime, final EntityPlayer player, final long time) {
        final short short1 = 240;
        final short short2 = 240;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, short1 / 1.0f, short2 / 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPushMatrix();
        final ScaledResolution sr = new ScaledResolution(mc);
        GL11.glClear(256);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, sr.func_78327_c(), sr.func_78324_d(), 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        final int l = sr.func_78328_b();
        final int dialLocation = ModConfig.CONFIG_GRAPHICS.dialBottom ? (l - 32) : 0;
        GL11.glTranslatef(0.0f, (float)dialLocation, -2000.0f);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        mc.field_71446_o.func_110577_a(HUDHandler.TC_HUD);
        GL11.glTranslatef(16.0f, 16.0f, 0.0f);
        final double max = EmberInventoryUtil.getEmberCapacityTotal(player);
        final double amount = EmberInventoryUtil.getEmberTotal(player);
        GL11.glPushMatrix();
        GL11.glTranslatef(16.0f, -10.0f, 0.0f);
        GL11.glScaled(0.5, 0.5, 0.5);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        final int loc = (int)(30.0 * amount / max);
        GL11.glPushMatrix();
        final Color ac = new Color(Aspect.FIRE.getColor());
        UtilsFX.drawTexturedQuad(-4.0f, 5.0f, 104.0f, 0.0f, 8.0f, 30.0f, -90.0);
        GL11.glColor4f(ac.getRed() / 255.0f, ac.getGreen() / 255.0f, ac.getBlue() / 255.0f, 0.8f);
        UtilsFX.drawTexturedQuad(-4.0f, (float)(35 - loc), 104.0f, 0.0f, 8.0f, (float)loc, -90.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        UtilsFX.drawTexturedQuad(-8.0f, -3.0f, 72.0f, 0.0f, 16.0f, 42.0f, -90.0);
        GL11.glPopMatrix();
        final int sh = 0;
        if (player.func_70093_af()) {
            GL11.glPushMatrix();
            GL11.glRotatef(-90.0f, 0.0f, 0.0f, 1.0f);
            String msg;
            if (MathHelper.func_76128_c(amount) > 9999) {
                msg = HUDHandler.largeFormatter.format(amount / 1000.0);
            }
            else {
                msg = HUDHandler.smallFormatter.format(amount);
            }
            mc.field_71456_v.func_73731_b(mc.field_71466_p, msg, -32, -4, 16777215);
            GL11.glPopMatrix();
            mc.field_71446_o.func_110577_a(HUDHandler.TC_HUD);
        }
        GL11.glPopMatrix();
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }
    
    @SideOnly(Side.CLIENT)
    private static void renderManaCasterHUD(final Minecraft mc, final float renderTickTime, final EntityPlayer player, final long time) {
        final short short1 = 240;
        final short short2 = 240;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, short1 / 1.0f, short2 / 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPushMatrix();
        final ScaledResolution sr = new ScaledResolution(mc);
        GL11.glClear(256);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, sr.func_78327_c(), sr.func_78324_d(), 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        final int l = sr.func_78328_b();
        final int dialLocation = ModConfig.CONFIG_GRAPHICS.dialBottom ? (l - 32) : 0;
        GL11.glTranslatef(0.0f, (float)dialLocation, -2000.0f);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        mc.field_71446_o.func_110577_a(HUDHandler.TC_HUD);
        GL11.glTranslatef(16.0f, 16.0f, 0.0f);
        final double manaPercentage = ManaUtil.getStoredMana(player);
        GL11.glPushMatrix();
        GL11.glTranslatef(16.0f, -10.0f, 0.0f);
        GL11.glScaled(0.5, 0.5, 0.5);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        final int loc = (int)(30.0 * manaPercentage);
        GL11.glPushMatrix();
        final Color ac = new Color(Aspect.ALCHEMY.getColor());
        UtilsFX.drawTexturedQuad(-4.0f, 5.0f, 104.0f, 0.0f, 8.0f, 30.0f, -90.0);
        GL11.glColor4f(ac.getRed() / 255.0f, ac.getGreen() / 255.0f, ac.getBlue() / 255.0f, 0.8f);
        UtilsFX.drawTexturedQuad(-4.0f, (float)(35 - loc), 104.0f, 0.0f, 8.0f, (float)loc, -90.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        UtilsFX.drawTexturedQuad(-8.0f, -3.0f, 72.0f, 0.0f, 16.0f, 42.0f, -90.0);
        GL11.glPopMatrix();
        GL11.glPopMatrix();
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }
    
    static {
        TC_HUD = new ResourceLocation("thaumcraft", "textures/gui/hud.png");
        smallFormatter = new DecimalFormat("####");
        largeFormatter = new DecimalFormat("#.#k");
    }
}
