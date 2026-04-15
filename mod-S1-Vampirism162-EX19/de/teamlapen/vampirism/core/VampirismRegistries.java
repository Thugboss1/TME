// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.registries.IForgeRegistryEntry;
import de.teamlapen.vampirism.api.entity.actions.IEntityAction;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.ResourceLocation;

public class VampirismRegistries
{
    public static final ResourceLocation SKILLS_ID;
    public static final ResourceLocation ACTIONS_ID;
    public static final ResourceLocation ENTITYACTIONS_ID;
    public static final IForgeRegistry<ISkill> SKILLS;
    public static final IForgeRegistry<IAction> ACTIONS;
    public static final IForgeRegistry<IEntityAction> ENTITYACTIONS;
    
    static void init() {
    }
    
    private static <T extends IForgeRegistryEntry<T>> IForgeRegistry<T> makeRegistry(final ResourceLocation name, final Class<T> type, final int max) {
        return (IForgeRegistry<T>)new RegistryBuilder().setName(name).setType((Class)type).setMaxID(max).create();
    }
    
    static {
        SKILLS_ID = new ResourceLocation("vampirism:skills");
        ACTIONS_ID = new ResourceLocation("vampirism:actions");
        ENTITYACTIONS_ID = new ResourceLocation("vampirism:entityactions");
        SKILLS = makeRegistry(VampirismRegistries.SKILLS_ID, ISkill.class, 67108863);
        ACTIONS = makeRegistry(VampirismRegistries.ACTIONS_ID, IAction.class, 67108863);
        ENTITYACTIONS = makeRegistry(VampirismRegistries.ENTITYACTIONS_ID, IEntityAction.class, 67108863);
    }
}
