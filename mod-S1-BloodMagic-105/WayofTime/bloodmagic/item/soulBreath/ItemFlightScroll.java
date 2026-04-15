// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.soulBreath;

import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.client.mesh.CustomMeshDefinitionActivatable;
import net.minecraft.client.renderer.ItemMeshDefinition;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.Vec3d;
import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import javax.vecmath.Vector3d;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import WayofTime.bloodmagic.iface.IActivatable;
import WayofTime.bloodmagic.client.IMeshProvider;

public class ItemFlightScroll extends ItemSoulBreathContainer implements IMeshProvider, IActivatable
{
    public static Map<EntityPlayer, Map<EntityLivingBase, Vector3d>> floatMap;
    public static Map<EntityPlayer, EntityLivingBase> heldEntityMap;
    public static Map<EntityPlayer, Double> heldEntityOffsetMap;
    
    public ItemFlightScroll() {
        this.func_77655_b("bloodmagic.icarusScroll");
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @Override
    public boolean getActivated(final ItemStack stack) {
        return !stack.func_190926_b() && NBTHelper.checkNBT(stack).func_77978_p().func_74767_n("activated");
    }
    
    @Override
    public ItemStack setActivatedState(final ItemStack stack, final boolean activated) {
        if (!stack.func_190926_b()) {
            NBTHelper.checkNBT(stack).func_77978_p().func_74757_a("activated", activated);
            return stack;
        }
        return stack;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K && player.func_70093_af()) {
            if (!this.getActivated(stack)) {
                final double drainNeeded = this.getBreathCostPerSecond(stack);
                if (this.drainBreath(stack, drainNeeded, false) >= drainNeeded) {
                    this.setActivatedState(stack, true);
                }
            }
            else {
                this.setActivatedState(stack, false);
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (entity.field_70170_p.field_72995_K) {
            return false;
        }
        if (player.func_70093_af()) {
            removeEntity(player, entity);
        }
        else {
            final EntityLivingBase heldEntity = getHeldEntity(player);
            if (heldEntity != null && heldEntity.equals((Object)entity)) {
                ItemFlightScroll.heldEntityMap.remove(player);
            }
            else {
                holdEntity(player, entity);
            }
        }
        return true;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && entity instanceof EntityPlayerMP && this.getActivated(stack)) {
            if (entity.field_70173_aa % 20 == 0) {
                final double drainNeeded = this.getBreathCostPerSecond(stack);
                if (this.drainBreath(stack, drainNeeded, false) >= drainNeeded) {
                    this.drainBreath(stack, drainNeeded, true);
                }
                else {
                    this.setActivatedState(stack, false);
                }
            }
            this.onEffectUpdate(stack, world, (EntityPlayer)entity, itemSlot, isSelected);
        }
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            updateHeldEntityPosition(player);
            if (ItemFlightScroll.floatMap.containsKey(player)) {
                final Map<EntityLivingBase, Vector3d> entityMap = ItemFlightScroll.floatMap.get(player);
                if (entityMap == null) {
                    return;
                }
                final List<EntityLivingBase> removalList = new ArrayList<EntityLivingBase>();
                for (final Map.Entry<EntityLivingBase, Vector3d> entry : entityMap.entrySet()) {
                    final EntityLivingBase floatingEntity = entry.getKey();
                    if (floatingEntity == null || floatingEntity.field_70128_L || floatingEntity.field_71093_bK != player.field_71093_bK) {
                        removalList.add(floatingEntity);
                    }
                    this.followOwner(player, floatingEntity, entry.getValue());
                }
                for (final EntityLivingBase livingEntity : removalList) {
                    entityMap.remove(livingEntity);
                }
                if (entityMap.isEmpty()) {
                    ItemFlightScroll.floatMap.remove(player);
                }
            }
        }
    }
    
    public static boolean updateEntityOffset(final EntityPlayer player, final EntityLivingBase living, final Vector3d updatedOffset) {
        if (ItemFlightScroll.floatMap.containsKey(player)) {
            final Map<EntityLivingBase, Vector3d> entityMap = ItemFlightScroll.floatMap.get(player);
            entityMap.put(living, updatedOffset);
            return true;
        }
        final Map<EntityLivingBase, Vector3d> entityMap = new HashMap<EntityLivingBase, Vector3d>();
        entityMap.put(living, updatedOffset);
        ItemFlightScroll.floatMap.put(player, entityMap);
        return true;
    }
    
