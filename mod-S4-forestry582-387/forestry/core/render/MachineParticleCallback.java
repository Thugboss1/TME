// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import forestry.core.blocks.IMachineProperties;
import net.minecraft.client.Minecraft;
import forestry.core.blocks.IMachinePropertiesTesr;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleDigging;
import forestry.core.blocks.BlockBase;
import net.minecraft.util.IStringSerializable;
import forestry.core.blocks.IBlockType;

public class MachineParticleCallback<P extends Enum<P> & IBlockType & IStringSerializable> extends ParticleHelper.DefaultCallback<BlockBase>
{
    private final P blockType;
    
    public MachineParticleCallback(final BlockBase block, final P blockType) {
        super(block);
        this.blockType = blockType;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected void setTexture(final ParticleDigging fx, final World world, final BlockPos pos, final IBlockState state) {
        final IMachineProperties<?> machineProperties = this.blockType.getMachineProperties();
        if (machineProperties instanceof IMachinePropertiesTesr) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            final TextureMap textureMapBlocks = minecraft.func_147117_R();
            final IMachinePropertiesTesr machinePropertiesTesr = (IMachinePropertiesTesr)machineProperties;
            final String particleTextureLocation = machinePropertiesTesr.getParticleTextureLocation();
            final TextureAtlasSprite particleTexture = textureMapBlocks.func_110572_b(particleTextureLocation);
            fx.func_187117_a(particleTexture);
        }
    }
}
