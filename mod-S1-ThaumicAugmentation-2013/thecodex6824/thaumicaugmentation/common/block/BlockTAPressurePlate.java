// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import net.minecraft.block.BlockPressurePlate;

public class BlockTAPressurePlate extends BlockPressurePlate implements IModelProvider<Block>, IItemBlockProvider
{
    public BlockTAPressurePlate(final Material material, final BlockPressurePlate.Sensitivity sensitivity, final SoundType sound) {
        super(material, sensitivity);
        this.func_149672_a(sound);
    }
    
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
    }
}
