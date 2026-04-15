// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import vazkii.botania.api.wand.IWireframeAABBProvider;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.item.IWireframeCoordinateListProvider;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import vazkii.botania.api.wand.ICoordBoundItem;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;

public final class BoundTileRenderer
{
    private BoundTileRenderer() {
    }
    
    @SubscribeEvent
    public static void onWorldRenderLast(final RenderWorldLastEvent event) {
        GlStateManager.func_179094_E();
        GL11.glPushAttrib(64);
        GlStateManager.func_179097_i();
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final int color = Color.HSBtoRGB(ClientTickHandler.ticksInGame % 200 / 200.0f, 0.6f, 1.0f);
        if (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() instanceof ICoordBoundItem) {
            final BlockPos coords = ((ICoordBoundItem)player.func_184614_ca().func_77973_b()).getBinding(player.func_184614_ca());
            if (coords != null) {
                renderBlockOutlineAt(coords, color);
            }
        }
        if (!player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() instanceof ICoordBoundItem) {
            final BlockPos coords = ((ICoordBoundItem)player.func_184592_cb().func_77973_b()).getBinding(player.func_184592_cb());
            if (coords != null) {
                renderBlockOutlineAt(coords, color);
            }
        }
        final IItemHandlerModifiable mainInv = (IItemHandlerModifiable)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.UP);
        final IItemHandlerModifiable baublesInv = BotaniaAPI.internalHandler.getBaublesInventoryWrapped(player);
        final IItemHandler joined = (IItemHandler)((baublesInv != null) ? new CombinedInvWrapper(new IItemHandlerModifiable[] { mainInv, baublesInv }) : mainInv);
        for (int i = 0; i < joined.getSlots(); ++i) {
            final ItemStack stackInSlot = joined.getStackInSlot(i);
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof IWireframeCoordinateListProvider) {
                final IWireframeCoordinateListProvider provider = (IWireframeCoordinateListProvider)stackInSlot.func_77973_b();
                final List<BlockPos> coordsList = provider.getWireframesToDraw(player, stackInSlot);
                for (final BlockPos coords2 : coordsList) {
                    renderBlockOutlineAt(coords2, color);
                }
                final BlockPos coords3 = provider.getSourceWireframe(player, stackInSlot);
                if (coords3 != null && coords3.func_177956_o() > -1) {
                    renderBlockOutlineAt(coords3, color, 5.0f);
                }
            }
        }
        GlStateManager.func_179126_j();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GL11.glPopAttrib();
        GlStateManager.func_179121_F();
    }
    
    private static void renderBlockOutlineAt(final BlockPos pos, final int color) {
        renderBlockOutlineAt(pos, color, 1.0f);
    }
    
    private static void renderBlockOutlineAt(final BlockPos pos, final int color, final float thickness) {
        final double renderPosX = Minecraft.func_71410_x().func_175598_ae().field_78725_b;
        final double renderPosY = Minecraft.func_71410_x().func_175598_ae().field_78726_c;
        final double renderPosZ = Minecraft.func_71410_x().func_175598_ae().field_78723_d;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(pos.func_177958_n() - renderPosX, pos.func_177956_o() - renderPosY, pos.func_177952_p() - renderPosZ + 1.0);
        final Color colorRGB = new Color(color);
        GL11.glColor4ub((byte)colorRGB.getRed(), (byte)colorRGB.getGreen(), (byte)colorRGB.getBlue(), (byte)(-1));
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block != null) {
            AxisAlignedBB axis;
            if (block instanceof IWireframeAABBProvider) {
                axis = ((IWireframeAABBProvider)block).getWireframeAABB(world, pos);
            }
            else {
                axis = state.func_185918_c(world, pos);
            }
            if (axis != null) {
                axis = axis.func_72317_d((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-(pos.func_177952_p() + 1)));
                GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
                GL11.glLineWidth(thickness);
                renderBlockOutline(axis);
                GL11.glLineWidth(thickness + 3.0f);
                GL11.glColor4ub((byte)colorRGB.getRed(), (byte)colorRGB.getGreen(), (byte)colorRGB.getBlue(), (byte)64);
                renderBlockOutline(axis);
            }
        }
        GL11.glColor4ub((byte)(-1), (byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179121_F();
    }
    
    private static void renderBlockOutline(final AxisAlignedBB aabb) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final double ix = aabb.field_72340_a;
        final double iy = aabb.field_72338_b;
        final double iz = aabb.field_72339_c;
        final double ax = aabb.field_72336_d;
        final double ay = aabb.field_72337_e;
        final double az = aabb.field_72334_f;
        tessellator.func_178180_c().func_181668_a(1, DefaultVertexFormats.field_181705_e);
        tessellator.func_178180_c().func_181662_b(ix, iy, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, ay, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, ay, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, ay, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, ay, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, iy, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, iy, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, iy, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, iy, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, ay, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, iy, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, iy, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, iy, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, ay, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, ay, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, ay, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, iy, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, iy, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, ay, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ix, ay, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, iy, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, iy, az).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, ay, iz).func_181675_d();
        tessellator.func_178180_c().func_181662_b(ax, ay, az).func_181675_d();
        tessellator.func_78381_a();
    }
}
