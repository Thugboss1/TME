// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import vazkii.botania.common.entity.EntityThrownItem;
import vazkii.botania.api.item.IManaProficiencyArmor;
import vazkii.botania.common.item.ModItems;
import java.util.List;
import vazkii.botania.common.core.helper.MathHelper;
import vazkii.botania.common.Botania;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.EnumActionResult;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.ArrayList;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemGravityRod extends ItemMod implements IManaUsingItem
{
    private static final float RANGE = 3.0f;
    private static final int COST = 2;
    private static final String TAG_TICKS_TILL_EXPIRE = "ticksTillExpire";
    private static final String TAG_TICKS_COOLDOWN = "ticksCooldown";
    private static final String TAG_TARGET = "target";
    private static final String TAG_DIST = "dist";
    
    public ItemGravityRod() {
        super("gravityRod");
        this.func_77625_d(1);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, @Nonnull final ItemStack newStack, final boolean slotChanged) {
        return newStack.func_77973_b() != this;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity par3Entity, final int slot, final boolean held) {
        if (!(par3Entity instanceof EntityPlayer)) {
            return;
        }
        int ticksTillExpire = ItemNBTHelper.getInt(stack, "ticksTillExpire", 0);
        int ticksCooldown = ItemNBTHelper.getInt(stack, "ticksCooldown", 0);
        if (ticksTillExpire == 0) {
            ItemNBTHelper.setInt(stack, "target", -1);
            ItemNBTHelper.setDouble(stack, "dist", -1.0);
        }
        if (ticksCooldown > 0) {
            --ticksCooldown;
        }
        --ticksTillExpire;
        ItemNBTHelper.setInt(stack, "ticksTillExpire", ticksTillExpire);
        ItemNBTHelper.setInt(stack, "ticksCooldown", ticksCooldown);
        final EntityPlayer player = (EntityPlayer)par3Entity;
        final PotionEffect haste = player.func_70660_b(MobEffects.field_76422_e);
        final float check = (haste == null) ? 0.16666667f : ((haste.func_76458_c() == 1) ? 0.5f : 0.4f);
        if (player.func_184614_ca() == stack && player.field_70733_aJ == check && !world.field_72995_K) {
            leftClick(player);
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int targetID = ItemNBTHelper.getInt(stack, "target", -1);
        final int ticksCooldown = ItemNBTHelper.getInt(stack, "ticksCooldown", 0);
        double length = ItemNBTHelper.getDouble(stack, "dist", -1.0);
        if (ticksCooldown == 0) {
            Entity item = null;
            if (targetID != -1 && player.field_70170_p.func_73045_a(targetID) != null) {
                final Entity taritem = player.field_70170_p.func_73045_a(targetID);
                boolean found = false;
                Vector3 target = Vector3.fromEntityCenter((Entity)player);
                List<Entity> entities = new ArrayList<Entity>();
                int distance = 1;
                while (entities.size() == 0 && distance < 25) {
                    target = target.add(new Vector3(player.func_70040_Z()).multiply(distance)).add(0.0, 0.5, 0.0);
                    entities = player.field_70170_p.func_72839_b((Entity)player, new AxisAlignedBB(target.x - 3.0, target.y - 3.0, target.z - 3.0, target.x + 3.0, target.y + 3.0, target.z + 3.0));
                    ++distance;
                    if (entities.contains(taritem)) {
                        found = true;
                    }
                }
                if (found) {
                    item = player.field_70170_p.func_73045_a(targetID);
                }
            }
            if (item == null) {
                Vector3 target2 = Vector3.fromEntityCenter((Entity)player);
                List<Entity> entities2 = new ArrayList<Entity>();
                for (int distance2 = 1; entities2.size() == 0 && distance2 < 25; entities2 = player.field_70170_p.func_72839_b((Entity)player, new AxisAlignedBB(target2.x - 3.0, target2.y - 3.0, target2.z - 3.0, target2.x + 3.0, target2.y + 3.0, target2.z + 3.0)), ++distance2) {
                    target2 = target2.add(new Vector3(player.func_70040_Z()).multiply(distance2)).add(0.0, 0.5, 0.0);
                }
                if (entities2.size() > 0) {
                    item = entities2.get(0);
                    length = 5.5;
                    if (item instanceof EntityItem) {
                        length = 2.0;
                    }
                }
            }
            if (item != null) {
                if (BotaniaAPI.isEntityBlacklistedFromGravityRod(item.getClass())) {
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
                }
                if (ManaItemHandler.requestManaExactForTool(stack, player, 2, true)) {
                    if (item instanceof EntityItem) {
                        ((EntityItem)item).func_174867_a(5);
                    }
                    if (item instanceof EntityLivingBase) {
                        final EntityLivingBase targetEntity = (EntityLivingBase)item;
                        targetEntity.field_70143_R = 0.0f;
                        if (targetEntity.func_70660_b(MobEffects.field_76421_d) == null) {
                            targetEntity.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 2, 3, true, true));
                        }
                    }
                    Vector3 target3 = Vector3.fromEntityCenter((Entity)player).add(new Vector3(player.func_70040_Z()).multiply(length)).add(0.0, 0.5, 0.0);
                    if (item instanceof EntityItem) {
                        target3 = target3.add(0.0, 0.25, 0.0);
                    }
                    for (int i = 0; i < 4; ++i) {
                        final float r = 0.5f + (float)Math.random() * 0.5f;
                        final float b = 0.5f + (float)Math.random() * 0.5f;
                        final float s = 0.2f + (float)Math.random() * 0.1f;
                        final float m = 0.1f;
                        final float xm = ((float)Math.random() - 0.5f) * m;
                        final float ym = ((float)Math.random() - 0.5f) * m;
                        final float zm = ((float)Math.random() - 0.5f) * m;
                        Botania.proxy.wispFX(item.field_70165_t + item.field_70130_N / 2.0f, item.field_70163_u + item.field_70131_O / 2.0f, item.field_70161_v + item.field_70130_N / 2.0f, r, 0.0f, b, s, xm, ym, zm);
                    }
                    MathHelper.setEntityMotionFromVector(item, target3, 0.3333333f);
                    ItemNBTHelper.setInt(stack, "target", item.func_145782_y());
                    ItemNBTHelper.setDouble(stack, "dist", length);
                }
                ItemNBTHelper.setInt(stack, "ticksTillExpire", 5);
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    public static void leftClick(final EntityPlayer player) {
        final ItemStack stack = player.func_184614_ca();
        if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.gravityRod) {
            final int targetID = ItemNBTHelper.getInt(stack, "target", -1);
            ItemNBTHelper.getDouble(stack, "dist", -1.0);
            if (targetID != -1 && player.field_70170_p.func_73045_a(targetID) != null) {
                final Entity taritem = player.field_70170_p.func_73045_a(targetID);
                boolean found = false;
                Vector3 target = Vector3.fromEntityCenter((Entity)player);
                List<Entity> entities = new ArrayList<Entity>();
                int distance = 1;
                while (entities.size() == 0 && distance < 25) {
                    target = target.add(new Vector3(player.func_70040_Z()).multiply(distance)).add(0.0, 0.5, 0.0);
                    entities = player.field_70170_p.func_72839_b((Entity)player, new AxisAlignedBB(target.x - 3.0, target.y - 3.0, target.z - 3.0, target.x + 3.0, target.y + 3.0, target.z + 3.0));
                    ++distance;
                    if (entities.contains(taritem)) {
                        found = true;
                    }
                }
                if (found) {
                    final Entity item = player.field_70170_p.func_73045_a(targetID);
                    ItemNBTHelper.setInt(stack, "target", -1);
                    ItemNBTHelper.setDouble(stack, "dist", -1.0);
                    final Vector3 moveVector = new Vector3(player.func_70040_Z().func_72432_b());
                    if (item instanceof EntityItem) {
                        ((EntityItem)item).func_174867_a(20);
                        final float mot = IManaProficiencyArmor.Helper.hasProficiency(player, stack) ? 2.25f : 1.5f;
                        item.field_70159_w = moveVector.x * mot;
                        item.field_70181_x = moveVector.y;
                        item.field_70179_y = moveVector.z * mot;
                        if (!player.field_70170_p.field_72995_K) {
                            final EntityThrownItem thrown = new EntityThrownItem(item.field_70170_p, item.field_70165_t, item.field_70163_u, item.field_70161_v, (EntityItem)item);
                            item.field_70170_p.func_72838_d((Entity)thrown);
                        }
                        item.func_70106_y();
                    }
                    else {
                        item.field_70159_w = moveVector.x * 3.0;
                        item.field_70181_x = moveVector.y * 1.5;
                        item.field_70179_y = moveVector.z * 3.0;
                    }
                    ItemNBTHelper.setInt(stack, "ticksCooldown", 10);
                }
            }
        }
    }
}
