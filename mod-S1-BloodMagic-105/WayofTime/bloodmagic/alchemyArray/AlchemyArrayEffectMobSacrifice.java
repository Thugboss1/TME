// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.entity.monster.IMob;
import WayofTime.bloodmagic.api.impl.recipe.RecipeSacrificeCraft;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.ritual.AreaDescriptor;

public class AlchemyArrayEffectMobSacrifice extends AlchemyArrayEffect
{
    public static final AreaDescriptor itemDescriptor;
    public static final AreaDescriptor mobDescriptor;
    public int craftTime;
    public static final int REQUIRED_CRAFT_TIME = 200;
    
    public AlchemyArrayEffectMobSacrifice(final String key) {
        super(key);
        this.craftTime = 0;
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        final World world = tile.func_145831_w();
        if (world.field_72995_K && ticksActive < 200 && ticksActive > 40) {
            final BlockPos pos = tile.func_174877_v();
            final Random rand = world.field_73012_v;
            for (int i = 0; i < 2; ++i) {
                final double d0 = pos.func_177958_n() + 0.5 + (rand.nextDouble() - 0.5) * 2.5;
                final double d2 = pos.func_177956_o() + 0.2 + (rand.nextDouble() - 0.5) * 0.2;
                final double d3 = pos.func_177952_p() + 0.5 + (rand.nextDouble() - 0.5) * 2.5;
                world.func_175688_a(EnumParticleTypes.SPELL_MOB, d0, d2, d3, 1.0, 0.0, 0.0, new int[0]);
            }
        }
        if (ticksActive >= 200) {
            final BlockPos pos = tile.func_174877_v();
            final List<EntityItem> itemList = world.func_72872_a((Class)EntityItem.class, AlchemyArrayEffectMobSacrifice.itemDescriptor.getAABB(pos));
            final List<ItemStack> inputList = new ArrayList<ItemStack>();
            for (final EntityItem entityItem : itemList) {
                if (!entityItem.field_70128_L) {
                    if (entityItem.func_92059_d().func_190926_b()) {
                        continue;
                    }
                    inputList.add(entityItem.func_92059_d().func_77946_l());
                }
            }
            if (inputList.isEmpty()) {
                return false;
            }
            if (inputList.size() == 1) {}
            final RecipeSacrificeCraft recipe = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getSacrificeCraft(inputList);
            if (recipe != null) {
                final double healthRequired = recipe.getHealthRequired();
                double healthAvailable = 0.0;
                final List<EntityLivingBase> livingEntities = world.func_72872_a((Class)EntityLivingBase.class, AlchemyArrayEffectMobSacrifice.mobDescriptor.getAABB(pos));
                for (final EntityLivingBase living : livingEntities) {
                    final double health = this.getEffectiveHealth(living);
                    if (health > 0.0) {
                        healthAvailable += health;
                    }
                }
                if (healthAvailable < healthRequired) {
                    this.craftTime = 0;
                    return false;
                }
                ++this.craftTime;
                if (this.craftTime >= 200) {
                    if (!world.field_72995_K) {
                        for (final EntityLivingBase living : livingEntities) {
                            final double health = this.getEffectiveHealth(living);
                            if (healthAvailable > 0.0 && health > 0.0) {
                                healthAvailable -= health;
                                living.func_130014_f_().func_184148_a((EntityPlayer)null, living.field_70165_t, living.field_70163_u, living.field_70161_v, SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 0.5f, 2.6f + (living.func_130014_f_().field_73012_v.nextFloat() - living.func_130014_f_().field_73012_v.nextFloat()) * 0.8f);
                                living.func_70606_j(-1.0f);
                                living.func_70645_a((DamageSource)DamageSourceBloodMagic.INSTANCE);
                            }
                            if (healthAvailable <= 0.0) {
                                break;
                            }
                        }
                        for (final EntityItem itemEntity : itemList) {
                            itemEntity.func_92059_d().func_190920_e(itemEntity.func_92059_d().func_190916_E() - 1);
                            if (itemEntity.func_92059_d().func_190926_b()) {
                                itemEntity.func_70106_y();
                            }
                        }
                        world.func_72838_d((Entity)new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 2.5, pos.func_177952_p() + 0.5, recipe.getOutput()));
                        this.craftTime = 0;
                    }
                }
                else if (world.field_72995_K) {
                    final Vec3d spawnPosition = new Vec3d(pos.func_177958_n() + 0.5, pos.func_177956_o() + 2.5, pos.func_177952_p() + 0.5);
                    for (final EntityItem itemEntity2 : itemList) {
                        final ItemStack stack = itemEntity2.func_92059_d();
                        final double velocityFactor = 0.1;
                        final Vec3d itemPosition = new Vec3d(itemEntity2.field_70165_t, itemEntity2.field_70163_u + 0.5, itemEntity2.field_70161_v);
                        final Vec3d velVec1 = new Vec3d((world.field_73012_v.nextDouble() - 0.5) * velocityFactor, (world.field_73012_v.nextDouble() - 0.5) * velocityFactor, (world.field_73012_v.nextDouble() - 0.5) * velocityFactor);
                        world.func_175688_a(EnumParticleTypes.ITEM_CRACK, itemPosition.field_72450_a + (spawnPosition.field_72450_a - itemPosition.field_72450_a) * this.craftTime / 200.0, itemPosition.field_72448_b + (spawnPosition.field_72448_b - itemPosition.field_72448_b) * this.craftTime / 200.0, itemPosition.field_72449_c + (spawnPosition.field_72449_c - itemPosition.field_72449_c) * this.craftTime / 200.0, velVec1.field_72450_a, velVec1.field_72448_b, velVec1.field_72449_c, new int[] { Item.func_150891_b(stack.func_77973_b()), stack.func_77960_j() });
                    }
                    for (final EntityLivingBase living2 : livingEntities) {
                        final double health2 = this.getEffectiveHealth(living2);
                        if (health2 <= 0.0) {
                            continue;
                        }
                        final double d4 = living2.field_70165_t + (world.field_73012_v.nextDouble() - 0.5) * 0.5;
                        final double d5 = living2.field_70163_u + 0.5 + (world.field_73012_v.nextDouble() - 0.5) * 1.0;
                        final double d6 = living2.field_70161_v + (world.field_73012_v.nextDouble() - 0.5) * 0.5;
                        world.func_175688_a(EnumParticleTypes.SPELL_MOB, d4, d5, d6, 1.0, 0.0, 0.0, new int[0]);
                    }
                }
            }
        }
        return false;
    }
    
    public double getEffectiveHealth(final EntityLivingBase living) {
        if (living == null) {
            return 0.0;
        }
        if (!living.func_184222_aU()) {
            return 0.0;
        }
        if (living instanceof EntityPlayer) {
            return 0.0;
        }
        if (living.func_70631_g_() && !(living instanceof IMob)) {
            return 0.0;
        }
        if (living.field_70128_L || living.func_110143_aJ() < 0.5f) {
            return 0.0;
        }
        final EntityEntry entityEntry = EntityRegistry.getEntry((Class)living.getClass());
        if (entityEntry == null) {
            return 0.0;
        }
        return living.func_110143_aJ();
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectMobSacrifice(this.key);
    }
    
    static {
        itemDescriptor = new AreaDescriptor.Rectangle(new BlockPos(-5, -5, -5), 11);
        mobDescriptor = new AreaDescriptor.Rectangle(new BlockPos(-5, -5, -5), 11);
    }
}
