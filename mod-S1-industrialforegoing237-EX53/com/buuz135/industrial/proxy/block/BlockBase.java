// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block;

import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import com.buuz135.industrial.utils.RayTraceUtils;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.material.Material;
import java.util.List;
import net.minecraft.block.Block;

public class BlockBase extends Block
{
    public static final List<BlockBase> BLOCKS;
    
    public BlockBase(final String name) {
        super(Material.field_151576_e);
        this.setRegistryName(new ResourceLocation("industrialforegoing", name));
        this.func_149663_c("industrialforegoing." + name);
        BlockBase.BLOCKS.add(this);
    }
    
    public void registerBlock(final IForgeRegistry<Block> blocks) {
        blocks.register((IForgeRegistryEntry)this);
    }
    
    public void registerItem(final IForgeRegistry<Item> items) {
        items.register(new ItemBlock((Block)this).setRegistryName(this.getRegistryName()));
    }
    
    public void registerRender() {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public void createRecipe() {
    }
    
    @Nullable
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        if (this.hasCustomBoxes()) {
            return RayTraceUtils.rayTraceBoxesClosest(start, end, pos, this.getBoundingBoxes(blockState, (IBlockAccess)worldIn, pos));
        }
        return super.func_180636_a(blockState, worldIn, pos, start, end);
    }
    
    public boolean hasCustomBoxes() {
        return false;
    }
    
    @Nullable
    public Cuboid getCuboidHit(final World worldIn, final BlockPos pos, final EntityPlayer playerIn) {
        final RayTraceResult result = RayTraceUtils.rayTrace(worldIn.func_180495_p(pos), (IBlockAccess)worldIn, pos, playerIn, 10.0, this.getBoundingBoxes(worldIn.func_180495_p(pos), (IBlockAccess)worldIn, pos));
        if (result instanceof DistanceRayTraceResult) {
            return (Cuboid)result.hitInfo;
        }
        return null;
    }
    
    public List<Cuboid> getBoundingBoxes(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return Collections.emptyList();
    }
    
    static {
        BLOCKS = new ArrayList<BlockBase>();
    }
}
