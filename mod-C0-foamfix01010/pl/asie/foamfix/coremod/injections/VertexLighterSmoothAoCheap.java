// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections;

import pl.asie.foamfix.coremod.injections.client.IFoamFixPatchedBlockInfo;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraftforge.client.model.pipeline.VertexLighterSmoothAo;

public class VertexLighterSmoothAoCheap extends VertexLighterSmoothAo
{
    public VertexLighterSmoothAoCheap(final BlockColors colors) {
        super(colors);
    }
    
    protected void updateLightmap(final float[] normal, final float[] lightmap, final float x, final float y, final float z) {
        final float e1 = 0.99f;
        final float e2 = 0.95f;
        final boolean full = this.blockInfo.isFullCube();
        EnumFacing side = null;
        if ((full || y < -0.99f) && normal[1] < -0.95f) {
            side = EnumFacing.DOWN;
        }
        else if ((full || y > 0.99f) && normal[1] > 0.95f) {
            side = EnumFacing.UP;
        }
        else if ((full || z < -0.99f) && normal[2] < -0.95f) {
            side = EnumFacing.NORTH;
        }
        else if ((full || z > 0.99f) && normal[2] > 0.95f) {
            side = EnumFacing.SOUTH;
        }
        else if ((full || x < -0.99f) && normal[0] < -0.95f) {
            side = EnumFacing.WEST;
        }
        else if ((full || x > 0.99f) && normal[0] > 0.95f) {
            side = EnumFacing.EAST;
        }
        final int i = (side == null) ? 0 : (side.ordinal() + 1);
        final int brightness = this.blockInfo.getPackedLight()[i];
        lightmap[0] = (brightness >> 4 & 0xF) * 32.0f / 65535.0f;
        lightmap[1] = (brightness >> 20 & 0xF) * 32.0f / 65535.0f;
    }
    
    public void updateBlockInfo() {
        this.blockInfo.updateShift();
        this.blockInfo.updateFlatLighting();
        ((IFoamFixPatchedBlockInfo)this.blockInfo).updateAO();
    }
}
