// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.tile.TileSyncable;
import com.zeitheron.hammercore.internal.GuiManager;
import thaumcraft.common.items.casters.ItemCaster;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.thaumicadditions.tiles.TileShadowEnchanter;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.block.Block;

public class BlockShadowEnchanter extends Block implements ITileBlock<TileShadowEnchanter>
{
    static final AxisAlignedBB SHADOW_AABB;
    
    public BlockShadowEnchanter() {
        super(Material.field_151576_e);
        this.func_149663_c("shadow_enchanter");
        this.func_149711_c(1.5f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileShadowEnchanter ench = (TileShadowEnchanter)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileShadowEnchanter.class);
        if (ench != null) {
            final ItemStack stack = playerIn.func_184586_b(hand);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemCaster) {
                if (!ench.infusing) {
                    ench.startCraft();
                }
                if (ench.infusing) {
                    return true;
                }
            }
        }
        GuiManager.openGui(playerIn, (TileSyncable)ench);
        return true;
    }
    
    public Class<TileShadowEnchanter> getTileClass() {
        return TileShadowEnchanter.class;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockShadowEnchanter.SHADOW_AABB;
    }
    
    static {
        SHADOW_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.59375, 1.0);
    }
}
