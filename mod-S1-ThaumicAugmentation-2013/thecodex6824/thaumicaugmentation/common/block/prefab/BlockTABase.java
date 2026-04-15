// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block.prefab;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import net.minecraft.block.Block;

public class BlockTABase extends Block implements IModelProvider<Block>
{
    public BlockTABase(final Material material) {
        super(material);
    }
    
    public BlockTABase(final Material material, final MapColor color) {
        super(material, color);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        if (this instanceof IItemBlockProvider) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
        }
    }
}
