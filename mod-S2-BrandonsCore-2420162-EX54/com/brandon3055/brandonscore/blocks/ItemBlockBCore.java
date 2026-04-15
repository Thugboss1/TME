// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.blocks;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.ITilePlaceListener;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.lib.IBCoreBlock;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockBCore extends ItemBlock
{
    private String registryDomain;
    
    public ItemBlockBCore(final Block block) {
        super(block);
        this.registryDomain = null;
        if (block instanceof IBCoreBlock) {
            this.func_77627_a(((IBCoreBlock)block).hasSubItemTypes());
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (this.field_150939_a instanceof IBCoreBlock && ((IBCoreBlock)this.field_150939_a).getNameOverrides().containsKey(stack.func_77952_i())) {
            return "tile." + this.getRegistryDomain() + ":" + ((IBCoreBlock)this.field_150939_a).getNameOverrides().get(stack.func_77952_i());
        }
        return super.func_77667_c(stack);
    }
    
    public int func_77647_b(final int damage) {
        return this.func_77614_k() ? damage : 0;
    }
    
    public String getRegistryDomain() {
        if (this.registryDomain == null) {
            if (this.getRegistryName() == null) {
                return "null";
            }
            this.registryDomain = this.getRegistryName().func_110624_b();
        }
        return this.registryDomain;
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final boolean placed = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        final TileEntity tile = world.func_175625_s(pos);
        if (placed && tile instanceof ITilePlaceListener) {
            ((ITilePlaceListener)tile).onTilePlaced(world, pos, side, hitX, hitY, hitZ, player, stack);
        }
        return placed;
    }
    
    public boolean func_77651_p() {
        return super.func_77651_p();
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        if (this.field_150939_a instanceof IBCoreBlock && ((IBCoreBlock)this.field_150939_a).overrideShareTag()) {
            return ((IBCoreBlock)this.field_150939_a).getNBTShareTag(stack);
        }
        return super.getNBTShareTag(stack);
    }
}
