// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.init;

import com.verdantartifice.thaumicwonders.common.entities.EntityFluxFireball;
import com.verdantartifice.thaumicwonders.common.entities.monsters.EntityCorruptionAvatar;
import com.verdantartifice.thaumicwonders.common.entities.EntityPrimalArrow;
import com.verdantartifice.thaumicwonders.common.entities.EntityHexamitePrimed;
import com.verdantartifice.thaumicwonders.common.entities.EntityVoidPortal;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import com.verdantartifice.thaumicwonders.common.entities.EntityFlyingCarpet;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.registries.IForgeRegistry;

public class InitEntities
{
    public static void initEntities(final IForgeRegistry<EntityEntry> iForgeRegistry) {
        int id = 0;
        final EntityEntry flyingCarpetEntry = EntityEntryBuilder.create().entity((Class)EntityFlyingCarpet.class).id(new ResourceLocation("thaumicwonders", "flying_carpet"), id++).name("flying_carpet").tracker(64, 1, true).build();
        iForgeRegistry.register((IForgeRegistryEntry)flyingCarpetEntry);
        final EntityEntry voidPortalEntry = EntityEntryBuilder.create().entity((Class)EntityVoidPortal.class).id(new ResourceLocation("thaumicwonders", "void_portal"), id++).name("void_portal").tracker(64, 20, false).build();
        iForgeRegistry.register((IForgeRegistryEntry)voidPortalEntry);
        final EntityEntry hexamitePrimedEntry = EntityEntryBuilder.create().entity((Class)EntityHexamitePrimed.class).id(new ResourceLocation("thaumicwonders", "hexamite_primed"), id++).name("hexamite_primed").tracker(64, 1, true).build();
        iForgeRegistry.register((IForgeRegistryEntry)hexamitePrimedEntry);
        final EntityEntry primalArrowEntry = EntityEntryBuilder.create().entity((Class)EntityPrimalArrow.class).id(new ResourceLocation("thaumicwonders", "primal_arrow"), id++).name("primal_arrow").tracker(64, 1, true).build();
        iForgeRegistry.register((IForgeRegistryEntry)primalArrowEntry);
        final EntityEntry corruptionAvatarEntry = EntityEntryBuilder.create().entity((Class)EntityCorruptionAvatar.class).id(new ResourceLocation("thaumicwonders", "corruption_avatar"), id++).name("corruption_avatar").egg(8388736, 6946821).tracker(64, 1, true).build();
        iForgeRegistry.register((IForgeRegistryEntry)corruptionAvatarEntry);
        final EntityEntry fluxFireballEntry = EntityEntryBuilder.create().entity((Class)EntityFluxFireball.class).id(new ResourceLocation("thaumicwonders", "flux_fireball"), id++).name("flux_fireball").tracker(64, 1, true).build();
        iForgeRegistry.register((IForgeRegistryEntry)fluxFireballEntry);
    }
}
