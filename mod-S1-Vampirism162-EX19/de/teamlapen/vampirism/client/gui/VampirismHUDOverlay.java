// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.client.renderer.BufferBuilder;
import de.teamlapen.vampirism.util.HalloweenSpecial;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import de.teamlapen.vampirism.api.entity.player.vampire.IBloodStats;
import net.minecraft.client.gui.Gui;
import net.minecraftforge.client.GuiIngameForge;
import net.minecraft.client.renderer.GlStateManager;
import de.teamlapen.vampirism.util.Helper;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.config.Configs;
import org.lwjgl.opengl.GL11;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.lib.lib.util.FluidLib;
import de.teamlapen.vampirism.core.ModFluids;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.util.math.MathHelper;
import de.teamlapen.vampirism.entity.hunter.EntityHunterBase;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.IBiteableEntity;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.player.vampire.actions.VampireActions;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.client.gui.ExtendedGui;

@SideOnly(Side.CLIENT)
public class VampirismHUDOverlay extends ExtendedGui
{
    private final Minecraft mc;
    private final ResourceLocation icons;
    private final ResourceLocation icons_poison;
    private int screenColor;
    private int screenPercentage;
    private boolean fullScreen;
    private int renderFullTick;
    private int rederFullOn;
    private int renderFullOff;
    private int renderFullColor;
    private int screenBottomColor;
    private int screenBottomPercentage;
    
    public VampirismHUDOverlay(final Minecraft mc) {
        this.icons = new ResourceLocation("vampirism:textures/gui/icons.png");
        this.icons_poison = new ResourceLocation("vampirism", "textures/gui/icons_poison.png");
        this.screenColor = 0;
        this.screenPercentage = 0;
        this.fullScreen = false;
        this.renderFullTick = 0;
        this.screenBottomColor = 0;
        this.screenBottomPercentage = 0;
        this.mc = mc;
    }
    
    public void makeRenderFullColor(final int on, final int off, int color) {
        this.rederFullOn = on;
        this.renderFullOff = off;
        this.renderFullTick = on + off;
        if ((color >> 24 & 0xFF) == 0x0) {
            color |= 0xFF000000;
        }
        this.renderFullColor = color;
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (this.mc.field_71439_g == null) {
            return;
        }
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final IFactionPlayer player = FactionPlayerHandler.get((EntityPlayer)this.mc.field_71439_g).getCurrentFactionPlayer();
        if (player instanceof VampirePlayer) {
            this.handleScreenColorVampire((VampirePlayer)player);
        }
        else if (player instanceof HunterPlayer) {
            this.handleScreenColorHunter((HunterPlayer)player);
        }
        else {
            this.screenPercentage = 0;
            this.screenBottomPercentage = 0;
        }
        if (this.renderFullTick > 0) {
            this.screenColor = this.renderFullColor;
            this.fullScreen = true;
            if (this.renderFullTick > this.renderFullOff) {
                this.screenPercentage = (int)(100.0f * (1.0f - (this.renderFullTick - this.renderFullOff) / (float)this.rederFullOn));
            }
            else {
                this.screenPercentage = (int)(100 * this.renderFullTick / (float)this.renderFullOff);
            }
            --this.renderFullTick;
        }
    }
    
