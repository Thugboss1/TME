// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.client.renderer;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import thelm.packagedauto.client.RenderTimer;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import thelm.packageddraconic.tile.TileMarkedInjector;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RendererMarkedInjector extends TileEntitySpecialRenderer<TileMarkedInjector>
{
    public void render(final TileMarkedInjector te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final IFusionCraftingInventory inv = te.getCraftingInventory();
        if (inv != null && inv.getCraftingStage() > 1000) {
            return;
        }
        final ItemStack stack = te.getStackInPedestal();
        if (!te.getStackInPedestal().func_190926_b()) {
            GlStateManager.func_179094_E();
            final EnumFacing facing = te.getDirection();
            GlStateManager.func_179137_b(x + 0.5 + facing.func_82601_c() * 0.45, y + 0.5 + facing.func_96559_d() * 0.45, z + 0.5 + facing.func_82599_e() * 0.45);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            if (facing.func_176740_k() == EnumFacing.Axis.Y && facing == EnumFacing.DOWN) {
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            }
            else {
                GlStateManager.func_179114_b(90.0f, (float)facing.func_82599_e(), 0.0f, (float)(-facing.func_82601_c()));
            }
            GlStateManager.func_179114_b((RenderTimer.INSTANCE.getTicks() + partialTicks) * 0.8f, 0.0f, -1.0f, 0.0f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
            GlStateManager.func_179121_F();
        }
    }
}
