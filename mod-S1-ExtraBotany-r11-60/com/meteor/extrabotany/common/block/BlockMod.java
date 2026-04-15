// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.meteor.extrabotany.client.core.handler.ModelHandler;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.material.Material;
import com.meteor.extrabotany.client.render.IModelReg;
import net.minecraft.block.Block;

public class BlockMod extends Block implements IModelReg
{
    public BlockMod(final Material par2Material, final String name) {
        super(par2Material);
        this.func_149663_c(name);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        if (this.registerInCreative()) {
            this.func_149647_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        }
    }
    
    protected boolean registerInCreative() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        if (Item.func_150898_a((Block)this) != Items.field_190931_a) {
            ModelHandler.registerBlockToState(this, 0, this.func_176223_P());
        }
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, world, pos, id, param);
        final TileEntity tileentity = world.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
}
