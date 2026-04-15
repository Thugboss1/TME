// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render.model;

import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.List;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemOverrideList;

public class NoopOverrideList extends ItemOverrideList
{
    public static final NoopOverrideList INSTANCE;
    
    private NoopOverrideList() {
        super((List)Collections.emptyList());
    }
    
    public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
        return originalModel;
    }
    
    static {
        INSTANCE = new NoopOverrideList();
    }
}
