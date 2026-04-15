// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.world.WorldServer;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import com.google.common.base.Optional;
import java.util.Iterator;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.data.BlockPredicate;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.LocationPredicate;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import net.minecraft.block.Block;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class RightClickBlockTrigger implements ICriterionTrigger<Instance>
{
    private static final ResourceLocation ID;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public RightClickBlockTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return RightClickBlockTrigger.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners placedblocktrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (placedblocktrigger$listeners == null) {
            placedblocktrigger$listeners = new Listeners(playerAdvancementsIn);
            this.listeners.put(playerAdvancementsIn, placedblocktrigger$listeners);
        }
        placedblocktrigger$listeners.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners placedblocktrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (placedblocktrigger$listeners != null) {
            placedblocktrigger$listeners.remove(listener);
            if (placedblocktrigger$listeners.isEmpty()) {
                this.listeners.remove(playerAdvancementsIn);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listeners.remove(playerAdvancementsIn);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        Block block = null;
        if (json.has("block")) {
            final ResourceLocation resourcelocation = new ResourceLocation(JsonUtils.func_151200_h(json, "block"));
            if (!Block.field_149771_c.func_148741_d((Object)resourcelocation)) {
                throw new JsonSyntaxException("Unknown block type '" + resourcelocation + "'");
            }
            block = (Block)Block.field_149771_c.func_82594_a((Object)resourcelocation);
        }
        Map<IProperty<?>, Object> map = null;
        if (json.has("state")) {
            if (block == null) {
                throw new JsonSyntaxException("Can't define block state without a specific block type");
            }
            final BlockStateContainer blockstatecontainer = block.func_176194_O();
            for (final Map.Entry<String, JsonElement> entry : JsonUtils.func_152754_s(json, "state").entrySet()) {
                final IProperty<?> iproperty = (IProperty<?>)blockstatecontainer.func_185920_a((String)entry.getKey());
                if (iproperty == null) {
                    throw new JsonSyntaxException("Unknown block state property '" + entry.getKey() + "' for block '" + Block.field_149771_c.func_177774_c((Object)block) + "'");
                }
                final String s = JsonUtils.func_151206_a((JsonElement)entry.getValue(), (String)entry.getKey());
                final Optional<?> optional = (Optional<?>)iproperty.func_185929_b(s);
                if (!optional.isPresent()) {
                    throw new JsonSyntaxException("Invalid block state value '" + s + "' for property '" + entry.getKey() + "' on block '" + Block.field_149771_c.func_177774_c((Object)block) + "'");
                }
                if (map == null) {
                    map = Maps.newHashMap();
                }
                map.put(iproperty, optional.get());
            }
        }
        final LocationPredicate locationpredicate = LocationPredicate.func_193454_a(json.get("location"));
        final ItemPredicate itempredicate = ItemPredicate.func_192492_a(json.get("item"));
        return new Instance(new BlockPredicate(block, (MinMaxBounds)null, (Map)map, (String)null, NBTPredicate.field_193479_a), locationpredicate, itempredicate, null, LocationPredicate.field_193455_a);
    }
    
    public void trigger(final EntityPlayerMP player, final BlockPos pos, final ItemStack item, final EnumFacing face, final Vec3d hitLoc) {
        final IBlockState iblockstate = player.field_70170_p.func_180495_p(pos);
        final Listeners placedblocktrigger$listeners = this.listeners.get(player.func_192039_O());
        if (placedblocktrigger$listeners != null) {
            placedblocktrigger$listeners.trigger(iblockstate, pos, player.func_71121_q(), item, face, hitLoc);
        }
    }
    
    static {
        ID = new ResourceLocation("triumph", "right_click_block");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        private final BlockPredicate block;
        private final LocationPredicate location;
        private final ItemPredicate item;
        private final EnumFacing face;
        private final LocationPredicate hitLoc;
        
        public Instance(@Nullable final BlockPredicate block, final LocationPredicate locationIn, final ItemPredicate itemIn, @Nullable final EnumFacing face, final LocationPredicate hitLoc) {
            super(RightClickBlockTrigger.ID);
            this.block = block;
            this.location = locationIn;
            this.item = itemIn;
            this.face = face;
            this.hitLoc = hitLoc;
        }
        
        public boolean test(final IBlockState state, final BlockPos pos, final WorldServer world, final ItemStack item, final EnumFacing face, final Vec3d hitVec) {
            return (this.block == null || this.block.test(state, world.func_175625_s(pos))) && (this.location == null || this.location.func_193453_a(world, (float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)pos.func_177952_p())) && (this.item == null || this.item.func_192493_a(item)) && (this.face == null || this.face == face) && (this.hitLoc == null || (hitVec != null && this.hitLoc.func_193452_a(world, hitVec.field_72450_a - pos.func_177958_n(), hitVec.field_72448_b - pos.func_177956_o(), hitVec.field_72449_c - pos.func_177952_p())));
        }
    }
    
    static class Listeners
    {
        private final PlayerAdvancements playerAdvancements;
        private final Set<ICriterionTrigger.Listener<Instance>> listeners;
        
        public Listeners(final PlayerAdvancements playerAdvancementsIn) {
            this.listeners = Sets.newHashSet();
            this.playerAdvancements = playerAdvancementsIn;
        }
        
        public boolean isEmpty() {
            return this.listeners.isEmpty();
        }
        
        public void add(final ICriterionTrigger.Listener<Instance> listener) {
            this.listeners.add(listener);
        }
        
        public void remove(final ICriterionTrigger.Listener<Instance> listener) {
            this.listeners.remove(listener);
        }
        
        public void trigger(final IBlockState state, final BlockPos pos, final WorldServer world, final ItemStack item, final EnumFacing face, final Vec3d hitLoc) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(state, pos, world, item, face, hitLoc)) {
                    if (list == null) {
                        list = Lists.newArrayList();
                    }
                    list.add(listener);
                }
            }
            if (list != null) {
                for (final ICriterionTrigger.Listener<Instance> listener2 : list) {
                    listener2.func_192159_a(this.playerAdvancements);
                }
            }
        }
    }
}
