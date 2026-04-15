// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.plants;

import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import net.minecraft.item.Item;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.state.IBlockState;

public class BlockVishroomCrop extends AbstractBlockMysticCrop
{
    public BlockVishroomCrop() {
        super("vishroom_crop");
    }
    
    @Override
    protected IBlockState getMatureBlockState() {
        return BlocksTC.vishroom.func_176223_P();
    }
    
    protected Item func_149866_i() {
        return ItemsTW.VISHROOM_SPORE;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Cave;
    }
}
