// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import codechicken.lib.vec.Vector3;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.EnumFacing;
import com.google.common.base.Joiner;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.utils.LogHelper;
import codechicken.lib.raytracer.IndexedCuboid6;
import net.minecraft.item.ItemStack;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePlacedItem;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTilePlacedItem extends TESRBase<TilePlacedItem>
{
    public void render(final TilePlacedItem te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        final ItemStack[] stacks = { te.inventory.func_70301_a(0), te.inventory.func_70301_a(1), te.inventory.func_70301_a(2), te.inventory.func_70301_a(3) };
        int index = 0;
        final List<IndexedCuboid6> cuboids = te.getCachedRenderCuboids();
        for (final IndexedCuboid6 cuboid : cuboids) {
            if (index == 4) {
                LogHelper.bigError("Detected illegal render state for placed item at " + te.func_174877_v() + " Index: " + index, new Object[0]);
                LogHelper.error((Object)("Tile NBT Dump: " + te.func_189515_b(new NBTTagCompound())));
                LogHelper.error((Object)("Cuboid List: " + cuboids.size() + " " + Joiner.on(", ").join((Iterable)cuboids)));
                LogHelper.error((Object)("Thread: " + Thread.currentThread().getName()));
                index = 3;
            }
            final ItemStack stack = stacks[(int)cuboid.data - 1];
            if (!stack.func_190926_b()) {
                GlStateManager.func_179094_E();
                final Vector3 center = cuboid.center();
                GlStateManager.func_179137_b(center.x - 0.5, center.y - 0.5, center.z - 0.5);
                if (te.facing.func_176740_k() == EnumFacing.Axis.Y) {
                    GlStateManager.func_179114_b(90.0f, (float)te.facing.func_96559_d(), 0.0f, 0.0f);
                }
                else if (te.facing.func_176740_k() == EnumFacing.Axis.X) {
                    GlStateManager.func_179114_b(90.0f, 0.0f, (float)(-te.facing.func_82601_c()), 0.0f);
                }
                else if (te.facing == EnumFacing.SOUTH) {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                }
                GlStateManager.func_179114_b(te.rotation[index].value * 22.5f, 0.0f, 0.0f, -1.0f);
                if ((stack.func_77973_b().func_77616_k(stack) || (te.altRenderMode.value && !(stack.func_77973_b() instanceof ItemBlock))) && cuboids.size() == 1) {
                    GlStateManager.func_179152_a(0.8f, 0.8f, 0.8f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
                }
                else if (stack.func_77973_b() instanceof ItemBlock) {
                    final float f = 0.72f;
                    GlStateManager.func_179152_a(f, f, f);
                    if (te.altRenderMode.value) {
                        GlStateManager.func_179137_b(0.0, 0.0, -0.2);
                    }
                    else {
                        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                    }
                    Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
                }
                else {
                    GlStateManager.func_179152_a(0.45f, 0.45f, 0.45f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
                }
                GlStateManager.func_179121_F();
            }
            ++index;
        }
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
}