    @Nullable
    public static EntityLivingBase getHeldEntity(final EntityPlayer player) {
        if (ItemFlightScroll.heldEntityMap.containsKey(player)) {
            return ItemFlightScroll.heldEntityMap.get(player);
        }
        return null;
    }
    
    public static double getHeldEntityOffset(final EntityPlayer player) {
        if (ItemFlightScroll.heldEntityMap.containsKey(player)) {
            return ItemFlightScroll.heldEntityOffsetMap.get(player);
        }
        return 1.0;
    }
    
    public static void holdEntity(final EntityPlayer player, final EntityLivingBase entityLiving) {
        final float distance = player.func_70032_d((Entity)entityLiving);
        final Vec3d lookVec = player.func_70040_Z();
        ItemFlightScroll.heldEntityMap.put(player, entityLiving);
        ItemFlightScroll.heldEntityOffsetMap.put(player, (double)distance);
        updateEntityOffset(player, entityLiving, new Vector3d(lookVec.field_72450_a * distance, lookVec.field_72448_b * distance, lookVec.field_72449_c * distance));
    }
    
    public static void updateHeldEntityPosition(final EntityPlayer player) {
        final EntityLivingBase entityLiving = getHeldEntity(player);
        if (entityLiving != null) {
            final double offset = getHeldEntityOffset(player);
            final Vec3d lookVec = player.func_70040_Z();
            updateEntityOffset(player, entityLiving, new Vector3d(lookVec.field_72450_a * offset, lookVec.field_72448_b * offset, lookVec.field_72449_c * offset));
        }
    }
    
    public static void removeEntity(final EntityPlayer player, final EntityLivingBase living) {
        if (living == null) {
            return;
        }
        if (ItemFlightScroll.floatMap.containsKey(player)) {
            final Map<EntityLivingBase, Vector3d> entityMap = ItemFlightScroll.floatMap.get(player);
            if (entityMap.containsKey(living)) {
                entityMap.remove(living);
            }
            if (entityMap.isEmpty()) {
                ItemFlightScroll.floatMap.remove(player);
            }
        }
    }
    
    public void followOwner(final EntityPlayer owner, final EntityLivingBase livingEntity, final Vector3d offset) {
        final double offsetX = offset.x;
        final double offsetY = offset.y;
        final double offsetZ = offset.z;
        final double ownerSpeed = Math.sqrt(owner.field_70159_w * owner.field_70159_w + owner.field_70181_x * owner.field_70181_x + owner.field_70179_y * owner.field_70179_y);
        double speed = Math.max(ownerSpeed * 20.0, 2.0);
        livingEntity.func_70690_d(new PotionEffect(MobEffects.field_188424_y, 20, 0, false, true));
        final double wantedX = owner.field_70165_t + offsetX;
        final double wantedY = owner.field_70163_u + offsetY;
        final double wantedZ = owner.field_70161_v + offsetZ;
        final Vector3d vec = new Vector3d(wantedX - livingEntity.field_70165_t, wantedY - livingEntity.field_70163_u, wantedZ - livingEntity.field_70161_v);
        final double vecDistance = Math.sqrt(vec.dot(vec));
        speed = Math.min(vecDistance, speed);
        vec.normalize();
        if (speed <= 1.0E-5) {
            return;
        }
        livingEntity.func_70016_h(vec.x * speed, vec.y * speed, vec.z * speed);
    }
    
    public void onEffectUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        player.func_70690_d(new PotionEffect(RegistrarBloodMagic.FLIGHT, 2, 0));
    }
    
    public int getMaxBreath(final ItemStack stack) {
        return 20;
    }
    
    public double getBreathCostPerSecond(final ItemStack stack) {
        return 0.01;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("icarus_scroll");
    }
    
    @Override
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=false");
        variants.accept("active=true");
    }
    
    static {
        ItemFlightScroll.floatMap = new HashMap<EntityPlayer, Map<EntityLivingBase, Vector3d>>();
        ItemFlightScroll.heldEntityMap = new HashMap<EntityPlayer, EntityLivingBase>();
        ItemFlightScroll.heldEntityOffsetMap = new HashMap<EntityPlayer, Double>();
    }
}
