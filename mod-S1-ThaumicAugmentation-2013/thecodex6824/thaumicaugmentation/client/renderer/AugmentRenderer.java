// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer;

import com.google.common.cache.RemovalNotification;
import com.google.common.cache.RemovalListener;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.Random;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import net.minecraft.world.World;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.blocks.basic.BlockBannerTCItem;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TCBannerToElytraTexture;
import net.minecraft.item.ItemBlock;
import java.util.concurrent.ExecutionException;
import net.minecraft.client.renderer.texture.ITextureObject;
import java.util.List;
import thecodex6824.thaumicaugmentation.client.renderer.texture.VanillaBannerToElytraTexture;
import net.minecraft.client.Minecraft;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.item.ItemBanner;
import net.minecraft.tileentity.BannerPattern;
import java.util.ArrayList;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.GlStateManager;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderPlayer;
import java.util.Iterator;
import java.util.Map;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.client.lib.obj.AdvancedModelLoader;
import net.minecraft.item.ItemStack;
import com.google.common.cache.Cache;
import thecodex6824.thaumicaugmentation.client.model.ModelElytraBanner;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.Block;
import java.util.HashMap;
import thaumcraft.client.lib.obj.IModelCustom;
import net.minecraft.util.ResourceLocation;

public class AugmentRenderer
{
    protected static final ResourceLocation ELYTRA_BOOSTER_MODEL;
    protected static IModelCustom elytraBooster;
    protected static HashMap<Block, EnumDyeColor> bannerReverseMap;
    protected static final ModelElytraBanner ELYTRA_MODEL_VANILLA_BANNER;
    protected static final ModelElytraBanner ELYTRA_MODEL_TC_BANNER;
    protected static final Cache<ItemStack, ResourceLocation> BANNER_CACHE;
    
    public static void loadModels() {
        AugmentRenderer.elytraBooster = AdvancedModelLoader.loadModel(AugmentRenderer.ELYTRA_BOOSTER_MODEL);
        AugmentRenderer.bannerReverseMap = new HashMap<Block, EnumDyeColor>();
        for (final Map.Entry<EnumDyeColor, Block> entry : BlocksTC.banners.entrySet()) {
            AugmentRenderer.bannerReverseMap.put(entry.getValue(), entry.getKey());
        }
    }
    
    public static EnumDyeColor colorFromThaumcraftBanner(final Block bannerBlock) {
        return AugmentRenderer.bannerReverseMap.getOrDefault(bannerBlock, EnumDyeColor.WHITE);
    }
    
