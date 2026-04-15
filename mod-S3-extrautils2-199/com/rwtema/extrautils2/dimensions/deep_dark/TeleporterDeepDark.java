// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions.deep_dark;

import com.rwtema.extrautils2.utils.helpers.BlockStates;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.blocks.BlockTeleporter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import com.rwtema.extrautils2.dimensions.TeleporterBase;

public class TeleporterDeepDark extends TeleporterBase
{
    public TeleporterDeepDark(final WorldServer world, final int destDim, final int startDim) {
        super(world, destDim, startDim);
    }
    
    @Override
    public boolean func_180620_b(final Entity entityIn, final float rotationYaw) {
        double x = (int)Math.floor(entityIn.field_70165_t) + 0.5;
        double z = (int)Math.floor(entityIn.field_70161_v) + 0.5;
        if (this.destDim == -1) {
            x /= 8.0;
            z /= 8.0;
        }
        if (this.startDim == -1) {
            x *= 8.0;
            z *= 8.0;
        }
        final BlockPos teleporterDest = this.findTeleporterDest(new BlockPos(x, (double)(int)Math.floor(entityIn.field_70163_u), z), BlockTeleporter.Type.DEEP_DARK);
        if (teleporterDest != null) {
            entityIn.func_70012_b(teleporterDest.func_177958_n() + 0.5, (double)(teleporterDest.func_177956_o() + 1), teleporterDest.func_177952_p() + 0.5, entityIn.field_70177_z, entityIn.field_70125_A);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean func_85188_a(final Entity entity) {
        double x = (int)Math.floor(entity.field_70165_t) + 0.5;
        double z = (int)Math.floor(entity.field_70161_v) + 0.5;
        if (this.destDim == -1) {
            x /= 8.0;
            z /= 8.0;
        }
        if (this.startDim == -1) {
            x *= 8.0;
            z *= 8.0;
        }
        final int y = 180;
        for (int dx = -3; dx <= 3; ++dx) {
            for (int dz = -3; dz <= 3; ++dz) {
                for (int dy = -7; dy <= 4; ++dy) {
                    final BlockPos pos = new BlockPos(x + dx, (double)(y + dy), z + dz);
                    if (dx == 0 && dy == -1 && dz == 0) {
                        this.field_85192_a.func_180501_a(pos, XU2Entries.teleporter.value.func_176223_P().func_177226_a((IProperty)BlockTeleporter.property_type, (Comparable)BlockTeleporter.Type.DEEP_DARK).func_177226_a((IProperty)BlockTeleporter.property_unbreakable, (Comparable)true), 2);
                        this.field_85192_a.func_180497_b(pos, (Block)XU2Entries.teleporter.value, 1, 0);
                    }
                    else if (dx == -3 || dx == 3 || dy + Math.max(Math.abs(dx), Math.abs(dz)) <= -1 || dy == 4 || dz == -3 || dz == 3) {
                        this.field_85192_a.func_175656_a(pos, BlockStates.COBBLESTONE);
                    }
                    else if (dy + Math.max(Math.abs(dx), Math.abs(dz)) == 0 && (dx == 2 || dx == -2 || dz == 2 || dz == -2)) {
                        this.field_85192_a.func_175656_a(pos, BlockStates.TORCH_UP);
                    }
                    else {
                        this.field_85192_a.func_175656_a(pos, BlockStates.AIR);
                    }
                }
            }
        }
        entity.func_70012_b(x + 0.5, (double)y, z + 0.5, entity.field_70177_z, 0.0f);
        final double field_70159_w = 0.0;
        entity.field_70179_y = field_70159_w;
        entity.field_70181_x = field_70159_w;
        entity.field_70159_w = field_70159_w;
        return true;
    }
}
