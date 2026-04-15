// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.client.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import vazkii.botania.client.model.ModelSpinningCubes;
import com.zeitheron.hammercore.annotations.AtTESR;
import tk.zeitheron.botanicadds.blocks.tiles.TileElvenAltar;
import com.zeitheron.hammercore.client.render.tesr.TESR;

@AtTESR(TileElvenAltar.class)
public class TESRElvenAltar extends TESR<TileElvenAltar>
{
    final ModelSpinningCubes cubes;
    
    public TESRElvenAltar() {
        this.cubes = new ModelSpinningCubes();
    }
    
    public void renderTileEntityAt(@Nonnull final TileElvenAltar altar, final double x, final double y, final double z, final float partticks, final ResourceLocation destroyStage, final float unused) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(x, y, z);
        int items = 0;
        for (int i = 0; i < altar.getSizeInventory() && !altar.getItemHandler().getStackInSlot(i).func_190926_b(); ++i) {
            ++items;
        }
        final float[] angles = new float[altar.getSizeInventory()];
        final float anglePer = 360.0f / items;
        float totalAngle = 0.0f;
        for (int j = 0; j < angles.length; ++j) {
            totalAngle = (angles[j] = totalAngle + anglePer);
        }
        final double time = ClientTickHandler.ticksInGame + partticks;
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        for (int k = 0; k < altar.getSizeInventory(); ++k) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.5f, 1.25f, 0.5f);
            GlStateManager.func_179114_b(angles[k] + (float)time, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(1.125f, 0.0f, 0.25f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(0.0, 0.075 * Math.sin((time + k * 10) / 5.0), 0.0);
            final ItemStack stack = altar.getItemHandler().getStackInSlot(k);
            final Minecraft mc = Minecraft.func_71410_x();
            if (!stack.func_190926_b()) {
                mc.func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
            }
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.5f, 1.8f, 0.5f);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 1.0f);
        final int repeat = 15;
        this.cubes.renderSpinningCubes(2, repeat, repeat);
        GlStateManager.func_179121_F();
        GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        final float scale = (altar.getTargetMana() == 0) ? 0.0f : (altar.getCurrentMana() / (float)altar.getTargetMana() / 75.0f);
        if (scale != 0.0f) {
            final int seed = altar.func_174877_v().func_177958_n() ^ altar.func_174877_v().func_177956_o() ^ altar.func_174877_v().func_177952_p();
            GlStateManager.func_179109_b(0.5f, 0.7f, 0.5f);
            RenderHelper.renderStar(58583, scale, scale, scale, (long)seed);
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179121_F();
    }
}
