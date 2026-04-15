// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

public class IFWorldRenderLastEvent
{
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onRender(final RenderGameOverlayEvent.Post event) {
        final EntityPlayerSP playerIn = Minecraft.func_71410_x().field_71439_g;
        if (!playerIn.func_184614_ca().func_77973_b().equals(ItemRegistry.bookManualItem) || Minecraft.func_71410_x().field_71462_r != null) {
            return;
        }
        final float f = playerIn.field_70125_A;
        final float f2 = playerIn.field_70177_z;
        final double d0 = playerIn.field_70165_t;
        final double d2 = playerIn.field_70163_u + playerIn.func_70047_e();
        final double d3 = playerIn.field_70161_v;
        final Vec3d vec3d = new Vec3d(d0, d2, d3);
        final float f3 = MathHelper.func_76134_b(-f2 * 0.017453292f - 3.1415927f);
        final float f4 = MathHelper.func_76126_a(-f2 * 0.017453292f - 3.1415927f);
        final float f5 = -MathHelper.func_76134_b(-f * 0.017453292f);
        final float f6 = MathHelper.func_76126_a(-f * 0.017453292f);
        final float f7 = f4 * f5;
        final float f8 = f3 * f5;
        final double d4 = 5.0;
        final Vec3d vec3d2 = vec3d.func_72441_c(f7 * d4, f6 * d4, f8 * d4);
        final RayTraceResult result = Minecraft.func_71410_x().field_71441_e.func_147447_a(vec3d, vec3d2, false, true, false);
        if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = result.func_178782_a();
            if (Minecraft.func_71410_x().field_71441_e.func_180495_p(pos).func_177230_c().getRegistryName().func_110624_b().equals("industrialforegoing")) {
                Minecraft.func_71410_x().field_71466_p.func_175065_a(TextFormatting.GOLD + "SNEAK" + TextFormatting.WHITE + "+" + TextFormatting.GOLD + "Right Click", (float)(event.getResolution().func_78326_a() / 2 + 10), (float)(event.getResolution().func_78328_b() / 2 - 5), 16777215, true);
                Minecraft.func_71410_x().field_71466_p.func_175065_a(TextFormatting.YELLOW + "Open Block Description", (float)(event.getResolution().func_78326_a() / 2 + 10), (float)(event.getResolution().func_78328_b() / 2 - 5 + Minecraft.func_71410_x().field_71466_p.field_78288_b + 2), 16777215, true);
            }
        }
    }
}
