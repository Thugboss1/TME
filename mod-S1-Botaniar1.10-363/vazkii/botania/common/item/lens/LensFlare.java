// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.common.Botania;
import net.minecraft.item.EnumDyeColor;
import java.awt.Color;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.api.mana.IManaSpreader;
import net.minecraft.item.ItemStack;

public class LensFlare extends Lens
{
    @Override
    public boolean allowBurstShooting(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        return false;
    }
    
    @Override
    public void onControlledSpreaderTick(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        if (!redstone) {
            this.emitParticles(stack, spreader, redstone);
        }
    }
    
    @Override
    public void onControlledSpreaderPulse(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        this.emitParticles(stack, spreader, redstone);
    }
    
    private void emitParticles(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        final float rotationYaw = -(spreader.getRotationX() + 90.0f);
        final float rotationPitch = spreader.getRotationY();
        final float f = 0.3f;
        final float mx = (float)(MathHelper.func_76126_a(rotationYaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(rotationPitch / 180.0f * 3.1415927f) * f / 2.0);
        final float mz = (float)(-(MathHelper.func_76134_b(rotationYaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(rotationPitch / 180.0f * 3.1415927f) * f) / 2.0);
        final float my = (float)(MathHelper.func_76126_a(rotationPitch / 180.0f * 3.1415927f) * f / 2.0);
        final int storedColor = ItemLens.getStoredColor(stack);
        int hex = -1;
        final TileEntity tile = (TileEntity)spreader;
        if (storedColor == 16) {
            hex = Color.HSBtoRGB(tile.func_145831_w().func_82737_E() * 2L % 360L / 360.0f, 1.0f, 1.0f);
        }
        else if (storedColor >= 0) {
            hex = EnumDyeColor.func_176764_b(storedColor).field_193351_w;
        }
        final float r = ((hex & 0xFF0000) >> 16) / 255.0f;
        final float g = ((hex & 0xFF00) >> 8) / 255.0f;
        final float b = (hex & 0xFF) / 255.0f;
        Botania.proxy.wispFX(tile.func_174877_v().func_177958_n() + 0.5, tile.func_174877_v().func_177956_o() + 0.5, tile.func_174877_v().func_177952_p() + 0.5, r, g, b, 0.4f, mx, my, mz);
    }
}
