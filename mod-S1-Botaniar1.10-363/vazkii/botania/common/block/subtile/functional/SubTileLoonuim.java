// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import vazkii.botania.api.subtile.RadiusDescriptor;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import com.google.common.collect.Multimap;
import net.minecraft.entity.monster.EntityMob;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityStray;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntityHusk;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Collections;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.WorldServer;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.subtile.SubTileFunctional;

@Mod.EventBusSubscriber(modid = "botania")
public class SubTileLoonuim extends SubTileFunctional
{
    private static final int COST = 35000;
    private static final int RANGE = 5;
    private static final String TAG_LOOT_TABLE = "lootTable";
    private static final String TAG_ITEMSTACK_TO_DROP = "botania:looniumItemStackToDrop";
    private ResourceLocation lootTable;
    
    public SubTileLoonuim() {
        this.lootTable = new ResourceLocation("minecraft", "chests/simple_dungeon");
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        final World world = this.supertile.func_145831_w();
        if (!world.field_72995_K && this.redstoneSignal == 0 && this.ticksExisted % 100 == 0 && this.mana >= 35000) {
            final Random rand = world.field_73012_v;
            ItemStack stack;
            do {
                final List<ItemStack> stacks = world.func_184146_ak().func_186521_a(this.lootTable).func_186462_a(rand, new LootContext.Builder((WorldServer)world).func_186471_a());
                if (stacks.isEmpty()) {
                    return;
                }
                Collections.shuffle(stacks);
                stack = stacks.get(0);
            } while (stack.func_190926_b() || BotaniaAPI.looniumBlacklist.contains(stack.func_77973_b()));
            final int bound = 11;
            final int xp = this.supertile.func_174877_v().func_177958_n() - 5 + rand.nextInt(bound);
            final int yp = this.supertile.func_174877_v().func_177956_o();
            final int zp = this.supertile.func_174877_v().func_177952_p() - 5 + rand.nextInt(bound);
            BlockPos pos = new BlockPos(xp, yp - 1, zp);
            do {
                pos = pos.func_177984_a();
                if (pos.func_177956_o() >= 254) {
                    return;
                }
            } while (world.func_180495_p(pos).func_191058_s());
            pos = pos.func_177984_a();
            final double x = pos.func_177958_n() + Math.random();
            final double y = pos.func_177956_o() + Math.random();
            final double z = pos.func_177952_p() + Math.random();
            EntityMob entity = null;
            if (world.field_73012_v.nextInt(50) == 0) {
                entity = (EntityMob)new EntityEnderman(world);
            }
            else if (world.field_73012_v.nextInt(10) == 0) {
                entity = (EntityMob)new EntityCreeper(world);
                if (world.field_73012_v.nextInt(200) == 0) {
                    entity.func_70077_a((EntityLightningBolt)null);
                }
            }
            else {
                switch (world.field_73012_v.nextInt(3)) {
                    case 0: {
                        if (world.field_73012_v.nextInt(10) == 0) {
                            entity = (EntityMob)new EntityHusk(world);
                            break;
                        }
                        entity = (EntityMob)new EntityZombie(world);
                        break;
                    }
                    case 1: {
                        if (world.field_73012_v.nextInt(10) == 0) {
                            entity = (EntityMob)new EntityStray(world);
                            break;
                        }
                        entity = (EntityMob)new EntitySkeleton(world);
                        break;
                    }
                    case 2: {
                        if (world.field_73012_v.nextInt(10) == 0) {
                            entity = (EntityMob)new EntityCaveSpider(world);
                            break;
                        }
                        entity = (EntityMob)new EntitySpider(world);
                        break;
                    }
                }
            }
            entity.func_70080_a(x, y, z, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
            final EntityMob entityMob = entity;
            final EntityMob entityMob2 = entity;
            final EntityMob entityMob3 = entity;
            final double field_70159_w = 0.0;
            entityMob3.field_70179_y = field_70159_w;
            entityMob2.field_70181_x = field_70159_w;
            entityMob.field_70159_w = field_70159_w;
            final Multimap map = (Multimap)HashMultimap.create();
            map.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier("Loonium Modififer Health", 2.0, 1));
            map.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier("Loonium Modififer Damage", 1.5, 1));
            entity.func_110140_aT().func_111147_b(map);
            entity.func_70690_d(new PotionEffect(MobEffects.field_76426_n, (entity instanceof EntityCreeper) ? 100 : Integer.MAX_VALUE, 0));
            entity.func_70690_d(new PotionEffect(MobEffects.field_76428_l, (entity instanceof EntityCreeper) ? 100 : Integer.MAX_VALUE, 0));
            final NBTTagCompound cmp = stack.func_77955_b(new NBTTagCompound());
            entity.getEntityData().func_74782_a("botania:looniumItemStackToDrop", (NBTBase)cmp);
            entity.func_180482_a(world.func_175649_E(pos), (IEntityLivingData)null);
            world.func_72838_d((Entity)entity);
            entity.func_70656_aK();
            this.mana -= 35000;
            this.sync();
        }
    }
    
    @Override
    public int getColor() {
        return 2574848;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.loonium;
    }
    
    @Override
    public int getMaxMana() {
        return 35000;
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 5);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        if (cmp.func_74764_b("lootTable")) {
            this.lootTable = new ResourceLocation(cmp.func_74779_i("lootTable"));
        }
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74778_a("lootTable", this.lootTable.toString());
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDrops(final LivingDropsEvent event) {
        final EntityLivingBase e = event.getEntityLiving();
        if (e.getEntityData().func_74764_b("botania:looniumItemStackToDrop")) {
            final NBTTagCompound cmp = e.getEntityData().func_74775_l("botania:looniumItemStackToDrop");
            final ItemStack stack = new ItemStack(cmp);
            event.getDrops().clear();
            event.getDrops().add(new EntityItem(e.field_70170_p, e.field_70165_t, e.field_70163_u, e.field_70161_v, stack));
        }
    }
}
