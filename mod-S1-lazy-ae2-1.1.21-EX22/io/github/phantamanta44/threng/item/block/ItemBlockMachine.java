// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.item.block;

import io.github.phantamanta44.threng.block.BlockMachine;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.block.L9BlockStated;
import io.github.phantamanta44.libnine.client.model.ParameterizedItemModel;
import io.github.phantamanta44.libnine.item.L9ItemBlockStated;

public class ItemBlockMachine extends L9ItemBlockStated implements ParameterizedItemModel.IParamaterized
{
    public ItemBlockMachine(final L9BlockStated block) {
        super(block);
    }
    
    public void getModelMutations(final ItemStack stack, final ParameterizedItemModel.Mutation m) {
        m.mutate("type", BlockMachine.Type.values()[stack.func_77960_j()].func_176610_l());
    }
}
