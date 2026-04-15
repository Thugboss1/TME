// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.function.Predicate;
import java.util.List;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.Botania;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;
import net.minecraft.entity.monster.IMob;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelSword;

public class ItemThunderSword extends ItemManasteelSword
{
    private static final String TAG_LIGHTNING_SEED = "lightningSeed";
    
    public ItemThunderSword() {
        super(BotaniaAPI.terrasteelToolMaterial, "thunderSword");
    }
    
    @Override
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase entity, @Nonnull final EntityLivingBase attacker) {
        if (!(entity instanceof EntityPlayer) && entity != null) {
            final double range = 8.0;
            final List<EntityLivingBase> alreadyTargetedEntities = new ArrayList<EntityLivingBase>();
            int dmg = 5;
            final long lightningSeed = ItemNBTHelper.getLong(stack, "lightningSeed", 0L);
            final Predicate<Entity> selector = e -> e instanceof EntityLivingBase && e instanceof IMob && !(e instanceof EntityPlayer) && !alreadyTargetedEntities.contains(e);
            final Random rand = new Random(lightningSeed);
            EntityLivingBase lightningSource = entity;
            for (int hops = entity.field_70170_p.func_72911_I() ? 10 : 4, i = 0; i < hops; ++i) {
                final List<Entity> entities = entity.field_70170_p.func_175674_a((Entity)lightningSource, new AxisAlignedBB(lightningSource.field_70165_t - range, lightningSource.field_70163_u - range, lightningSource.field_70161_v - range, lightningSource.field_70165_t + range, lightningSource.field_70163_u + range, lightningSource.field_70161_v + range), selector::test);
                if (entities.isEmpty()) {
                    break;
                }
                final EntityLivingBase target = (EntityLivingBase)entities.get(rand.nextInt(entities.size()));
                if (attacker instanceof EntityPlayer) {
                    target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)attacker), (float)dmg);
                }
                else {
                    target.func_70097_a(DamageSource.func_76358_a(attacker), (float)dmg);
                }
                Botania.proxy.lightningFX(Vector3.fromEntityCenter((Entity)lightningSource), Vector3.fromEntityCenter((Entity)target), 1.0f, 96708, 11198463);
                alreadyTargetedEntities.add(target);
                lightningSource = target;
                --dmg;
            }
            if (!entity.field_70170_p.field_72995_K) {
                ItemNBTHelper.setLong(stack, "lightningSeed", entity.field_70170_p.field_73012_v.nextLong());
            }
        }
        return super.func_77644_a(stack, entity, attacker);
    }
    
    @Nonnull
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.removeAll((Object)SharedMonsterAttributes.field_188790_f.func_111108_a());
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemThunderSword.field_185050_h, "Weapon modifier", -1.5, 0));
        }
        return multimap;
    }
}
