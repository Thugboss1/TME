// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.tiles;

import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.world.IBlockAccess;
import de.teamlapen.vampirism.blocks.BlockCoffin;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.client.model.ModelCoffin;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.tileentity.TileCoffin;

@SideOnly(Side.CLIENT)
public class CoffinTESR extends VampirismTESR<TileCoffin>
{
    public static final String[] colors;
    private final int maxLidPos = 61;
    private final ModelCoffin model;
    private final ResourceLocation[] textures;
    
    public CoffinTESR() {
        this.textures = new ResourceLocation[16];
        this.model = new ModelCoffin();
        for (int i = 0; i < CoffinTESR.colors.length; ++i) {
            this.textures[i] = new ResourceLocation("vampirism", "textures/blocks/coffin/coffin_" + CoffinTESR.colors[i] + ".png");
        }
    }
    
    public void render(final TileCoffin te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final TileCoffin tile = te;
        if (!this.isHeadSafe(te.func_145831_w(), te.func_174877_v())) {
            return;
        }
        final boolean occupied = BlockCoffin.isOccupied((IBlockAccess)te.func_145831_w(), te.func_174877_v());
        if (!occupied && tile.lidPos > 0) {
            final TileCoffin tileCoffin = tile;
            --tileCoffin.lidPos;
        }
        else if (occupied && tile.lidPos < 61) {
            final TileCoffin tileCoffin2 = tile;
            ++tileCoffin2.lidPos;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        final int color = Math.min(tile.color, 15);
        this.func_147499_a(this.textures[color]);
        GlStateManager.func_179094_E();
        this.adjustRotatePivotViaState(te);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        this.model.rotateLid(this.calcLidAngle(tile.lidPos));
        this.model.func_78088_a(null, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
    
    private float calcLidAngle(final int pos) {
        if (pos == 61) {
            return 0.0f;
        }
        if (pos == 0) {
            return 2.3561945f;
        }
        return (float)(-Math.pow(1.02, pos) + 1.0 + 2.356194490192345);
    }
    
    private boolean isHeadSafe(final World world, final BlockPos pos) {
        try {
            return BlockCoffin.isHead((IBlockAccess)world, pos);
        }
        catch (final IllegalArgumentException e) {
            VampirismMod.log.e("CoffinTESR", "Failed to check coffin head at %s caused by wrong blockstate. Block at that pos: %s", pos, world.func_180495_p(pos));
        }
        catch (final Exception e2) {
            VampirismMod.log.e("CoffinTESR", e2, "Failed to check coffin head at %s.", pos);
        }
        return false;
    }
    
    static {
        colors = new String[] { "black", "red", "green", "brown", "blue", "purple", "cyan", "silver", "gray", "pink", "lime", "yellow", "lightBlue", "magenta", "orange", "white" };
    }
}
