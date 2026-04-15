// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile;

import java.util.List;
import net.minecraft.item.EnumDyeColor;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

public abstract class CustomSidedTileEntity extends SidedTileEntity
{
    protected CustomSidedTileEntity(final int entityTypeId) {
        super(entityTypeId);
    }
    
    protected void initializeInventories() {
        super.initializeInventories();
        final List<EnumFacing> facings = new ArrayList<EnumFacing>();
        facings.addAll(Arrays.asList(EnumFacing.values()));
        Arrays.stream(EnumDyeColor.values()).forEach(enumDyeColor -> this.getSideConfig().setSidesForColor(enumDyeColor, facings));
    }
}
