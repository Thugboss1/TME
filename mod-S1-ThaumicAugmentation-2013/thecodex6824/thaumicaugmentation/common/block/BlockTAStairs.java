// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import net.minecraft.block.BlockStairs;

public class BlockTAStairs extends BlockStairs implements IModelProvider<Block>, IItemBlockProvider
{
    public BlockTAStairs(final IBlockState modelState) {
        super(modelState);
        this.func_149713_g(0);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
    }
}