    public static void renderElytraBooster(final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        renderer.func_110776_a(TATextures.ELYTRA_BOOSTER_TEXTURE);
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(scale * 16.0f, scale * 16.0f, scale * 16.0f);
        if (renderer.func_177087_b().field_78117_n) {
            GlStateManager.func_179114_b((float)Math.toDegrees(base.field_78115_e.field_78795_f), 1.0f, 0.0f, 0.0f);
        }
        GlStateManager.func_179109_b(-0.5f, 0.0f, -0.5f);
        AugmentRenderer.elytraBooster.renderAll();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    public static void renderBanner(final ItemStack cosmetic, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        ModelBase model = null;
        Label_0174: {
            if (cosmetic.func_77973_b() == Items.field_179564_cE) {
                try {
                    final ItemStack ref = cosmetic;
                    renderer.func_110776_a((ResourceLocation)AugmentRenderer.BANNER_CACHE.get((Object)cosmetic, () -> {
                        final ArrayList<ResourceLocation> patterns = new ArrayList<ResourceLocation>();
                        final ArrayList<EnumDyeColor> colors = new ArrayList<EnumDyeColor>();
                        new ResourceLocation("minecraft", "textures/entity/banner/" + BannerPattern.BASE.func_190997_a() + ".png");
                        final ResourceLocation resourceLocation;
                        final Object o;
                        ((ArrayList<ResourceLocation>)o).add(resourceLocation);
                        colors.add(ItemBanner.func_179225_h(ref));
                        final NBTTagList list = ref.func_190925_c("BlockEntityTag").func_150295_c("Patterns", 10);
                        for (int i = 0; i < list.func_74745_c(); ++i) {
                            final NBTTagCompound c = list.func_150305_b(i);
                            final BannerPattern pattern = BannerPattern.func_190994_a(c.func_74779_i("Pattern"));
                            if (pattern != null) {
                                final ResourceLocation justName = new ResourceLocation(pattern.func_190997_a());
                                new ResourceLocation(justName.func_110624_b(), "textures/entity/banner/" + justName.func_110623_a() + ".png");
                                final ResourceLocation resourceLocation2;
                                final Object o2;
                                ((ArrayList<ResourceLocation>)o2).add(resourceLocation2);
                                colors.add(EnumDyeColor.func_176766_a(c.func_74762_e("Color")));
                            }
                        }
                        new ResourceLocation("thaumicaugmentation", "banner_cache" + ref.hashCode() + ThreadLocalRandom.current().nextInt());
                        final ResourceLocation resourceLocation3;
                        final ResourceLocation textureID = resourceLocation3;
                        Minecraft.func_71410_x().func_110434_K().func_110579_a(textureID, (ITextureObject)new VanillaBannerToElytraTexture(TATextures.VANILLA_BANNER_BASE, patterns, colors));
                        return textureID;
                    }));
                    model = AugmentRenderer.ELYTRA_MODEL_VANILLA_BANNER;
                    break Label_0174;
                }
                catch (final ExecutionException ex) {
                    throw new RuntimeException(ex);
                }
            }
            if (cosmetic.func_77973_b() == ItemBlock.func_150898_a(BlocksTC.bannerCrimsonCult)) {
                try {
                    final ItemStack ref = cosmetic;
                    renderer.func_110776_a((ResourceLocation)AugmentRenderer.BANNER_CACHE.get((Object)cosmetic, () -> {
                        new ResourceLocation("thaumicaugmentation", "banner_cache" + ref.hashCode() + ThreadLocalRandom.current().nextInt());
                        final ResourceLocation resourceLocation4;
                        final ResourceLocation textureID2 = resourceLocation4;
                        Minecraft.func_71410_x().func_110434_K().func_110579_a(textureID2, (ITextureObject)new TCBannerToElytraTexture(TATextures.CRIMSON_BANNER));
                        return textureID2;
                    }));
                    model = AugmentRenderer.ELYTRA_MODEL_TC_BANNER;
                    break Label_0174;
                }
                catch (final ExecutionException ex) {
                    throw new RuntimeException(ex);
                }
            }
            if (cosmetic.func_77973_b() instanceof BlockBannerTCItem) {
                try {
                    final ItemStack ref = cosmetic;
                    renderer.func_110776_a((ResourceLocation)AugmentRenderer.BANNER_CACHE.get((Object)cosmetic, () -> {
                        Aspect aspect = null;
                        if (ref.func_77942_o()) {
                            aspect = Aspect.getAspect(ref.func_77978_p().func_74779_i("aspect"));
                        }
                        new ResourceLocation("thaumicaugmentation", "banner_cache" + ref.hashCode() + ThreadLocalRandom.current().nextInt());
                        final ResourceLocation resourceLocation5;
                        final ResourceLocation textureID3 = resourceLocation5;
                        Minecraft.func_71410_x().func_110434_K().func_110579_a(textureID3, (ITextureObject)new TCBannerToElytraTexture(TATextures.TC_BANNER, aspect, AugmentRenderer.bannerReverseMap.get(((ItemBlock)ref.func_77973_b()).func_179223_d()).func_193350_e()));
                        return textureID3;
                    }));
                    model = AugmentRenderer.ELYTRA_MODEL_TC_BANNER;
                }
                catch (final ExecutionException ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
        if (model != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 0.125f);
            model.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, (Entity)player);
            model.func_78088_a((Entity)player, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
        }
    }
    
    public static void renderBannerParticle(final ItemStack cosmetic, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        final Random rand = player.func_70681_au();
        int particleColor = Aspect.FLIGHT.getColor();
        if (cosmetic.func_77973_b() == Items.field_179564_cE) {
            particleColor = ItemBanner.func_179225_h(cosmetic).func_193350_e();
        }
        else if (cosmetic.func_77973_b() == ItemBlock.func_150898_a(BlocksTC.bannerCrimsonCult)) {
            particleColor = 16711680;
        }
        else if (cosmetic.func_77973_b() instanceof BlockBannerTCItem) {
            particleColor = AugmentRenderer.bannerReverseMap.get(((ItemBlock)cosmetic.func_77973_b()).func_179223_d()).func_193350_e();
        }
        final FXGeneric fx = new FXGeneric((World)Minecraft.func_71410_x().field_71441_e, player.field_70165_t + (rand.nextFloat() - rand.nextFloat()), player.field_70163_u + rand.nextFloat(), player.field_70161_v - (rand.nextFloat() - rand.nextFloat()), 0.0, 0.0, 0.0);
        fx.func_70538_b((particleColor >> 16 & 0xFF) / 255.0f, (particleColor >> 8 & 0xFF) / 255.0f, (particleColor & 0xFF) / 255.0f);
        fx.setAlphaF(new float[] { 0.9f, 0.0f });
        fx.setGridSize(64);
        fx.setParticles(264, 8, 1);
        fx.setScale(new float[] { 1.0f });
        fx.setLayer(1);
        fx.setLoop(true);
        fx.setRotationSpeed(rand.nextFloat(), rand.nextBoolean() ? 1.0f : -1.0f);
        ParticleEngine.addEffect((World)Minecraft.func_71410_x().field_71441_e, (Particle)fx);
    }
    
    static {
        ELYTRA_BOOSTER_MODEL = new ResourceLocation("thaumicaugmentation", "models/entity/elytra_booster.obj");
        ELYTRA_MODEL_VANILLA_BANNER = new ModelElytraBanner(1.75f, 42, 48);
        ELYTRA_MODEL_TC_BANNER = new ModelElytraBanner(2.0f, 48, 48);
        BANNER_CACHE = CacheBuilder.newBuilder().concurrencyLevel(1).expireAfterAccess(10L, TimeUnit.SECONDS).removalListener((RemovalListener)new RemovalListener<ItemStack, ResourceLocation>() {
            public void onRemoval(final RemovalNotification<ItemStack, ResourceLocation> notification) {
                Minecraft.func_71410_x().func_110434_K().func_147645_c((ResourceLocation)notification.getValue());
            }
        }).build();
    }
}
