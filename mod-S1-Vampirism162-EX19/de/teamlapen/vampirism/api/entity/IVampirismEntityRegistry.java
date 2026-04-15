// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import java.util.function.Function;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import net.minecraft.entity.EntityCreature;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public interface IVampirismEntityRegistry
{
    void addBloodValue(final ResourceLocation p0, final int p1);
    
    void addBloodValues(final Map<ResourceLocation, Integer> p0);
    
    void addConvertible(final Class<? extends EntityCreature> p0, final String p1);
    
    void addConvertible(final Class<? extends EntityCreature> p0, final String p1, final IConvertingHandler.IDefaultHelper p2);
    
    void addConvertible(final Class<? extends EntityCreature> p0, final String p1, final IConvertingHandler p2);
    
     <T extends EntityCreature> void addCustomExtendedCreature(final Class<? extends T> p0, final Function<T, IExtendedCreatureVampirism> p1);
    
    @Nullable
    IConvertedCreature convert(final EntityCreature p0);
    
    @SideOnly(Side.CLIENT)
    Map<Class<? extends EntityCreature>, String> getConvertibleOverlay();
    
    @Nullable
     <T extends EntityCreature> Function<T, IExtendedCreatureVampirism> getCustomExtendedCreatureConstructor(final T p0);
    
    @Nullable
    BiteableEntry getEntry(final EntityCreature p0);
    
    @Nullable
    BiteableEntry getEntry(final ResourceLocation p0);
    
    void overrideBloodValues(final Map<ResourceLocation, Integer> p0);
    
    public interface ICreateDefaultConvertingHandler
    {
        IConvertingHandler create(final IConvertingHandler.IDefaultHelper p0);
    }
}
