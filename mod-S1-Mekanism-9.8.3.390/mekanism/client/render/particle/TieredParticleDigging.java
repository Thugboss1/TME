// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.particle;

import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import mekanism.api.EnumColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleDigging;

@SideOnly(Side.CLIENT)
public class TieredParticleDigging extends ParticleDigging
{
    @Nullable
    private final EnumColor color;
    
    public TieredParticleDigging(final World world, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final IBlockState state, @Nullable final EnumColor color) {
        super(world, xCoord, yCoord, zCoord, xSpeed, ySpeed, zSpeed, state);
        this.color = color;
    }
    
    protected void func_187154_b(@Nullable final BlockPos pos) {
        if (this.color == null) {
            return;
        }
        this.field_70552_h *= this.color.getColor(0);
        this.field_70553_i *= this.color.getColor(1);
        this.field_70551_j *= this.color.getColor(2);
    }
}
