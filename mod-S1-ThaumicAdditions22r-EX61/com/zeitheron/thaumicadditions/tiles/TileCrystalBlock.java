// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.util.math.RayTraceResult;
import java.util.Map;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Random;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.tile.ITileDroppable;
import com.zeitheron.hammercore.tile.TileSyncable;

public class TileCrystalBlock extends TileSyncable implements ITileDroppable
{
    private Aspect aspect;
    
    public Aspect getAspect() {
        if (this.aspect == null) {
            final Aspect[] asps = (Aspect[])Aspect.aspects.values().toArray(new Aspect[0]);
            this.aspect = asps[new Random().nextInt(asps.length)];
        }
        return this.aspect;
    }
    
    public void setAspect(final Aspect aspect) {
        this.aspect = aspect;
        this.getAspect();
        this.sendChangesToNearby();
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        if (this.aspect != null) {
            nbt.func_74778_a("Aspect", this.aspect.getTag());
        }
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("Aspect", 8)) {
            this.aspect = Aspect.getAspect(nbt.func_74779_i("Aspect"));
        }
        this.getAspect();
    }
    
    public void createDrop(final EntityPlayer player, final World world, final BlockPos pos) {
        if (!world.field_72995_K && (player == null || !player.field_71075_bZ.field_75098_d) && this.aspect != null) {
            WorldUtil.spawnItemStack(world, pos, AspectUtil.crystalEssence(this.getAspect(), 9));
        }
    }
    
    public void addProperties(final Map<String, Object> properties, final RayTraceResult trace) {
        properties.put("Aspect", this.getAspect().getTag());
    }
}
