// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.math.ChunkPos;
import java.util.Collection;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.chunkloading.XUChunkLoaderManager;
import com.mojang.authlib.GameProfile;

public class TileChunkLoader extends TilePower
{
    public final int CHUNK_RANGE = 1;
    private GameProfile profile;
    
    @Override
    public void onPowerChanged() {
        XUChunkLoaderManager.dirty = true;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        if (this.profile != null) {
            compound.func_74782_a("profile", (NBTBase)NBTHelper.proifleToNBT(this.profile));
        }
        return compound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.profile = NBTHelper.profileFromNBT(compound.func_74775_l("profile"));
    }
    
    @Override
    public float getPower() {
        return 8.0f;
    }
    
    public GameProfile getProfile() {
        return this.profile;
    }
    
    public Collection<ChunkPos> getChunkCoords() {
        final List<ChunkPos> list = new ArrayList<ChunkPos>(10);
        final int x = this.func_174877_v().func_177958_n() >> 4;
        final int z = this.func_174877_v().func_177952_p() >> 4;
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                list.add(new ChunkPos(x + dx, z + dz));
            }
        }
        return list;
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        if (placer instanceof EntityPlayerMP) {
            final GameProfile gameProfile = ((EntityPlayerMP)placer).func_146103_bH();
            this.profile = new GameProfile(gameProfile.getId(), gameProfile.getName());
        }
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        if (!this.field_145850_b.field_72995_K) {
            XUChunkLoaderManager.unregister(this);
        }
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        if (!this.field_145850_b.field_72995_K) {
            XUChunkLoaderManager.unregister(this);
        }
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        if (!this.field_145850_b.field_72995_K) {
            XUChunkLoaderManager.register(this);
        }
    }
}
