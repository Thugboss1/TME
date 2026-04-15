// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import noppes.npcs.client.renderer.MarkRenderer;
import noppes.npcs.controllers.data.MarkData;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import noppes.npcs.schematics.SchematicWrapper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.LogWriter;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumBlockRenderType;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.Vec3i;
import noppes.npcs.blocks.tiles.TileBuilder;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;

public class ClientEventHandler
{
    private int displayList;
    
    public ClientEventHandler() {
        this.displayList = -1;
    }
    
    @SubscribeEvent
    public void onRenderTick(final RenderWorldLastEvent event) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (TileBuilder.DrawPos == null || TileBuilder.DrawPos.func_177951_i((Vec3i)player.func_180425_c()) > 1000000.0) {
            return;
        }
        final TileEntity te = player.field_70170_p.func_175625_s(TileBuilder.DrawPos);
        if (te == null || !(te instanceof TileBuilder)) {
            return;
        }
        final TileBuilder tile = (TileBuilder)te;
        final SchematicWrapper schem = tile.getSchematic();
        if (schem == null) {
            return;
        }
        GlStateManager.func_179094_E();
        RenderHelper.func_74519_b();
        GlStateManager.func_179137_b(TileBuilder.DrawPos.func_177958_n() - TileEntityRendererDispatcher.field_147554_b, TileBuilder.DrawPos.func_177956_o() - TileEntityRendererDispatcher.field_147555_c + 0.01, TileBuilder.DrawPos.func_177952_p() - TileEntityRendererDispatcher.field_147552_d);
        GlStateManager.func_179109_b(1.0f, (float)tile.yOffest, 1.0f);
        if (tile.rotation % 2 == 0) {
            this.drawSelectionBox(new BlockPos((int)schem.schema.getWidth(), (int)schem.schema.getHeight(), (int)schem.schema.getLength()));
        }
        else {
            this.drawSelectionBox(new BlockPos((int)schem.schema.getLength(), (int)schem.schema.getHeight(), (int)schem.schema.getWidth()));
        }
        if (TileBuilder.Compiled) {
            GlStateManager.func_179148_o(this.displayList);
        }
        else {
            final BlockRendererDispatcher dispatcher = Minecraft.func_71410_x().func_175602_ab();
            if (this.displayList >= 0) {
                GLAllocation.func_74523_b(this.displayList);
            }
            GL11.glNewList(this.displayList = GLAllocation.func_74526_a(1), 4864);
            try {
                for (int i = 0; i < schem.size && i < 25000; ++i) {
                    final int posX = i % schem.schema.getWidth();
                    final int posZ = (i - posX) / schem.schema.getWidth() % schem.schema.getLength();
                    final int posY = ((i - posX) / schem.schema.getWidth() - posZ) / schem.schema.getLength();
                    IBlockState state = schem.schema.getBlockState(posX, posY, posZ);
                    if (state.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
                        final BlockPos pos = schem.rotatePos(posX, posY, posZ, tile.rotation);
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179123_a();
                        GlStateManager.func_179091_B();
                        GlStateManager.func_179109_b((float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)pos.func_177952_p());
                        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
                        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                        state = schem.rotationState(state, tile.rotation);
                        try {
                            dispatcher.func_175016_a(state, 1.0f);
                            if (GL11.glGetError() != 0) {
                                break;
                            }
                        }
                        catch (final Exception ex) {}
                        finally {
                            GlStateManager.func_179099_b();
                            GlStateManager.func_179101_C();
                            GlStateManager.func_179121_F();
                        }
                    }
                }
            }
            catch (final Exception e) {
                LogWriter.error("Error preview builder block", e);
            }
            finally {
                GL11.glEndList();
                if (GL11.glGetError() == 0) {
                    TileBuilder.Compiled = true;
                }
            }
        }
        RenderHelper.func_74518_a();
        GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
        GlStateManager.func_179121_F();
    }
    
    @SubscribeEvent
    public void post(final RenderLivingEvent.Post event) {
        final MarkData data = MarkData.get(event.getEntity());
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        for (final MarkData.Mark m : data.marks) {
            if (m.getType() != 0 && m.availability.isAvailable(player)) {
                MarkRenderer.render(event.getEntity(), event.getX(), event.getY(), event.getZ(), m);
                break;
            }
        }
    }
    
    public void drawSelectionBox(final BlockPos pos) {
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GlStateManager.func_179129_p();
        GlStateManager.func_179084_k();
        final AxisAlignedBB bb = new AxisAlignedBB(BlockPos.field_177992_a, pos);
        RenderGlobal.func_189697_a(bb, 1.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179145_e();
        GlStateManager.func_179089_o();
        GlStateManager.func_179084_k();
    }
}
