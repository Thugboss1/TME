// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility;

import java.util.HashMap;
import net.minecraft.world.World;
import java.util.Collection;
import jeresources.util.LootTableHelper;
import java.util.function.Consumer;
import jeresources.registry.MobRegistry;
import java.util.Iterator;
import jeresources.util.ReflectionHelper;
import java.util.ArrayList;
import jeresources.util.LogHelper;
import jeresources.api.drop.LootDrop;
import jeresources.api.conditionals.LightLevel;
import jeresources.api.render.IScissorHook;
import jeresources.api.render.IMobRenderHook;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import jeresources.entry.MobEntry;
import java.util.Map;
import jeresources.api.IMobRegistry;

public class MobRegistryImpl implements IMobRegistry
{
    private static Map<MobEntry, ResourceLocation> rawRegisters;
    private static List<MobEntry> preppedRegisters;
    private static Map<Class<? extends EntityLivingBase>, List<IMobRenderHook>> renderHooks;
    private static Map<String, List<IScissorHook>> scissorHooks;
    
    protected MobRegistryImpl() {
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int minExp, final int maxExp, final String[] biomes, final ResourceLocation lootTable) {
        try {
            MobRegistryImpl.rawRegisters.put(new MobEntry(entity, lightLevel, minExp, maxExp, biomes, new LootDrop[0]), lootTable);
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int minExp, final int maxExp, final ResourceLocation lootTable) {
        try {
            MobRegistryImpl.rawRegisters.put(new MobEntry(entity, lightLevel, minExp, maxExp, new LootDrop[0]), lootTable);
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int exp, final String[] biomes, final ResourceLocation lootTable) {
        try {
            MobRegistryImpl.rawRegisters.put(new MobEntry(entity, lightLevel, exp, biomes, new LootDrop[0]), lootTable);
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int exp, final ResourceLocation lootTable) {
        try {
            MobRegistryImpl.rawRegisters.put(new MobEntry(entity, lightLevel, exp, new LootDrop[0]), lootTable);
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final String[] biomes, final ResourceLocation lootTable) {
        try {
            MobRegistryImpl.rawRegisters.put(new MobEntry(entity, lightLevel, biomes, new LootDrop[0]), lootTable);
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final ResourceLocation lootTable) {
        try {
            MobRegistryImpl.rawRegisters.put(new MobEntry(entity, lightLevel, new LootDrop[0]), lootTable);
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final ResourceLocation lootTable) {
        try {
            MobRegistryImpl.rawRegisters.put(new MobEntry(entity), lootTable);
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int minExp, final int maxExp, final String[] biomes, final LootDrop... lootDrops) {
        try {
            MobRegistryImpl.preppedRegisters.add(new MobEntry(entity, lightLevel, minExp, maxExp, biomes, lootDrops));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int minExp, final int maxExp, final LootDrop... lootDrops) {
        try {
            MobRegistryImpl.preppedRegisters.add(new MobEntry(entity, lightLevel, minExp, maxExp, lootDrops));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int exp, final String[] biomes, final LootDrop... lootDrops) {
        try {
            MobRegistryImpl.preppedRegisters.add(new MobEntry(entity, lightLevel, exp, biomes, lootDrops));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final int exp, final LootDrop... lootDrops) {
        try {
            MobRegistryImpl.preppedRegisters.add(new MobEntry(entity, lightLevel, exp, lootDrops));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final String[] biomes, final LootDrop... lootDrops) {
        try {
            MobRegistryImpl.preppedRegisters.add(new MobEntry(entity, lightLevel, biomes, lootDrops));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LightLevel lightLevel, final LootDrop... lootDrops) {
        try {
            MobRegistryImpl.preppedRegisters.add(new MobEntry(entity, lightLevel, lootDrops));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void register(final EntityLivingBase entity, final LootDrop... lootDrops) {
        try {
            MobRegistryImpl.preppedRegisters.add(new MobEntry(entity, lootDrops));
        }
        catch (final Exception e) {
            LogHelper.debug("Bad mob register for %s", entity.getClass().getName());
        }
    }
    
    @Override
    public void registerRenderHook(final Class<? extends EntityLivingBase> entity, final IMobRenderHook renderHook) {
        List<IMobRenderHook> list = MobRegistryImpl.renderHooks.get(entity);
        if (list == null) {
            list = new ArrayList<IMobRenderHook>();
        }
        list.add(renderHook);
        MobRegistryImpl.renderHooks.put(entity, list);
    }
    
    @Override
    public void registerScissorHook(final Class caller, final IScissorHook scissorHook) {
        List<IScissorHook> list = MobRegistryImpl.scissorHooks.get(caller.getName());
        if (list == null) {
            list = new ArrayList<IScissorHook>();
        }
        list.add(scissorHook);
        MobRegistryImpl.scissorHooks.put(caller.getName(), list);
    }
    
    public static IMobRenderHook.RenderInfo applyRenderHooks(final EntityLivingBase entity, IMobRenderHook.RenderInfo renderInfo) {
        for (final Map.Entry<Class<? extends EntityLivingBase>, List<IMobRenderHook>> entry : MobRegistryImpl.renderHooks.entrySet()) {
            if (ReflectionHelper.isInstanceOf(entity.getClass(), entry.getKey())) {
                for (final IMobRenderHook renderHook : entry.getValue()) {
                    renderInfo = renderHook.transform(renderInfo, entity);
                }
            }
        }
        return renderInfo;
    }
    
    public static IScissorHook.ScissorInfo applyScissorHooks(IScissorHook.ScissorInfo scissorInfo) {
        final StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        int depth = 0;
        for (final StackTraceElement element : stack) {
            if (MobRegistryImpl.scissorHooks.containsKey(element.getClassName())) {
                for (final IScissorHook scissorHook : MobRegistryImpl.scissorHooks.get(element.getClassName())) {
                    scissorInfo = scissorHook.transformScissor(scissorInfo);
                }
                break;
            }
            if (depth++ > 10) {
                break;
            }
        }
        return scissorInfo;
    }
    
    protected static void commit() {
        MobRegistryImpl.preppedRegisters.forEach(MobRegistry.getInstance()::registerMob);
        final World world = CompatBase.getWorld();
        MobRegistryImpl.rawRegisters.forEach((key, value) -> key.addDrops(LootTableHelper.toDrops(world, value)));
        MobRegistryImpl.rawRegisters.keySet().forEach(MobRegistry.getInstance()::registerMob);
    }
    
    static {
        MobRegistryImpl.rawRegisters = new HashMap<MobEntry, ResourceLocation>();
        MobRegistryImpl.preppedRegisters = new ArrayList<MobEntry>();
        MobRegistryImpl.renderHooks = new HashMap<Class<? extends EntityLivingBase>, List<IMobRenderHook>>();
        MobRegistryImpl.scissorHooks = new HashMap<String, List<IScissorHook>>();
    }
}
