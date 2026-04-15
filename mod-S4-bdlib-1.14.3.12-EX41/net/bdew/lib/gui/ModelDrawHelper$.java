// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraftforge.client.ForgeHooksClient;
import scala.Function1;
import net.minecraft.util.BlockRenderLayer;
import scala.Predef$;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import net.bdew.lib.Client$;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public final class ModelDrawHelper$
{
    public static final ModelDrawHelper$ MODULE$;
    
    static {
        new ModelDrawHelper$();
    }
    
    public void renderWorldBlockIntoGUI(final IBlockAccess world, final BlockPos pos, final EnumFacing face, final BaseRect<Object> rect) {
        final BlockRendererDispatcher dispatcher = Client$.MODULE$.minecraft().func_175602_ab();
        final TextureManager textures = Client$.MODULE$.textureManager();
        final IBlockState blockState = world.func_180495_p(pos);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        textures.func_110577_a(TextureMap.field_110575_b);
        textures.func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        GL11.glPushMatrix();
        GL11.glTranslatef(BoxesRunTime.unboxToFloat(rect.x1()) + BoxesRunTime.unboxToFloat(rect.w()) / 2, BoxesRunTime.unboxToFloat(rect.y1()) + BoxesRunTime.unboxToFloat(rect.h()) / 2, 100.0f);
        GL11.glScalef(BoxesRunTime.unboxToFloat(rect.w()), BoxesRunTime.unboxToFloat(rect.h()), 1.0f);
        GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
        if (EnumFacing.NORTH.equals(face)) {
            GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else if (EnumFacing.SOUTH.equals(face)) {
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
        else if (EnumFacing.WEST.equals(face)) {
            GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
            final BoxedUnit unit3 = BoxedUnit.UNIT;
        }
        else if (EnumFacing.EAST.equals(face)) {
            GL11.glRotatef(270.0f, 0.0f, 1.0f, 0.0f);
            final BoxedUnit unit4 = BoxedUnit.UNIT;
        }
        else if (EnumFacing.UP.equals(face)) {
            GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
            final BoxedUnit unit5 = BoxedUnit.UNIT;
        }
        else if (EnumFacing.DOWN.equals(face)) {
            GL11.glRotatef(270.0f, 1.0f, 0.0f, 0.0f);
            final BoxedUnit unit6 = BoxedUnit.UNIT;
        }
        else {
            final BoxedUnit unit7 = BoxedUnit.UNIT;
        }
        GL11.glTranslatef(-0.5f, -0.5f, -0.5f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
        final IBakedModel model = dispatcher.func_184389_a(blockState);
        final IBlockState fullState = blockState.func_177230_c().getExtendedState(blockState, world, pos);
        Predef$.MODULE$.refArrayOps((Object[])BlockRenderLayer.values()).withFilter((Function1)new ModelDrawHelper$$anonfun$renderWorldBlockIntoGUI.ModelDrawHelper$$anonfun$renderWorldBlockIntoGUI$1(blockState)).foreach((Function1)new ModelDrawHelper$$anonfun$renderWorldBlockIntoGUI.ModelDrawHelper$$anonfun$renderWorldBlockIntoGUI$2(world, pos, buffer, model, fullState));
        ForgeHooksClient.setRenderLayer(BlockRenderLayer.SOLID);
        tessellator.func_78381_a();
        textures.func_110581_b(TextureMap.field_110575_b).func_174935_a();
        GL11.glPopMatrix();
    }
    
    private ModelDrawHelper$() {
        MODULE$ = this;
    }
}
