// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.inconnect;

import com.zeitheron.hammercore.utils.PositionedStateImplementation;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.world.IBlockAccess;
import java.util.function.BiFunction;

public class InConnectAPI
{
    public static final BiFunction<IBlockAccess, Pair<BlockPos, IBlockState>, IBlockState> extendedState;
    
    public static IBlockState makeExtendedPositionedState(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return InConnectAPI.extendedState.apply(world, (Pair<BlockPos, IBlockState>)Pair.of((Object)pos, (Object)state));
    }
    
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSpritePartial partial(final TextureAtlasSprite sprite, final float subX, final float subY, final float subWidth, final float subHeight) {
        final TextureAtlasSpritePartial partial = new TextureAtlasSpritePartial(sprite.func_94215_i(), subX, subY, subWidth, subHeight);
        partial.func_94217_a(sprite);
        return partial;
    }
    
    static {
        extendedState = ((world, p) -> {
            final BlockPos pos = (BlockPos)p.getKey();
            final IBlockState state = (IBlockState)p.getValue();
            if (state instanceof BlockStateContainer.StateImplementation) {
                return (IBlockState)PositionedStateImplementation.convert((BlockStateContainer.StateImplementation)state).withPos(pos, world);
            }
            else {
                return (IBlockState)p.getValue();
            }
        });
    }
    
    @SideOnly(Side.CLIENT)
    public static class TextureAtlasSpritePartial extends TextureAtlasSprite implements IPartialSprite
    {
        float sx;
        float sy;
        float sw;
        float sh;
        
        public TextureAtlasSpritePartial(final String spriteName, final float subX, final float subY, final float subWidth, final float subHeight) {
            super(spriteName);
            this.sx = subX;
            this.sy = subY;
            this.sw = subWidth;
            this.sh = subHeight;
        }
        
        public float func_94209_e() {
            final float d = super.func_94212_f() - super.func_94209_e();
            return super.func_94209_e() + d * this.sx;
        }
        
        public float func_94206_g() {
            final float d = super.func_94210_h() - super.func_94206_g();
            return super.func_94206_g() + d * this.sy;
        }
        
        public float func_94212_f() {
            final float d = super.func_94212_f() - super.func_94209_e();
            return this.func_94209_e() + d * this.sw;
        }
        
        public float func_94210_h() {
            final float d = super.func_94210_h() - super.func_94206_g();
            return this.func_94206_g() + d * this.sh;
        }
        
        public float func_94214_a(final double u) {
            final float f = this.func_94212_f() - this.func_94209_e();
            return this.func_94209_e() + f * (float)u / 16.0f;
        }
        
        public float func_94207_b(final double v) {
            final float f = this.func_94210_h() - this.func_94206_g();
            return this.func_94206_g() + f * (float)v / 16.0f;
        }
    }
    
    public interface IPartialSprite
    {
    }
}
