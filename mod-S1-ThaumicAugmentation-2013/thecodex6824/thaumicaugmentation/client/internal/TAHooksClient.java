// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.internal;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.animation.AnimationTESR;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import thaumcraft.client.gui.GuiResearchPage;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.client.renderers.models.gear.ModelCustomArmor;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.client.event.RenderEventHandler;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.network.Packet;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.CPacketEntityAction;
import thecodex6824.thaumicaugmentation.common.item.trait.IElytraCompat;
import net.minecraft.item.ItemElytra;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.augment.builder.IThaumostaticHarnessAugment;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import baubles.api.BaubleType;
import net.minecraft.util.EnumFacing;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.client.entity.EntityPlayerSP;

public final class TAHooksClient
{
    private TAHooksClient() {
    }
    
    public static boolean checkPlayerSprintState(final EntityPlayerSP player, final boolean sprint) {
        if (sprint && !player.func_184812_l_() && !player.func_175149_v() && player.field_71075_bZ.field_75100_b) {
            final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
            if (baubles != null) {
                final ItemStack stack = baubles.getStackInSlot(BaubleType.BODY.getValidSlots()[0]);
                final IAugmentableItem augmentable = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                if (augmentable != null) {
                    if (augmentable.getUsedAugmentSlots() > 0) {
                        for (final ItemStack augment : augmentable.getAllAugments()) {
                            final IAugment aug = (IAugment)augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                            if (aug instanceof IThaumostaticHarnessAugment && !((IThaumostaticHarnessAugment)aug).shouldAllowSprintFly((EntityPlayer)player)) {
                                return false;
                            }
                        }
                        return sprint;
                    }
                    return false;
                }
            }
        }
        return sprint;
    }
    
    public static void checkElytra(final EntityPlayerSP player) {
        final ItemStack chestArmorStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
        if (chestArmorStack.func_77973_b() != Items.field_185160_cR || !ItemElytra.func_185069_d(chestArmorStack)) {
            final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
            if (baubles != null) {
                final ItemStack stack = baubles.getStackInSlot(BaubleType.BODY.getValidSlots()[0]);
                if (stack.func_77973_b() instanceof IElytraCompat && ((IElytraCompat)stack.func_77973_b()).allowElytraFlight((EntityPlayer)player, stack)) {
                    player.field_71174_a.func_147297_a((Packet)new CPacketEntityAction((Entity)player, CPacketEntityAction.Action.START_FALL_FLYING));
                }
            }
        }
    }
    
    public static void handleBipedRotation(final ModelBiped model, final Entity entity) {
        RenderEventHandler.onRotationAngles(model, entity);
    }
    
    public static float getRobeRotationDivisor(final Entity entity) {
        float f = 1.0f;
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_184599_cB() > 4) {
            f = (float)(entity.field_70159_w * entity.field_70159_w + entity.field_70181_x * entity.field_70181_x + entity.field_70179_y * entity.field_70179_y);
            f /= 0.2f;
            f = Math.max(f * f * f, 1.0f);
        }
        return f;
    }
    
    public static void correctRotationPoints(final ModelBiped model) {
        if (model instanceof ModelCustomArmor) {
            if (model.field_78117_n) {
                model.field_178721_j.field_78797_d = 13.0f;
                model.field_178722_k.field_78797_d = 13.0f;
                model.field_78116_c.field_78797_d = 4.5f;
                model.field_78115_e.field_78797_d = 4.5f;
                model.field_178723_h.field_78797_d = 5.0f;
                model.field_178724_i.field_78797_d = 5.0f;
            }
            else {
                model.field_78115_e.field_78797_d = 0.0f;
                model.field_178723_h.field_78797_d = 2.0f;
                model.field_178724_i.field_78797_d = 2.0f;
            }
            model.field_178720_f.field_78800_c = model.field_78116_c.field_78800_c;
            model.field_178720_f.field_78797_d = model.field_78116_c.field_78797_d;
            model.field_178720_f.field_78798_e = model.field_78116_c.field_78798_e;
        }
    }
    
    public static void onRenderEntities(final int pass) {
        RenderEventHandler.onRenderEntities(pass);
    }
    
    public static void renderFastTESRBlueprint(final TileEntity tile, final BlockPos pos, final GuiResearchPage.BlueprintBlockAccess world) {
        final TileEntitySpecialRenderer<TileEntity> tesr = (TileEntitySpecialRenderer<TileEntity>)TileEntityRendererDispatcher.field_147556_a.func_147547_b(tile);
        if (tesr != null) {
            final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
            try {
                if (tesr instanceof AnimationTESR) {
                    tile.func_145834_a((World)Minecraft.func_71410_x().field_71441_e);
                    final BlockRendererDispatcher render = Minecraft.func_71410_x().func_175602_ab();
                    final IBlockState fake = world.func_180495_p(pos);
                    final IBakedModel model = render.func_175023_a().func_178125_b(fake);
                    render.func_175019_b().func_178267_a((IBlockAccess)tile.func_145831_w(), model, fake, pos, buffer, false);
                }
                else {
                    tesr.renderTileEntityFast(tile, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), Minecraft.func_71410_x().func_184121_ak(), 0, 1.0f, buffer);
                }
            }
            catch (final Exception ex) {}
            finally {
                Tessellator.func_178181_a().func_78381_a();
            }
        }
    }
}
