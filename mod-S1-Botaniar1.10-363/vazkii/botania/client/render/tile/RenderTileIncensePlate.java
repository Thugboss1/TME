// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import com.google.common.collect.ImmutableMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import vazkii.botania.common.block.tile.TileIncensePlate;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileIncensePlate extends TileEntitySpecialRenderer<TileIncensePlate>
{
    private static final Map<EnumFacing, Integer> ROTATIONS;
    
    public void render(@Nonnull final TileIncensePlate plate, final double d0, final double d1, final double d2, final float ticks, final int digProgress, final float unused) {
        if (!plate.func_145831_w().func_175668_a(plate.func_174877_v(), false) || plate.func_145831_w().func_180495_p(plate.func_174877_v()).func_177230_c() != ModBlocks.incensePlate) {
            return;
        }
        final ItemStack stack = plate.getItemHandler().getStackInSlot(0);
        if (stack.func_190926_b()) {
            return;
        }
        final EnumFacing facing = (EnumFacing)plate.func_145831_w().func_180495_p(plate.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.CARDINALS);
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179114_b((float)RenderTileIncensePlate.ROTATIONS.get(facing), 0.0f, 1.0f, 0.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final float s = 0.6f;
        GlStateManager.func_179109_b(-0.11f, -1.35f, 0.0f);
        GlStateManager.func_179152_a(s, s, s);
        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
    
    static {
        ROTATIONS = (Map)ImmutableMap.of((Object)EnumFacing.NORTH, (Object)180, (Object)EnumFacing.SOUTH, (Object)0, (Object)EnumFacing.WEST, (Object)270, (Object)EnumFacing.EAST, (Object)90);
    }
}
