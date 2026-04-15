// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.tiles;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.VampirismBlockContainer;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;

@SideOnly(Side.CLIENT)
abstract class VampirismTESR<T extends TileEntity> extends TileEntitySpecialRenderer<T>
{
    protected void adjustRotatePivotViaState(@Nullable final TileEntity tile) {
        if (tile == null) {
            return;
        }
        EnumFacing dir = EnumFacing.NORTH;
        if (tile.func_145831_w() != null) {
            dir = (EnumFacing)tile.func_145831_w().func_180495_p(tile.func_174877_v()).func_177229_b((IProperty)VampirismBlockContainer.FACING);
        }
        GlStateManager.func_179114_b((float)((dir.func_176736_b() - 2) * -90), 0.0f, 1.0f, 0.0f);
    }
}
