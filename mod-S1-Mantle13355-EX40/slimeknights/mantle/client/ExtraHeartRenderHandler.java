// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client;

import net.minecraft.client.gui.Gui;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.GuiIngameForge;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ExtraHeartRenderHandler
{
    private static final ResourceLocation ICON_HEARTS;
    private static final ResourceLocation ICON_ABSORB;
    private static final ResourceLocation ICON_VANILLA;
    private final Minecraft mc;
    private int updateCounter;
    private int playerHealth;
    private int lastPlayerHealth;
    private long healthUpdateCounter;
    private long lastSystemTime;
    private Random rand;
    private int height;
    private int width;
    private int regen;
    private static int left_height;
    
    public ExtraHeartRenderHandler() {
        this.mc = Minecraft.func_71410_x();
        this.updateCounter = 0;
        this.playerHealth = 0;
        this.lastPlayerHealth = 0;
        this.healthUpdateCounter = 0L;
        this.lastSystemTime = 0L;
        this.rand = new Random();
    }
    
    public void drawTexturedModalRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        Minecraft.func_71410_x().field_71456_v.func_73729_b(x, y, textureX, textureY, width, height);
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void renderHealthbar(final RenderGameOverlayEvent.Pre event) {
        final Entity renderViewEnity = this.mc.func_175606_aa();
        if (event.getType() != RenderGameOverlayEvent.ElementType.HEALTH || event.isCanceled() || !(renderViewEnity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)this.mc.func_175606_aa();
        ExtraHeartRenderHandler.left_height = GuiIngameForge.left_height;
        final ScaledResolution resolution = event.getResolution();
        this.width = resolution.func_78326_a();
        this.height = resolution.func_78328_b();
        event.setCanceled(true);
        this.updateCounter = this.mc.field_71456_v.func_73834_c();
        this.mc.field_71424_I.func_76320_a("health");
        GlStateManager.func_179147_l();
        int health = MathHelper.func_76123_f(player.func_110143_aJ());
        final boolean highlight = this.healthUpdateCounter > this.updateCounter && (this.healthUpdateCounter - this.updateCounter) / 3L % 2L == 1L;
        if (health < this.playerHealth && player.field_70172_ad > 0) {
            this.lastSystemTime = Minecraft.func_71386_F();
            this.healthUpdateCounter = this.updateCounter + 20;
        }
        else if (health > this.playerHealth && player.field_70172_ad > 0) {
            this.lastSystemTime = Minecraft.func_71386_F();
            this.healthUpdateCounter = this.updateCounter + 10;
        }
        if (Minecraft.func_71386_F() - this.lastSystemTime > 1000L) {
            this.playerHealth = health;
            this.lastPlayerHealth = health;
            this.lastSystemTime = Minecraft.func_71386_F();
        }
        this.playerHealth = health;
        final int healthLast = this.lastPlayerHealth;
        final IAttributeInstance attrMaxHealth = player.func_110148_a(SharedMonsterAttributes.field_111267_a);
        float healthMax = (float)attrMaxHealth.func_111126_e();
        float absorb = (float)MathHelper.func_76123_f(player.func_110139_bj());
        healthMax = Math.min(healthMax, 20.0f);
        health = Math.min(health, 20);
        absorb = Math.min(absorb, 20.0f);
        final int healthRows = MathHelper.func_76123_f((healthMax + absorb) / 2.0f / 10.0f);
        final int rowHeight = Math.max(10 - (healthRows - 2), 3);
        this.rand.setSeed(this.updateCounter * 312871);
        final int left = this.width / 2 - 91;
        final int top = this.height - ExtraHeartRenderHandler.left_height;
        ExtraHeartRenderHandler.left_height += healthRows * rowHeight;
        if (rowHeight != 10) {
            ExtraHeartRenderHandler.left_height += 10 - rowHeight;
        }
        this.regen = -1;
        if (player.func_70644_a(MobEffects.field_76428_l)) {
            this.regen = this.updateCounter % 25;
        }
        final int TOP = 9 * (this.mc.field_71441_e.func_72912_H().func_76093_s() ? 5 : 0);
        final int BACKGROUND = highlight ? 25 : 16;
        int MARGIN = 16;
        if (player.func_70644_a(MobEffects.field_76436_u)) {
            MARGIN += 36;
        }
        else if (player.func_70644_a(MobEffects.field_82731_v)) {
            MARGIN += 72;
        }
        float absorbRemaining = absorb;
        for (int i = MathHelper.func_76123_f((healthMax + absorb) / 2.0f) - 1; i >= 0; --i) {
            final int row = MathHelper.func_76123_f((i + 1) / 10.0f) - 1;
            final int x = left + i % 10 * 8;
            int y = top - row * rowHeight;
            if (health <= 4) {
                y += this.rand.nextInt(2);
            }
            if (i == this.regen) {
                y -= 2;
            }
            this.drawTexturedModalRect(x, y, BACKGROUND, TOP, 9, 9);
            if (highlight) {
                if (i * 2 + 1 < healthLast) {
                    this.drawTexturedModalRect(x, y, MARGIN + 54, TOP, 9, 9);
                }
                else if (i * 2 + 1 == healthLast) {
                    this.drawTexturedModalRect(x, y, MARGIN + 63, TOP, 9, 9);
                }
            }
            if (absorbRemaining > 0.0f) {
                if (absorbRemaining == absorb && absorb % 2.0f == 1.0f) {
                    this.drawTexturedModalRect(x, y, MARGIN + 153, TOP, 9, 9);
                    --absorbRemaining;
                }
                else {
                    this.drawTexturedModalRect(x, y, MARGIN + 144, TOP, 9, 9);
                    absorbRemaining -= 2.0f;
                }
            }
            else if (i * 2 + 1 < health) {
                this.drawTexturedModalRect(x, y, MARGIN + 36, TOP, 9, 9);
            }
            else if (i * 2 + 1 == health) {
                this.drawTexturedModalRect(x, y, MARGIN + 45, TOP, 9, 9);
            }
        }
        this.renderExtraHearts(left, top, player);
        this.renderExtraAbsorption(left, top - rowHeight, player);
        this.mc.func_110434_K().func_110577_a(ExtraHeartRenderHandler.ICON_VANILLA);
        GuiIngameForge.left_height += 10;
        if (absorb > 0.0f) {
            GuiIngameForge.left_height += 10;
        }
        event.setCanceled(true);
        GlStateManager.func_179084_k();
        this.mc.field_71424_I.func_76319_b();
    }
    
    private void renderExtraHearts(final int xBasePos, final int yBasePos, final EntityPlayer player) {
        final int potionOffset = this.getPotionOffset(player);
        this.mc.func_110434_K().func_110577_a(ExtraHeartRenderHandler.ICON_HEARTS);
        final int hp = MathHelper.func_76123_f(player.func_110143_aJ());
        this.renderCustomHearts(xBasePos, yBasePos, potionOffset, hp, false);
    }
    
    private void renderCustomHearts(final int xBasePos, final int yBasePos, final int potionOffset, final int count, final boolean absorb) {
        final int regenOffset = absorb ? 10 : 0;
        for (int iter = 0; iter < count / 20; ++iter) {
            int renderHearts = (count - 20 * (iter + 1)) / 2;
            final int heartIndex = iter % 11;
            if (renderHearts > 10) {
                renderHearts = 10;
            }
            for (int i = 0; i < renderHearts; ++i) {
                final int y = this.getYRegenOffset(i, regenOffset);
                if (absorb) {
                    this.drawTexturedModalRect(xBasePos + 8 * i, yBasePos + y, 0, 54, 9, 9);
                }
                this.drawTexturedModalRect(xBasePos + 8 * i, yBasePos + y, 0 + 18 * heartIndex, potionOffset, 9, 9);
            }
            if (count % 2 == 1 && renderHearts < 10) {
                final int y2 = this.getYRegenOffset(renderHearts, regenOffset);
                if (absorb) {
                    this.drawTexturedModalRect(xBasePos + 8 * renderHearts, yBasePos + y2, 0, 54, 9, 9);
                }
                this.drawTexturedModalRect(xBasePos + 8 * renderHearts, yBasePos + y2, 9 + 18 * heartIndex, potionOffset, 9, 9);
            }
        }
    }
    
    private int getYRegenOffset(final int i, final int offset) {
        return (i + offset == this.regen) ? -2 : 0;
    }
    
    private int getPotionOffset(final EntityPlayer player) {
        int potionOffset = 0;
        PotionEffect potion = player.func_70660_b(MobEffects.field_82731_v);
        if (potion != null) {
            potionOffset = 18;
        }
        potion = player.func_70660_b(MobEffects.field_76436_u);
        if (potion != null) {
            potionOffset = 9;
        }
        if (this.mc.field_71441_e.func_72912_H().func_76093_s()) {
            potionOffset += 27;
        }
        return potionOffset;
    }
    
    private void renderExtraAbsorption(final int xBasePos, final int yBasePos, final EntityPlayer player) {
        final int potionOffset = this.getPotionOffset(player);
        this.mc.func_110434_K().func_110577_a(ExtraHeartRenderHandler.ICON_ABSORB);
        final int absorb = MathHelper.func_76123_f(player.func_110139_bj());
        this.renderCustomHearts(xBasePos, yBasePos, potionOffset, absorb, true);
    }
    
    static {
        ICON_HEARTS = new ResourceLocation("mantle", "textures/gui/hearts.png");
        ICON_ABSORB = new ResourceLocation("mantle", "textures/gui/absorb.png");
        ICON_VANILLA = Gui.field_110324_m;
        ExtraHeartRenderHandler.left_height = 39;
    }
}
