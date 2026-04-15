// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting;

import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.api.lighting.impl.IGlowingEntity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import com.zeitheron.hammercore.api.lighting.impl.IGlowingItem;
import net.minecraft.entity.EntityLivingBase;
import java.util.function.Predicate;
import com.google.common.base.Predicates;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.utils.ReflectionUtil;
import java.util.function.IntSupplier;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.List;

public class ColoredLightManager
{
    private static final List<Function<Float, Stream<ColoredLight>>> lightGenerators;
    public static final BooleanSupplier COLORED_LIGHTING_ENABLED;
    public static final BooleanSupplier SHADER_UNIFORM_SETUP;
    public static final BooleanSupplier BIND_TERRAIN;
    public static final BooleanSupplier BIND_ENTITY;
    public static final BooleanSupplier UNBIND_TERRAIN;
    public static final BooleanSupplier UNBIND_ENTITY;
    public static IntSupplier UNIFORM_LIGHT_COUNT;
    public static int LAST_LIGHTS;
    
    public static boolean isColoredLightActive() {
        return ColoredLightManager.COLORED_LIGHTING_ENABLED.getAsBoolean();
    }
    
    @Deprecated
    public static void registerOperator(final BooleanSupplier enabled, final BooleanSupplier uniforms, final BooleanSupplier bindTerrain, final BooleanSupplier unbindTerrain) {
        final BooleanSupplier prevBS = ColoredLightManager.COLORED_LIGHTING_ENABLED;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "COLORED_LIGHTING_ENABLED", () -> (prevBS != null && prevBS.getAsBoolean()) || enabled.getAsBoolean());
        final BooleanSupplier prevSUS = ColoredLightManager.SHADER_UNIFORM_SETUP;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "SHADER_UNIFORM_SETUP", () -> {
            final boolean got = prevSUS.getAsBoolean();
            return uniforms.getAsBoolean() || got;
        });
        final BooleanSupplier prevBT = ColoredLightManager.BIND_TERRAIN;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "BIND_TERRAIN", () -> {
            final boolean got2 = prevBT.getAsBoolean();
            return bindTerrain.getAsBoolean() || got2;
        });
        final BooleanSupplier prevUBT = ColoredLightManager.UNBIND_TERRAIN;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "UNBIND_TERRAIN", () -> {
            final boolean got3 = prevUBT.getAsBoolean();
            return unbindTerrain.getAsBoolean() || got3;
        });
    }
    
    public static void registerOperator(final BooleanSupplier enabled, final BooleanSupplier uniforms, final BooleanSupplier bindTerrain, final BooleanSupplier bindEntity, final BooleanSupplier unbindTerrain, final BooleanSupplier unbindEntity) {
        final BooleanSupplier prevBS = ColoredLightManager.COLORED_LIGHTING_ENABLED;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "COLORED_LIGHTING_ENABLED", () -> (prevBS != null && prevBS.getAsBoolean()) || enabled.getAsBoolean());
        final BooleanSupplier prevSUS = ColoredLightManager.SHADER_UNIFORM_SETUP;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "SHADER_UNIFORM_SETUP", () -> {
            final boolean got = prevSUS.getAsBoolean();
            return uniforms.getAsBoolean() || got;
        });
        final BooleanSupplier prevBT = ColoredLightManager.BIND_TERRAIN;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "BIND_TERRAIN", () -> {
            final boolean got2 = prevBT.getAsBoolean();
            return bindTerrain.getAsBoolean() || got2;
        });
        final BooleanSupplier prevBE = ColoredLightManager.BIND_ENTITY;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "BIND_ENTITY", () -> {
            final boolean got3 = prevBE.getAsBoolean();
            return bindEntity.getAsBoolean() || got3;
        });
        final BooleanSupplier prevUBT = ColoredLightManager.UNBIND_TERRAIN;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "UNBIND_TERRAIN", () -> {
            final boolean got4 = prevUBT.getAsBoolean();
            return unbindTerrain.getAsBoolean() || got4;
        });
        final BooleanSupplier prevUBE = ColoredLightManager.UNBIND_ENTITY;
        ReflectionUtil.setStaticFinalField(ColoredLightManager.class, "UNBIND_ENTITY", () -> {
            final boolean got5 = prevUBE.getAsBoolean();
            return unbindEntity.getAsBoolean() || got5;
        });
    }
    
    public static <A, B, C> Function<A, C> dfunc(final Function<A, B> fa, final Function<B, C> fb) {
        return (Function<A, C>)(a -> fb.apply(fa.apply(a)));
    }
    
    public static EntityPlayer getClientPlayer() {
        return HammerCore.renderProxy.getClientPlayer();
    }
    
    public static void addGenerator(final Function<Float, Stream<ColoredLight>> gen) {
        ColoredLightManager.lightGenerators.add(gen);
    }
    
    public static Stream<ColoredLight> generate(final float partialTicks) {
        return ColoredLightManager.lightGenerators.stream().flatMap(f -> f.apply(partialTicks)).filter((Predicate<? super ColoredLight>)Predicates.notNull());
    }
    
    static {
        lightGenerators = new ArrayList<Function<Float, Stream<ColoredLight>>>();
        COLORED_LIGHTING_ENABLED = (() -> false);
        SHADER_UNIFORM_SETUP = (() -> false);
        BIND_TERRAIN = (() -> false);
        BIND_ENTITY = (() -> false);
        UNBIND_TERRAIN = (() -> false);
        UNBIND_ENTITY = (() -> false);
        ColoredLightManager.UNIFORM_LIGHT_COUNT = (() -> 0);
        addGenerator(partialTicks -> {
            final EntityPlayer pl = getClientPlayer();
            if (pl != null) {
                final Stream players = pl.field_70170_p.field_72996_f.stream().flatMap(ent -> {
                    final IGlowingItem igi = null;
                    if (ent instanceof EntityLivingBase) {
                        final EntityLivingBase base = (EntityLivingBase)ent;
                        final Stream.Builder<ColoredLight> lights = Stream.builder();
                        final ItemStack main = base.func_184614_ca();
                        IGlowingItem.fromStack(main);
                        final IGlowingItem glowingItem;
                        final IGlowingItem igi2;
                        if ((igi2 = glowingItem) != null) {
                            lights.add(igi2.produceColoredLight((Entity)base, main));
                        }
                        final ItemStack off = base.func_184592_cb();
                        IGlowingItem.fromStack(off);
                        final IGlowingItem glowingItem2;
                        final IGlowingItem igi3;
                        if ((igi3 = glowingItem2) != null) {
                            lights.add(igi3.produceColoredLight((Entity)base, off));
                        }
                        return lights.build().filter((Predicate<? super ColoredLight>)Predicates.notNull()).map(l -> l.reposition(ent, partialTicks));
                    }
                    else if (ent instanceof EntityItem) {
                        final EntityItem ei = (EntityItem)ent;
                        final Stream.Builder<ColoredLight> lights2 = Stream.builder();
                        final ItemStack item = ei.func_92059_d();
                        IGlowingItem.fromStack(item);
                        final IGlowingItem glowingItem3;
                        final IGlowingItem igi4;
                        if ((igi4 = glowingItem3) != null) {
                            lights2.add(igi4.produceColoredLight((Entity)ei, item));
                        }
                        return lights2.build().filter((Predicate<? super ColoredLight>)Predicates.notNull()).map(l -> l.reposition(ent, partialTicks));
                    }
                    else {
                        return Stream.empty();
                    }
                });
                final Stream<Object> entities = Stream.concat((Stream<?>)players, (Stream<?>)pl.field_70170_p.field_72996_f.stream().filter((Predicate)Predicates.instanceOf((Class)IGlowingEntity.class)).map(e -> ((IGlowingEntity)e).produceColoredLight(partialTicks)));
                final Stream tiles = pl.field_70170_p.field_147482_g.stream().filter(e -> e instanceof IGlowingEntity).map(e -> ((IGlowingEntity)e).produceColoredLight(partialTicks));
                return Stream.concat((Stream<?>)tiles, (Stream<?>)entities);
            }
            else {
                return Stream.empty();
            }
        });
    }
}
