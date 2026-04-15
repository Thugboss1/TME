// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.particle;

import net.minecraft.item.Item;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleBreaking;

@SideOnly(Side.CLIENT)
public class EntitySlimeFx extends ParticleBreaking
{
    public EntitySlimeFx(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final Item item, final int meta) {
        super(worldIn, posXIn, posYIn, posZIn, item, meta);
    }
    
    public EntitySlimeFx(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final Item item, final int meta) {
        super(worldIn, posXIn, posYIn, posZIn, xSpeedIn, ySpeedIn, zSpeedIn, item, meta);
    }
}
