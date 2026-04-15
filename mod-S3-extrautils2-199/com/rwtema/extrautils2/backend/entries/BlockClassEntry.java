// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.backend.XUBlock;

public class BlockClassEntry<T extends XUBlock> extends BlockEntry<T>
{
    Class<T> clazz;
    
    @SafeVarargs
    public BlockClassEntry(final String name, final Class<T> clazz, final Class<? extends TileEntity>... teClazzes) {
        super(name, (Class[])teClazzes);
        this.clazz = clazz;
    }
    
    @SafeVarargs
    public BlockClassEntry(final Class<T> clazz, final Class<? extends TileEntity>... teClazzes) {
        this(StringHelper.erasePrefix(clazz.getSimpleName(), "Block"), clazz, (Class[])teClazzes);
    }
    
    public T initValue() {
        try {
            return this.clazz.newInstance();
        }
        catch (final Throwable throwable) {
            throw new RuntimeException("Could not init " + this.clazz, throwable);
        }
    }
}
