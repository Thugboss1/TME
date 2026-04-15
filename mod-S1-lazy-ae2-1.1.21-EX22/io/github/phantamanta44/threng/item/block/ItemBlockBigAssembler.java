// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.item.block;

import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.block.L9BlockStated;
import io.github.phantamanta44.threng.block.BlockBigAssembler;
import io.github.phantamanta44.libnine.client.model.ParameterizedItemModel;
import io.github.phantamanta44.libnine.item.L9ItemBlockStated;

public class ItemBlockBigAssembler extends L9ItemBlockStated implements ParameterizedItemModel.IParamaterized
{
    public ItemBlockBigAssembler(final BlockBigAssembler block) {
        super((L9BlockStated)block);
    }
    
    public void getModelMutations(final ItemStack stack, final ParameterizedItemModel.Mutation m) {
        m.mutate("type", BlockBigAssembler.Type.getForMeta(stack.func_77960_j()).func_176610_l());
    }
}
