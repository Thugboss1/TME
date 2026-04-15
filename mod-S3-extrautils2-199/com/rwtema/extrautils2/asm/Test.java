// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.asm;

import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.utils.client.GLState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class Test extends Chunk
{
    private World worldObj;
    
    public Test(final World worldIn, final int x, final int z) {
        super(worldIn, x, z);
    }
    
    public int func_177443_a(final BlockPos pos, final int amount) {
        return Lighting.getCombinedLight(this.worldObj, pos, this.getLightSubtractedPassThru(pos, amount));
    }
    
    public int getLightSubtractedPassThru(final BlockPos pos, final int amount) {
        return 0;
    }
    
    public void run() {
        GLState.resetStateQuads();
    }
    
    public void test() {
        final ItemStack stack = new ItemStack(Items.field_151095_cc);
        StackHelper.increase(stack);
    }
}
