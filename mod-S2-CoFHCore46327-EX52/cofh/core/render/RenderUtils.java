// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.OpenGlHelper;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

public class RenderUtils
{
    public static float[][] angleBaseYNeg;
    public static float[][] angleBaseYPos;
    public static float[][] angleBaseXPos;
    public static final float factor = 0.0625f;
    public static final int[] facingAngle;
    
    public static void renderItemOnBlockSide(final TileEntity tile, final ItemStack stack, final int side, final double x, final double y, final double z) {
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        switch (side) {
            case 0: {}
            case 2: {
                GlStateManager.func_179137_b(x + 0.75, y + 0.84375, z + 0.283203125);
                break;
            }
            case 3: {
                GlStateManager.func_179137_b(x + 0.25, y + 0.84375, z + 1.0 - 0.283203125);
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case 4: {
                GlStateManager.func_179137_b(x + 0.283203125, y + 0.84375, z + 0.25);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case 5: {
                GlStateManager.func_179137_b(x + 1.0 - 0.283203125, y + 0.84375, z + 0.75);
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
        GlStateManager.func_179139_a(0.03125, 0.03125, -0.001953125);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        setupLight(tile, EnumFacing.field_82609_l[side]);
        RenderHelper.renderItem().func_180450_b(stack, 0, 0);
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179121_F();
        net.minecraft.client.renderer.RenderHelper.func_74519_b();
    }
    
    public static void setupLight(final TileEntity tile, final EnumFacing side) {
        if (tile == null) {
            return;
        }
        final BlockPos pos = tile.func_174877_v().func_177972_a(side);
        final World world = tile.func_145831_w();
        if (world.func_180495_p(pos).func_185914_p()) {
            return;
        }
        final int br = world.func_175626_b(pos, 4);
        final int brX = br & 0xFFFF;
        final int brY = br >>> 16;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)brX, (float)brY);
    }
    
    static {
        RenderUtils.angleBaseYNeg = new float[6][3];
        RenderUtils.angleBaseYPos = new float[6][3];
        RenderUtils.angleBaseXPos = new float[6][3];
        facingAngle = new int[] { 0, 0, 180, 0, 90, -90 };
        final float pi = 3.1415927f;
        RenderUtils.angleBaseYNeg[0][2] = pi;
        RenderUtils.angleBaseYNeg[2][0] = -pi / 2.0f;
        RenderUtils.angleBaseYNeg[3][0] = pi / 2.0f;
        RenderUtils.angleBaseYNeg[4][2] = pi / 2.0f;
        RenderUtils.angleBaseYNeg[5][2] = -pi / 2.0f;
        RenderUtils.angleBaseYPos[1][2] = pi;
        RenderUtils.angleBaseYPos[2][0] = pi / 2.0f;
        RenderUtils.angleBaseYPos[3][0] = -pi / 2.0f;
        RenderUtils.angleBaseYPos[4][2] = -pi / 2.0f;
        RenderUtils.angleBaseYPos[5][2] = pi / 2.0f;
        RenderUtils.angleBaseXPos[0][0] = -pi / 2.0f;
        RenderUtils.angleBaseXPos[1][0] = pi / 2.0f;
        RenderUtils.angleBaseXPos[2][1] = pi;
        RenderUtils.angleBaseXPos[4][1] = -pi / 2.0f;
        RenderUtils.angleBaseXPos[5][1] = pi / 2.0f;
    }
}
