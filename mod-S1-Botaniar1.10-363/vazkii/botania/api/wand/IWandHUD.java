// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.wand;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;

public interface IWandHUD
{
    @SideOnly(Side.CLIENT)
    void renderHUD(final Minecraft p0, final ScaledResolution p1, final World p2, final BlockPos p3);
}
