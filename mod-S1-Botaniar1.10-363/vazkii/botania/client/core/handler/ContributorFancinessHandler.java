// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import java.io.IOException;
import vazkii.botania.common.Botania;
import java.io.Reader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.item.IBaubleRender;
import java.util.Iterator;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.common.block.ModBlocks;
import java.util.Properties;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public final class ContributorFancinessHandler implements LayerRenderer<EntityPlayer>
{
    public static final Map<String, ItemStack> flowerMap;
    private static boolean startedLoading;
    
    public void doRenderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (player.func_82150_aj()) {
            return;
        }
        String name = player.func_145748_c_().func_150260_c();
        final float yaw = player.field_70758_at + (player.field_70759_as - player.field_70758_at) * partialTicks;
        final float yawOffset = player.field_70760_ar + (player.field_70761_aq - player.field_70760_ar) * partialTicks;
        final float pitch = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * partialTicks;
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(yawOffset, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(yaw - 270.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(pitch, 0.0f, 0.0f, 1.0f);
        if (name.equals("haighyorkie")) {
            renderGoldfish(player);
        }
        firstStart();
        name = name.toLowerCase();
        if (player.func_175148_a(EnumPlayerModelParts.CAPE) && ContributorFancinessHandler.flowerMap.containsKey(name)) {
            renderFlower(player, ContributorFancinessHandler.flowerMap.get(name));
        }
        GlStateManager.func_179121_F();
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    public static void firstStart() {
        if (!ContributorFancinessHandler.startedLoading) {
            new ThreadContributorListLoader();
            ContributorFancinessHandler.startedLoading = true;
        }
    }
    
    public static void load(final Properties props) {
        ContributorFancinessHandler.flowerMap.clear();
        for (final String key : props.stringPropertyNames()) {
            final String value = props.getProperty(key);
            try {
                final int i = Integer.parseInt(value);
                if (i < 0 || i >= 16) {
                    throw new NumberFormatException();
                }
                ContributorFancinessHandler.flowerMap.put(key, new ItemStack(ModBlocks.flower, 1, i));
            }
            catch (final NumberFormatException e) {
                ContributorFancinessHandler.flowerMap.put(key, ItemBlockSpecialFlower.ofType(value));
            }
        }
    }
    
    private static void renderGoldfish(final EntityPlayer player) {
        GlStateManager.func_179094_E();
        final TextureAtlasSprite icon = MiscellaneousIcons.INSTANCE.goldfishIcon;
        final float f = icon.func_94209_e();
        final float f2 = icon.func_94212_f();
        final float f3 = icon.func_94206_g();
        final float f4 = icon.func_94210_h();
        IBaubleRender.Helper.rotateIfSneaking(player);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(0.4f, 0.4f, 0.4f);
        GlStateManager.func_179109_b(-0.5f, 1.6f, 0.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.0625f);
        GlStateManager.func_179121_F();
    }
    
    private static void renderFlower(final EntityPlayer player, final ItemStack flower) {
        GlStateManager.func_179094_E();
        IBaubleRender.Helper.translateToHeadLevel(player);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179137_b(0.0, -0.85, 0.0);
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
        ShaderHelper.useShader(ShaderHelper.gold);
        Minecraft.func_71410_x().func_175599_af().func_184392_a(flower, (EntityLivingBase)player, ItemCameraTransforms.TransformType.NONE, false);
        ShaderHelper.releaseShader();
        GlStateManager.func_179121_F();
    }
    
    static {
        flowerMap = new HashMap<String, ItemStack>();
        ContributorFancinessHandler.startedLoading = false;
    }
    
    private static class ThreadContributorListLoader extends Thread
    {
        public ThreadContributorListLoader() {
            this.setName("Botania Contributor Fanciness Thread");
            this.setDaemon(true);
            this.start();
        }
        
        @Override
        public void run() {
            try {
                final URL url = new URL("https://raw.githubusercontent.com/Vazkii/Botania/master/contributors.properties");
                final Properties props = new Properties();
                try (final InputStreamReader reader = new InputStreamReader(url.openStream())) {
                    props.load(reader);
                    ContributorFancinessHandler.load(props);
                }
            }
            catch (final IOException e) {
                Botania.LOGGER.info("Could not load contributors list. Either you're offline or github is down. Nothing to worry about, carry on~");
            }
        }
    }
}
