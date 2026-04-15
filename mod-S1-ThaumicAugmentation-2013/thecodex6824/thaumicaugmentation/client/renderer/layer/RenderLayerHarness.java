// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.layer;

import thecodex6824.thaumicaugmentation.common.integration.IntegrationBotania;
import java.util.Random;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import net.minecraft.world.World;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.client.Minecraft;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.client.entity.AbstractClientPlayer;
import org.lwjgl.opengl.GL11;
import thecodex6824.thaumicaugmentation.api.augment.builder.IElytraHarnessAugment;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelBase;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationHandler;
import thecodex6824.thaumicaugmentation.api.TAItems;
import baubles.api.BaubleType;
import net.minecraft.util.EnumFacing;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.cap.IBaublesItemHandler;
import thaumcraft.client.lib.obj.AdvancedModelLoader;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import thaumcraft.client.lib.obj.IModelCustom;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import net.minecraft.client.model.ModelElytra;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class RenderLayerHarness implements LayerRenderer<EntityPlayer>
{
    protected static final ModelElytra ELYTRA_MODEL_DEFAULT;
    private static final Predicate<ItemStack> PHANTOM_INK;
    protected RenderPlayer render;
    protected ModelBiped base;
    protected IModelCustom thaumostatic;
    
    private static boolean invoke(final Predicate<ItemStack> p, final ItemStack stack) {
        return p.test(stack);
    }
    
    public RenderLayerHarness(final RenderPlayer renderer) {
        this.render = renderer;
        this.base = new ModelBiped(1.0f);
        this.thaumostatic = AdvancedModelLoader.loadModel(TATextures.THAUMOSTATIC_MODEL);
    }
    
    public void doRenderLayer(final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        ItemStack harness = ItemStack.field_190927_a;
        final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
        if (baubles != null) {
            final ItemStack stack = baubles.getStackInSlot(BaubleType.BODY.getValidSlots()[0]);
            if (stack.func_77973_b() == TAItems.THAUMOSTATIC_HARNESS || stack.func_77973_b() == TAItems.ELYTRA_HARNESS) {
                harness = stack;
            }
        }
        final boolean invis = IntegrationHandler.isIntegrationPresent("botania") && RenderLayerHarness.PHANTOM_INK.test(harness);
        if (!harness.func_190926_b()) {
            if (!invis) {
                this.base.func_178686_a((ModelBase)this.render.func_177087_b());
                this.base.func_78086_a((EntityLivingBase)player, limbSwing, limbSwingAmount, partialTicks);
                this.render.func_110776_a(TATextures.HARNESS_BASE_TEXTURE);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                this.base.func_78088_a((Entity)player, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale * 0.75f);
            }
            if (harness.func_77973_b() == TAItems.THAUMOSTATIC_HARNESS) {
                if (!invis) {
                    this.render.func_110776_a(TATextures.THAUMOSTATIC_TEXTURE);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179091_B();
                    GlStateManager.func_179152_a(scale * 1.8f, scale * 1.8f, scale * 1.8f);
                    GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179109_b(0.0f, -5.0f, 1.7f);
                    if (this.render.func_177087_b().field_78117_n) {
                        GlStateManager.func_179114_b((float)Math.toDegrees(this.base.field_78115_e.field_78795_f), 1.0f, 0.0f, 0.0f);
                    }
                    GlStateManager.func_179109_b(0.0f, 5.33f, -5.2f);
                    this.thaumostatic.renderAll();
                    GlStateManager.func_179101_C();
                    GlStateManager.func_179121_F();
                    if (player.field_71075_bZ.field_75100_b) {
                        this.render.func_110776_a(TATextures.LIGHTNING_TEXTURE);
                        GlStateManager.func_179152_a(1.5f, 1.5f, 1.0f);
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b(-0.5f, -0.35f, 0.5f);
                        final double offset = player.field_70173_aa % 16 / 16.0;
                        final Tessellator t = Tessellator.func_178181_a();
                        final BufferBuilder buffer = t.func_178180_c();
                        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                        buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a(offset, 1.0).func_181675_d();
                        buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a(offset + 0.0625, 1.0).func_181675_d();
                        buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(offset + 0.0625, 0.0).func_181675_d();
                        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(offset, 0.0).func_181675_d();
                        t.func_78381_a();
                        GlStateManager.func_179121_F();
                        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179109_b(-0.5f, -0.35f, -0.5f);
                        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                        buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a(offset, 1.0).func_181675_d();
                        buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a(offset + 0.0625, 1.0).func_181675_d();
                        buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(offset + 0.0625, 0.0).func_181675_d();
                        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(offset, 0.0).func_181675_d();
                        t.func_78381_a();
                    }
                    GlStateManager.func_179121_F();
                }
                if (player.field_71075_bZ.field_75100_b) {
                    final Vec3d backOrig = new Vec3d(0.0, 1.25, -0.4);
                    final Vec3d back = backOrig.func_178785_b((float)Math.toRadians(-player.field_70761_aq)).func_72441_c(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                    for (int i = 0; i < 3; ++i) {
                        final Vec3d target = new Vec3d((double)((player.field_70170_p.field_73012_v.nextFloat() - player.field_70170_p.field_73012_v.nextFloat()) * 2.0f), backOrig.field_72448_b + (player.field_70170_p.field_73012_v.nextFloat() - player.field_70170_p.field_73012_v.nextFloat()) * 2.0f, backOrig.field_72449_c - 0.2).func_178785_b((float)Math.toRadians(-player.field_70761_aq)).func_72441_c(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                        FXDispatcher.INSTANCE.arcBolt(back.field_72450_a, back.field_72448_b, back.field_72449_c, target.field_72450_a, target.field_72448_b, target.field_72449_c, 0.5f, 0.5f, 1.0f, 0.075f);
                    }
                }
                GlStateManager.func_179084_k();
            }
            else if (harness.func_77973_b() == TAItems.ELYTRA_HARNESS) {
                final ModelBase model = (ModelBase)RenderLayerHarness.ELYTRA_MODEL_DEFAULT;
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                boolean cosmeticRendered = false;
                final IAugmentableItem augmentable = (IAugmentableItem)harness.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                if (augmentable != null) {
                    for (final ItemStack aug : augmentable.getAllAugments()) {
                        final IAugment cap = (IAugment)aug.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                        if (cap instanceof IElytraHarnessAugment) {
                            GlStateManager.func_179094_E();
                            GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                            final IElytraHarnessAugment e = (IElytraHarnessAugment)cap;
                            if (!invis || e.isCosmetic()) {
                                e.render(aug, this.render, this.base, player, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                            }
                            if (e.isCosmetic()) {
                                cosmeticRendered = true;
                                if (player.func_184613_cA() && player.func_70681_au().nextBoolean()) {
                                    e.renderFlightParticles(aug, this.render, this.base, player, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                                }
                            }
                            GlStateManager.func_179121_F();
                        }
                    }
                }
                if (!cosmeticRendered) {
                    if (player instanceof AbstractClientPlayer) {
                        final AbstractClientPlayer abs = (AbstractClientPlayer)player;
                        if (abs.func_184833_s() && abs.func_184834_t() != null) {
                            this.render.func_110776_a(abs.func_184834_t());
                        }
                        else if (abs.func_152122_n() && abs.func_110303_q() != null && abs.func_175148_a(EnumPlayerModelParts.CAPE)) {
                            this.render.func_110776_a(abs.func_110303_q());
                        }
                        else {
                            this.render.func_110776_a(TATextures.ELYTRA_TEXTURE);
                        }
                    }
                    else {
                        this.render.func_110776_a(TATextures.ELYTRA_TEXTURE);
                    }
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(0.0f, 0.0f, 0.125f);
                    model.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, (Entity)player);
                    model.func_78088_a((Entity)player, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
                    GlStateManager.func_179084_k();
                    GlStateManager.func_179121_F();
                    final Random rand = player.func_70681_au();
                    if (player.func_184613_cA() && rand.nextBoolean()) {
                        final int particleColor = Aspect.FLIGHT.getColor();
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
                }
            }
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        ELYTRA_MODEL_DEFAULT = new ModelElytra();
        PHANTOM_INK = (stack -> invoke(s -> ((IntegrationBotania)IntegrationHandler.getIntegration("botania")).isPhantomInked(s), stack));
    }
}
