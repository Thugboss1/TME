// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import java.util.Iterator;
import java.util.HashSet;
import net.minecraft.nbt.NBTTagList;
import java.util.LinkedList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import com.google.common.collect.Sets;
import net.minecraft.util.WeightedSpawnerEntity;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.tile.TileSuperMobSpawner;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockSuperMobSpawner extends XUBlockStatic
{
    public BlockSuperMobSpawner() {
        super(Material.field_151576_e);
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        return new BoxModel(new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f).setTexture("mob_spawner")).setLayer(BlockRenderLayer.TRANSLUCENT);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileSuperMobSpawner();
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            return;
        }
        final LinkedList<WeightedSpawnerEntity> list = Lists.newLinkedList();
        if (nbt.func_150297_b("SpawnPotentials", 9)) {
            final NBTTagList nbttagcompound = nbt.func_150295_c("SpawnPotentials", 10);
            for (int i = 0; i < nbttagcompound.func_74745_c(); ++i) {
                list.add(new WeightedSpawnerEntity(nbttagcompound.func_150305_b(i)));
            }
        }
        final NBTTagCompound var4 = nbt.func_74775_l("SpawnData");
        if (!var4.func_150297_b("id", 8)) {
            var4.func_74778_a("id", "Pig");
        }
        list.addFirst(new WeightedSpawnerEntity(1, var4));
        final HashSet<String> names = Sets.newHashSet();
        for (final WeightedSpawnerEntity weightedSpawnerEntity : list) {
            final NBTTagCompound entityTags = weightedSpawnerEntity.func_185277_b();
            if (entityTags.func_74764_b("id")) {
                final String id = entityTags.func_74779_i("id");
                final String animal_name = CompatHelper.getName(id);
                names.add(animal_name);
            }
        }
        tooltip.addAll(names);
    }
}
