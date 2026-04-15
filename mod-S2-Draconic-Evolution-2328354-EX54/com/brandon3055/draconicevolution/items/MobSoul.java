// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import java.util.WeakHashMap;
import java.util.HashMap;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.entity.IEntityLivingData;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.item.IItemRenderer;
import net.minecraft.item.Item;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemMobSoul;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.entity.EntityList;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.entity.Entity;
import java.util.Map;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.items.ItemBCore;

public class MobSoul extends ItemBCore implements IRenderOverride
{
    private static Map<String, Entity> renderEntityMap;
    private static Map<String, String> entityNameCache;
    public static List<String> randomDisplayList;
    private static Map<String, ResourceLocation> rlCache;
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            final Entity entity = this.createEntity(world, stack);
            final double sX = pos.func_177958_n() + facing.func_82601_c() + 0.5;
            final double sY = pos.func_177956_o() + facing.func_96559_d() + 0.5;
            final double sZ = pos.func_177952_p() + facing.func_82599_e() + 0.5;
            if (entity == null) {
                LogHelper.error((Object)"Mob Soul bound entity = null");
                return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
            }
            entity.func_70012_b(sX, sY, sZ, player.field_70177_z, 0.0f);
            if (!world.field_72995_K) {
                world.func_72838_d(entity);
                if (!player.field_71075_bZ.field_75098_d) {
                    InventoryUtils.consumeHeldItem(player, stack, hand);
                }
            }
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public String func_77653_i(final ItemStack stack) {
        final String eString = this.getEntityString(stack);
        if (eString.equals("[Random-Display]")) {
            return "Mob " + I18n.func_74838_a(this.func_77657_g(stack) + ".name");
        }
        String eModifier = "";
        if (ItemNBTHelper.verifyExistance(stack, "ZombieVillagerType")) {
            eModifier = "-" + ItemNBTHelper.getString(stack, "ZombieVillagerType", "minecraft:farmer");
        }
        else if (ItemNBTHelper.verifyExistance(stack, "ZombieTypeHusk")) {
            eModifier = "-Husk";
        }
        final String localizedName = MobSoul.entityNameCache.computeIfAbsent(eString + eModifier, s -> {
            try {
                final Entity entity = EntityList.func_188429_b(getCachedRegName(eString), (World)null);
                if (entity == null) {
                    return I18n.func_74838_a("entity." + EntityList.func_191302_a(getCachedRegName(eString)) + ".name");
                }
                else {
                    this.loadAdditionalEntityInfo(stack, entity);
                    return entity.func_70005_c_();
                }
            }
            catch (final Throwable e) {
                return "Name-Error";
            }
        });
        return localizedName + " " + I18n.func_74838_a(this.func_77657_g(stack) + ".name");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ModelRegistryHelper.registerItemRenderer((Item)this, (IItemRenderer)new RenderItemMobSoul());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    public String getEntityString(final ItemStack stack) {
        return ItemNBTHelper.getString(stack, "EntityName", "Pig");
    }
    
    public void setEntity(final ResourceLocation entityName, final ItemStack stack) {
        ItemNBTHelper.setString(stack, "EntityName", String.valueOf(entityName));
    }
    
    @Nullable
    public NBTTagCompound getEntityData(final ItemStack stack) {
        final NBTTagCompound compound = ItemNBTHelper.getCompound(stack);
        if (compound.func_74764_b("EntityData")) {
            return compound.func_74775_l("EntityData");
        }
        return null;
    }
    
    public void setEntityData(final NBTTagCompound compound, final ItemStack stack) {
        compound.func_82580_o("UUID");
        compound.func_82580_o("Motion");
        ItemNBTHelper.getCompound(stack).func_74782_a("EntityData", (NBTBase)compound);
    }
    
    public Entity createEntity(final World world, final ItemStack stack) {
        try {
            final String eName = this.getEntityString(stack);
            final NBTTagCompound entityData = this.getEntityData(stack);
            Entity entity = EntityList.func_188429_b(getCachedRegName(eName), world);
            if (entity == null) {
                entity = (Entity)new EntityPig(world);
            }
            else if (entityData != null) {
                entity.func_70020_e(entityData);
            }
            else {
                this.loadAdditionalEntityInfo(stack, entity);
                if (entity instanceof EntityLiving && !ForgeEventFactory.doSpecialSpawn((EntityLiving)entity, world, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v)) {
                    ((EntityLiving)entity).func_180482_a(world.func_175649_E(new BlockPos(entity)), (IEntityLivingData)null);
                }
            }
            return entity;
        }
        catch (final Throwable e) {
            return (Entity)new EntityPig(world);
        }
    }
    
    public ItemStack getSoulFromEntity(final Entity entity, final boolean saveEntityData) {
        final ItemStack soul = new ItemStack((Item)DEFeatures.mobSoul);
        final String registryName = EntityList.func_191301_a(entity) + "";
        ItemNBTHelper.setString(soul, "EntityName", registryName);
        if (saveEntityData) {
            final NBTTagCompound compound = new NBTTagCompound();
            entity.func_189511_e(compound);
            this.setEntityData(compound, soul);
        }
        else {
            this.saveAditionalEntityInfo(entity, soul);
        }
        return soul;
    }
    
    public Entity getRenderEntity(final ItemStack stack) {
        return this.getRenderEntity(this.getEntityString(stack));
    }
    
    @SideOnly(Side.CLIENT)
    public Entity getRenderEntity(String name) {
        if (name.equals("[Random-Display]")) {
            if (MobSoul.randomDisplayList == null) {
                MobSoul.randomDisplayList = new ArrayList<String>();
                EntityList.field_75627_a.forEach((resourceLocation, entityEggInfo) -> MobSoul.randomDisplayList.add(entityEggInfo.field_75613_a + ""));
            }
            if (MobSoul.randomDisplayList.size() > 0) {
                name = MobSoul.randomDisplayList.get(ClientEventHandler.elapsedTicks / 20 % MobSoul.randomDisplayList.size());
            }
        }
        if (!MobSoul.renderEntityMap.containsKey(name)) {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            Entity entity;
            try {
                entity = EntityList.func_188429_b(getCachedRegName(name), world);
                if (entity == null) {
                    entity = (Entity)new EntityPig(world);
                }
            }
            catch (final Throwable e) {
                entity = (Entity)new EntityPig(world);
            }
            MobSoul.renderEntityMap.put(name, entity);
        }
        return MobSoul.renderEntityMap.get(name);
    }
    
    private void saveAditionalEntityInfo(final Entity entity, final ItemStack stack) {
    }
    
    private void loadAdditionalEntityInfo(final ItemStack stack, final Entity entity) {
    }
    
    public static ResourceLocation getCachedRegName(final String name) {
        return MobSoul.rlCache.computeIfAbsent(name, ResourceLocation::new);
    }
    
    static {
        MobSoul.renderEntityMap = new HashMap<String, Entity>();
        MobSoul.entityNameCache = new HashMap<String, String>();
        MobSoul.randomDisplayList = null;
        MobSoul.rlCache = new WeakHashMap<String, ResourceLocation>();
    }
}
