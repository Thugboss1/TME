// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.compat.visuals;

import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Random;
import net.minecraft.inventory.IInventory;
import com.zeitheron.hammercore.utils.ItemStackUtil;
import net.minecraft.entity.Entity;
import com.zeitheron.visuals.client.tesr.TESRChestModified;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec2f;
import com.zeitheron.visuals.client.tex.TextureTransformer;
import com.zeitheron.thaumicadditions.client.render.entity.RenderEntityChester;
import com.zeitheron.thaumicadditions.TAReconstructed;
import com.zeitheron.hammercore.mod.ModuleLoader;
import com.zeitheron.thaumicadditions.compat.ITARC;

@ModuleLoader(requiredModid = "visuals")
public class TARCVisuals implements ITARC
{
    @Override
    public void init() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initClient() {
        TAReconstructed.LOG.info("Client compat with Visuals enabled!");
        TextureTransformer.transform(RenderEntityChester.CHESTER_TEXTURE, TextureTransformer.CHEST_SINGLE_SAW);
        RenderEntityChester.visualsEnabled = true;
        RenderEntityChester.visualsRenderer = ((chester, transform) -> {
            final float pt = ((Vec2f)transform.get2()).field_189983_j;
            final float f = chester.getCurrentLidRotation(pt);
            final double x = ((Vec3d)transform.get1()).field_72450_a;
            final double y = ((Vec3d)transform.get1()).field_72448_b;
            final double z = ((Vec3d)transform.get1()).field_72449_c;
            if (f > 0.0f) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(x - 0.875, y, z + 0.875);
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
                GlStateManager.func_179137_b(0.875, 0.5, 0.875);
                GlStateManager.func_179114_b(chester.field_70177_z, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179137_b(-0.4375, -0.5005, -0.4375);
                UtilsFX.bindTexture(RenderEntityChester.CHESTER_TEXTURE);
                TESRChestModified.CHEST_INSIDE.func_78088_a((Entity)null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GlStateManager.func_179141_d();
                GlStateManager.func_179147_l();
                GlStateManager.func_179121_F();
                final NonNullList list = ItemStackUtil.getTopItems((IInventory)chester.inventory, 8);
                if (list != null) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(x - 0.875, y, z + 0.875);
                    GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179109_b(0.875f, 0.5f, 0.875f);
                    GlStateManager.func_179114_b(chester.field_70177_z, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(-0.40625f, -0.46f, 0.5f);
                    GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179089_o();
                    final Random random = new Random();
                    random.setSeed(254L);
                    int shift = 0;
                    float blockScale = 0.6f;
                    final float distMult = 0.9f;
                    final float timeD = (float)(360.0 * (System.currentTimeMillis() & 0x3FFFL) / 16383.0) - pt;
                    if (((ItemStack)list.get(1)).func_190926_b()) {
                        shift = 8;
                        blockScale = 0.85f;
                    }
                    TESRChestModified.customitem.func_70029_a(chester.field_70170_p);
                    TESRChestModified.customitem.field_70290_d = 0.0f;
                    for (final ItemStack item : list) {
                        if (shift <= TESRChestModified.shifts.length) {
                            if (shift > 8) {
                                break;
                            }
                            else if (item.func_190926_b()) {
                                ++shift;
                            }
                            else {
                                final float shiftX = TESRChestModified.shifts[shift][0] * distMult;
                                final float shiftY = TESRChestModified.shifts[shift][1] * distMult;
                                final float shiftZ = TESRChestModified.shifts[shift][2] * distMult;
                                ++shift;
                                GlStateManager.func_179094_E();
                                GlStateManager.func_179109_b(shiftX, shiftY, shiftZ);
                                GlStateManager.func_179114_b(timeD, 0.0f, 1.0f, 0.0f);
                                GlStateManager.func_179152_a(blockScale, blockScale, blockScale);
                                TESRChestModified.customitem.func_92058_a(item);
                                TESRChestModified.getRenderEntityItem().func_76986_a(TESRChestModified.customitem, 0.0, 0.0, 0.0, 0.0f, 0.0f);
                                GlStateManager.func_179121_F();
                            }
                        }
                        else {
                            break;
                        }
                    }
                    GlStateManager.func_179121_F();
                }
            }
        });
    }
}
