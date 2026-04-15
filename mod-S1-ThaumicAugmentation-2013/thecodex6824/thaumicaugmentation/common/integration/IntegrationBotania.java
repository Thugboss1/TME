// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.integration;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProviderNoSave;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import java.util.Random;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import net.minecraft.world.World;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import thecodex6824.thaumicaugmentation.api.augment.builder.IElytraHarnessAugment;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.item.equipment.bauble.ItemFlightTiara;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import vazkii.botania.api.item.IPetalApothecary;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.IPhantomInkable;
import net.minecraft.item.ItemStack;

public class IntegrationBotania implements IIntegrationHolder
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    @Override
    public boolean registerEventBus() {
        return true;
    }
    
    public boolean isPhantomInked(final ItemStack stack) {
        return stack.func_77973_b() instanceof IPhantomInkable && ((IPhantomInkable)stack.func_77973_b()).hasPhantomInk(stack);
    }
    
    public boolean isPetalApothecary(final TileEntity tile) {
        return tile instanceof IPetalApothecary;
    }
    
    public void fillPetalApothecary(final TileEntity tile) {
        if (tile instanceof IPetalApothecary) {
            final IPetalApothecary p = (IPetalApothecary)tile;
            if (!p.hasWater()) {
                p.setWater(true);
            }
        }
    }
    
    @SubscribeEvent
    public void onAttachCapabilityItemStack(final AttachCapabilitiesEvent<ItemStack> event) {
        if (((ItemStack)event.getObject()).func_77973_b() instanceof ItemFlightTiara) {
            event.addCapability(new ResourceLocation("thaumicaugmentation", "elytra_harness_augment"), (ICapabilityProvider)new SimpleCapabilityProviderNoSave(new IElytraHarnessAugment() {
                @Override
                public boolean isCosmetic() {
                    return true;
                }
                
                @Override
                public boolean hasAdditionalAugmentTooltip() {
                    return true;
                }
                
                @Override
                public void appendAdditionalAugmentTooltip(final List<String> tooltip) {
                    tooltip.add(new TextComponentTranslation("botania.wings" + ((ItemStack)event.getObject()).func_77960_j(), new Object[0]).func_150254_d());
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public int getCosmeticItemTint() {
                    switch (((ItemStack)event.getObject()).func_77960_j()) {
                        case 2: {
                            return 1710618;
                        }
                        case 3: {
                            return 39423;
                        }
                        case 4: {
                            return 16731469;
                        }
                        case 5: {
                            return 5046349;
                        }
                        case 6: {
                            return 6684672;
                        }
                        case 7: {
                            return 3381555;
                        }
                        case 8: {
                            return 14276915;
                        }
                        case 9: {
                            return 65280;
                        }
                        default: {
                            return -1;
                        }
                    }
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public void render(final ItemStack stack, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
                    final ItemFlightTiara item = (ItemFlightTiara)stack.func_77973_b();
                    final boolean oldFly = player.field_71075_bZ.field_75100_b;
                    player.field_71075_bZ.field_75100_b = player.func_184613_cA();
                    item.onPlayerBaubleRender(stack, player, IBaubleRender.RenderType.BODY, partialTicks);
                    final float yaw = player.field_70758_at + (player.field_70759_as - player.field_70758_at) * partialTicks;
                    final float yawOffset = player.field_70760_ar + (player.field_70761_aq - player.field_70760_ar) * partialTicks;
                    final float pitch = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * partialTicks;
                    GlStateManager.func_179114_b(yawOffset, 0.0f, -1.0f, 0.0f);
                    GlStateManager.func_179114_b(yaw - 270.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179114_b(pitch, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179137_b(0.0, -0.1, 0.0);
                    item.onPlayerBaubleRender(stack, player, IBaubleRender.RenderType.HEAD, partialTicks);
                    player.field_71075_bZ.field_75100_b = oldFly;
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public void renderFlightParticles(final ItemStack cosmetic, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
                    final Random rand = player.func_70681_au();
                    float r = 1.0f;
                    float g = 1.0f;
                    float b = 1.0f;
                    switch (cosmetic.func_77960_j()) {
                        case 2: {
                            r = 0.1f;
                            g = 0.1f;
                            b = 0.1f;
                            break;
                        }
                        case 3: {
                            r = 0.0f;
                            g = 0.6f;
                            break;
                        }
                        case 4: {
                            g = 0.3f;
                            b = 0.3f;
                            break;
                        }
                        case 5: {
                            r = 0.6f;
                            g = 0.0f;
                            b = 0.6f;
                            break;
                        }
                        case 6: {
                            r = 0.4f;
                            g = 0.0f;
                            b = 0.0f;
                            break;
                        }
                        case 7: {
                            r = 0.2f;
                            g = 0.6f;
                            b = 0.2f;
                            break;
                        }
                        case 8: {
                            r = 0.85f;
                            g = 0.85f;
                            b = 0.2f;
                            break;
                        }
                        case 9: {
                            r = 0.0f;
                            b = 0.0f;
                            break;
                        }
                    }
                    final FXGeneric fx = new FXGeneric((World)Minecraft.func_71410_x().field_71441_e, player.field_70165_t + (rand.nextFloat() - rand.nextFloat()), player.field_70163_u + rand.nextFloat(), player.field_70161_v - (rand.nextFloat() - rand.nextFloat()), 0.0, 0.0, 0.0);
                    fx.func_70538_b(r, g, b);
                    fx.setAlphaF(new float[] { 0.9f, 0.0f });
                    fx.setGridSize(64);
                    fx.setParticles(264, 8, 1);
                    fx.setScale(new float[] { 1.0f });
                    fx.setLayer(1);
                    fx.setLoop(true);
                    fx.setRotationSpeed(rand.nextFloat(), rand.nextBoolean() ? 1.0f : -1.0f);
                    ParticleEngine.addEffect((World)Minecraft.func_71410_x().field_71441_e, (Particle)fx);
                }
            }, (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityAugment.AUGMENT));
        }
    }
}
