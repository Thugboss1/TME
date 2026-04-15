// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.TileVoidRechargePedestal;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderVoidRechargePedestal extends TileEntitySpecialRenderer<TileVoidRechargePedestal>
{
    public void render(final TileVoidRechargePedestal te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        final IItemHandler inv = te.getCapability((net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
        if (inv != null) {
            final ItemStack stack = inv.getStackInSlot(0);
            if (!stack.func_190926_b()) {
                Entity rv = Minecraft.func_71410_x().func_175606_aa();
                if (rv == null) {
                    rv = (Entity)Minecraft.func_71410_x().field_71439_g;
                }
                RenderHelper.func_74519_b();
                GlStateManager.func_179094_E();
                GlStateManager.func_179145_e();
                GlStateManager.func_179137_b(x + 0.5, y + 0.95, z + 0.5);
                GlStateManager.func_179152_a(1.25f, 1.25f, 1.25f);
                GlStateManager.func_179114_b((rv.field_70173_aa + partialTicks) % 360.0f, 0.0f, 1.0f, 0.0f);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
                GlStateManager.func_179121_F();
            }
        }
    }
}