    @SubscribeEvent
    public void onRenderCrosshair(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.CROSSHAIRS) {
            return;
        }
        final RayTraceResult p = Minecraft.func_71410_x().field_71476_x;
        if (p != null && p.field_72313_a == RayTraceResult.Type.ENTITY && p.field_72308_g != null) {
            final IVampirePlayer player = VampirePlayer.get((EntityPlayer)this.mc.field_71439_g);
            if (player.getLevel() > 0 && !this.mc.field_71439_g.func_175149_v() && !player.getActionHandler().isActionActive(VampireActions.bat)) {
                final Entity entity = p.field_72308_g;
                IBiteableEntity biteable = null;
                if (entity instanceof IBiteableEntity) {
                    biteable = (IBiteableEntity)entity;
                }
                else if (entity instanceof EntityCreature) {
                    biteable = ExtendedCreature.get((EntityCreature)entity);
                }
                else if (entity instanceof EntityPlayer) {
                    biteable = VampirePlayer.get((EntityPlayer)entity);
                }
                if (biteable != null && biteable.canBeBitten(player)) {
                    int color = 16711680;
                    if (entity instanceof EntityHunterBase || (entity instanceof EntityCreature && ExtendedCreature.get((EntityCreature)entity).hasPoisonousBlood())) {
                        color = 626722;
                    }
                    this.renderBloodFangs(event.getResolution().func_78326_a(), event.getResolution().func_78328_b(), MathHelper.func_76131_a(biteable.getBloodLevelRelative(), 0.2f, 1.0f), color);
                    event.setCanceled(true);
                }
            }
        }
        else if (p != null && p.field_72313_a == RayTraceResult.Type.BLOCK) {
            final IBlockState block = Minecraft.func_71410_x().field_71441_e.func_180495_p(p.func_178782_a());
            if (ModBlocks.blood_container.equals(block.func_177230_c())) {
                final IVampirePlayer player2 = VampirePlayer.get((EntityPlayer)this.mc.field_71439_g);
                if (player2.wantsBlood()) {
                    final TileEntity tile = Minecraft.func_71410_x().field_71441_e.func_175625_s(p.func_178782_a());
                    if (tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null) && FluidLib.getFluidAmount((IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null), ModFluids.blood) > 0) {
                        this.renderBloodFangs(event.getResolution().func_78326_a(), event.getResolution().func_78328_b(), 1.0f, 16711680);
                        event.setCanceled(true);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onRenderExperienceBar(final RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.EXPERIENCE) {
            return;
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(2896);
        final IPlayableFaction faction = FactionPlayerHandler.get((EntityPlayer)this.mc.field_71439_g).getCurrentFaction();
        if (this.mc.field_71442_b.func_78763_f() && faction != null && faction.renderLevel()) {
            final int color = faction.getColor();
            final String text = "" + FactionPlayerHandler.get((EntityPlayer)this.mc.field_71439_g).getCurrentLevel();
            final int x = (event.getResolution().func_78326_a() - this.mc.field_71466_p.func_78256_a(text)) / 2 + Configs.gui_level_offset_x;
            final int y = event.getResolution().func_78328_b() - Configs.gui_level_offset_y;
            this.mc.field_71466_p.func_78276_b(text, x + 1, y, 0);
            this.mc.field_71466_p.func_78276_b(text, x - 1, y, 0);
            this.mc.field_71466_p.func_78276_b(text, x, y + 1, 0);
            this.mc.field_71466_p.func_78276_b(text, x, y - 1, 0);
            this.mc.field_71466_p.func_78276_b(text, x, y, color);
        }
    }
    
    @SubscribeEvent
    public void onRenderHealthBar(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.HEALTH) {
            return;
        }
        if (this.mc.field_71439_g.func_70644_a(ModPotions.poison)) {
            this.mc.func_110434_K().func_110577_a(this.icons_poison);
        }
    }
    
    @SubscribeEvent
    public void onRenderFoodBar(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.FOOD) {
            return;
        }
        if (Helper.isVampire((Entity)this.mc.field_71439_g)) {
            event.setCanceled(true);
            if (this.mc.field_71442_b.func_78763_f()) {
                final IBloodStats stats = VampirePlayer.get((EntityPlayer)this.mc.field_71439_g).getBloodStats();
                GlStateManager.func_179147_l();
                this.mc.func_110434_K().func_110577_a(this.icons);
                final int left = event.getResolution().func_78326_a() / 2 + 91;
                final int top = event.getResolution().func_78328_b() - GuiIngameForge.right_height;
                GuiIngameForge.right_height += 10;
                final int blood = stats.getBloodLevel();
                final int maxBlood = stats.getMaxBlood();
                final int blood2 = blood - 20;
                final int maxBlood2 = maxBlood - 20;
                for (int i = 0; i < 10; ++i) {
                    final int idx = i * 2 + 1;
                    final int x = left - i * 8 - 9;
                    this.func_73729_b(x, top, 0, (idx <= maxBlood2) ? 9 : 0, 9, 9);
                    if (idx < blood) {
                        this.func_73729_b(x, top, 9, (idx < blood2) ? 9 : 0, 9, 9);
                        if (idx == blood2) {
                            this.func_73729_b(x, top, 18, 9, 9, 9);
                        }
                    }
                    else if (idx == blood) {
                        this.func_73729_b(x, top, 18, 0, 9, 9);
                    }
                }
                this.mc.func_110434_K().func_110577_a(Gui.field_110324_m);
                GlStateManager.func_179084_k();
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onRenderWorldLast(final RenderWorldLastEvent event) {
        if ((this.screenPercentage > 0 || this.screenBottomPercentage > 0) && !Configs.disable_screen_overlay) {
            final ScaledResolution scaledresolution = new ScaledResolution(this.mc);
            GlStateManager.func_179086_m(256);
            GlStateManager.func_179128_n(5889);
            GlStateManager.func_179096_D();
            GlStateManager.func_179130_a(0.0, scaledresolution.func_78327_c(), scaledresolution.func_78324_d(), 0.0, 1.0, -1.0);
            GlStateManager.func_179128_n(5888);
            GlStateManager.func_179096_D();
            GlStateManager.func_179094_E();
            GL11.glDisable(2929);
            final int w = scaledresolution.func_78326_a();
            final int h = scaledresolution.func_78328_b();
            if (this.fullScreen) {
                final float r = (this.screenColor >> 16 & 0xFF) / 255.0f;
                final float g = (this.screenColor >> 8 & 0xFF) / 255.0f;
                final float b = (this.screenColor & 0xFF) / 255.0f;
                final float a = this.screenPercentage / 100.0f * (this.screenColor >> 24 & 0xFF) / 255.0f;
                GlStateManager.func_179090_x();
                GlStateManager.func_179147_l();
                GlStateManager.func_179118_c();
                GlStateManager.func_179120_a(770, 771, 1, 0);
                GlStateManager.func_179103_j(7425);
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder worldrenderer = tessellator.func_178180_c();
                worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
                worldrenderer.func_181662_b(0.0, (double)h, (double)this.field_73735_i).func_181666_a(r, g, b, a).func_181675_d();
                worldrenderer.func_181662_b((double)w, (double)h, (double)this.field_73735_i).func_181666_a(r, g, b, a).func_181675_d();
                worldrenderer.func_181662_b((double)w, 0.0, (double)this.field_73735_i).func_181666_a(r, g, b, a).func_181675_d();
                worldrenderer.func_181662_b(0.0, 0.0, (double)this.field_73735_i).func_181666_a(r, g, b, a).func_181675_d();
                tessellator.func_78381_a();
                GlStateManager.func_179103_j(7424);
                GlStateManager.func_179084_k();
                GlStateManager.func_179141_d();
                GlStateManager.func_179098_w();
            }
            else if (this.screenPercentage > 0) {
                int bw = 0;
                int bh = 0;
                bh = Math.round(h / 4.0f * this.screenPercentage / 100.0f);
                bw = Math.round(w / 8.0f * this.screenPercentage / 100.0f);
                this.func_73733_a(0, 0, w, bh, this.screenColor, 0);
                this.func_73733_a(0, h - bh, w, h, 0, this.screenColor);
                this.drawGradientRect2(0, 0, bw, h, 0, this.screenColor);
                this.drawGradientRect2(w - bw, 0, w, h, this.screenColor, 0);
            }
            else {
                int hh = 0;
                hh = Math.round(h / 4.0f * this.screenBottomPercentage / 100.0f);
                this.func_73733_a(0, h - hh, w, h, 0, this.screenBottomColor);
            }
            GL11.glEnable(2929);
            GlStateManager.func_179121_F();
        }
        if (HalloweenSpecial.shouldRenderOverlay()) {
            this.renderHalloweenOverlay();
        }
    }
    
    private void handleScreenColorHunter(final HunterPlayer hunter) {
        if (hunter.getSpecialAttributes().isDisguised()) {
            this.screenPercentage = (int)(100.0f * hunter.getSpecialAttributes().getDisguiseProgress());
            this.screenColor = -15658735;
            this.fullScreen = false;
        }
        else if (hunter.getSpecialAttributes().isVampireNearby()) {
            this.screenPercentage = (int)(100.0f * hunter.getSpecialAttributes().getVampireNearbyProgress());
            this.screenColor = -2135287754;
            this.fullScreen = false;
        }
        else {
            this.screenPercentage = (int)Math.max(0.0f, this.screenPercentage / 20.0f * 19.0f);
        }
    }
    
    private void handleScreenColorVampire(final VampirePlayer vampire) {
        if (vampire.getActionHandler().isActionActive(VampireActions.vampire_rage)) {
            this.screenPercentage = 100;
            this.screenColor = -1048576;
            this.fullScreen = false;
        }
        else if ((this.screenPercentage = vampire.getTicksInSun() / 2) > 0) {
            final PotionEffect effect = this.mc.field_71439_g.func_70660_b(ModPotions.sunscreen);
            if (effect == null || effect.func_76458_c() < 5) {
                this.screenColor = -2219;
                this.fullScreen = false;
                if (vampire.getRepresentingPlayer().field_71075_bZ.field_75098_d || (effect != null && effect.func_76458_c() >= 4)) {
                    this.screenPercentage = Math.min(20, this.screenPercentage);
                }
            }
            else {
                this.screenPercentage = 0;
            }
        }
        else {
            this.screenPercentage = 0;
        }
        if (vampire.getActionHandler().isActionActive(VampireActions.bat)) {
            final float batPercentage = vampire.getActionHandler().getPercentageForAction(VampireActions.bat);
            if (batPercentage < 0.2f && batPercentage > 0.0f) {
                this.screenBottomColor = -865048583;
                this.screenBottomPercentage = (int)((0.2f - batPercentage) * 1000.0f);
                this.fullScreen = false;
            }
            else {
                this.screenBottomPercentage = 0;
            }
        }
        else {
            this.screenBottomPercentage = 0;
        }
    }
    
    private void renderBloodFangs(final int width, final int height, final float perc, final int color) {
        final float r = ((color & 0xFF0000) >> 16) / 256.0f;
        final float g = ((color & 0xFF00) >> 8) / 256.0f;
        final float b = (color & 0xFF) / 256.0f;
        this.mc.func_110434_K().func_110577_a(this.icons);
        final int left = width / 2 - 8;
        final int top = height / 2 - 4;
        GL11.glEnable(3042);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 0.7f);
        this.func_73729_b(left, top, 27, 0, 16, 10);
        GL11.glColor4f(r, g, b, 0.8f);
        final int percHeight = (int)(10.0f * perc);
        this.func_73729_b(left, top + (10 - percHeight), 27, 10 - percHeight, 16, percHeight);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(3042);
    }
    
    private void renderHalloweenOverlay() {
        GlStateManager.func_179094_E();
        final ScaledResolution scaledresolution = new ScaledResolution(this.mc);
        final int w = scaledresolution.func_78326_a();
        final int h = scaledresolution.func_78328_b();
        Minecraft.func_71410_x().field_71460_t.func_78478_c();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(new ResourceLocation("vampirism", "textures/gui/special_halloween.png"));
        final int width = 507;
        final int height = 102;
        final int x = (w - width) / 2;
        final int y = (h - height) / 2;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        func_146110_a(x, y, 0.0f, 0.0f, width, height, (float)width, (float)height);
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
}
