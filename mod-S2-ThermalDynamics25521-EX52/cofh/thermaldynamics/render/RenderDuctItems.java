// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.world.World;
import codechicken.lib.vec.Translation;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.render.pipeline.IVertexOperation;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.RenderHelper;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.GlStateManager;
import cofh.thermaldynamics.duct.item.TravelingItem;
import java.util.Iterator;
import com.google.common.collect.Iterators;
import codechicken.lib.render.CCRenderState;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderDuctItems extends TileEntitySpecialRenderer<TileGrid>
{
    public static final RenderDuctItems INSTANCE;
    static final int ITEMS_TO_RENDER_PER_DUCT = 16;
    static final float ITEM_RENDER_SCALE = 0.7f;
    static RenderEntityItem travelingItemRender;
    static EntityItem travelingEntityItem;
    static float travelingItemSpin;
    public static float spinStep;
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent event) {
        if (Minecraft.func_71410_x().func_147113_T()) {
            return;
        }
        RenderDuctItems.travelingItemSpin += RenderDuctItems.spinStep;
        RenderDuctItems.travelingItemSpin %= 180.0f;
    }
    
    public void render(final TileGrid tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final DuctUnitItem duct = tile.getDuct(DuctToken.ITEMS);
        if (duct == null) {
            return;
        }
        final CCRenderState ccrs = CCRenderState.instance();
        if (!duct.myItems.isEmpty() || !duct.itemsToAdd.isEmpty()) {
            this.renderTravelingItems(Iterators.concat((Iterator)duct.itemsToAdd.iterator(), (Iterator)duct.myItems.iterator()), duct, tile.func_145831_w(), x, y, z, partialTicks);
        }
        if (duct.centerLine > 0) {
            GlStateManager.func_179094_E();
            final Translation trans = new Vector3(x, y, z).translation();
            ccrs.reset();
            GlStateManager.func_179141_d();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179089_o();
            GlStateManager.func_179112_b(770, 1);
            RenderHelper.bindTexture(RenderHelper.MC_BLOCK_SHEET);
            ccrs.preRenderWorld((IBlockAccess)tile.func_145831_w(), tile.func_174877_v());
            ccrs.colour = -1;
            ccrs.brightness = 15728880;
            final int[] connections = RenderDuct.INSTANCE.getDuctConnections(tile);
            ccrs.startDrawing(7, DefaultVertexFormats.field_181712_l);
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connections[s]].renderDuct() && duct.centerLineSub[s] != 0) {
                    ccrs.alphaOverride = getAlphaLevel(duct.centerLineSub[s], partialTicks);
                    RenderDuct.modelLine[s].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(RenderDuct.textureCenterLine) });
                }
                else {
                    ccrs.alphaOverride = getAlphaLevel(duct.centerLine, partialTicks);
                    RenderDuct.modelLineCenter.render(ccrs, s * 4, s * 4 + 4, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(RenderDuct.textureCenterLine) });
                }
            }
            ccrs.draw();
            ccrs.alphaOverride = -1;
            ccrs.reset();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179118_c();
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
            GlStateManager.func_179121_F();
        }
    }
    
    public static int getAlphaLevel(final int centerLine, final float frame) {
        return (int)Math.min(80.0, 0.7 * ((centerLine - frame) * 255.0) / 10.0);
    }
    
    public void renderTravelingItems(final Iterator<TravelingItem> items, final DuctUnitItem duct, final World world, final double x, final double y, final double z, final float frame) {
        if (!items.hasNext()) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        for (int i = 0; items.hasNext() && i < 16; ++i) {
            final TravelingItem renderItem = items.next();
            if (renderItem != null) {
                if (!renderItem.stack.func_190926_b()) {
                    double v = (renderItem.progress + frame * renderItem.step) / duct.getDuctLength();
                    v -= 0.5;
                    if (!renderItem.shouldDie || v <= 0.0) {
                        GlStateManager.func_179094_E();
                        if (v < 0.0) {
                            this.translateItem(renderItem.oldDirection, v);
                        }
                        else {
                            this.translateItem(renderItem.direction, v);
                        }
                        GlStateManager.func_179152_a(0.7f, 0.7f, 0.7f);
                        RenderDuctItems.travelingEntityItem.field_70290_d = RenderDuctItems.travelingItemSpin + frame * RenderDuctItems.spinStep;
                        RenderDuctItems.travelingEntityItem.func_92058_a(ItemHandlerHelper.copyStackWithSize(renderItem.stack, 1));
                        RenderDuctItems.travelingItemRender.func_76986_a(RenderDuctItems.travelingEntityItem, 0.0, -0.30000001192092896, 0.0, 0.0f, 0.0f);
                        GlStateManager.func_179121_F();
                    }
                }
            }
        }
        GlStateManager.func_179121_F();
    }
    
    private void translateItem(final byte direction, final double v) {
        final EnumFacing face = EnumFacing.field_82609_l[direction];
        GlStateManager.func_179137_b(face.func_82601_c() * v, face.func_96559_d() * v, face.func_82599_e() * v);
    }
    
    static {
        INSTANCE = new RenderDuctItems();
        RenderDuctItems.travelingEntityItem = new EntityItem((World)null);
        RenderDuctItems.travelingItemSpin = 0.25f;
        final Minecraft minecraft = Minecraft.func_71410_x();
        RenderDuctItems.travelingItemRender = new RenderEntityItem(minecraft.func_175598_ae(), minecraft.func_175599_af()) {
            public boolean shouldBob() {
                return false;
            }
            
            public boolean shouldSpreadItems() {
                return false;
            }
        };
        RenderDuctItems.travelingEntityItem.field_70290_d = 0.0f;
        MinecraftForge.EVENT_BUS.register((Object)RenderDuctItems.INSTANCE);
        RenderDuctItems.spinStep = 0.026175f;
    }
}
