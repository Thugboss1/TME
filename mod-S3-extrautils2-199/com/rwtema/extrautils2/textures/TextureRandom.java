// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Random;

public class TextureRandom extends TextureLocation
{
    public TextureRandom(final String texture) {
        super(texture);
    }
    
    @Override
    protected void assignBaseTextures() {
        final Random random = new Random(12234L);
        for (int i = 0; i < 6; ++i) {
            final int j = random.nextInt(this.textures.length);
            this.baseTexture[i] = this.textures[j % this.textures.length];
        }
    }
    
    @Override
    protected int getRandomIndex(final IBlockAccess world, final BlockPos blockPos, final EnumFacing side) {
        final long random = MathHelper.func_180187_c(blockPos.func_177958_n() + side.ordinal() * 12234533, blockPos.func_177956_o(), blockPos.func_177952_p());
        int a = (int)(random ^ random >> 32);
        a = Math.abs(a);
        return a;
    }
}
