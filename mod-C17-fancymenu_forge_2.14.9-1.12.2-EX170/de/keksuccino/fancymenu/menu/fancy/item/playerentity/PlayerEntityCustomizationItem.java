// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.playerentity;

import net.minecraft.client.renderer.entity.RenderParrot;
import net.minecraft.client.model.ModelParrot;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import org.apache.logging.log4j.LogManager;
import java.util.Scanner;
import java.io.InputStreamReader;
import java.net.URL;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import de.keksuccino.konkrete.resources.WebTextureResourceLocation;
import net.minecraft.client.Minecraft;
import java.io.File;
import de.keksuccino.konkrete.resources.TextureHandler;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.properties.PropertiesSection;
import net.minecraft.world.World;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;

public class PlayerEntityCustomizationItem extends CustomizationItemBase
{
    private static final Logger LOGGER;
    public MenuPlayerEntity entity;
    public int scale;
    public String playerName;
    public boolean autoRotation;
    public float bodyRotationX;
    public float bodyRotationY;
    public float headRotationX;
    public float headRotationY;
    private static final World DUMMY_WORLD;
    private static final MenuPlayerRenderer PLAYER_RENDERER;
    private static final MenuPlayerRenderer SLIM_PLAYER_RENDERER;
    
    public PlayerEntityCustomizationItem(final PropertiesSection item) {
        super(item);
        this.scale = 30;
        this.playerName = null;
        this.autoRotation = true;
        this.bodyRotationX = 0.0f;
        this.bodyRotationY = 0.0f;
        this.headRotationX = 0.0f;
        this.headRotationY = 0.0f;
        if (!(boolean)FancyMenu.config.getOrDefault("allow_level_registry_interactions", (Object)false)) {
            PlayerEntityCustomizationItem.LOGGER.warn("CRITICAL WARNING: Player Entity element constructed while level registry interactions were disabled! Please report this to the dev of FancyMenu!");
        }
        final String scaleString = item.getEntryValue("scale");
        if (scaleString != null && MathUtils.isDouble(scaleString)) {
            this.scale = (int)Double.parseDouble(scaleString);
        }
        this.playerName = item.getEntryValue("playername");
        if (this.playerName != null) {
            this.playerName = PlaceholderParser.replacePlaceholders(this.playerName);
        }
        this.entity = new MenuPlayerEntity(this.playerName);
        String skinUrl = item.getEntryValue("skinurl");
        if (skinUrl != null) {
            skinUrl = StringUtils.convertFormatCodes(PlaceholderParser.replacePlaceholders(skinUrl), "§", "&");
            final WebTextureResourceLocation wt = TextureHandler.getWebResource(skinUrl);
            if (wt != null) {
                this.entity.skinLocation = wt.getResourceLocation();
            }
        }
        String skin = CustomizationItemBase.fixBackslashPath(item.getEntryValue("skinpath"));
        if (skin != null && this.entity.skinLocation == null) {
            File f = new File(skin);
            if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                skin = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + skin;
                f = new File(skin);
            }
            final ExternalTextureResourceLocation r = TextureHandler.getResource(skin);
            if (r != null) {
                if (r.getHeight() < 64) {
                    if (f.isFile() && (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".jpeg") || f.getPath().toLowerCase().endsWith(".png"))) {
                        final String sha1 = PlayerEntityCache.calculateSHA1(f);
                        if (sha1 != null) {
                            if (!PlayerEntityCache.isSkinCached(sha1)) {
                                final SkinExternalTextureResourceLocation sr = new SkinExternalTextureResourceLocation(skin);
                                sr.loadTexture();
                                PlayerEntityCache.cacheSkin(sha1, sr.getResourceLocation());
                                this.entity.skinLocation = sr.getResourceLocation();
                            }
                            else {
                                this.entity.skinLocation = PlayerEntityCache.getSkin(sha1);
                            }
                        }
                    }
                }
                else {
                    this.entity.skinLocation = r.getResourceLocation();
                }
            }
        }
        String capeUrl = item.getEntryValue("capeurl");
        if (capeUrl != null) {
            capeUrl = StringUtils.convertFormatCodes(PlaceholderParser.replacePlaceholders(capeUrl), "§", "&");
            final WebTextureResourceLocation wt2 = TextureHandler.getWebResource(capeUrl);
            if (wt2 != null) {
                this.entity.capeLocation = wt2.getResourceLocation();
            }
        }
        String cape = CustomizationItemBase.fixBackslashPath(item.getEntryValue("capepath"));
        if (cape != null && this.entity.capeLocation == null) {
            final File f2 = new File(cape);
            if (!f2.exists() || !f2.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                cape = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + cape;
            }
            final ExternalTextureResourceLocation r2 = TextureHandler.getResource(cape);
            if (r2 != null) {
                this.entity.capeLocation = r2.getResourceLocation();
            }
        }
        final String slim = item.getEntryValue("slim");
        if (slim != null && slim.replace(" ", "").equalsIgnoreCase("true")) {
            this.entity.setSlimSkin(true);
        }
        final String parrot = item.getEntryValue("parrot");
        if (parrot != null && parrot.replace(" ", "").equalsIgnoreCase("true")) {
            this.entity.hasParrot = true;
        }
        final String crouching = item.getEntryValue("crouching");
        if (crouching != null && crouching.replace(" ", "").equalsIgnoreCase("true")) {
            this.entity.crouching = true;
        }
        final String showName = item.getEntryValue("showname");
        if (showName != null && showName.replace(" ", "").equalsIgnoreCase("false")) {
            this.entity.showName = false;
        }
        String rotX = item.getEntryValue("headrotationx");
        if (rotX != null) {
            rotX = rotX.replace(" ", "");
            if (MathUtils.isFloat(rotX)) {
                this.headRotationX = Float.parseFloat(rotX);
            }
        }
        String rotY = item.getEntryValue("headrotationy");
        if (rotY != null) {
            rotY = rotY.replace(" ", "");
            if (MathUtils.isFloat(rotY)) {
                this.headRotationY = Float.parseFloat(rotY);
            }
        }
        String bodyrotX = item.getEntryValue("bodyrotationx");
        if (bodyrotX != null) {
            bodyrotX = bodyrotX.replace(" ", "");
            if (MathUtils.isFloat(bodyrotX)) {
                this.bodyRotationX = Float.parseFloat(bodyrotX);
            }
        }
        String bodyrotY = item.getEntryValue("bodyrotationy");
        if (bodyrotY != null) {
            bodyrotY = bodyrotY.replace(" ", "");
            if (MathUtils.isFloat(bodyrotY)) {
                this.bodyRotationY = Float.parseFloat(bodyrotY);
            }
        }
        final String autoRot = item.getEntryValue("autorotation");
        if (autoRot != null && autoRot.replace(" ", "").equalsIgnoreCase("false")) {
            this.autoRotation = false;
        }
        if (this.playerName != null) {
            this.value = this.playerName;
        }
        else {
            this.value = "Player Entity";
        }
        this.setWidth((int)(this.entity.field_70130_N * this.scale));
        this.setHeight((int)(this.entity.field_70131_O * this.scale));
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        try {
            if (this.shouldRender() && this.entity != null) {
                if (this.playerName != null) {
                    this.value = this.playerName;
                }
                else {
                    this.value = "Player Entity";
                }
                this.setWidth((int)(this.entity.field_70130_N * this.scale));
                this.setHeight((int)(this.entity.field_70131_O * this.scale));
                final int mX = MouseInput.getMouseX();
                final int mY = MouseInput.getMouseY();
                renderPlayerEntity(this.getPosX(menu), this.getPosY(menu), this.scale, (float)mX, (float)mY, this);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void renderPlayerEntity(final int posX, final int posY, final int scale, final float mouseX, final float mouseY, final PlayerEntityCustomizationItem item) {
        final float entityHeight = item.entity.field_70131_O * item.scale;
        final float rotationX = (float)Math.atan((mouseX - item.getPosX(Minecraft.func_71410_x().field_71462_r)) / 40.0f);
        final float rotationY = (float)Math.atan((mouseY - (item.getPosY(Minecraft.func_71410_x().field_71462_r) - entityHeight / 2.0f)) / 40.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179126_j();
        GlStateManager.func_179109_b((float)posX, (float)posY, 1050.0f);
        GlStateManager.func_179152_a(1.0f, 1.0f, -1.0f);
        GlStateManager.func_179137_b(0.0, 0.0, 1000.0);
        GlStateManager.func_179152_a((float)scale, (float)scale, (float)scale);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(135.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        if (!item.autoRotation) {
            GlStateManager.func_179114_b(-(float)Math.atan(item.bodyRotationY) * 20.0f, 1.0f, 0.0f, 0.0f);
            item.entity.field_70761_aq = item.bodyRotationX;
            item.entity.field_70125_A = item.headRotationY;
            item.entity.field_70759_as = item.headRotationX;
        }
        else {
            GlStateManager.func_179114_b(-(float)Math.atan(rotationY) * 20.0f, 1.0f, 0.0f, 0.0f);
            item.entity.field_70761_aq = (float)Math.negateExact((long)(180.0f + rotationX * 20.0f));
            item.entity.field_70125_A = (float)Math.negateExact((long)(-rotationY * 20.0f));
            item.entity.field_70759_as = (float)Math.negateExact((long)(180.0f + rotationX * 40.0f));
        }
        renderAsFancy(() -> item.renderEntityStatic(0.0, 0.0, 0.0, 0.0f, 1.0f));
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
    }
    
    private static void renderAsFancy(final Runnable renderFancy) {
        final boolean b = Minecraft.func_71375_t();
        if (b) {
            renderFancy.run();
        }
        else {
            final GameSettings g = Minecraft.func_71410_x().field_71474_y;
            g.field_74347_j = true;
            renderFancy.run();
            g.field_74347_j = false;
        }
    }
    
    public void renderEntityStatic(final double xIn, final double yIn, final double zIn, final float rotationYawIn, final float partialTicks) {
        try {
            Vec3d vector3d;
            if (this.entity.isSlimSkin()) {
                vector3d = PlayerEntityCustomizationItem.SLIM_PLAYER_RENDERER.getRenderOffset(this.entity, partialTicks);
            }
            else {
                vector3d = PlayerEntityCustomizationItem.PLAYER_RENDERER.getRenderOffset(this.entity, partialTicks);
            }
            final double d2 = xIn + vector3d.field_72450_a;
            final double d3 = yIn + vector3d.field_72448_b;
            final double d4 = zIn + vector3d.field_72449_c;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(d2, d3, d4);
            if (this.entity.isSlimSkin()) {
                PlayerEntityCustomizationItem.SLIM_PLAYER_RENDERER.doRender(this.entity, xIn, yIn, zIn, rotationYawIn, partialTicks);
            }
            else {
                PlayerEntityCustomizationItem.PLAYER_RENDERER.doRender(this.entity, xIn, yIn, zIn, rotationYawIn, partialTicks);
            }
            GlStateManager.func_179137_b(-vector3d.field_72450_a, -vector3d.field_72448_b, -vector3d.field_72449_c);
            GlStateManager.func_179121_F();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static String getSkinURL(final String playerName) {
        String skinUrl = null;
        try {
            final URL url = new URL("https://api.ashcon.app/mojang/v2/user/" + playerName);
            final Scanner scanner = new Scanner(new InputStreamReader(url.openStream()));
            boolean b = false;
            boolean b2 = false;
            while (scanner.hasNextLine()) {
                final String line = scanner.next();
                if (b) {
                    skinUrl = line.substring(1, line.length() - 2);
                    break;
                }
                if (line.contains("\"skin\":")) {
                    b2 = true;
                }
                if (line.contains("\"code\":")) {
                    break;
                }
                if (!line.contains("\"url\":") || !b2) {
                    continue;
                }
                b = true;
            }
            scanner.close();
        }
        catch (final IOException ex) {}
        catch (final Exception e) {
            e.printStackTrace();
        }
        return skinUrl;
    }
    
    private static String getCapeURL(final String playerName) {
        String capeUrl = null;
        try {
            final URL url = new URL("https://api.ashcon.app/mojang/v2/user/" + playerName);
            final Scanner scanner = new Scanner(new InputStreamReader(url.openStream()));
            boolean b = false;
            boolean b2 = false;
            while (scanner.hasNextLine()) {
                final String line = scanner.next();
                if (b) {
                    capeUrl = line.substring(1, line.length() - 2);
                    break;
                }
                if (line.contains("\"cape\":")) {
                    b2 = true;
                }
                if (line.contains("\"code\":")) {
                    break;
                }
                if (!line.contains("\"url\":") || !b2) {
                    continue;
                }
                b = true;
            }
            scanner.close();
        }
        catch (final IOException ex) {}
        catch (final Exception e) {
            e.printStackTrace();
        }
        return capeUrl;
    }
    
    private static boolean getIsSlimSkin(final String playerName) {
        boolean slim = false;
        try {
            final URL url = new URL("https://api.ashcon.app/mojang/v2/user/" + playerName);
            final Scanner scanner = new Scanner(new InputStreamReader(url.openStream()));
            boolean b = false;
            boolean b2 = false;
            while (scanner.hasNextLine()) {
                final String line = scanner.next();
                if (b) {
                    final String slimString = line.substring(1, line.length() - 2);
                    if (slimString.equalsIgnoreCase("true")) {
                        slim = true;
                        break;
                    }
                    break;
                }
                else {
                    if (line.contains("\"textures\":")) {
                        b2 = true;
                    }
                    if (line.contains("\"code\":")) {
                        break;
                    }
                    if (!line.contains("\"slim\":") || !b2) {
                        continue;
                    }
                    b = true;
                }
            }
            scanner.close();
        }
        catch (final IOException ex) {}
        catch (final Exception e) {
            e.printStackTrace();
        }
        return slim;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        DUMMY_WORLD = DummyWorldFactory.getDummyWorld();
        PLAYER_RENDERER = new MenuPlayerRenderer(false);
        SLIM_PLAYER_RENDERER = new MenuPlayerRenderer(true);
    }
    
    public static class MenuPlayerRenderer extends RenderLivingBase<MenuPlayerEntity>
    {
        public MenuPlayerRenderer(final boolean useSmallArms) {
            super(Minecraft.func_71410_x().func_175598_ae(), (ModelBase)new ModelPlayer(0.0f, useSmallArms), 0.5f);
            this.func_177094_a((LayerRenderer)new LayerBipedArmor((RenderLivingBase)this));
            this.func_177094_a((LayerRenderer)new MenuPlayerCapeLayer(this));
            this.func_177094_a((LayerRenderer)new LayerCustomHead(this.getMainModel().field_78116_c));
            this.func_177094_a((LayerRenderer)new MenuPlayerParrotLayer());
        }
        
        public Vec3d getRenderOffset(final MenuPlayerEntity entityIn, final float partialTicks) {
            return entityIn.func_70093_af() ? new Vec3d(0.0, -0.125, 0.0) : Vec3d.field_186680_a;
        }
        
        public void doRender(final MenuPlayerEntity entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
            double d0 = y;
            if (entity.func_70093_af()) {
                d0 = y - 0.125;
            }
            this.setModelVisibilities(entity);
            GlStateManager.func_187408_a(GlStateManager.Profile.PLAYER_SKIN);
            GlStateManager.func_179094_E();
            GlStateManager.func_179129_p();
            this.field_77045_g.field_78095_p = this.func_77040_d((EntityLivingBase)entity, partialTicks);
            final boolean shouldSit = entity.func_184218_aH() && entity.func_184187_bx() != null && entity.func_184187_bx().shouldRiderSit();
            this.field_77045_g.field_78093_q = shouldSit;
            this.field_77045_g.field_78091_s = entity.func_70631_g_();
            try {
                float f = this.func_77034_a(entity.field_70760_ar, entity.field_70761_aq, partialTicks);
                final float f2 = this.func_77034_a(entity.field_70758_at, entity.field_70759_as, partialTicks);
                float f3 = f2 - f;
                if (shouldSit && entity.func_184187_bx() instanceof EntityLivingBase) {
                    final EntityLivingBase entitylivingbase = (EntityLivingBase)entity.func_184187_bx();
                    f = this.func_77034_a(entitylivingbase.field_70760_ar, entitylivingbase.field_70761_aq, partialTicks);
                    f3 = f2 - f;
                    float f4 = MathHelper.func_76142_g(f3);
                    if (f4 < -85.0f) {
                        f4 = -85.0f;
                    }
                    if (f4 >= 85.0f) {
                        f4 = 85.0f;
                    }
                    f = f2 - f4;
                    if (f4 * f4 > 2500.0f) {
                        f += f4 * 0.2f;
                    }
                    f3 = f2 - f;
                }
                final float f5 = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
                this.func_77039_a((EntityLivingBase)entity, x, d0, z);
                final float f6 = this.func_77044_a((EntityLivingBase)entity, partialTicks);
                this.applyRotations(entity, f6, f, partialTicks);
                final float f7 = this.func_188322_c((EntityLivingBase)entity, partialTicks);
                float f8 = 0.0f;
                float f9 = 0.0f;
                if (!entity.func_184218_aH()) {
                    f8 = entity.field_184618_aE + (entity.field_70721_aZ - entity.field_184618_aE) * partialTicks;
                    f9 = entity.field_184619_aG - entity.field_70721_aZ * (1.0f - partialTicks);
                    if (entity.func_70631_g_()) {
                        f9 *= 3.0f;
                    }
                    if (f8 > 1.0f) {
                        f8 = 1.0f;
                    }
                    f3 = f2 - f;
                }
                GlStateManager.func_179141_d();
                this.field_77045_g.func_78086_a((EntityLivingBase)entity, f9, f8, partialTicks);
                this.field_77045_g.func_78087_a(f9, f8, f6, f3, f5, f7, (Entity)entity);
                if (this.field_188301_f) {
                    if (!this.field_188323_j) {
                        this.func_77036_a((EntityLivingBase)entity, f9, f8, f6, f3, f5, f7);
                    }
                    if (!(entity instanceof EntityPlayer) || !entity.func_175149_v()) {
                        this.func_177093_a((EntityLivingBase)entity, f9, f8, partialTicks, f6, f3, f5, f7);
                    }
                }
                else {
                    this.func_77036_a((EntityLivingBase)entity, f9, f8, f6, f3, f5, f7);
                    GlStateManager.func_179132_a(true);
                    if (!(entity instanceof EntityPlayer) || !entity.func_175149_v()) {
                        this.func_177093_a((EntityLivingBase)entity, f9, f8, partialTicks, f6, f3, f5, f7);
                    }
                    GlStateManager.func_179132_a(false);
                }
                GlStateManager.func_179101_C();
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            GlStateManager.func_179098_w();
            GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
            GlStateManager.func_179089_o();
            GlStateManager.func_179121_F();
            if (!this.field_188301_f) {
                this.renderName(entity, x, d0, z);
            }
            GlStateManager.func_187440_b(GlStateManager.Profile.PLAYER_SKIN);
        }
        
        public ModelPlayer getMainModel() {
            return (ModelPlayer)super.func_177087_b();
        }
        
        private void setModelVisibilities(final MenuPlayerEntity clientPlayer) {
            final ModelPlayer playermodel = this.getMainModel();
            playermodel.func_178719_a(true);
            playermodel.field_178720_f.field_78806_j = true;
            playermodel.field_178730_v.field_78806_j = true;
            playermodel.field_178733_c.field_78806_j = true;
            playermodel.field_178731_d.field_78806_j = true;
            playermodel.field_178734_a.field_78806_j = true;
            playermodel.field_178732_b.field_78806_j = true;
            playermodel.field_78117_n = clientPlayer.func_70093_af();
        }
        
        public ResourceLocation getEntityTexture(final MenuPlayerEntity entity) {
            final ResourceLocation l = entity.getSkin();
            if (l != null) {
                return l;
            }
            return DefaultPlayerSkin.func_177335_a();
        }
        
        protected boolean canRenderName(final MenuPlayerEntity entity) {
            return entity.showName && entity.playerName != null;
        }
        
        public void renderName(final MenuPlayerEntity playerEntity, final double x, final double y, final double z) {
            if (playerEntity.showName) {
                final boolean flag = playerEntity.func_70093_af();
                final float f = Minecraft.func_71410_x().func_175598_ae().field_78735_i;
                final float f2 = Minecraft.func_71410_x().func_175598_ae().field_78732_j;
                final boolean flag2 = Minecraft.func_71410_x().field_71474_y.field_74320_O == 2;
                final float f3 = playerEntity.field_70131_O + 0.5f - (flag ? 0.25f : 0.0f);
                final int i = "deadmau5".equals(playerEntity.func_145748_c_().func_150254_d()) ? -10 : 0;
                EntityRenderer.func_189692_a(Minecraft.func_71410_x().field_71466_p, playerEntity.func_145748_c_().func_150254_d(), (float)x, (float)y + f3, (float)z, i, f, f2, flag2, flag);
            }
        }
        
        protected void preRenderCallback(final MenuPlayerEntity entitylivingbaseIn, final float partialTickTime) {
            GlStateManager.func_179152_a(0.9375f, 0.9375f, 0.9375f);
        }
        
        protected void applyRotations(final MenuPlayerEntity entityLiving, final float p_77043_2_, final float rotationYaw, final float partialTicks) {
            if (entityLiving.func_70089_S() && entityLiving.func_70608_bn()) {
                GlStateManager.func_179114_b(entityLiving.func_71051_bG(), 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(this.func_77037_a((EntityLivingBase)entityLiving), 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
            }
            else if (entityLiving.func_184613_cA()) {
                super.func_77043_a((EntityLivingBase)entityLiving, p_77043_2_, rotationYaw, partialTicks);
                final float f = entityLiving.func_184599_cB() + partialTicks;
                final float f2 = MathHelper.func_76131_a(f * f / 100.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(f2 * (-90.0f - entityLiving.field_70125_A), 1.0f, 0.0f, 0.0f);
                final Vec3d vec3d = entityLiving.func_70676_i(partialTicks);
                final double d0 = entityLiving.field_70159_w * entityLiving.field_70159_w + entityLiving.field_70179_y * entityLiving.field_70179_y;
                final double d2 = vec3d.field_72450_a * vec3d.field_72450_a + vec3d.field_72449_c * vec3d.field_72449_c;
                if (d0 > 0.0 && d2 > 0.0) {
                    final double d3 = (entityLiving.field_70159_w * vec3d.field_72450_a + entityLiving.field_70179_y * vec3d.field_72449_c) / (Math.sqrt(d0) * Math.sqrt(d2));
                    final double d4 = entityLiving.field_70159_w * vec3d.field_72449_c - entityLiving.field_70179_y * vec3d.field_72450_a;
                    GlStateManager.func_179114_b((float)(Math.signum(d4) * Math.acos(d3)) * 180.0f / 3.1415927f, 0.0f, 1.0f, 0.0f);
                }
            }
            else {
                super.func_77043_a((EntityLivingBase)entityLiving, p_77043_2_, rotationYaw, partialTicks);
            }
        }
    }
    
    public static class MenuPlayerEntity extends EntityPlayer
    {
        public volatile ResourceLocation skinLocation;
        public volatile ResourceLocation capeLocation;
        private volatile boolean capeChecked;
        private volatile boolean capeGettingChecked;
        private volatile boolean skinChecked;
        private volatile boolean skinGettingChecked;
        private volatile boolean slimSkin;
        private volatile boolean slimSkinChecked;
        private volatile boolean slimSkinGettingChecked;
        public boolean hasParrot;
        public boolean crouching;
        public boolean showName;
        public volatile String playerName;
        private volatile Runnable getSkinCallback;
        private volatile Runnable getCapeCallback;
        
        public MenuPlayerEntity(final String playerName) {
            super(PlayerEntityCustomizationItem.DUMMY_WORLD, new GameProfile(EntityPlayer.func_175147_b(getRawPlayerName(playerName)), getRawPlayerName(playerName)));
            this.capeChecked = false;
            this.capeGettingChecked = false;
            this.skinChecked = false;
            this.skinGettingChecked = false;
            this.slimSkin = false;
            this.slimSkinChecked = false;
            this.slimSkinGettingChecked = false;
            this.hasParrot = false;
            this.crouching = false;
            this.showName = true;
            if (playerName != null) {
                this.playerName = playerName;
            }
        }
        
        private static String getRawPlayerName(final String playerName) {
            if (playerName == null) {
                return "steve";
            }
            return playerName;
        }
        
        public boolean func_175149_v() {
            return false;
        }
        
        public boolean func_184812_l_() {
            return false;
        }
        
        public boolean func_70093_af() {
            return this.crouching;
        }
        
        public ITextComponent func_145748_c_() {
            if (this.playerName != null) {
                return (ITextComponent)new TextComponentString(this.playerName);
            }
            return (ITextComponent)new TextComponentString("steve");
        }
        
        public void setSlimSkin(final boolean slim) {
            this.slimSkin = slim;
            this.slimSkinChecked = true;
        }
        
        public boolean isSlimSkin() {
            if (this.playerName != null && !this.slimSkinChecked) {
                if (!PlayerEntityCache.isSlimSkinInfoCached(this.playerName)) {
                    if (!this.slimSkinGettingChecked) {
                        this.slimSkinGettingChecked = true;
                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    final boolean b = getIsSlimSkin(MenuPlayerEntity.this.playerName);
                                    if (!MenuPlayerEntity.this.slimSkinChecked) {
                                        MenuPlayerEntity.this.slimSkin = b;
                                        PlayerEntityCache.cacheIsSlimSkin(MenuPlayerEntity.this.playerName, b);
                                    }
                                }
                                catch (final Exception e) {
                                    e.printStackTrace();
                                }
                                MenuPlayerEntity.this.slimSkinChecked = true;
                                MenuPlayerEntity.this.slimSkinGettingChecked = false;
                            }
                        }).start();
                    }
                }
                else {
                    this.slimSkin = PlayerEntityCache.getIsSlimSkin(this.playerName);
                    this.slimSkinChecked = true;
                }
            }
            return this.slimSkin;
        }
        
        public boolean hasNonDefaultSkin() {
            return this.skinLocation != DefaultPlayerSkin.func_177335_a();
        }
        
        public boolean hasCape() {
            return this.getCape() != null;
        }
        
        public ResourceLocation getSkin() {
            if (this.getSkinCallback != null) {
                this.getSkinCallback.run();
                this.getSkinCallback = null;
            }
            if (this.playerName != null) {
                if (this.skinLocation == null) {
                    if (!this.skinChecked) {
                        if (!PlayerEntityCache.isSkinCached(this.playerName)) {
                            if (this.skinGettingChecked) {
                                return DefaultPlayerSkin.func_177335_a();
                            }
                            this.skinGettingChecked = true;
                            new Thread(new Runnable() {
                                @Override
                                public void run() {
                                    try {
                                        final String skinUrl = getSkinURL(MenuPlayerEntity.this.playerName);
                                        if (MenuPlayerEntity.this.skinLocation == null) {
                                            if (skinUrl == null) {
                                                MenuPlayerEntity.this.skinLocation = DefaultPlayerSkin.func_177335_a();
                                                MenuPlayerEntity.this.slimSkin = false;
                                                MenuPlayerEntity.this.slimSkinChecked = true;
                                            }
                                            else if (MenuPlayerEntity.this.getSkinCallback == null) {
                                                MenuPlayerEntity.this.getSkinCallback = new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        WebTextureResourceLocation wt = TextureHandler.getWebResource(skinUrl);
                                                        if (MenuPlayerEntity.this.skinLocation == null) {
                                                            if (wt != null) {
                                                                if (wt.getHeight() < 64) {
                                                                    wt = new SkinWebTextureResourceLocation(skinUrl);
                                                                    wt.loadTexture();
                                                                }
                                                                MenuPlayerEntity.this.skinLocation = wt.getResourceLocation();
                                                                PlayerEntityCache.cacheSkin(MenuPlayerEntity.this.playerName, wt.getResourceLocation());
                                                            }
                                                            else {
                                                                MenuPlayerEntity.this.skinLocation = DefaultPlayerSkin.func_177335_a();
                                                                MenuPlayerEntity.this.slimSkin = false;
                                                                MenuPlayerEntity.this.slimSkinChecked = true;
                                                            }
                                                        }
                                                    }
                                                };
                                            }
                                        }
                                    }
                                    catch (final Exception e) {
                                        e.printStackTrace();
                                    }
                                    MenuPlayerEntity.this.skinChecked = true;
                                    MenuPlayerEntity.this.skinGettingChecked = false;
                                }
                            }).start();
                        }
                        else {
                            this.skinLocation = PlayerEntityCache.getSkin(this.playerName);
                            this.skinChecked = true;
                        }
                    }
                    else {
                        this.skinLocation = DefaultPlayerSkin.func_177335_a();
                        this.slimSkin = false;
                        this.slimSkinChecked = true;
                    }
                }
            }
            else if (this.skinLocation == null) {
                this.skinLocation = DefaultPlayerSkin.func_177335_a();
                this.slimSkin = false;
                this.slimSkinChecked = true;
            }
            return this.skinLocation;
        }
        
        public ResourceLocation getCape() {
            if (this.getCapeCallback != null) {
                this.getCapeCallback.run();
                this.getCapeCallback = null;
            }
            if (this.playerName != null && this.capeLocation == null && !this.capeChecked) {
                if (!PlayerEntityCache.isCapeCached(this.playerName)) {
                    if (!this.capeGettingChecked) {
                        this.capeGettingChecked = true;
                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    final String capeUrl = getCapeURL(MenuPlayerEntity.this.playerName);
                                    if (!MenuPlayerEntity.this.capeChecked && capeUrl != null && MenuPlayerEntity.this.getCapeCallback == null) {
                                        MenuPlayerEntity.this.getCapeCallback = new Runnable() {
                                            @Override
                                            public void run() {
                                                final WebTextureResourceLocation wt = TextureHandler.getWebResource(capeUrl);
                                                if (wt != null) {
                                                    MenuPlayerEntity.this.capeLocation = wt.getResourceLocation();
                                                    PlayerEntityCache.cacheCape(MenuPlayerEntity.this.playerName, wt.getResourceLocation());
                                                }
                                            }
                                        };
                                    }
                                }
                                catch (final Exception e) {
                                    e.printStackTrace();
                                }
                                MenuPlayerEntity.this.capeGettingChecked = false;
                                MenuPlayerEntity.this.capeChecked = true;
                            }
                        }).start();
                    }
                }
                else {
                    this.capeLocation = PlayerEntityCache.getCape(this.playerName);
                    this.capeChecked = true;
                }
            }
            return this.capeLocation;
        }
    }
    
    public static class MenuPlayerCapeLayer implements LayerRenderer<MenuPlayerEntity>
    {
        private MenuPlayerRenderer render;
        
        public MenuPlayerCapeLayer(final MenuPlayerRenderer menuPlayerRenderer) {
            this.render = menuPlayerRenderer;
        }
        
        public void doRenderLayer(final MenuPlayerEntity playerEntity, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
            if (playerEntity.hasCape()) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                this.render.func_110776_a(playerEntity.getCape());
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(0.0, 0.0, 0.125);
                final double d0 = MathHelper.func_151238_b((double)partialTicks, playerEntity.field_71091_bM, playerEntity.field_71094_bP) - MathHelper.func_151238_b((double)partialTicks, playerEntity.field_70169_q, playerEntity.field_70165_t);
                final double d2 = MathHelper.func_151238_b((double)partialTicks, playerEntity.field_71096_bN, playerEntity.field_71095_bQ) - MathHelper.func_151238_b((double)partialTicks, playerEntity.field_70167_r, playerEntity.field_70163_u);
                final double d3 = MathHelper.func_151238_b((double)partialTicks, playerEntity.field_71097_bO, playerEntity.field_71085_bR) - MathHelper.func_151238_b((double)partialTicks, playerEntity.field_70166_s, playerEntity.field_70161_v);
                final float f = playerEntity.field_70760_ar + (playerEntity.field_70761_aq - playerEntity.field_70760_ar);
                final double d4 = MathHelper.func_76126_a(f * 0.017453292f);
                final double d5 = -MathHelper.func_76134_b(f * 0.017453292f);
                float f2 = (float)d2 * 10.0f;
                f2 = MathHelper.func_76131_a(f2, -6.0f, 32.0f);
                float f3 = (float)(d0 * d4 + d3 * d5) * 100.0f;
                f3 = MathHelper.func_76131_a(f3, 0.0f, 150.0f);
                final float f4 = (float)MathHelper.func_151238_b((double)partialTicks, (double)playerEntity.field_71107_bF, (double)playerEntity.field_71109_bG);
                f2 += MathHelper.func_76126_a((float)(MathHelper.func_151238_b((double)partialTicks, (double)playerEntity.field_70141_P, (double)playerEntity.field_70140_Q) * 6.0)) * 32.0f * f4;
                if (playerEntity.func_70093_af()) {
                    f2 += 25.0f;
                }
                GlStateManager.func_179114_b(6.0f + f3 / 2.0f + f2, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(0.0f, 0.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                this.render.getMainModel().func_178728_c(0.0625f);
                GlStateManager.func_179121_F();
            }
        }
        
        public boolean func_177142_b() {
            return false;
        }
    }
    
    public static class MenuPlayerParrotLayer implements LayerRenderer<MenuPlayerEntity>
    {
        private final ModelParrot parrotModel;
        private final RenderParrot parrotRenderer;
        
        public MenuPlayerParrotLayer() {
            this.parrotModel = new ModelParrot();
            this.parrotRenderer = new RenderParrot(Minecraft.func_71410_x().func_175598_ae());
        }
        
        public void doRenderLayer(final MenuPlayerEntity playerEntity, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
            if (playerEntity.hasParrot) {
                this.renderParrot(playerEntity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale, 0);
            }
        }
        
        private void renderParrot(final MenuPlayerEntity playerEntity, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale, final int parrotVariant) {
            this.parrotRenderer.func_110776_a(RenderParrot.field_192862_a[parrotVariant]);
            GlStateManager.func_179094_E();
            final float f = playerEntity.func_70093_af() ? -1.3f : -1.5f;
            final float f2 = -0.4f;
            GlStateManager.func_179109_b(f2, f, 0.0f);
            this.parrotModel.func_78086_a((EntityLivingBase)playerEntity, limbSwing, limbSwingAmount, partialTicks);
            this.parrotModel.func_78087_a(limbSwing, limbSwingAmount, 0.0f, netHeadYaw, headPitch, scale, (Entity)playerEntity);
            this.parrotModel.func_78088_a((Entity)playerEntity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            GlStateManager.func_179121_F();
        }
        
        public boolean func_177142_b() {
            return false;
        }
    }
}
