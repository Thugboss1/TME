// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions;

import net.minecraft.world.Teleporter;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.config.Configuration;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.DimensionType;
import com.rwtema.extrautils2.backend.entries.Entry;

public class DimensionEntry extends Entry<DimensionType>
{
    final String name;
    final String suffix;
    final Class<? extends WorldProvider> provider;
    final boolean keepLoaded;
    public int id;
    
    public DimensionEntry(final String name, final int id, final Class<? extends WorldProvider> provider, final boolean keepLoaded) {
        this(name, "_" + Lang.stripText(name), id, provider, keepLoaded);
    }
    
    public DimensionEntry(final String name, final String suffix, final int id, final Class<? extends WorldProvider> provider, final boolean keepLoaded) {
        super(name);
        this.name = name;
        this.suffix = suffix;
        this.id = id;
        this.provider = provider;
        this.keepLoaded = keepLoaded;
    }
    
    @Override
    protected DimensionType initValue() {
        return DimensionType.register(this.name, this.suffix, this.id, (Class)this.provider, this.keepLoaded);
    }
    
    @Override
    public void loadAdditionalConfig(final Configuration config) {
        this.id = config.get("Dimension IDs", this.name, this.id).getInt();
        if (this.id == 0) {
            this.enabled = false;
        }
    }
    
    @Override
    public void init() {
        DimensionManager.registerDimension(this.id, (DimensionType)this.value);
    }
    
    public Teleporter createTeleporter(final WorldServer destWorld, final int dest, final int curDim) {
        return new TeleporterBase(destWorld, dest, curDim);
    }
}
