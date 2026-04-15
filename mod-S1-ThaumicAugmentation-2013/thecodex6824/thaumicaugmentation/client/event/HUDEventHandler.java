// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.event;

import net.minecraft.client.gui.GuiIngame;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import thecodex6824.thaumicaugmentation.client.shader.TAShaders;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.Minecraft;
import thecodex6824.thaumicaugmentation.client.shader.TAShaderManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation", value = { Side.CLIENT })
public class HUDEventHandler
{
    protected static void renderHeldImpetusLevel(final IImpetusStorage storage) {
        final float height = 60.0f * (float)(Math.ceil(storage.getEnergyStored() / (double)storage.getMaxEnergyStored() * 10.0) / 10.0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(30.0, 6.0, 0.0);
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        if (TAShaderManager.shouldUseShaders()) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179084_k();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.RIFT);
            TAShaderManager.enableShader(TAShaders.FLUX_RIFT_HUD, TAShaders.SHADER_CALLBACK_CONSTANT_SPHERE_ZOOMED_20);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(-43.0, 59.5, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
            buffer.func_181662_b(-56.0 + height, 59.5, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
            buffer.func_181662_b(-56.0 + height, 50.5, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
            buffer.func_181662_b(-43.0, 50.5, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
            t.func_78381_a();
            TAShaderManager.disableShader();
            GlStateManager.func_179147_l();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.TC_HUD);
        }
        else {
            GlStateManager.func_179131_c(0.4f, 0.4f, 0.5f, 0.8f);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.TC_HUD);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(-43.0, 59.5, 0.0).func_187315_a(0.40625, 0.1171875).func_181675_d();
            buffer.func_181662_b(-56.0 + height, 59.5, 0.0).func_187315_a(0.40625, 0.0).func_181675_d();
            buffer.func_181662_b(-56.0 + height, 50.5, 0.0).func_187315_a(0.4375, 0.0).func_181675_d();
            buffer.func_181662_b(-43.0, 50.5, 0.0).func_187315_a(0.4375, 0.1171875).func_181675_d();
            t.func_78381_a();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(11.0, 47.0, 0.0).func_187315_a(0.28125, 0.0078125).func_181675_d();
        buffer.func_181662_b(-49.0, 47.0, 0.0).func_187315_a(0.28125, 0.16796875).func_181675_d();
        buffer.func_181662_b(-49.0, 63.0, 0.0).func_187315_a(0.34375, 0.16796875).func_181675_d();
        buffer.func_181662_b(11.0, 63.0, 0.0).func_187315_a(0.34375, 0.0078125).func_181675_d();
        t.func_78381_a();
        GlStateManager.func_179121_F();
    }
    
    @Nullable
    protected static IImpetusStorage findStorage(final ItemStack stack) {
        IImpetusStorage s = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
        if (s == null) {
            final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
            if (item != null) {
                for (final ItemStack a : item.getAllAugments()) {
                    s = (IImpetusStorage)a.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                    if (s != null) {
                        return s;
                    }
                }
            }
        }
        return s;
    }
    
    @SubscribeEvent
    public static void onRenderHUD(final RenderGameOverlayEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (event.getType() == RenderGameOverlayEvent.ElementType.POTION_ICONS && mc.field_71415_G && Minecraft.func_71382_s()) {
            IImpetusStorage storage = findStorage(mc.field_71439_g.func_184614_ca());
            if (storage == null) {
                storage = findStorage(mc.field_71439_g.func_184592_cb());
            }
            if (storage != null) {
                renderHeldImpetusLevel(storage);
            }
        }
    }
    
    @SubscribeEvent
    public static void onRenderHUDPre(final RenderGameOverlayEvent.Pre event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final GuiIngame ingame = mc.field_71456_v;
        if (ingame.field_92017_k > 0 && MorphicArmorHelper.hasMorphicArmor(mc.field_71439_g.field_71071_by.func_70448_g())) {
            ingame.field_92017_k = 0;
        }
    }
}
